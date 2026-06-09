package okhttp3.internal.ws;

import androidx.compose.ui.ActualKt;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.UnsignedKt;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection$newWebSocketStreams$1;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocketReader implements Closeable {
    public boolean closed;
    public final FrameCallback frameCallback;
    public long frameLength;
    public boolean isControlFrame;
    public boolean isFinalFrame;
    public MessageDeflater messageInflater;
    public final boolean noContextTakeover;
    public int opcode;
    public final boolean perMessageDeflate;
    public boolean readingCompressedMessage;
    public final BufferedSource source;
    public final Buffer controlFrameBuffer = new Buffer();
    public final Buffer messageFrameBuffer = new Buffer();
    public final byte[] maskKey = null;

    public interface FrameCallback {
    }

    public WebSocketReader(BufferedSource bufferedSource, RealWebSocket realWebSocket, boolean z, boolean z2) {
        this.source = bufferedSource;
        this.frameCallback = realWebSocket;
        this.perMessageDeflate = z;
        this.noContextTakeover = z2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        MessageDeflater messageDeflater = this.messageInflater;
        if (messageDeflater == null) {
            return;
        }
        messageDeflater.close();
    }

    public final void readControlFrame() {
        short s;
        RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1;
        WebSocketReader webSocketReader;
        WebSocketWriter webSocketWriter;
        long j = this.frameLength;
        if (j > 0) {
            this.source.readFully(this.controlFrameBuffer, j);
        }
        switch (this.opcode) {
            case 8:
                Buffer buffer = this.controlFrameBuffer;
                long j2 = buffer.size;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j2 != 0) {
                    s = buffer.readShort();
                    this.controlFrameBuffer.readUtf8();
                    String strCloseCodeExceptionMessage = ActualKt.closeCodeExceptionMessage(s);
                    if (strCloseCodeExceptionMessage != null) {
                        throw new ProtocolException(strCloseCodeExceptionMessage);
                    }
                } else {
                    s = 1005;
                }
                RealWebSocket realWebSocket = (RealWebSocket) this.frameCallback;
                realWebSocket.getClass();
                if (!(s != -1)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                synchronized (realWebSocket) {
                    if (!(realWebSocket.receivedCloseCode == -1)) {
                        throw new IllegalStateException("already closed".toString());
                    }
                    realWebSocket.receivedCloseCode = s;
                    realWebSocket.getClass();
                    if (realWebSocket.enqueuedClose && realWebSocket.messageAndCloseQueue.isEmpty()) {
                        realConnection$newWebSocketStreams$1 = realWebSocket.streams;
                        realWebSocket.streams = null;
                        webSocketReader = realWebSocket.reader;
                        realWebSocket.reader = null;
                        webSocketWriter = realWebSocket.writer;
                        realWebSocket.writer = null;
                        realWebSocket.taskQueue.shutdown();
                    } else {
                        realConnection$newWebSocketStreams$1 = null;
                        webSocketReader = null;
                        webSocketWriter = null;
                    }
                }
                try {
                    realWebSocket.listener.$receiver.close(null);
                    if (realConnection$newWebSocketStreams$1 != null) {
                        Sui.cancelChildren$default(realWebSocket.listener.$$this$withContext.getCoroutineContext());
                        break;
                    }
                    this.closed = true;
                    return;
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
            case 9:
                FrameCallback frameCallback = this.frameCallback;
                ByteString byteString = this.controlFrameBuffer.readByteString();
                RealWebSocket realWebSocket2 = (RealWebSocket) frameCallback;
                synchronized (realWebSocket2) {
                    if (!realWebSocket2.failed && (!realWebSocket2.enqueuedClose || !realWebSocket2.messageAndCloseQueue.isEmpty())) {
                        realWebSocket2.pongQueue.add(byteString);
                        realWebSocket2.runWriter();
                    }
                    break;
                }
                return;
            case 10:
                FrameCallback frameCallback2 = this.frameCallback;
                this.controlFrameBuffer.readByteString();
                RealWebSocket realWebSocket3 = (RealWebSocket) frameCallback2;
                synchronized (realWebSocket3) {
                    realWebSocket3.awaitingPong = false;
                }
                return;
            default:
                int i = this.opcode;
                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                throw new ProtocolException(UnsignedKt.stringPlus(Integer.toHexString(i), "Unknown control opcode: "));
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void readHeader() {
        boolean z;
        if (this.closed) {
            throw new IOException("closed");
        }
        BufferedSource bufferedSource = this.source;
        long jTimeoutNanos = bufferedSource.timeout().timeoutNanos();
        bufferedSource.timeout().clearTimeout();
        try {
            byte b = bufferedSource.readByte();
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            int i = b & 255;
            bufferedSource.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            int i2 = i & 15;
            this.opcode = i2;
            boolean z2 = (i & 128) != 0;
            this.isFinalFrame = z2;
            boolean z3 = (i & 8) != 0;
            this.isControlFrame = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (i & 64) != 0;
            if (i2 == 1 || i2 == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.perMessageDeflate) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.readingCompressedMessage = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((i & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((i & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int i3 = bufferedSource.readByte() & 255;
            boolean z5 = (i3 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = i3 & 127;
            this.frameLength = j;
            if (j == 126) {
                this.frameLength = bufferedSource.readShort() & 65535;
            } else if (j == 127) {
                long j2 = bufferedSource.readLong();
                this.frameLength = j2;
                if (j2 < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.isControlFrame && this.frameLength > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                bufferedSource.readFully(this.maskKey);
            }
        } catch (Throwable th) {
            bufferedSource.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            throw th;
        }
    }
}
