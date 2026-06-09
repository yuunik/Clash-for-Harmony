package androidx.compose.ui;

import _COROUTINE.ArtificialStackFrames;
import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.MagnifierStyle;
import androidx.compose.foundation.PlatformMagnifier;
import androidx.compose.foundation.PlatformMagnifierFactory;
import androidx.compose.foundation.PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;
import androidx.compose.foundation.gestures.ScrollConfig;
import androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.TransparentObserverMutableSnapshot;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.ViewLayer;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.Font$ResourceLoader;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.unit.Density;
import androidx.core.view.DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0;
import androidx.lifecycle.viewmodel.CreationExtras;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.UnsignedKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import okhttp3.ConnectionPool;
import okhttp3.TlsVersion;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public interface Alignment {

    public class Companion implements IndicationInstance, PlatformMagnifierFactory, ScrollConfig, CoroutineContext.Key, SubcomposeSlotReusePolicy, ModifierLocalReadScope, Font$ResourceLoader, OffsetMapping, CreationExtras.Key {
        public static final /* synthetic */ Companion $$INSTANCE;
        public static final /* synthetic */ Companion $$INSTANCE$1;
        public static final /* synthetic */ Companion $$INSTANCE$2;
        public static final /* synthetic */ Companion $$INSTANCE$3;
        public static final /* synthetic */ Companion $$INSTANCE$4;
        public static final BiasAlignment.Vertical Bottom;
        public static final BiasAlignment BottomCenter;
        public static final BiasAlignment BottomEnd;
        public static final BiasAlignment Center;
        public static final BiasAlignment CenterEnd;
        public static final BiasAlignment.Horizontal CenterHorizontally;
        public static final BiasAlignment CenterStart;
        public static final BiasAlignment.Vertical CenterVertically;
        public static final TlsVersion.Companion Character;
        public static final ArtificialStackFrames Empty;
        public static final BiasAlignment.Horizontal End;
        public static final TlsVersion.Companion Fit;
        public static final Companion INSTANCE = new Companion();
        public static final Companion INSTANCE$1 = new Companion();
        public static final Companion INSTANCE$2 = new Companion();
        public static final Companion INSTANCE$3;
        public static final Companion INSTANCE$4;
        public static final Companion INSTANCE$5;
        public static final Companion INSTANCE$6;
        public static final Companion INSTANCE$7;
        public static final TlsVersion.Companion Inside;
        public static final BiasAlignment.Horizontal Start;
        public static final BiasAlignment.Vertical Top;
        public static final BiasAlignment TopCenter;
        public static final BiasAlignment TopStart;
        public static final TlsVersion.Companion Word;

        static {
            new TlsVersion.Companion(0);
            Character = new TlsVersion.Companion(1);
            Word = new TlsVersion.Companion(4);
            new TlsVersion.Companion(3);
            new TlsVersion.Companion(2);
            INSTANCE$3 = new Companion();
            Empty = new ArtificialStackFrames(28);
            $$INSTANCE = new Companion();
            INSTANCE$4 = new Companion();
            TopStart = new BiasAlignment(-1.0f, -1.0f);
            TopCenter = new BiasAlignment(0.0f, -1.0f);
            CenterStart = new BiasAlignment(-1.0f, 0.0f);
            Center = new BiasAlignment(0.0f, 0.0f);
            CenterEnd = new BiasAlignment(1.0f, 0.0f);
            BottomCenter = new BiasAlignment(0.0f, 1.0f);
            BottomEnd = new BiasAlignment(1.0f, 1.0f);
            Top = new BiasAlignment.Vertical(-1.0f);
            CenterVertically = new BiasAlignment.Vertical(0.0f);
            Bottom = new BiasAlignment.Vertical(1.0f);
            Start = new BiasAlignment.Horizontal(-1.0f);
            CenterHorizontally = new BiasAlignment.Horizontal(0.0f);
            End = new BiasAlignment.Horizontal(1.0f);
            $$INSTANCE$1 = new Companion();
            Fit = new TlsVersion.Companion(0);
            Inside = new TlsVersion.Companion(5);
            INSTANCE$5 = new Companion();
            $$INSTANCE$2 = new Companion();
            $$INSTANCE$3 = new Companion();
            $$INSTANCE$4 = new Companion();
            INSTANCE$6 = new Companion();
            INSTANCE$7 = new Companion();
        }

        public /* synthetic */ Companion() {
        }

        /* JADX INFO: renamed from: access$adjustByBoundary--Dv-ylE, reason: not valid java name */
        public static final long m175access$adjustByBoundaryDvylE(TextLayoutResult textLayoutResult, long j, TextFieldKeyInputKt$textFieldKeyInput$2.AnonymousClass1 anonymousClass1) {
            TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
            if (textLayoutInput.text.length() == 0) {
                return TextRange.Zero;
            }
            int lastIndex = StringsKt__StringsKt.getLastIndex(textLayoutInput.text);
            int i = TextRange.$r8$clinit;
            long j2 = ((TextRange) anonymousClass1.invoke(Integer.valueOf(Utf8.coerceIn((int) (j >> 32), 0, lastIndex)))).packedValue;
            long j3 = ((TextRange) anonymousClass1.invoke(Integer.valueOf(Utf8.coerceIn(TextRange.m427getEndimpl(j), 0, lastIndex)))).packedValue;
            return UnsignedKt.TextRange(TextRange.m431getReversedimpl(j) ? TextRange.m427getEndimpl(j2) : (int) (j2 >> 32), TextRange.m431getReversedimpl(j) ? (int) (j3 >> 32) : TextRange.m427getEndimpl(j3));
        }

        public static final boolean access$getIsShowingLayoutBounds() {
            Class cls = AndroidComposeView.systemPropertiesClass;
            try {
                if (AndroidComposeView.systemPropertiesClass == null) {
                    Class<?> cls2 = Class.forName("android.os.SystemProperties");
                    AndroidComposeView.systemPropertiesClass = cls2;
                    AndroidComposeView.getBooleanMethod = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
                }
                Method method = AndroidComposeView.getBooleanMethod;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final java.util.List access$moveGroup(androidx.compose.runtime.SlotWriter r21, int r22, androidx.compose.runtime.SlotWriter r23, boolean r24, boolean r25) {
            /*
                Method dump skipped, instruction units count: 390
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.Alignment.Companion.access$moveGroup(androidx.compose.runtime.SlotWriter, int, androidx.compose.runtime.SlotWriter, boolean, boolean):java.util.List");
        }

        public static final void access$removeRunning(ConnectionPool connectionPool) {
            StateFlowImpl stateFlowImpl;
            PersistentSet persistentSet;
            PersistentOrderedSet persistentOrderedSet;
            StateFlowImpl stateFlowImpl2 = Recomposer._runningRecomposers;
            do {
                stateFlowImpl = Recomposer._runningRecomposers;
                persistentSet = (PersistentSet) stateFlowImpl.getValue();
                persistentOrderedSet = (PersistentOrderedSet) persistentSet;
                PersistentHashMap persistentHashMapPut = persistentOrderedSet.hashMap;
                Links links = (Links) persistentHashMapPut.get(connectionPool);
                if (links != null) {
                    int iHashCode = connectionPool != null ? connectionPool.hashCode() : 0;
                    TrieNode trieNode = persistentHashMapPut.node;
                    TrieNode trieNodeRemove = trieNode.remove(iHashCode, 0, connectionPool);
                    if (trieNode != trieNodeRemove) {
                        persistentHashMapPut = trieNodeRemove == null ? PersistentHashMap.EMPTY : new PersistentHashMap(trieNodeRemove, persistentHashMapPut.size - 1);
                    }
                    Companion companion = INSTANCE$4;
                    Object obj = links.previous;
                    boolean z = obj != companion;
                    Object obj2 = links.next;
                    if (z) {
                        persistentHashMapPut = persistentHashMapPut.put(obj, new Links(((Links) persistentHashMapPut.get(obj)).previous, obj2));
                    }
                    if (obj2 != companion) {
                        persistentHashMapPut = persistentHashMapPut.put(obj2, new Links(obj, ((Links) persistentHashMapPut.get(obj2)).next));
                    }
                    Object obj3 = !(obj != companion) ? obj2 : persistentOrderedSet.firstElement;
                    if (obj2 != companion) {
                        obj = persistentOrderedSet.lastElement;
                    }
                    persistentOrderedSet = new PersistentOrderedSet(obj3, obj, persistentHashMapPut);
                }
                if (persistentSet == persistentOrderedSet) {
                    return;
                }
            } while (!stateFlowImpl.compareAndSet(persistentSet, persistentOrderedSet));
        }

        public static float area(float[] fArr) {
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = fArr[3];
            float f5 = fArr[4];
            float f6 = fArr[5];
            float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
            return f7 < 0.0f ? -f7 : f7;
        }

        public static boolean isPunctuation$ui_text_release(int i) {
            int type = Character.getType(i);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }

        public static Object observe(Function1 function1, Function0 function0) {
            Snapshot transparentObserverMutableSnapshot;
            if (function1 == null) {
                return function0.invoke();
            }
            Snapshot snapshot = (Snapshot) SnapshotKt.threadSnapshot.get();
            if (snapshot == null || (snapshot instanceof MutableSnapshot)) {
                transparentObserverMutableSnapshot = new TransparentObserverMutableSnapshot(snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null, function1, null, true, false);
            } else {
                if (function1 == null) {
                    return function0.invoke();
                }
                transparentObserverMutableSnapshot = snapshot.takeNestedSnapshot(function1);
            }
            try {
                Snapshot snapshotMakeCurrent = transparentObserverMutableSnapshot.makeCurrent();
                try {
                    return function0.invoke();
                } finally {
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                }
            } finally {
                transparentObserverMutableSnapshot.dispose();
            }
        }

        public static void updateDisplayList(View view) {
            Field declaredField;
            try {
                if (!ViewLayer.hasRetrievedMethod) {
                    ViewLayer.hasRetrievedMethod = true;
                    if (Build.VERSION.SDK_INT < 28) {
                        ViewLayer.updateDisplayListIfDirtyMethod = View.class.getDeclaredMethod("updateDisplayListIfDirty", new Class[0]);
                        declaredField = View.class.getDeclaredField("mRecreateDisplayList");
                    } else {
                        ViewLayer.updateDisplayListIfDirtyMethod = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                        declaredField = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                    }
                    ViewLayer.recreateDisplayList = declaredField;
                    Method method = ViewLayer.updateDisplayListIfDirtyMethod;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Field field = ViewLayer.recreateDisplayList;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                }
                Field field2 = ViewLayer.recreateDisplayList;
                if (field2 != null) {
                    field2.setBoolean(view, true);
                }
                Method method2 = ViewLayer.updateDisplayListIfDirtyMethod;
                if (method2 != null) {
                    method2.invoke(view, new Object[0]);
                }
            } catch (Throwable unused) {
                ViewLayer.shouldUseDispatchDraw = true;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x01fd  */
        /* JADX WARN: Removed duplicated region for block: B:105:0x0229  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x022b  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x024a  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x02c2  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x00fe  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x016b  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0183  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x01db  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x01de  */
        /* JADX INFO: renamed from: Transition-DTcfvLk, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m176TransitionDTcfvLk(androidx.compose.material3.InputPhase r24, long r25, long r27, kotlin.jvm.functions.Function3 r29, boolean r30, kotlin.jvm.functions.Function6 r31, androidx.compose.runtime.Composer r32, int r33) {
            /*
                Method dump skipped, instruction units count: 923
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.Alignment.Companion.m176TransitionDTcfvLk(androidx.compose.material3.InputPhase, long, long, kotlin.jvm.functions.Function3, boolean, kotlin.jvm.functions.Function6, androidx.compose.runtime.Composer, int):void");
        }

        @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
        public boolean areCompatible(Object obj, Object obj2) {
            return false;
        }

        @Override // androidx.compose.foundation.PlatformMagnifierFactory
        public PlatformMagnifier create(MagnifierStyle magnifierStyle, View view, Density density, float f) {
            DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m();
            return new PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl(DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m(view));
        }

        @Override // androidx.compose.foundation.IndicationInstance
        public void drawIndication(ContentDrawScope contentDrawScope) {
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        }

        @Override // androidx.compose.foundation.PlatformMagnifierFactory
        public boolean getCanUpdateZoom() {
            return false;
        }

        @Override // androidx.compose.ui.modifier.ModifierLocalReadScope
        public Object getCurrent(ProvidableModifierLocal providableModifierLocal) {
            return providableModifierLocal.defaultFactory.invoke();
        }

        @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
        public void getSlotsToRetain(SubcomposeSlotReusePolicy.SlotIdsSet slotIdsSet) {
            slotIdsSet.clear();
        }

        @Override // androidx.compose.ui.text.input.OffsetMapping
        public int originalToTransformed(int i) {
            return i;
        }

        public void setGestureExclusionRects(View view, int i, int i2) {
        }

        @Override // androidx.compose.ui.text.input.OffsetMapping
        public int transformedToOriginal(int i) {
            return i;
        }

        public Companion(Context context) {
            context.getApplicationContext();
        }
    }

    public interface Horizontal {
    }

    public interface Vertical {
    }
}
