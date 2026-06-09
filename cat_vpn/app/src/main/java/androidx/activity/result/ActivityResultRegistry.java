package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.github.kr328.clash.app.util.ActivityKt$startActivityForResult$launcher$1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import kotlin.ResultKt;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {
    public Random mRandom = new Random();
    public final HashMap mRcToKey = new HashMap();
    public final HashMap mKeyToRc = new HashMap();
    public final HashMap mKeyToLifecycleContainers = new HashMap();
    public ArrayList mLaunchedKeys = new ArrayList();
    public final transient HashMap mKeyToCallback = new HashMap();
    public final HashMap mParsedPendingResults = new HashMap();
    public final Bundle mPendingResults = new Bundle();

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$1, reason: invalid class name */
    class AnonymousClass1 implements LifecycleEventObserver {
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (Lifecycle.Event.ON_START.equals(event) || Lifecycle.Event.ON_STOP.equals(event) || Lifecycle.Event.ON_DESTROY.equals(event)) {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$3, reason: invalid class name */
    public final class AnonymousClass3 {
        public final /* synthetic */ ActivityResultRegistry this$0;
        public final /* synthetic */ ResultKt val$contract;
        public final /* synthetic */ String val$key;

        public AnonymousClass3(ComponentActivity.AnonymousClass2 anonymousClass2, String str, ResultKt resultKt) {
            this.this$0 = anonymousClass2;
            this.val$key = str;
            this.val$contract = resultKt;
        }

        public final void launch(Object obj) throws Exception {
            ActivityResultRegistry activityResultRegistry = this.this$0;
            HashMap map = activityResultRegistry.mKeyToRc;
            String str = this.val$key;
            Integer num = (Integer) map.get(str);
            ResultKt resultKt = this.val$contract;
            if (num != null) {
                activityResultRegistry.mLaunchedKeys.add(str);
                try {
                    activityResultRegistry.onLaunch(num.intValue(), resultKt, obj);
                    return;
                } catch (Exception e) {
                    activityResultRegistry.mLaunchedKeys.remove(str);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + resultKt + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }
    }

    public final class CallbackAndContract {
        public final ActivityKt$startActivityForResult$launcher$1 mCallback;
        public final ResultKt mContract;

        public CallbackAndContract(ActivityKt$startActivityForResult$launcher$1 activityKt$startActivityForResult$launcher$1, ResultKt resultKt) {
            this.mCallback = activityKt$startActivityForResult$launcher$1;
            this.mContract = resultKt;
        }
    }

    public final boolean dispatchResult(int i, int i2, Intent intent) {
        ActivityKt$startActivityForResult$launcher$1 activityKt$startActivityForResult$launcher$1;
        String str = (String) this.mRcToKey.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        CallbackAndContract callbackAndContract = (CallbackAndContract) this.mKeyToCallback.get(str);
        if (callbackAndContract == null || (activityKt$startActivityForResult$launcher$1 = callbackAndContract.mCallback) == null || !this.mLaunchedKeys.contains(str)) {
            this.mParsedPendingResults.remove(str);
            this.mPendingResults.putParcelable(str, new ActivityResult(intent, i2));
            return true;
        }
        ((CompletableDeferredImpl) activityKt$startActivityForResult$launcher$1.$completable).makeCompleting$kotlinx_coroutines_core(callbackAndContract.mContract.parseResult(intent, i2));
        this.mLaunchedKeys.remove(str);
        return true;
    }

    public abstract void onLaunch(int i, ResultKt resultKt, Object obj);
}
