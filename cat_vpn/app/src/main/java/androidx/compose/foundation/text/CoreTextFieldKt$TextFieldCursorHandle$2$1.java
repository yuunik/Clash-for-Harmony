package androidx.compose.foundation.text;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilterHelper;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class CoreTextFieldKt$TextFieldCursorHandle$2$1 extends Lambda implements Function1 {
    public final /* synthetic */ long $position;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CoreTextFieldKt$TextFieldCursorHandle$2$1(long j, int i) {
        super(1);
        this.$r8$classId = i;
        this.$position = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        long j = this.$position;
        switch (i) {
            case 0:
                ((SemanticsConfiguration) ((SemanticsPropertyReceiver) obj)).set(SelectionHandlesKt.SelectionHandleInfoKey, new SelectionHandleInfo(Handle.Cursor, j));
                return Unit.INSTANCE;
            default:
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                float fM214getWidthimpl = Size.m214getWidthimpl(cacheDrawScope.m180getSizeNHjbRc()) / 2.0f;
                return cacheDrawScope.onDrawWithContent(new SwitchKt.AnonymousClass3(fM214getWidthimpl, ResultKt.createHandleImage(cacheDrawScope, fM214getWidthimpl), new ColorFilter(Build.VERSION.SDK_INT >= 29 ? BlendModeColorFilterHelper.INSTANCE.m247BlendModeColorFilterxETnrds(j, 5) : new PorterDuffColorFilter(Matrix.m274toArgb8_81llA(j), Matrix.m276toPorterDuffModes9anfk8(5)))));
        }
    }
}
