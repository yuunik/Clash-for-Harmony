package okhttp3.internal.ws;

import androidx.compose.ui.ActualKt;
import com.github.kr328.clash.app.api.client.WebSocket$Message;
import com.github.kr328.clash.app.api.client.WebSocket$openRaw$3$listener$1;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import kotlin.UnsignedKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskQueue$execute$1;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnection$newWebSocketStreams$1;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.http2.Http2Connection$special$$inlined$schedule$1;
import okhttp3.internal.ws.WebSocketReader;
import okio.Buffer;
import okio.ByteString;
import okio.InflaterSource;
import okio.Options;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {
    public static final List ONLY_HTTP1 = Collections.singletonList(Protocol.HTTP_1_1);
    public boolean awaitingPong;
    public RealCall call;
    public boolean enqueuedClose;
    public boolean failed;
    public final String key;
    public final WebSocket$openRaw$3$listener$1 listener;
    public final long minimumDeflateSize;
    public String name;
    public final long pingIntervalMillis;
    public long queueSize;
    public final Random random;
    public WebSocketReader reader;
    public int sentPingCount;
    public RealConnection$newWebSocketStreams$1 streams;
    public final TaskQueue taskQueue;
    public WebSocketWriter writer;
    public WriterTask writerTask;
    public WebSocketExtensions extensions = null;
    public final ArrayDeque pongQueue = new ArrayDeque();
    public final ArrayDeque messageAndCloseQueue = new ArrayDeque();
    public int receivedCloseCode = -1;

    public final class Close {
        public final long cancelAfterCloseMillis = 60000;
        public final int code;
        public final ByteString reason;

        public Close(int i, ByteString byteString) {
            this.code = i;
            this.reason = byteString;
        }
    }

    public final class Message {
        public final ByteString data;
        public final int formatOpcode;

        public Message(int i, ByteString byteString) {
            this.formatOpcode = i;
            this.data = byteString;
        }
    }

    public RealWebSocket(TaskRunner taskRunner, Request request, WebSocket$openRaw$3$listener$1 webSocket$openRaw$3$listener$1, Random random, long j, long j2) {
        this.listener = webSocket$openRaw$3$listener$1;
        this.random = random;
        this.pingIntervalMillis = j;
        this.minimumDeflateSize = j2;
        this.taskQueue = taskRunner.newQueue();
        if (!UnsignedKt.areEqual("GET", (String) request.method)) {
            throw new IllegalArgumentException(UnsignedKt.stringPlus((String) request.method, "Request must be GET: ").toString());
        }
        ByteString byteString = ByteString.EMPTY;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.key = Options.Companion.of$default(bArr).base64();
    }

    public final void checkUpgradeSuccess$okhttp(Response response, Exchange exchange) throws ProtocolException {
        int i = response.code;
        if (i != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + i + ' ' + response.message + '\'');
        }
        Headers headers = response.headers;
        String str = headers.get("Connection");
        if (str == null) {
            str = null;
        }
        if (!StringsKt__StringsKt.equals("Upgrade", str)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + ((Object) str) + '\'');
        }
        String str2 = headers.get("Upgrade");
        if (str2 == null) {
            str2 = null;
        }
        if (!StringsKt__StringsKt.equals("websocket", str2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + ((Object) str2) + '\'');
        }
        String str3 = headers.get("Sec-WebSocket-Accept");
        String str4 = str3 != null ? str3 : null;
        ByteString byteString = ByteString.EMPTY;
        String strBase64 = Options.Companion.encodeUtf8(UnsignedKt.stringPlus("258EAFA5-E914-47DA-95CA-C5AB0DC85B11", this.key)).digest$okio("SHA-1").base64();
        if (UnsignedKt.areEqual(strBase64, str4)) {
            if (exchange == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strBase64 + "' but was '" + ((Object) str4) + '\'');
    }

    public final boolean close(String str, int i) {
        ByteString byteStringEncodeUtf8;
        synchronized (this) {
            try {
                String strCloseCodeExceptionMessage = ActualKt.closeCodeExceptionMessage(i);
                if (!(strCloseCodeExceptionMessage == null)) {
                    throw new IllegalArgumentException(strCloseCodeExceptionMessage.toString());
                }
                if (str != null) {
                    ByteString byteString = ByteString.EMPTY;
                    byteStringEncodeUtf8 = Options.Companion.encodeUtf8(str);
                    if (!(((long) byteStringEncodeUtf8.data.length) <= 123)) {
                        throw new IllegalArgumentException(UnsignedKt.stringPlus(str, "reason.size() > 123: ").toString());
                    }
                } else {
                    byteStringEncodeUtf8 = null;
                }
                if (!this.failed && !this.enqueuedClose) {
                    this.enqueuedClose = true;
                    this.messageAndCloseQueue.add(new Close(i, byteStringEncodeUtf8));
                    runWriter();
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public final void failWebSocket(Exception exc) {
        synchronized (this) {
            if (this.failed) {
                return;
            }
            this.failed = true;
            RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1 = this.streams;
            this.streams = null;
            WebSocketReader webSocketReader = this.reader;
            this.reader = null;
            WebSocketWriter webSocketWriter = this.writer;
            this.writer = null;
            this.taskQueue.shutdown();
            try {
                WebSocket$openRaw$3$listener$1 webSocket$openRaw$3$listener$1 = this.listener;
                Sui.cancelChildren$default(webSocket$openRaw$3$listener$1.$$this$withContext.getCoroutineContext());
                webSocket$openRaw$3$listener$1.$receiver.close(exc);
            } finally {
                if (realConnection$newWebSocketStreams$1 != null) {
                    Util.closeQuietly(realConnection$newWebSocketStreams$1);
                }
                if (webSocketReader != null) {
                    Util.closeQuietly(webSocketReader);
                }
                if (webSocketWriter != null) {
                    Util.closeQuietly(webSocketWriter);
                }
            }
        }
    }

    public final void initReaderAndWriter(String str, RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1) {
        WebSocketExtensions webSocketExtensions = this.extensions;
        synchronized (this) {
            this.name = str;
            this.streams = realConnection$newWebSocketStreams$1;
            this.writer = new WebSocketWriter(realConnection$newWebSocketStreams$1.sink, this.random, webSocketExtensions.perMessageDeflate, webSocketExtensions.clientNoContextTakeover, this.minimumDeflateSize);
            this.writerTask = new WriterTask(this);
            long j = this.pingIntervalMillis;
            if (j != 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                this.taskQueue.schedule(new Http2Connection$special$$inlined$schedule$1(UnsignedKt.stringPlus(" ping", str), this, nanos, 1), nanos);
            }
            if (!this.messageAndCloseQueue.isEmpty()) {
                runWriter();
            }
        }
        this.reader = new WebSocketReader(realConnection$newWebSocketStreams$1.source, this, webSocketExtensions.perMessageDeflate, webSocketExtensions.serverNoContextTakeover);
    }

    public final void loopReader() throws IOException {
        while (this.receivedCloseCode == -1) {
            WebSocketReader webSocketReader = this.reader;
            webSocketReader.readHeader();
            if (!webSocketReader.isControlFrame) {
                int i = webSocketReader.opcode;
                if (i != 1 && i != 2) {
                    byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                    throw new ProtocolException(UnsignedKt.stringPlus(Integer.toHexString(i), "Unknown opcode: "));
                }
                while (!webSocketReader.closed) {
                    long j = webSocketReader.frameLength;
                    Buffer buffer = webSocketReader.messageFrameBuffer;
                    if (j > 0) {
                        webSocketReader.source.readFully(buffer, j);
                    }
                    if (webSocketReader.isFinalFrame) {
                        if (webSocketReader.readingCompressedMessage) {
                            MessageDeflater messageDeflater = webSocketReader.messageInflater;
                            if (messageDeflater == null) {
                                messageDeflater = new MessageDeflater(1, webSocketReader.noContextTakeover);
                                webSocketReader.messageInflater = messageDeflater;
                            }
                            Buffer buffer2 = messageDeflater.deflatedBytes;
                            if (!(buffer2.size == 0)) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            boolean z = messageDeflater.noContextTakeover;
                            Object obj = messageDeflater.deflater;
                            if (z) {
                                ((Inflater) obj).reset();
                            }
                            buffer2.writeAll(buffer);
                            buffer2.m599writeInt(65535);
                            Inflater inflater = (Inflater) obj;
                            long bytesRead = inflater.getBytesRead() + buffer2.size;
                            do {
                                ((InflaterSource) messageDeflater.deflaterSink).readOrInflate(buffer, Long.MAX_VALUE);
                            } while (inflater.getBytesRead() < bytesRead);
                        }
                        WebSocketReader.FrameCallback frameCallback = webSocketReader.frameCallback;
                        if (i == 1) {
                            String utf8 = buffer.readUtf8();
                            WebSocket$openRaw$3$listener$1 webSocket$openRaw$3$listener$1 = ((RealWebSocket) frameCallback).listener;
                            webSocket$openRaw$3$listener$1.getClass();
                            Utf8.trySendBlocking(webSocket$openRaw$3$listener$1.$receiver, new WebSocket$Message.Text(utf8));
                        } else {
                            ByteString byteString = buffer.readByteString();
                            WebSocket$openRaw$3$listener$1 webSocket$openRaw$3$listener$12 = ((RealWebSocket) frameCallback).listener;
                            webSocket$openRaw$3$listener$12.getClass();
                            Utf8.trySendBlocking(webSocket$openRaw$3$listener$12.$receiver, new WebSocket$Message.Bytes(byteString.toByteArray()));
                        }
                    } else {
                        while (!webSocketReader.closed) {
                            webSocketReader.readHeader();
                            if (!webSocketReader.isControlFrame) {
                                break;
                            } else {
                                webSocketReader.readControlFrame();
                            }
                        }
                        if (webSocketReader.opcode != 0) {
                            int i2 = webSocketReader.opcode;
                            byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                            throw new ProtocolException(UnsignedKt.stringPlus(Integer.toHexString(i2), "Expected continuation opcode. Got: "));
                        }
                    }
                }
                throw new IOException("closed");
            }
            webSocketReader.readControlFrame();
        }
    }

    public final void runWriter() {
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        WriterTask writerTask = this.writerTask;
        if (writerTask != null) {
            this.taskQueue.schedule(writerTask, 0L);
        }
    }

    public final synchronized boolean send(int i, ByteString byteString) {
        if (!this.failed && !this.enqueuedClose) {
            long j = this.queueSize;
            byte[] bArr = byteString.data;
            if (((long) bArr.length) + j > 16777216) {
                close(null, 1001);
                return false;
            }
            this.queueSize = j + ((long) bArr.length);
            this.messageAndCloseQueue.add(new Message(i, byteString));
            runWriter();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final boolean writeOneFrame$okhttp() {
        ?? r4;
        WebSocketReader webSocketReader;
        WebSocketWriter webSocketWriter;
        synchronized (this) {
            if (this.failed) {
                return false;
            }
            WebSocketWriter webSocketWriter2 = this.writer;
            Object objPoll = this.pongQueue.poll();
            Object obj = null;
            if (objPoll == null) {
                Object objPoll2 = this.messageAndCloseQueue.poll();
                if (objPoll2 instanceof Close) {
                    if (this.receivedCloseCode != -1) {
                        RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1 = this.streams;
                        this.streams = null;
                        webSocketReader = this.reader;
                        this.reader = null;
                        webSocketWriter = this.writer;
                        this.writer = null;
                        this.taskQueue.shutdown();
                        obj = realConnection$newWebSocketStreams$1;
                        r4 = obj;
                        obj = objPoll2;
                    } else {
                        this.taskQueue.schedule(new TaskQueue$execute$1(2, this, UnsignedKt.stringPlus(" cancel", this.name)), TimeUnit.MILLISECONDS.toNanos(((Close) objPoll2).cancelAfterCloseMillis));
                    }
                } else if (objPoll2 == null) {
                    return false;
                }
                webSocketReader = null;
                webSocketWriter = null;
                r4 = obj;
                obj = objPoll2;
            } else {
                r4 = 0;
                webSocketReader = null;
                webSocketWriter = null;
            }
            try {
                if (objPoll != null) {
                    webSocketWriter2.writeControlFrame(10, (ByteString) objPoll);
                } else if (obj instanceof Message) {
                    Message message = (Message) obj;
                    webSocketWriter2.writeMessageFrame(message.formatOpcode, message.data);
                    synchronized (this) {
                        this.queueSize -= (long) message.data.getSize$okio();
                    }
                } else {
                    if (!(obj instanceof Close)) {
                        throw new AssertionError();
                    }
                    Close close = (Close) obj;
                    int i = close.code;
                    ByteString byteString = close.reason;
                    ByteString byteString2 = ByteString.EMPTY;
                    if (i != 0 || byteString != null) {
                        if (i != 0) {
                            String strCloseCodeExceptionMessage = ActualKt.closeCodeExceptionMessage(i);
                            if (!(strCloseCodeExceptionMessage == null)) {
                                throw new IllegalArgumentException(strCloseCodeExceptionMessage.toString());
                            }
                        }
                        Buffer buffer = new Buffer();
                        buffer.m600writeShort(i);
                        if (byteString != null) {
                            byteString.write$okio(buffer, byteString.getSize$okio());
                        }
                        byteString2 = buffer.readByteString();
                    }
                    try {
                        webSocketWriter2.writeControlFrame(8, byteString2);
                        if (r4 != 0) {
                            Sui.cancelChildren$default(this.listener.$$this$withContext.getCoroutineContext());
                        }
                    } finally {
                        webSocketWriter2.writerClosed = true;
                    }
                }
                return true;
            } finally {
                if (r4 != 0) {
                    Util.closeQuietly((Closeable) r4);
                }
                if (webSocketReader != null) {
                    Util.closeQuietly(webSocketReader);
                }
                if (webSocketWriter != null) {
                    Util.closeQuietly(webSocketWriter);
                }
            }
        }
    }

    public final class WriterTask extends Task {
        public final /* synthetic */ int $r8$classId = 1;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WriterTask(RealConnectionPool realConnectionPool, String str) {
            super(str, true);
            this.this$0 = realConnectionPool;
        }

        @Override // okhttp3.internal.concurrent.Task
        public final long runOnce() {
            switch (this.$r8$classId) {
                case 0:
                    Object obj = this.this$0;
                    try {
                        if (((RealWebSocket) obj).writeOneFrame$okhttp()) {
                            return 0L;
                        }
                    } catch (IOException e) {
                        ((RealWebSocket) obj).failWebSocket(e);
                    }
                    return -1L;
                default:
                    RealConnectionPool realConnectionPool = (RealConnectionPool) this.this$0;
                    long jNanoTime = System.nanoTime();
                    RealConnection realConnection = null;
                    int i = 0;
                    long j = Long.MIN_VALUE;
                    int i2 = 0;
                    for (RealConnection realConnection2 : realConnectionPool.connections) {
                        synchronized (realConnection2) {
                            if (realConnectionPool.pruneAndGetAllocationCount(realConnection2, jNanoTime) > 0) {
                                i2++;
                            } else {
                                i++;
                                long j2 = jNanoTime - realConnection2.idleAtNs;
                                if (j2 > j) {
                                    j = j2;
                                    realConnection = realConnection2;
                                }
                            }
                        }
                    }
                    long j3 = realConnectionPool.keepAliveDurationNs;
                    if (j < j3 && i <= realConnectionPool.maxIdleConnections) {
                        if (i > 0) {
                            return j3 - j;
                        }
                        if (i2 > 0) {
                            return j3;
                        }
                        return -1L;
                    }
                    synchronized (realConnection) {
                        if (!(!realConnection.calls.isEmpty()) && realConnection.idleAtNs + j == jNanoTime) {
                            realConnection.noNewExchanges = true;
                            realConnectionPool.connections.remove(realConnection);
                            Util.closeQuietly(realConnection.socket);
                            if (realConnectionPool.connections.isEmpty()) {
                                realConnectionPool.cleanupQueue.cancelAll();
                            }
                        }
                    }
                    return 0L;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WriterTask(RealWebSocket realWebSocket) {
            super(UnsignedKt.stringPlus(" writer", realWebSocket.name), true);
            this.this$0 = realWebSocket;
        }
    }
}
