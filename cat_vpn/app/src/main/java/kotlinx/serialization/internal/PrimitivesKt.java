package kotlinx.serialization.internal;

import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.MapsKt___MapsJvmKt;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public abstract class PrimitivesKt {
    public static final Map BUILTIN_SERIALIZERS;

    static {
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Duration.class);
        int i = Duration.$r8$clinit;
        BUILTIN_SERIALIZERS = MapsKt___MapsJvmKt.mapOf(new Pair(Reflection.getOrCreateKotlinClass(String.class), StringSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Character.TYPE), CharSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(char[].class), CharArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Double.TYPE), DoubleSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(double[].class), DoubleArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Float.TYPE), FloatSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(float[].class), FloatArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Long.TYPE), LongSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(long[].class), LongArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(ULong.class), ULongSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(ULongArray.class), ULongArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Integer.TYPE), IntSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(int[].class), IntArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(UInt.class), UIntSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(UIntArray.class), UIntArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Short.TYPE), ShortSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(short[].class), ShortArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(UShort.class), UShortSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(UShortArray.class), UShortArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Byte.TYPE), ByteSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(byte[].class), ByteArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(UByte.class), UByteSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(UByteArray.class), UByteArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Boolean.TYPE), BooleanSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(boolean[].class), BooleanArraySerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Unit.class), UnitSerializer.INSTANCE), new Pair(Reflection.getOrCreateKotlinClass(Void.class), NothingSerializer.INSTANCE), new Pair(orCreateKotlinClass, DurationSerializer.INSTANCE));
    }

    public static final String capitalize(String str) {
        String strValueOf;
        if (!(str.length() > 0)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            String strValueOf2 = String.valueOf(cCharAt);
            Locale locale = Locale.ROOT;
            strValueOf = strValueOf2.toUpperCase(locale);
            if (strValueOf.length() <= 1) {
                strValueOf = String.valueOf(Character.toTitleCase(cCharAt));
            } else if (cCharAt != 329) {
                strValueOf = strValueOf.charAt(0) + strValueOf.substring(1).toLowerCase(locale);
            }
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        sb.append(str.substring(1));
        return sb.toString();
    }
}
