package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;

/* JADX INFO: loaded from: classes.dex */
public abstract class ModifierNodeElement implements Modifier.Element {
    public abstract Modifier.Node create();

    public boolean getAutoInvalidate() {
        return true;
    }

    public abstract Modifier.Node update(Modifier.Node node);
}
