package androidx.compose.ui.layout;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface MeasureResult {
    Map getAlignmentLines();

    int getHeight();

    int getWidth();

    void placeChildren();
}
