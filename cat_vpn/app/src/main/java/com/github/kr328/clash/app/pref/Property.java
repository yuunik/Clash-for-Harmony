package com.github.kr328.clash.app.pref;

import android.content.SharedPreferences;
import com.github.kr328.clash.Store;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.UnsignedKt;
import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: classes.dex */
public abstract class Property {
    public final Object defaultValue;
    public final String key;

    public final class EnumProperty extends Property {
        public final List values;

        public EnumProperty(String str, Enum r2, List list) {
            super(str, r2);
            this.values = list;
        }

        @Override // com.github.kr328.clash.app.pref.Property
        public final Object get(StoreProvider storeProvider) {
            Object next;
            Enum r0 = (Enum) this.defaultValue;
            String string = ((Store) storeProvider).sp.getString(this.key, r0.name());
            Iterator it = this.values.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (UnsignedKt.areEqual(((Enum) next).name(), string)) {
                    break;
                }
            }
            Enum r2 = (Enum) next;
            return r2 == null ? r0 : r2;
        }

        @Override // com.github.kr328.clash.app.pref.Property
        public final void put(StoreProvider storeProvider, Object obj) {
            String strName = ((Enum) obj).name();
            SharedPreferences.Editor editorEdit = ((Store) storeProvider).sp.edit();
            editorEdit.putString(this.key, strName);
            editorEdit.apply();
        }
    }

    public final class IntProperty extends Property {
        public IntProperty() {
            super("proxy.listOffset", 0);
        }

        @Override // com.github.kr328.clash.app.pref.Property
        public final Object get(StoreProvider storeProvider) {
            return Integer.valueOf(((Store) storeProvider).sp.getInt(this.key, ((Number) this.defaultValue).intValue()));
        }

        @Override // com.github.kr328.clash.app.pref.Property
        public final void put(StoreProvider storeProvider, Object obj) {
            int iIntValue = ((Number) obj).intValue();
            SharedPreferences.Editor editorEdit = ((Store) storeProvider).sp.edit();
            editorEdit.putInt(this.key, iIntValue);
            editorEdit.apply();
        }
    }

    public final class StringSetProperty extends Property {
        public StringSetProperty() {
            super("proxy.visibleGroups", EmptySet.INSTANCE);
        }

        @Override // com.github.kr328.clash.app.pref.Property
        public final Object get(StoreProvider storeProvider) {
            return ((Store) storeProvider).sp.getStringSet(this.key, (Set) this.defaultValue);
        }

        @Override // com.github.kr328.clash.app.pref.Property
        public final void put(StoreProvider storeProvider, Object obj) {
            SharedPreferences.Editor editorEdit = ((Store) storeProvider).sp.edit();
            editorEdit.putStringSet(this.key, (Set) obj);
            editorEdit.apply();
        }
    }

    public Property(String str, Object obj) {
        this.key = str;
        this.defaultValue = obj;
    }

    public abstract Object get(StoreProvider storeProvider);

    public abstract void put(StoreProvider storeProvider, Object obj);
}
