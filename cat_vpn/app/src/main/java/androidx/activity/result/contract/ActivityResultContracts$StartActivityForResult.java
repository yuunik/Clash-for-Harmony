package androidx.activity.result.contract;

import android.content.Intent;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultContracts$StartActivityForResult extends ResultKt {
    @Override // kotlin.ResultKt
    public final Intent createIntent(ComponentActivity componentActivity, Object obj) {
        return (Intent) obj;
    }

    @Override // kotlin.ResultKt
    public final Object parseResult(Intent intent, int i) {
        return new ActivityResult(intent, i);
    }
}
