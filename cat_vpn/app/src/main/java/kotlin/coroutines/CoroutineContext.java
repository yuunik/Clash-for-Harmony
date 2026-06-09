package kotlin.coroutines;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import kotlinx.coroutines.internal.ThreadState;
import kotlinx.serialization.KSerializer;
import okhttp3.Handshake$Companion$handshake$1;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public interface CoroutineContext {

    public interface Element extends CoroutineContext {
        Key getKey();
    }

    public interface Key {
    }

    Object fold(Object obj, Function2 function2);

    Element get(Key key);

    CoroutineContext minusKey(Key key);

    CoroutineContext plus(CoroutineContext coroutineContext);

    /* JADX INFO: renamed from: kotlin.coroutines.CoroutineContext$plus$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ int $r8$classId;
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1);
        public static final AnonymousClass1 INSTANCE$2 = new AnonymousClass1(2);
        public static final AnonymousClass1 INSTANCE$3 = new AnonymousClass1(3);
        public static final AnonymousClass1 INSTANCE$4 = new AnonymousClass1(4);
        public static final AnonymousClass1 INSTANCE$5 = new AnonymousClass1(5);
        public static final AnonymousClass1 INSTANCE$6 = new AnonymousClass1(6);
        public static final AnonymousClass1 INSTANCE$7 = new AnonymousClass1(7);
        public static final AnonymousClass1 INSTANCE$8 = new AnonymousClass1(8);
        public static final AnonymousClass1 INSTANCE$9 = new AnonymousClass1(9);
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(0);
        public static final AnonymousClass1 INSTANCE$10 = new AnonymousClass1(10);
        public static final AnonymousClass1 INSTANCE$11 = new AnonymousClass1(11);
        public static final AnonymousClass1 INSTANCE$12 = new AnonymousClass1(12);
        public static final AnonymousClass1 INSTANCE$13 = new AnonymousClass1(13);
        public static final AnonymousClass1 INSTANCE$14 = new AnonymousClass1(14);
        public static final AnonymousClass1 INSTANCE$15 = new AnonymousClass1(15);
        public static final AnonymousClass1 INSTANCE$16 = new AnonymousClass1(16);
        public static final AnonymousClass1 INSTANCE$17 = new AnonymousClass1(17);
        public static final AnonymousClass1 INSTANCE$18 = new AnonymousClass1(18);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i) {
            super(2);
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    return invoke((Element) obj2, (CoroutineContext) obj);
                case 1:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 2:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 3:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 4:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 5:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 6:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 7:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 8:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return unit;
                case 9:
                    String str = (String) obj;
                    Element element = (Element) obj2;
                    if (str.length() == 0) {
                        return element.toString();
                    }
                    return str + ", " + element;
                case 10:
                    return invoke((Element) obj2, (CoroutineContext) obj);
                case 11:
                    return Boolean.valueOf(((Boolean) obj).booleanValue());
                case 12:
                    return Boolean.valueOf(UnsignedKt.areEqual(obj, obj2));
                case 13:
                    return Integer.valueOf(((Number) obj).intValue() + 1);
                case 14:
                    return obj;
                case 15:
                    _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                    return null;
                case 16:
                    return (ThreadState) obj;
                case 17:
                    return invoke((KClass) obj, (List) obj2);
                default:
                    return invoke((KClass) obj, (List) obj2);
            }
        }

        public final CoroutineContext invoke(Element element, CoroutineContext coroutineContext) {
            CombinedContext combinedContext;
            switch (this.$r8$classId) {
                case 0:
                    CoroutineContext coroutineContextMinusKey = coroutineContext.minusKey(element.getKey());
                    EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                    if (coroutineContextMinusKey == emptyCoroutineContext) {
                        return element;
                    }
                    UInt.Companion companion = UInt.Companion.$$INSTANCE;
                    ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContextMinusKey.get(companion);
                    if (continuationInterceptor == null) {
                        combinedContext = new CombinedContext(element, coroutineContextMinusKey);
                    } else {
                        CoroutineContext coroutineContextMinusKey2 = coroutineContextMinusKey.minusKey(companion);
                        if (coroutineContextMinusKey2 == emptyCoroutineContext) {
                            return new CombinedContext(continuationInterceptor, element);
                        }
                        combinedContext = new CombinedContext(continuationInterceptor, new CombinedContext(element, coroutineContextMinusKey2));
                    }
                    return combinedContext;
                default:
                    return coroutineContext.plus(element);
            }
        }

        public final KSerializer invoke(KClass kClass, List list) {
            UInt.Companion companion = UnsignedKt.EmptySerializersModule;
            int i = 1;
            switch (this.$r8$classId) {
                case 17:
                    return UnsignedKt.parametrizedSerializerOrNull(kClass, UnsignedKt.serializersForParameters(companion, list, true), new Handshake$Companion$handshake$1(i, list));
                default:
                    KSerializer kSerializerParametrizedSerializerOrNull = UnsignedKt.parametrizedSerializerOrNull(kClass, UnsignedKt.serializersForParameters(companion, list, true), new Handshake$Companion$handshake$1(2, list));
                    if (kSerializerParametrizedSerializerOrNull != null) {
                        return Sui.getNullable(kSerializerParametrizedSerializerOrNull);
                    }
                    return null;
            }
        }

        public final void invoke(Composer composer, int i) {
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            switch (this.$r8$classId) {
                case 1:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    I18nImpl t = TextKt.getT(composer);
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -1984537805, 1157296644, t);
                    Object objNextSlot = composerImpl2.nextSlot();
                    if (zM || objNextSlot == artificialStackFrames) {
                        objNextSlot = t.RES.getString(R.string.i18n_settings_profiles_updater_max_retry_count_title);
                        composerImpl2.updateValue(objNextSlot);
                    }
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
                case 2:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                        }
                    }
                    I18nImpl t2 = TextKt.getT(composer);
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    boolean zM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl4, 102833844, 1157296644, t2);
                    Object objNextSlot2 = composerImpl4.nextSlot();
                    if (zM2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = t2.RES.getString(R.string.i18n_settings_select_category);
                        composerImpl4.updateValue(objNextSlot2);
                    }
                    composerImpl4.end(false);
                    composerImpl4.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
                case 3:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl5 = (ComposerImpl) composer;
                        if (composerImpl5.getSkipping()) {
                            composerImpl5.skipToGroupEnd();
                        }
                    }
                    Utf8.HelpProperties(composer, 0);
                    break;
                case 4:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl6 = (ComposerImpl) composer;
                        if (composerImpl6.getSkipping()) {
                            composerImpl6.skipToGroupEnd();
                            break;
                        }
                    }
                    break;
                case 5:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl7 = (ComposerImpl) composer;
                        if (composerImpl7.getSkipping()) {
                            composerImpl7.skipToGroupEnd();
                            break;
                        }
                    }
                    break;
                case 6:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl8 = (ComposerImpl) composer;
                        if (composerImpl8.getSkipping()) {
                            composerImpl8.skipToGroupEnd();
                        }
                    }
                    I18nImpl t3 = TextKt.getT(composer);
                    ComposerImpl composerImpl9 = (ComposerImpl) composer;
                    boolean zM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl9, 1003374447, 1157296644, t3);
                    Object objNextSlot3 = composerImpl9.nextSlot();
                    if (zM3 || objNextSlot3 == artificialStackFrames) {
                        objNextSlot3 = t3.RES.getString(R.string.i18n_settings_preference_value);
                        composerImpl9.updateValue(objNextSlot3);
                    }
                    composerImpl9.end(false);
                    composerImpl9.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
                case 7:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl10 = (ComposerImpl) composer;
                        if (composerImpl10.getSkipping()) {
                            composerImpl10.skipToGroupEnd();
                        }
                    }
                    IconKt.m137Iconww6aTOc(ResultKt.getDone(), ResultKt.m554doneimpl(TextKt.getT(composer), composer), (Modifier) null, 0L, composer, 0, 12);
                    break;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl11 = (ComposerImpl) composer;
                        if (composerImpl11.getSkipping()) {
                            composerImpl11.skipToGroupEnd();
                        }
                    }
                    ImageVector delete = _UtilKt.getDelete();
                    I18nImpl t4 = TextKt.getT(composer);
                    ComposerImpl composerImpl12 = (ComposerImpl) composer;
                    boolean zM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl12, -556595579, 1157296644, t4);
                    Object objNextSlot4 = composerImpl12.nextSlot();
                    if (zM4 || objNextSlot4 == artificialStackFrames) {
                        objNextSlot4 = t4.RES.getString(R.string.i18n_settings_preference_delete);
                        composerImpl12.updateValue(objNextSlot4);
                    }
                    composerImpl12.end(false);
                    composerImpl12.end(false);
                    IconKt.m137Iconww6aTOc(delete, (String) objNextSlot4, (Modifier) null, ((ColorScheme) composerImpl12.consume(ColorSchemeKt.LocalColorScheme)).m109getError0d7_KjU(), composer, 0, 4);
                    break;
            }
        }
    }
}
