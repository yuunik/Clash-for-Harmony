package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.foundation.layout.InsetsListener;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.ui.platform.WeakCache;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.github.kr328.clash.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsAnimationCompat {
    public final Impl mImpl;

    public abstract class Impl {
        public final long mDurationMillis;
        public float mFraction;
        public final Interpolator mInterpolator;

        public Impl(Interpolator interpolator, long j) {
            this.mInterpolator = interpolator;
            this.mDurationMillis = j;
        }

        public long getDurationMillis() {
            return this.mDurationMillis;
        }

        public float getInterpolatedFraction() {
            Interpolator interpolator = this.mInterpolator;
            return interpolator != null ? interpolator.getInterpolation(this.mFraction) : this.mFraction;
        }

        public void setFraction(float f) {
            this.mFraction = f;
        }
    }

    public final class Impl21 extends Impl {
        public static final PathInterpolator SHOW_IME_INTERPOLATOR = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        public static final FastOutLinearInInterpolator HIDE_IME_INTERPOLATOR = new FastOutLinearInInterpolator();
        public static final DecelerateInterpolator DEFAULT_INSET_INTERPOLATOR = new DecelerateInterpolator();

        public final class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {
            public final InsetsListener mCallback;
            public WindowInsetsCompat mLastInsets;

            public Impl21OnApplyWindowInsetsListener(View view, InsetsListener insetsListener) {
                WindowInsetsCompat windowInsetsCompatBuild;
                this.mCallback = insetsListener;
                int i = ViewCompat.$r8$clinit;
                WindowInsetsCompat rootWindowInsets = ViewCompat.Api23Impl.getRootWindowInsets(view);
                if (rootWindowInsets != null) {
                    int i2 = Build.VERSION.SDK_INT;
                    windowInsetsCompatBuild = (i2 >= 30 ? new WindowInsetsCompat.BuilderImpl30(rootWindowInsets) : i2 >= 29 ? new WindowInsetsCompat.BuilderImpl29(rootWindowInsets) : new WindowInsetsCompat.BuilderImpl20(rootWindowInsets)).build();
                } else {
                    windowInsetsCompatBuild = null;
                }
                this.mLastInsets = windowInsetsCompatBuild;
            }

            /* JADX WARN: Type inference failed for: r0v6, types: [androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3] */
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
                Impl21OnApplyWindowInsetsListener impl21OnApplyWindowInsetsListener = this;
                if (view.isLaidOut()) {
                    final WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(view, windowInsets);
                    if (impl21OnApplyWindowInsetsListener.mLastInsets == null) {
                        int i = ViewCompat.$r8$clinit;
                        impl21OnApplyWindowInsetsListener.mLastInsets = ViewCompat.Api23Impl.getRootWindowInsets(view);
                    }
                    if (impl21OnApplyWindowInsetsListener.mLastInsets != null) {
                        InsetsListener callback = Impl21.getCallback(view);
                        if (callback != null && Objects.equals(callback.mDispachedInsets, windowInsets)) {
                            return Impl21.forwardToViewIfNeeded(view, windowInsets);
                        }
                        WindowInsetsCompat windowInsetsCompat2 = impl21OnApplyWindowInsetsListener.mLastInsets;
                        int i2 = 0;
                        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                            if (!windowInsetsCompat.getInsets(i3).equals(windowInsetsCompat2.getInsets(i3))) {
                                i2 |= i3;
                            }
                        }
                        if (i2 == 0) {
                            return Impl21.forwardToViewIfNeeded(view, windowInsets);
                        }
                        final WindowInsetsCompat windowInsetsCompat3 = impl21OnApplyWindowInsetsListener.mLastInsets;
                        final WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(i2, (i2 & 8) != 0 ? windowInsetsCompat.getInsets(8).bottom > windowInsetsCompat3.getInsets(8).bottom ? Impl21.SHOW_IME_INTERPOLATOR : Impl21.HIDE_IME_INTERPOLATOR : Impl21.DEFAULT_INSET_INTERPOLATOR, 160L);
                        Impl impl = windowInsetsAnimationCompat.mImpl;
                        impl.setFraction(0.0f);
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(impl.getDurationMillis());
                        Insets insets = windowInsetsCompat.getInsets(i2);
                        Insets insets2 = windowInsetsCompat3.getInsets(i2);
                        int iMin = Math.min(insets.left, insets2.left);
                        int i4 = insets.top;
                        int i5 = insets2.top;
                        int iMin2 = Math.min(i4, i5);
                        int i6 = insets.right;
                        int i7 = insets2.right;
                        int iMin3 = Math.min(i6, i7);
                        int i8 = insets.bottom;
                        final int i9 = i2;
                        int i10 = insets2.bottom;
                        WeakCache weakCache = new WeakCache(Insets.of(iMin, iMin2, iMin3, Math.min(i8, i10)), 8, Insets.of(Math.max(insets.left, insets2.left), Math.max(i4, i5), Math.max(i6, i7), Math.max(i8, i10)));
                        Impl21.dispatchOnPrepare(view, windowInsets, false);
                        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                float f;
                                WindowInsetsAnimationCompat windowInsetsAnimationCompat2;
                                WindowInsetsCompat windowInsetsCompat4;
                                Insets insetsOf;
                                AnonymousClass1 anonymousClass1 = this;
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                WindowInsetsAnimationCompat windowInsetsAnimationCompat3 = windowInsetsAnimationCompat;
                                windowInsetsAnimationCompat3.mImpl.setFraction(animatedFraction);
                                float interpolatedFraction = windowInsetsAnimationCompat3.mImpl.getInterpolatedFraction();
                                PathInterpolator pathInterpolator = Impl21.SHOW_IME_INTERPOLATOR;
                                int i11 = Build.VERSION.SDK_INT;
                                WindowInsetsCompat windowInsetsCompat5 = windowInsetsCompat;
                                WindowInsetsCompat.BuilderImpl builderImpl30 = i11 >= 30 ? new WindowInsetsCompat.BuilderImpl30(windowInsetsCompat5) : i11 >= 29 ? new WindowInsetsCompat.BuilderImpl29(windowInsetsCompat5) : new WindowInsetsCompat.BuilderImpl20(windowInsetsCompat5);
                                int i12 = 1;
                                while (i12 <= 256) {
                                    if ((i9 & i12) == 0) {
                                        insetsOf = windowInsetsCompat5.getInsets(i12);
                                        f = interpolatedFraction;
                                        windowInsetsAnimationCompat2 = windowInsetsAnimationCompat3;
                                        windowInsetsCompat4 = windowInsetsCompat5;
                                    } else {
                                        Insets insets3 = windowInsetsCompat5.getInsets(i12);
                                        Insets insets4 = windowInsetsCompat3.getInsets(i12);
                                        int i13 = insets3.left;
                                        float f2 = 1.0f - interpolatedFraction;
                                        int i14 = (int) (((double) ((i13 - insets4.left) * f2)) + 0.5d);
                                        int i15 = insets4.top;
                                        int i16 = insets3.top;
                                        f = interpolatedFraction;
                                        int i17 = (int) (((double) ((i16 - i15) * f2)) + 0.5d);
                                        int i18 = insets4.right;
                                        int i19 = insets3.right;
                                        windowInsetsAnimationCompat2 = windowInsetsAnimationCompat3;
                                        int i20 = (int) (((double) ((i19 - i18) * f2)) + 0.5d);
                                        int i21 = insets4.bottom;
                                        int i22 = insets3.bottom;
                                        float f3 = (i22 - i21) * f2;
                                        windowInsetsCompat4 = windowInsetsCompat5;
                                        int i23 = (int) (((double) f3) + 0.5d);
                                        int iMax = Math.max(0, i13 - i14);
                                        int iMax2 = Math.max(0, i16 - i17);
                                        int iMax3 = Math.max(0, i19 - i20);
                                        int iMax4 = Math.max(0, i22 - i23);
                                        insetsOf = (iMax == i14 && iMax2 == i17 && iMax3 == i20 && iMax4 == i23) ? insets3 : Insets.of(iMax, iMax2, iMax3, iMax4);
                                    }
                                    builderImpl30.setInsets(i12, insetsOf);
                                    i12 <<= 1;
                                    anonymousClass1 = this;
                                    interpolatedFraction = f;
                                    windowInsetsCompat5 = windowInsetsCompat4;
                                    windowInsetsAnimationCompat3 = windowInsetsAnimationCompat2;
                                }
                                WindowInsetsCompat windowInsetsCompatBuild = builderImpl30.build();
                                Collections.singletonList(windowInsetsAnimationCompat3);
                                Impl21.dispatchOnProgress(view, windowInsetsCompatBuild);
                            }
                        });
                        duration.addListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = windowInsetsAnimationCompat;
                                windowInsetsAnimationCompat2.mImpl.setFraction(1.0f);
                                Impl21.dispatchOnEnd(view, windowInsetsAnimationCompat2);
                            }
                        });
                        OneShotPreDrawListener oneShotPreDrawListener = new OneShotPreDrawListener(view, new Runnable(view, windowInsetsAnimationCompat, weakCache, duration) { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.3
                            public final /* synthetic */ ValueAnimator val$animator;
                            public final /* synthetic */ View val$v;

                            {
                                this.val$animator = duration;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                Impl21.dispatchOnStart(this.val$v);
                                this.val$animator.start();
                            }
                        });
                        view.getViewTreeObserver().addOnPreDrawListener(oneShotPreDrawListener);
                        view.addOnAttachStateChangeListener(oneShotPreDrawListener);
                        impl21OnApplyWindowInsetsListener = this;
                    }
                    impl21OnApplyWindowInsetsListener.mLastInsets = windowInsetsCompat;
                } else {
                    impl21OnApplyWindowInsetsListener.mLastInsets = WindowInsetsCompat.toWindowInsetsCompat(view, windowInsets);
                }
                return Impl21.forwardToViewIfNeeded(view, windowInsets);
            }
        }

        public Impl21(int i, Interpolator interpolator, long j) {
            super(interpolator, j);
        }

        public static void dispatchOnEnd(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            InsetsListener callback = getCallback(view);
            if (callback != null) {
                callback.onEnd(windowInsetsAnimationCompat);
                if (callback.mDispatchMode == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    dispatchOnEnd(viewGroup.getChildAt(i), windowInsetsAnimationCompat);
                }
            }
        }

        public static void dispatchOnPrepare(View view, WindowInsets windowInsets, boolean z) {
            InsetsListener callback = getCallback(view);
            if (callback != null) {
                callback.mDispachedInsets = windowInsets;
                if (!z) {
                    z = true;
                    callback.prepared = true;
                    callback.runningAnimation = true;
                    if (callback.mDispatchMode != 0) {
                        z = false;
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    dispatchOnPrepare(viewGroup.getChildAt(i), windowInsets, z);
                }
            }
        }

        public static void dispatchOnProgress(View view, WindowInsetsCompat windowInsetsCompat) {
            InsetsListener callback = getCallback(view);
            if (callback != null) {
                WindowInsetsHolder windowInsetsHolder = callback.composeInsets;
                WindowInsetsHolder.update$default(windowInsetsHolder, windowInsetsCompat);
                if (windowInsetsHolder.consumes) {
                    windowInsetsCompat = WindowInsetsCompat.CONSUMED;
                }
                if (callback.mDispatchMode == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    dispatchOnProgress(viewGroup.getChildAt(i), windowInsetsCompat);
                }
            }
        }

        public static void dispatchOnStart(View view) {
            InsetsListener callback = getCallback(view);
            if (callback != null) {
                callback.prepared = false;
                if (callback.mDispatchMode == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    dispatchOnStart(viewGroup.getChildAt(i));
                }
            }
        }

        public static WindowInsets forwardToViewIfNeeded(View view, WindowInsets windowInsets) {
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        public static InsetsListener getCallback(View view) {
            Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
            if (tag instanceof Impl21OnApplyWindowInsetsListener) {
                return ((Impl21OnApplyWindowInsetsListener) tag).mCallback;
            }
            return null;
        }
    }

    public final class Impl30 extends Impl {
        public final WindowInsetsAnimation mWrapped;

        public final class ProxyCallback extends WindowInsetsAnimation.Callback {
            public final HashMap mAnimations;
            public final InsetsListener mCompat;
            public ArrayList mTmpRunningAnimations;

            public ProxyCallback(InsetsListener insetsListener) {
                super(insetsListener.mDispatchMode);
                this.mAnimations = new HashMap();
                this.mCompat = insetsListener;
            }

            public final WindowInsetsAnimationCompat getWindowInsetsAnimationCompat(WindowInsetsAnimation windowInsetsAnimation) {
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) this.mAnimations.get(windowInsetsAnimation);
                if (windowInsetsAnimationCompat != null) {
                    return windowInsetsAnimationCompat;
                }
                WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = new WindowInsetsAnimationCompat(windowInsetsAnimation);
                this.mAnimations.put(windowInsetsAnimation, windowInsetsAnimationCompat2);
                return windowInsetsAnimationCompat2;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.mCompat.onEnd(getWindowInsetsAnimationCompat(windowInsetsAnimation));
                this.mAnimations.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                InsetsListener insetsListener = this.mCompat;
                getWindowInsetsAnimationCompat(windowInsetsAnimation);
                insetsListener.prepared = true;
                insetsListener.runningAnimation = true;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.mTmpRunningAnimations;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.mTmpRunningAnimations = arrayList2;
                    Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    WindowInsetsAnimation windowInsetsAnimationM = ViewCompat$Api30Impl$$ExternalSyntheticApiModelOutline0.m(list.get(size));
                    WindowInsetsAnimationCompat windowInsetsAnimationCompat = getWindowInsetsAnimationCompat(windowInsetsAnimationM);
                    windowInsetsAnimationCompat.mImpl.setFraction(windowInsetsAnimationM.getFraction());
                    this.mTmpRunningAnimations.add(windowInsetsAnimationCompat);
                }
                InsetsListener insetsListener = this.mCompat;
                WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(null, windowInsets);
                WindowInsetsHolder windowInsetsHolder = insetsListener.composeInsets;
                WindowInsetsHolder.update$default(windowInsetsHolder, windowInsetsCompat);
                if (windowInsetsHolder.consumes) {
                    windowInsetsCompat = WindowInsetsCompat.CONSUMED;
                }
                return windowInsetsCompat.toWindowInsets();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                InsetsListener insetsListener = this.mCompat;
                getWindowInsetsAnimationCompat(windowInsetsAnimation);
                Insets compatInsets = Insets.toCompatInsets(bounds.getLowerBound());
                Insets compatInsets2 = Insets.toCompatInsets(bounds.getUpperBound());
                insetsListener.prepared = false;
                ViewCompat$Api30Impl$$ExternalSyntheticApiModelOutline0.m499m();
                return ViewCompat$Api30Impl$$ExternalSyntheticApiModelOutline0.m(compatInsets.toPlatformInsets(), compatInsets2.toPlatformInsets());
            }
        }

        public Impl30(WindowInsetsAnimation windowInsetsAnimation) {
            super(null, 0L);
            this.mWrapped = windowInsetsAnimation;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public final long getDurationMillis() {
            return this.mWrapped.getDurationMillis();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public final float getInterpolatedFraction() {
            return this.mWrapped.getInterpolatedFraction();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public final void setFraction(float f) {
            this.mWrapped.setFraction(f);
        }
    }

    public WindowInsetsAnimationCompat(int i, Interpolator interpolator, long j) {
        Impl impl21;
        if (Build.VERSION.SDK_INT >= 30) {
            ViewCompat$Api30Impl$$ExternalSyntheticApiModelOutline0.m501m$1();
            impl21 = new Impl30(ViewCompat$Api30Impl$$ExternalSyntheticApiModelOutline0.m(i, interpolator, j));
        } else {
            impl21 = new Impl21(i, interpolator, j);
        }
        this.mImpl = impl21;
    }

    public WindowInsetsAnimationCompat(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.mImpl = new Impl30(windowInsetsAnimation);
        }
    }
}
