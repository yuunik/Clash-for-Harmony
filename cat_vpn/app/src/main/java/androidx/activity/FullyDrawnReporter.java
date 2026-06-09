package androidx.activity;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class FullyDrawnReporter {
    public final Object lock = new Object();
    public final ArrayList onReportCallbacks = new ArrayList();
    public boolean reportedFullyDrawn;

    public FullyDrawnReporter(ComponentActivity$$ExternalSyntheticLambda1 componentActivity$$ExternalSyntheticLambda1) {
    }
}
