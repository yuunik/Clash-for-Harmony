package okhttp3.internal.http2;

import java.io.IOException;
import okhttp3.internal.concurrent.Task;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Connection$pushResetLater$$inlined$execute$default$1 extends Task {
    public final /* synthetic */ Object $errorCode$inlined;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int $streamId$inlined;
    public final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Http2Connection$pushResetLater$$inlined$execute$default$1(String str, Http2Connection http2Connection, int i, Object obj, int i2) {
        super(str, true);
        this.$r8$classId = i2;
        this.this$0 = http2Connection;
        this.$streamId$inlined = i;
        this.$errorCode$inlined = obj;
    }

    @Override // okhttp3.internal.concurrent.Task
    public final long runOnce() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.pushObserver.getClass();
                synchronized (this.this$0) {
                    this.this$0.currentPushRequests.remove(Integer.valueOf(this.$streamId$inlined));
                }
                return -1L;
            case 1:
                Http2Connection http2Connection = this.this$0;
                try {
                    http2Connection.writer.rstStream(this.$streamId$inlined, (ErrorCode) this.$errorCode$inlined);
                    break;
                } catch (IOException e) {
                    http2Connection.failConnection(e);
                }
                return -1L;
            default:
                this.this$0.pushObserver.getClass();
                try {
                    this.this$0.writer.rstStream(this.$streamId$inlined, ErrorCode.CANCEL);
                    synchronized (this.this$0) {
                        this.this$0.currentPushRequests.remove(Integer.valueOf(this.$streamId$inlined));
                    }
                } catch (IOException unused) {
                }
                return -1L;
        }
    }
}
