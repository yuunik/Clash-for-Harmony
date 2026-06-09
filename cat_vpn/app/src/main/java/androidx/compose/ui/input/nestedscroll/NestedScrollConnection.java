package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.unit.Velocity;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollConnection {
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    Object mo38onPostFlingRZ2iAVY(long j, long j2, Continuation continuation);

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    long mo39onPostScrollDzOQY0M(int i, long j, long j2);

    /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
    default Object mo326onPreFlingQWom1Mo(long j, Continuation continuation) {
        return new Velocity(Velocity.Zero);
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    long mo40onPreScrollOzD1aCk(long j, int i);
}
