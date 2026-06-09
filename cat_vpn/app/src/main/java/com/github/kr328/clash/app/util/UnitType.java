package com.github.kr328.clash.app.util;

import java.util.List;
import kotlin.io.FilesKt__UtilsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class UnitType {
    public static final /* synthetic */ UnitType[] $VALUES;
    public static final UnitType Bytes;
    public static final List units;
    public final long minBytes;

    /* JADX INFO: Fake field, exist only in values array */
    UnitType EF0;

    static {
        long j = ((long) 1024) & 4294967295L;
        long j2 = j * 1024;
        long j3 = j2 * j;
        UnitType unitType = new UnitType(0, j * j3, "TiB");
        UnitType unitType2 = new UnitType(1, j3, "GiB");
        UnitType unitType3 = new UnitType(2, j2, "MiB");
        UnitType unitType4 = new UnitType(3, 1024L, "KiB");
        UnitType unitType5 = new UnitType(4, 0L, "Bytes");
        Bytes = unitType5;
        $VALUES = new UnitType[]{unitType, unitType2, unitType3, unitType4, unitType5};
        units = FilesKt__UtilsKt.toList(values());
    }

    public UnitType(int i, long j, String str) {
        this.minBytes = j;
    }

    public static UnitType valueOf(String str) {
        return (UnitType) Enum.valueOf(UnitType.class, str);
    }

    public static UnitType[] values() {
        return (UnitType[]) $VALUES.clone();
    }
}
