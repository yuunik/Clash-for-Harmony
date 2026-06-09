package androidx.core.app;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultRegistry;
import androidx.compose.animation.core.VectorizedFloatAnimationSpec;
import androidx.compose.ui.text.platform.DefaultImpl$getFontLoadState$initCallback$1;
import androidx.compose.ui.text.platform.ImmutableBool;
import com.github.kr328.clash.app.util.ActivityKt$startActivityForResult$launcher$1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlinx.coroutines.CompletableDeferredImpl;
import okhttp3.ConnectionPool;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityCompat$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final Object val$activity;
    public final Object val$permissionsArray;
    public final int val$requestCode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActivityCompat$1(int i, ArrayList arrayList) {
        this(arrayList, i, null);
        this.$r8$classId = 4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityKt$startActivityForResult$launcher$1 activityKt$startActivityForResult$launcher$1;
        int i = this.$r8$classId;
        int i2 = this.val$requestCode;
        int i3 = 0;
        Object obj = this.val$activity;
        Object obj2 = this.val$permissionsArray;
        switch (i) {
            case 0:
                String[] strArr = (String[]) obj2;
                int[] iArr = new int[strArr.length];
                Activity activity = (Activity) obj;
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = strArr.length;
                while (i3 < length) {
                    iArr[i3] = packageManager.checkPermission(strArr[i3], packageName);
                    i3++;
                }
                KVariance$EnumUnboxingLocalUtility.m(activity);
                throw null;
            case 1:
                ComponentActivity.AnonymousClass2 anonymousClass2 = (ComponentActivity.AnonymousClass2) obj;
                Object value = ((VectorizedFloatAnimationSpec.AnonymousClass1) obj2).getValue();
                String str = (String) anonymousClass2.mRcToKey.get(Integer.valueOf(i2));
                if (str == null) {
                    return;
                }
                ActivityResultRegistry.CallbackAndContract callbackAndContract = (ActivityResultRegistry.CallbackAndContract) anonymousClass2.mKeyToCallback.get(str);
                if (callbackAndContract == null || (activityKt$startActivityForResult$launcher$1 = callbackAndContract.mCallback) == null) {
                    anonymousClass2.mPendingResults.remove(str);
                    anonymousClass2.mParsedPendingResults.put(str, value);
                    return;
                } else {
                    if (anonymousClass2.mLaunchedKeys.remove(str)) {
                        ((CompletableDeferredImpl) activityKt$startActivityForResult$launcher$1.$completable).makeCompleting$kotlinx_coroutines_core(value);
                        return;
                    }
                    return;
                }
            case 2:
                ((ComponentActivity.AnonymousClass2) obj).dispatchResult(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                return;
            case 3:
                _BOUNDARY$$ExternalSyntheticOutline0.m(((ConnectionPool) obj2).delegate);
                return;
            default:
                List list = (List) obj2;
                int size = list.size();
                if (i2 != 1) {
                    while (i3 < size) {
                        ((DefaultImpl$getFontLoadState$initCallback$1) list.get(i3)).this$0.loadState = _UtilKt.Falsey;
                        i3++;
                    }
                    return;
                } else {
                    while (i3 < size) {
                        DefaultImpl$getFontLoadState$initCallback$1 defaultImpl$getFontLoadState$initCallback$1 = (DefaultImpl$getFontLoadState$initCallback$1) list.get(i3);
                        defaultImpl$getFontLoadState$initCallback$1.$mutableLoaded.setValue(Boolean.TRUE);
                        defaultImpl$getFontLoadState$initCallback$1.this$0.loadState = new ImmutableBool(true);
                        i3++;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ ActivityCompat$1(ComponentActivity.AnonymousClass2 anonymousClass2, int i, Object obj, int i2) {
        this.$r8$classId = i2;
        this.val$activity = anonymousClass2;
        this.val$requestCode = i;
        this.val$permissionsArray = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActivityCompat$1(DefaultImpl$getFontLoadState$initCallback$1 defaultImpl$getFontLoadState$initCallback$1, int i) {
        this(Arrays.asList(defaultImpl$getFontLoadState$initCallback$1), i, null);
        this.$r8$classId = 4;
    }

    public ActivityCompat$1(List list, int i, Throwable th) {
        this.$r8$classId = 4;
        if (list == null) {
            throw new NullPointerException("initCallbacks cannot be null");
        }
        this.val$permissionsArray = new ArrayList(list);
        this.val$requestCode = i;
        this.val$activity = th;
    }
}
