package rikka.shizuku;

import com.github.kr328.clash.compat.ShizukuState$Companion$current$1$$ExternalSyntheticLambda0;
import com.github.kr328.clash.compat.ShizukuState$Companion$current$1$$ExternalSyntheticLambda1;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import rikka.shizuku.Shizuku;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Shizuku$$ExternalSyntheticLambda3 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Shizuku$$ExternalSyntheticLambda3(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((Shizuku.ListenerHolder) obj).listener == ((ShizukuState$Companion$current$1$$ExternalSyntheticLambda0) obj2);
            case 1:
                return ((Boolean) ((Function1) obj2).invoke(obj)).booleanValue();
            case 2:
                return ((Shizuku.ListenerHolder) obj).listener == ((ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) obj2);
            default:
                return ((Shizuku.ListenerHolder) obj).listener == ((ShizukuState$Companion$current$1$$ExternalSyntheticLambda1) obj2);
        }
    }
}
