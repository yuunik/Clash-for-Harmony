package androidx.compose.ui.text.font;

/* JADX INFO: loaded from: classes.dex */
public interface PlatformResolveInterceptor {

    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        static {
            new PlatformResolveInterceptor() { // from class: androidx.compose.ui.text.font.PlatformResolveInterceptor$Companion$Default$1
            };
        }
    }

    static {
        Companion companion = Companion.$$INSTANCE;
    }

    default FontWeight interceptFontWeight(FontWeight fontWeight) {
        return fontWeight;
    }
}
