package androidx.compose.foundation.layout;

import _COROUTINE.ArtificialStackFrames;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.snapshots.GlobalSnapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.core.graphics.Insets;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.WindowInsetsCompat;
import com.github.kr328.clash.R;
import java.util.WeakHashMap;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsHolder {
    public static final WeakHashMap viewMap;
    public int accessCount;
    public final AndroidWindowInsets captionBar = ArtificialStackFrames.access$systemInsets(4, "captionBar");
    public final ValueInsets captionBarIgnoringVisibility;
    public final boolean consumes;
    public final AndroidWindowInsets displayCutout;
    public final AndroidWindowInsets ime;
    public final ValueInsets imeAnimationSource;
    public final ValueInsets imeAnimationTarget;
    public final InsetsListener insetsListener;
    public final AndroidWindowInsets mandatorySystemGestures;
    public final AndroidWindowInsets navigationBars;
    public final ValueInsets navigationBarsIgnoringVisibility;
    public final AndroidWindowInsets statusBars;
    public final ValueInsets statusBarsIgnoringVisibility;
    public final AndroidWindowInsets systemBars;
    public final ValueInsets systemBarsIgnoringVisibility;
    public final AndroidWindowInsets systemGestures;
    public final AndroidWindowInsets tappableElement;
    public final ValueInsets tappableElementIgnoringVisibility;
    public final ValueInsets waterfall;

    static {
        new ArtificialStackFrames(11, 0);
        viewMap = new WeakHashMap();
    }

    public WindowInsetsHolder(View view) {
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets = ArtificialStackFrames.access$systemInsets(128, "displayCutout");
        this.displayCutout = androidWindowInsetsAccess$systemInsets;
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets2 = ArtificialStackFrames.access$systemInsets(8, "ime");
        this.ime = androidWindowInsetsAccess$systemInsets2;
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets3 = ArtificialStackFrames.access$systemInsets(32, "mandatorySystemGestures");
        this.mandatorySystemGestures = androidWindowInsetsAccess$systemInsets3;
        this.navigationBars = ArtificialStackFrames.access$systemInsets(2, "navigationBars");
        this.statusBars = ArtificialStackFrames.access$systemInsets(1, "statusBars");
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets4 = ArtificialStackFrames.access$systemInsets(7, "systemBars");
        this.systemBars = androidWindowInsetsAccess$systemInsets4;
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets5 = ArtificialStackFrames.access$systemInsets(16, "systemGestures");
        this.systemGestures = androidWindowInsetsAccess$systemInsets5;
        AndroidWindowInsets androidWindowInsetsAccess$systemInsets6 = ArtificialStackFrames.access$systemInsets(64, "tappableElement");
        this.tappableElement = androidWindowInsetsAccess$systemInsets6;
        ValueInsets valueInsets = new ValueInsets(new InsetsValues(0, 0, 0, 0), "waterfall");
        this.waterfall = valueInsets;
        new UnionInsets(new UnionInsets(androidWindowInsetsAccess$systemInsets4, androidWindowInsetsAccess$systemInsets2), androidWindowInsetsAccess$systemInsets);
        new UnionInsets(new UnionInsets(new UnionInsets(androidWindowInsetsAccess$systemInsets6, androidWindowInsetsAccess$systemInsets3), androidWindowInsetsAccess$systemInsets5), valueInsets);
        this.captionBarIgnoringVisibility = ArtificialStackFrames.access$valueInsetsIgnoringVisibility(4, "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = ArtificialStackFrames.access$valueInsetsIgnoringVisibility(2, "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = ArtificialStackFrames.access$valueInsetsIgnoringVisibility(1, "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = ArtificialStackFrames.access$valueInsetsIgnoringVisibility(7, "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = ArtificialStackFrames.access$valueInsetsIgnoringVisibility(64, "tappableElementIgnoringVisibility");
        this.imeAnimationTarget = ArtificialStackFrames.access$valueInsetsIgnoringVisibility(8, "imeAnimationTarget");
        this.imeAnimationSource = ArtificialStackFrames.access$valueInsetsIgnoringVisibility(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.consumes = bool != null ? bool.booleanValue() : true;
        this.insetsListener = new InsetsListener(this);
    }

    public static void update$default(WindowInsetsHolder windowInsetsHolder, WindowInsetsCompat windowInsetsCompat) {
        boolean z = false;
        windowInsetsHolder.captionBar.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.ime.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.displayCutout.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.navigationBars.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.statusBars.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.systemBars.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.systemGestures.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.tappableElement.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.mandatorySystemGestures.update$foundation_layout_release(windowInsetsCompat, 0);
        windowInsetsHolder.captionBarIgnoringVisibility.setValue$foundation_layout_release(Sui.toInsetsValues(windowInsetsCompat.getInsetsIgnoringVisibility(4)));
        windowInsetsHolder.navigationBarsIgnoringVisibility.setValue$foundation_layout_release(Sui.toInsetsValues(windowInsetsCompat.getInsetsIgnoringVisibility(2)));
        windowInsetsHolder.statusBarsIgnoringVisibility.setValue$foundation_layout_release(Sui.toInsetsValues(windowInsetsCompat.getInsetsIgnoringVisibility(1)));
        windowInsetsHolder.systemBarsIgnoringVisibility.setValue$foundation_layout_release(Sui.toInsetsValues(windowInsetsCompat.getInsetsIgnoringVisibility(7)));
        windowInsetsHolder.tappableElementIgnoringVisibility.setValue$foundation_layout_release(Sui.toInsetsValues(windowInsetsCompat.getInsetsIgnoringVisibility(64)));
        DisplayCutoutCompat displayCutout = windowInsetsCompat.mImpl.getDisplayCutout();
        if (displayCutout != null) {
            windowInsetsHolder.waterfall.setValue$foundation_layout_release(Sui.toInsetsValues(Build.VERSION.SDK_INT >= 30 ? Insets.toCompatInsets(DisplayCutoutCompat.Api30Impl.getWaterfallInsets(displayCutout.mDisplayCutout)) : Insets.NONE));
        }
        synchronized (SnapshotKt.lock) {
            if (((GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get()).modified != null) {
                if (!r5.isEmpty()) {
                    z = true;
                }
            }
        }
        if (z) {
            SnapshotKt.advanceGlobalSnapshot(FocusProperties$exit$1.INSTANCE$11);
        }
    }
}
