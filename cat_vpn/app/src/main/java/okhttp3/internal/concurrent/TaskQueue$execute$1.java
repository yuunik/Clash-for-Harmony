package okhttp3.internal.concurrent;

import java.io.IOException;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes.dex */
public final class TaskQueue$execute$1 extends Task {
    public final /* synthetic */ Object $block;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TaskQueue$execute$1(int i, Object obj, String str) {
        super(str, true);
        this.$r8$classId = i;
        this.$block = obj;
    }

    @Override // okhttp3.internal.concurrent.Task
    public final long runOnce() {
        int i = this.$r8$classId;
        Object obj = this.$block;
        switch (i) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                Http2Connection http2Connection = (Http2Connection) obj;
                http2Connection.getClass();
                try {
                    http2Connection.writer.ping(2, 0, false);
                } catch (IOException e) {
                    http2Connection.failConnection(e);
                }
                break;
            default:
                ((RealWebSocket) obj).call.cancel();
                break;
        }
        return -1L;
    }
}
