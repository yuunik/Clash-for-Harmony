package androidx.compose.animation.core;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class KeyframesSpec implements DurationBasedAnimationSpec {
    public final KeyframesSpecConfig config;

    public final class KeyframeEntity {
        public Easing easing;
        public final Object value;

        public KeyframeEntity(Float f) {
            EasingKt$LinearEasing$1 easingKt$LinearEasing$1 = EasingKt.LinearEasing;
            this.value = f;
            this.easing = easingKt$LinearEasing$1;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof KeyframeEntity) {
                KeyframeEntity keyframeEntity = (KeyframeEntity) obj;
                if (UnsignedKt.areEqual(keyframeEntity.value, this.value) && UnsignedKt.areEqual(keyframeEntity.easing, this.easing)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Object obj = this.value;
            return this.easing.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31);
        }
    }

    public final class KeyframesSpecConfig {
        public int durationMillis = 300;
        public final LinkedHashMap keyframes = new LinkedHashMap();

        public final KeyframeEntity at(int i, Float f) {
            KeyframeEntity keyframeEntity = new KeyframeEntity(f);
            this.keyframes.put(Integer.valueOf(i), keyframeEntity);
            return keyframeEntity;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof KeyframesSpecConfig) {
                KeyframesSpecConfig keyframesSpecConfig = (KeyframesSpecConfig) obj;
                keyframesSpecConfig.getClass();
                if (this.durationMillis == keyframesSpecConfig.durationMillis && UnsignedKt.areEqual(this.keyframes, keyframesSpecConfig.keyframes)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.keyframes.hashCode() + (((this.durationMillis * 31) + 0) * 31);
        }
    }

    public KeyframesSpec(KeyframesSpecConfig keyframesSpecConfig) {
        this.config = keyframesSpecConfig;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof KeyframesSpec) {
            if (UnsignedKt.areEqual(this.config, ((KeyframesSpec) obj).config)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.config.hashCode();
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public final VectorizedKeyframesSpec vectorize(TwoWayConverterImpl twoWayConverterImpl) {
        KeyframesSpecConfig keyframesSpecConfig = this.config;
        LinkedHashMap linkedHashMap = keyframesSpecConfig.keyframes;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(UnsignedKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            KeyframeEntity keyframeEntity = (KeyframeEntity) entry.getValue();
            linkedHashMap2.put(key, new Pair(twoWayConverterImpl.convertToVector.invoke(keyframeEntity.value), keyframeEntity.easing));
        }
        return new VectorizedKeyframesSpec(linkedHashMap2, keyframesSpecConfig.durationMillis);
    }
}
