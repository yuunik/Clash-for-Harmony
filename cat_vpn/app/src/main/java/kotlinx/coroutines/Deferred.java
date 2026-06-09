package kotlinx.coroutines;

import kotlinx.coroutines.selects.SelectClause1Impl;

/* JADX INFO: loaded from: classes.dex */
public interface Deferred extends Job {
    SelectClause1Impl getOnAwait();
}
