package androidx.compose.runtime.saveable;

import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import java.util.Map;
import okhttp3.CertificatePinner$check$1;

/* JADX INFO: loaded from: classes.dex */
public interface SaveableStateRegistry {
    boolean canBeSaved(Object obj);

    Object consumeRestored(String str);

    Map performSave();

    SaveableStateRegistryImpl.AnonymousClass3 registerProvider(String str, CertificatePinner$check$1 certificatePinner$check$1);
}
