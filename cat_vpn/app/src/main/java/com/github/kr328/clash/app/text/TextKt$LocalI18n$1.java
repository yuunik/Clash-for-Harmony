package com.github.kr328.clash.app.text;

import com.github.kr328.clash.app.window.insets.InsetsController;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonArraySerializer;
import kotlinx.serialization.json.JsonLiteralSerializer;
import kotlinx.serialization.json.JsonNullSerializer;
import kotlinx.serialization.json.JsonObjectSerializer;
import kotlinx.serialization.json.JsonPrimitiveSerializer;

/* JADX INFO: loaded from: classes.dex */
public final class TextKt$LocalI18n$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final TextKt$LocalI18n$1 INSTANCE$1 = new TextKt$LocalI18n$1(1);
    public static final TextKt$LocalI18n$1 INSTANCE$2 = new TextKt$LocalI18n$1(2);
    public static final TextKt$LocalI18n$1 INSTANCE = new TextKt$LocalI18n$1(0);
    public static final TextKt$LocalI18n$1 INSTANCE$3 = new TextKt$LocalI18n$1(3);
    public static final TextKt$LocalI18n$1 INSTANCE$4 = new TextKt$LocalI18n$1(4);
    public static final TextKt$LocalI18n$1 INSTANCE$5 = new TextKt$LocalI18n$1(5);
    public static final TextKt$LocalI18n$1 INSTANCE$6 = new TextKt$LocalI18n$1(6);
    public static final TextKt$LocalI18n$1 INSTANCE$7 = new TextKt$LocalI18n$1(7);
    public static final TextKt$LocalI18n$1 INSTANCE$8 = new TextKt$LocalI18n$1(8);
    public static final TextKt$LocalI18n$1 INSTANCE$9 = new TextKt$LocalI18n$1(9);
    public static final TextKt$LocalI18n$1 INSTANCE$10 = new TextKt$LocalI18n$1(10);
    public static final TextKt$LocalI18n$1 INSTANCE$11 = new TextKt$LocalI18n$1(11);
    public static final TextKt$LocalI18n$1 INSTANCE$12 = new TextKt$LocalI18n$1(13);
    public static final TextKt$LocalI18n$1 INSTANCE$13 = new TextKt$LocalI18n$1(14);
    public static final TextKt$LocalI18n$1 INSTANCE$14 = new TextKt$LocalI18n$1(15);
    public static final TextKt$LocalI18n$1 INSTANCE$15 = new TextKt$LocalI18n$1(16);
    public static final TextKt$LocalI18n$1 INSTANCE$16 = new TextKt$LocalI18n$1(17);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TextKt$LocalI18n$1(int i) {
        super(0);
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                throw new IllegalArgumentException("Stub!");
            case 1:
                throw new IllegalArgumentException("Stub!");
            case 2:
                throw new IllegalArgumentException("Stub!");
            case 3:
                throw new IllegalArgumentException("Stub!");
            case 4:
                return new InsetsController();
            case 5:
                return LayoutInsets.Zero;
            case 6:
                throw new IllegalArgumentException("Stub!");
            case 7:
                throw new IllegalArgumentException("Stub!");
            case 8:
                throw new IllegalArgumentException("Stub!");
            case 9:
                throw new IllegalArgumentException("Stub");
            case 10:
                return Unit.INSTANCE;
            case 11:
                return null;
            case 12:
            default:
                return invoke();
            case 13:
                return invoke();
            case 14:
                return invoke();
            case 15:
                return invoke();
            case 16:
                return invoke();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final SerialDescriptor invoke() {
        switch (this.$r8$classId) {
            case 13:
                return JsonPrimitiveSerializer.descriptor;
            case 14:
                return JsonNullSerializer.descriptor;
            case 15:
                return JsonLiteralSerializer.descriptor;
            case 16:
                return JsonObjectSerializer.descriptor;
            default:
                return JsonArraySerializer.descriptor;
        }
    }
}
