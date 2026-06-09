package androidx.lifecycle.viewmodel;

import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelInitializer {
    public final Class clazz;
    public final Function1 initializer;

    public ViewModelInitializer(Class cls) {
        SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$29;
        this.clazz = cls;
        this.initializer = saversKt$ColorSaver$2;
    }
}
