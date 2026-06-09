package kotlin.sequences;

/* JADX INFO: loaded from: classes.dex */
public interface DropTakeSequence extends Sequence {
    Sequence drop(int i);

    Sequence take(int i);
}
