package kotlinx.serialization.json.internal;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveScopeImpl;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class JsonTreeReader {
    public final boolean isLenient;
    public final StringJsonLexer lexer;
    public int stackDepth;

    public JsonTreeReader(JsonConfiguration jsonConfiguration, StringJsonLexer stringJsonLexer) {
        this.lexer = stringJsonLexer;
        this.isLenient = jsonConfiguration.isLenient;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0087 -> B:27:0x008c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$readObject(kotlinx.serialization.json.internal.JsonTreeReader r13, kotlin.DeepRecursiveScopeImpl r14, kotlin.coroutines.Continuation r15) {
        /*
            r13.getClass()
            boolean r0 = r15 instanceof kotlinx.serialization.json.internal.JsonTreeReader$readObject$2
            if (r0 == 0) goto L16
            r0 = r15
            kotlinx.serialization.json.internal.JsonTreeReader$readObject$2 r0 = (kotlinx.serialization.json.internal.JsonTreeReader$readObject$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            kotlinx.serialization.json.internal.JsonTreeReader$readObject$2 r0 = new kotlinx.serialization.json.internal.JsonTreeReader$readObject$2
            r0.<init>(r13, r15)
        L1b:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 7
            r4 = 1
            r5 = 0
            r6 = 4
            r7 = 6
            r8 = 0
            if (r2 == 0) goto L40
            if (r2 != r4) goto L38
            java.lang.String r13 = r0.L$3
            java.util.LinkedHashMap r14 = r0.L$2
            kotlinx.serialization.json.internal.JsonTreeReader r2 = r0.L$1
            kotlin.DeepRecursiveScopeImpl r9 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r15)
            r10 = r1
            goto L8c
        L38:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L40:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlinx.serialization.json.internal.StringJsonLexer r15 = r13.lexer
            byte r2 = r15.consumeNextToken(r7)
            byte r9 = r15.peekNextToken()
            if (r9 == r6) goto Lc1
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            r9 = r2
            r2 = r1
            r12 = r15
            r15 = r14
            r14 = r12
        L59:
            kotlinx.serialization.json.internal.StringJsonLexer r10 = r13.lexer
            boolean r10 = r10.canConsumeValue()
            if (r10 == 0) goto Lab
            boolean r9 = r13.isLenient
            kotlinx.serialization.json.internal.StringJsonLexer r10 = r13.lexer
            if (r9 == 0) goto L6c
            java.lang.String r9 = r10.consumeStringLenient()
            goto L70
        L6c:
            java.lang.String r9 = r10.consumeString$1()
        L70:
            r11 = 5
            r10.consumeNextToken(r11)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            r0.L$0 = r15
            r0.L$1 = r13
            r0.L$2 = r14
            r0.L$3 = r9
            r0.label = r4
            r15.cont = r0
            r15.value = r10
            if (r1 != r2) goto L87
            goto Lba
        L87:
            r10 = r2
            r2 = r13
            r13 = r9
            r9 = r15
            r15 = r1
        L8c:
            kotlinx.serialization.json.JsonElement r15 = (kotlinx.serialization.json.JsonElement) r15
            r14.put(r13, r15)
            kotlinx.serialization.json.internal.StringJsonLexer r13 = r2.lexer
            byte r13 = r13.consumeNextToken()
            if (r13 == r6) goto La6
            if (r13 != r3) goto L9e
            r9 = r13
            r13 = r2
            goto Lab
        L9e:
            kotlinx.serialization.json.internal.StringJsonLexer r13 = r2.lexer
            java.lang.String r14 = "Expected end of the object or comma"
            kotlinx.serialization.json.internal.StringJsonLexer.fail$default(r13, r14, r5, r8, r7)
            throw r8
        La6:
            r15 = r9
            r9 = r13
            r13 = r2
            r2 = r10
            goto L59
        Lab:
            kotlinx.serialization.json.internal.StringJsonLexer r13 = r13.lexer
            if (r9 != r7) goto Lb3
            r13.consumeNextToken(r3)
            goto Lb5
        Lb3:
            if (r9 == r6) goto Lbb
        Lb5:
            kotlinx.serialization.json.JsonObject r2 = new kotlinx.serialization.json.JsonObject
            r2.<init>(r14)
        Lba:
            return r2
        Lbb:
            java.lang.String r14 = "Unexpected trailing comma"
            kotlinx.serialization.json.internal.StringJsonLexer.fail$default(r13, r14, r5, r8, r7)
            throw r8
        Lc1:
            java.lang.String r13 = "Unexpected leading comma"
            kotlinx.serialization.json.internal.StringJsonLexer.fail$default(r15, r13, r5, r8, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.access$readObject(kotlinx.serialization.json.internal.JsonTreeReader, kotlin.DeepRecursiveScopeImpl, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final JsonElement read() {
        JsonElement jsonObject;
        Object objInvoke;
        StringJsonLexer stringJsonLexer = this.lexer;
        byte bPeekNextToken = stringJsonLexer.peekNextToken();
        if (bPeekNextToken == 1) {
            return readValue(true);
        }
        if (bPeekNextToken == 0) {
            return readValue(false);
        }
        if (bPeekNextToken != 6) {
            if (bPeekNextToken == 8) {
                return readArray();
            }
            StringJsonLexer.fail$default(stringJsonLexer, _BOUNDARY$$ExternalSyntheticOutline0.m("Cannot begin reading element, unexpected token: ", bPeekNextToken), 0, null, 6);
            throw null;
        }
        int i = this.stackDepth + 1;
        this.stackDepth = i;
        if (i == 200) {
            DeepRecursiveScopeImpl deepRecursiveScopeImpl = new DeepRecursiveScopeImpl(new JsonTreeReader$readDeepRecursive$1(this, null));
            while (true) {
                objInvoke = deepRecursiveScopeImpl.result;
                Continuation continuation = deepRecursiveScopeImpl.cont;
                if (continuation == null) {
                    break;
                }
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (UnsignedKt.areEqual(coroutineSingletons, objInvoke)) {
                    try {
                        Function3 function3 = deepRecursiveScopeImpl.function;
                        Object obj = deepRecursiveScopeImpl.value;
                        Utf8.beforeCheckcastToFunctionOfArity(3, function3);
                        objInvoke = function3.invoke(deepRecursiveScopeImpl, obj, continuation);
                    } catch (Throwable th) {
                        continuation.resumeWith(new Result.Failure(th));
                    }
                    if (objInvoke != coroutineSingletons) {
                    }
                } else {
                    deepRecursiveScopeImpl.result = coroutineSingletons;
                }
                continuation.resumeWith(objInvoke);
            }
            ResultKt.throwOnFailure(objInvoke);
            jsonObject = (JsonElement) objInvoke;
        } else {
            byte bConsumeNextToken = stringJsonLexer.consumeNextToken((byte) 6);
            if (stringJsonLexer.peekNextToken() == 4) {
                StringJsonLexer.fail$default(stringJsonLexer, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!stringJsonLexer.canConsumeValue()) {
                    break;
                }
                String strConsumeStringLenient = this.isLenient ? stringJsonLexer.consumeStringLenient() : stringJsonLexer.consumeString$1();
                stringJsonLexer.consumeNextToken((byte) 5);
                linkedHashMap.put(strConsumeStringLenient, read());
                bConsumeNextToken = stringJsonLexer.consumeNextToken();
                if (bConsumeNextToken != 4) {
                    if (bConsumeNextToken != 7) {
                        StringJsonLexer.fail$default(stringJsonLexer, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (bConsumeNextToken == 6) {
                stringJsonLexer.consumeNextToken((byte) 7);
            } else if (bConsumeNextToken == 4) {
                StringJsonLexer.fail$default(stringJsonLexer, "Unexpected trailing comma", 0, null, 6);
                throw null;
            }
            jsonObject = new JsonObject(linkedHashMap);
        }
        this.stackDepth--;
        return jsonObject;
    }

    public final JsonArray readArray() {
        StringJsonLexer stringJsonLexer = this.lexer;
        byte bConsumeNextToken = stringJsonLexer.consumeNextToken();
        if (stringJsonLexer.peekNextToken() == 4) {
            StringJsonLexer.fail$default(stringJsonLexer, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (stringJsonLexer.canConsumeValue()) {
            arrayList.add(read());
            bConsumeNextToken = stringJsonLexer.consumeNextToken();
            if (bConsumeNextToken != 4) {
                boolean z = bConsumeNextToken == 9;
                int i = stringJsonLexer.currentPosition;
                if (!z) {
                    StringJsonLexer.fail$default(stringJsonLexer, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bConsumeNextToken == 8) {
            stringJsonLexer.consumeNextToken((byte) 9);
        } else if (bConsumeNextToken == 4) {
            StringJsonLexer.fail$default(stringJsonLexer, "Unexpected trailing comma", 0, null, 6);
            throw null;
        }
        return new JsonArray(arrayList);
    }

    public final JsonPrimitive readValue(boolean z) {
        boolean z2 = this.isLenient;
        StringJsonLexer stringJsonLexer = this.lexer;
        String strConsumeStringLenient = (z2 || !z) ? stringJsonLexer.consumeStringLenient() : stringJsonLexer.consumeString$1();
        return (z || !UnsignedKt.areEqual(strConsumeStringLenient, "null")) ? new JsonLiteral(strConsumeStringLenient, z) : JsonNull.INSTANCE;
    }
}
