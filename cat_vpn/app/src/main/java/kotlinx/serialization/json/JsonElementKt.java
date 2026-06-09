package kotlinx.serialization.json;

import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.internal.StringOpsKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class JsonElementKt {
    public static final InlineClassDescriptor jsonUnquotedLiteralDescriptor = Sui.InlinePrimitiveDescriptor("kotlinx.serialization.json.JsonUnquotedLiteral", StringSerializer.INSTANCE);

    public static final Boolean getBooleanOrNull(JsonPrimitive jsonPrimitive) {
        String content = jsonPrimitive.getContent();
        String[] strArr = StringOpsKt.ESCAPE_STRINGS;
        if (StringsKt__StringsKt.equals(content, "true")) {
            return Boolean.TRUE;
        }
        if (StringsKt__StringsKt.equals(content, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }
}
