package kotlin.reflect;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface KType {
    List getArguments();

    KClassifier getClassifier();

    boolean isMarkedNullable();
}
