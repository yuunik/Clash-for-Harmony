package androidx.compose.animation.core;

import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.foundation.text.KeyMapping;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class VectorizedFloatAnimationSpec implements VectorizedFiniteAnimationSpec {
    public final Animations anims;
    public AnimationVector endVelocityVector;
    public AnimationVector valueVector;
    public AnimationVector velocityVector;

    public VectorizedFloatAnimationSpec(FloatAnimationSpec floatAnimationSpec) {
        this(new AnonymousClass1(floatAnimationSpec));
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        Iterator it = Utf8.until(0, animationVector.getSize$animation_core_release()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iNextInt = ((IntProgressionIterator) it).nextInt();
            jMax = Math.max(jMax, ((AnonymousClass1) this.anims).get(iNextInt).getDurationNanos(animationVector.get$animation_core_release(iNextInt), animationVector2.get$animation_core_release(iNextInt), animationVector3.get$animation_core_release(iNextInt)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (this.endVelocityVector == null) {
            this.endVelocityVector = animationVector3.newVector$animation_core_release();
        }
        AnimationVector animationVector4 = this.endVelocityVector;
        if (animationVector4 == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("endVelocityVector");
            throw null;
        }
        int size$animation_core_release = animationVector4.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector5 = this.endVelocityVector;
            if (animationVector5 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("endVelocityVector");
                throw null;
            }
            animationVector5.set$animation_core_release(((AnonymousClass1) this.anims).get(i).getEndVelocity(animationVector.get$animation_core_release(i), animationVector2.get$animation_core_release(i), animationVector3.get$animation_core_release(i)), i);
        }
        AnimationVector animationVector6 = this.endVelocityVector;
        if (animationVector6 != null) {
            return animationVector6;
        }
        UnsignedKt.throwUninitializedPropertyAccessException("endVelocityVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (this.valueVector == null) {
            this.valueVector = animationVector.newVector$animation_core_release();
        }
        AnimationVector animationVector4 = this.valueVector;
        if (animationVector4 == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("valueVector");
            throw null;
        }
        int size$animation_core_release = animationVector4.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector5 = this.valueVector;
            if (animationVector5 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("valueVector");
                throw null;
            }
            animationVector5.set$animation_core_release(((AnonymousClass1) this.anims).get(i).getValueFromNanos(j, animationVector.get$animation_core_release(i), animationVector2.get$animation_core_release(i), animationVector3.get$animation_core_release(i)), i);
        }
        AnimationVector animationVector6 = this.valueVector;
        if (animationVector6 != null) {
            return animationVector6;
        }
        UnsignedKt.throwUninitializedPropertyAccessException("valueVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (this.velocityVector == null) {
            this.velocityVector = animationVector3.newVector$animation_core_release();
        }
        AnimationVector animationVector4 = this.velocityVector;
        if (animationVector4 == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("velocityVector");
            throw null;
        }
        int size$animation_core_release = animationVector4.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector5 = this.velocityVector;
            if (animationVector5 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("velocityVector");
                throw null;
            }
            animationVector5.set$animation_core_release(((AnonymousClass1) this.anims).get(i).getVelocityFromNanos(j, animationVector.get$animation_core_release(i), animationVector2.get$animation_core_release(i), animationVector3.get$animation_core_release(i)), i);
        }
        AnimationVector animationVector6 = this.velocityVector;
        if (animationVector6 != null) {
            return animationVector6;
        }
        UnsignedKt.throwUninitializedPropertyAccessException("velocityVector");
        throw null;
    }

    public VectorizedFloatAnimationSpec(AnonymousClass1 anonymousClass1) {
        this.anims = anonymousClass1;
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.VectorizedFloatAnimationSpec$1, reason: invalid class name */
    public final class AnonymousClass1 implements Animations, KeyMapping {
        public Object $anim;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(float f, float f2) {
            this.$r8$classId = 2;
            this.$anim = new FloatSpringSpec(f, f2, 0.01f);
        }

        public static AnonymousClass1 obtain(float f, float f2, float f3) {
            return new AnonymousClass1(3, AccessibilityNodeInfo.RangeInfo.obtain(1, f, f2, f3));
        }

        public FloatAnimationSpec get(int i) {
            Object obj = this.$anim;
            int i2 = this.$r8$classId;
            switch (i2) {
                case 0:
                    return (FloatAnimationSpec) obj;
                case 1:
                    switch (i2) {
                        case 1:
                            return (FloatSpringSpec) ((List) obj).get(i);
                        default:
                            return (FloatSpringSpec) obj;
                    }
                default:
                    switch (i2) {
                        case 1:
                            return (FloatSpringSpec) ((List) obj).get(i);
                        default:
                            return (FloatSpringSpec) obj;
                    }
            }
        }

        public Object getValue() {
            switch (this.$r8$classId) {
            }
            return this.$anim;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
        
            if (androidx.compose.ui.input.key.Key.m325equalsimpl0(okio.Okio.m613getKeyZmokQxo(r12), androidx.compose.foundation.text.MappedKeys.Z) != false) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0112, code lost:
        
            if (androidx.compose.ui.input.key.Key.m325equalsimpl0(r0, androidx.compose.foundation.text.MappedKeys.Insert) != false) goto L102;
         */
        /* JADX WARN: Removed duplicated region for block: B:172:0x02a6  */
        /* JADX INFO: renamed from: map-ZmokQxo, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.compose.foundation.text.KeyCommand m8mapZmokQxo(android.view.KeyEvent r12) {
            /*
                Method dump skipped, instruction units count: 696
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.VectorizedFloatAnimationSpec.AnonymousClass1.m8mapZmokQxo(android.view.KeyEvent):androidx.compose.foundation.text.KeyCommand");
        }

        public /* synthetic */ AnonymousClass1(float f, float f2, AnimationVector animationVector) {
            this.$r8$classId = 1;
            IntRange intRangeUntil = Utf8.until(0, animationVector.getSize$animation_core_release());
            ArrayList arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator it = intRangeUntil.iterator();
            while (((IntProgressionIterator) it).hasNext()) {
                arrayList.add(new FloatSpringSpec(f, f2, animationVector.get$animation_core_release(((IntProgressionIterator) it).nextInt())));
            }
            this.$anim = arrayList;
        }

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.$anim = obj;
        }

        public /* synthetic */ AnonymousClass1(FloatAnimationSpec floatAnimationSpec) {
            this.$r8$classId = 0;
            this.$anim = floatAnimationSpec;
        }
    }
}
