package androidx.compose.ui.text.android;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextLayoutKt {
    public static final TextAndroidCanvas SharedTextAndroidCanvas = new TextAndroidCanvas();
    public static final Pair EmptyPair = new Pair(0, 0);

    public static final TextDirectionHeuristic getTextDirectionHeuristic(int i) {
        if (i == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i != 2) {
            if (i == 3) {
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            }
            if (i == 4) {
                return TextDirectionHeuristics.ANYRTL_LTR;
            }
            if (i == 5) {
                return TextDirectionHeuristics.LOCALE;
            }
        }
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    }
}
