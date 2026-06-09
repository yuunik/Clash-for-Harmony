package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
public final class SelectClause1Impl implements SelectClause1 {
    public final Object clauseObject;
    public final Function3 onCancellationConstructor;
    public final Function3 processResFunc;
    public final Function3 regFunc;

    public SelectClause1Impl(Object obj, Function3 function3, Function3 function32, Function3 function33) {
        this.clauseObject = obj;
        this.regFunc = function3;
        this.processResFunc = function32;
        this.onCancellationConstructor = function33;
    }
}
