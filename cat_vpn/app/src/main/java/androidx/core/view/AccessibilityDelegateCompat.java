package androidx.core.view;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.compose.animation.core.VectorizedFloatAnimationSpec;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.github.kr328.clash.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class AccessibilityDelegateCompat {
    public static final View.AccessibilityDelegate DEFAULT_DELEGATE = new View.AccessibilityDelegate();
    public final View.AccessibilityDelegate mOriginalDelegate = DEFAULT_DELEGATE;
    public final AccessibilityDelegateAdapter mBridge = new AccessibilityDelegateAdapter(this);

    public final class AccessibilityDelegateAdapter extends View.AccessibilityDelegate {
        public final AccessibilityDelegateCompat mCompat;

        public AccessibilityDelegateAdapter(AccessibilityDelegateCompat accessibilityDelegateCompat) {
            this.mCompat = accessibilityDelegateCompat;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.mCompat.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            VectorizedFloatAnimationSpec.AnonymousClass1 accessibilityNodeProvider = this.mCompat.getAccessibilityNodeProvider(view);
            if (accessibilityNodeProvider != null) {
                return (AccessibilityNodeProvider) accessibilityNodeProvider.$anim;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.mCompat.mOriginalDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            int iKeyAt;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
            int i = ViewCompat.$r8$clinit;
            int i2 = 0;
            Boolean bool = (Boolean) new ViewCompat.AnonymousClass1(R.id.tag_screen_reader_focusable, 0).get(view);
            boolean z = (bool == null || !bool.booleanValue()) ? 0 : 1;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                accessibilityNodeInfo.setScreenReaderFocusable(z);
            } else {
                Bundle extras = AccessibilityNodeInfoCompat.Api19Impl.getExtras(accessibilityNodeInfo);
                if (extras != null) {
                    extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", z | (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                }
            }
            Boolean bool2 = (Boolean) new ViewCompat.AnonymousClass1(R.id.tag_accessibility_heading, 3).get(view);
            boolean z2 = bool2 != null && bool2.booleanValue();
            if (i3 >= 28) {
                accessibilityNodeInfo.setHeading(z2);
            } else {
                Bundle extras2 = AccessibilityNodeInfoCompat.Api19Impl.getExtras(accessibilityNodeInfo);
                if (extras2 != null) {
                    extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (z2 ? 2 : 0) | (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)));
                }
            }
            CharSequence charSequence = (CharSequence) new ViewCompat.AnonymousClass1(R.id.tag_accessibility_pane_title, 8, 28, 1).get(view);
            if (i3 >= 28) {
                accessibilityNodeInfo.setPaneTitle(charSequence);
            } else {
                AccessibilityNodeInfoCompat.Api19Impl.getExtras(accessibilityNodeInfo).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
            }
            accessibilityNodeInfoCompat.setStateDescription((CharSequence) new ViewCompat.AnonymousClass1(R.id.tag_state_description, 64, 30, 2).get(view));
            AccessibilityDelegateCompat accessibilityDelegateCompat = this.mCompat;
            accessibilityDelegateCompat.getClass();
            accessibilityDelegateCompat.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            CharSequence text = accessibilityNodeInfo.getText();
            if (i3 < 26) {
                AccessibilityNodeInfoCompat.Api19Impl.getExtras(accessibilityNodeInfo).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
                AccessibilityNodeInfoCompat.Api19Impl.getExtras(accessibilityNodeInfo).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
                AccessibilityNodeInfoCompat.Api19Impl.getExtras(accessibilityNodeInfo).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
                AccessibilityNodeInfoCompat.Api19Impl.getExtras(accessibilityNodeInfo).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
                SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                if (sparseArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                        if (((WeakReference) sparseArray.valueAt(i4)).get() == null) {
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        sparseArray.remove(((Integer) arrayList.get(i5)).intValue());
                    }
                }
                ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
                if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                    AccessibilityNodeInfoCompat.Api19Impl.getExtras(accessibilityNodeInfoCompat.mInfo).putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.accessibility_action_clickable_span);
                    SparseArray sparseArray2 = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        view.setTag(R.id.tag_accessibility_clickable_spans, sparseArray2);
                    }
                    int i6 = 0;
                    while (i6 < clickableSpanArr.length) {
                        ClickableSpan clickableSpan = clickableSpanArr[i6];
                        int i7 = i2;
                        while (true) {
                            if (i7 >= sparseArray2.size()) {
                                iKeyAt = AccessibilityNodeInfoCompat.sClickableSpanId;
                                AccessibilityNodeInfoCompat.sClickableSpanId = iKeyAt + 1;
                                break;
                            } else {
                                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i7)).get())) {
                                    iKeyAt = sparseArray2.keyAt(i7);
                                    break;
                                }
                                i7++;
                            }
                        }
                        sparseArray2.put(iKeyAt, new WeakReference(clickableSpanArr[i6]));
                        ClickableSpan clickableSpan2 = clickableSpanArr[i6];
                        Spanned spanned = (Spanned) text;
                        accessibilityNodeInfoCompat.extrasIntList("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                        accessibilityNodeInfoCompat.extrasIntList("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                        accessibilityNodeInfoCompat.extrasIntList("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                        accessibilityNodeInfoCompat.extrasIntList("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(iKeyAt));
                        i6++;
                        i2 = 0;
                    }
                }
            }
            List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            for (int i8 = 0; i8 < listEmptyList.size(); i8++) {
                accessibilityNodeInfoCompat.addAction((AccessibilityNodeInfoCompat.AccessibilityActionCompat) listEmptyList.get(i8));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.mCompat.mOriginalDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.mCompat.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
        @Override // android.view.View.AccessibilityDelegate
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean performAccessibilityAction(android.view.View r6, int r7, android.os.Bundle r8) {
            /*
                r5 = this;
                androidx.core.view.AccessibilityDelegateCompat r0 = r5.mCompat
                r0.getClass()
                r1 = 2131099711(0x7f06003f, float:1.7811783E38)
                java.lang.Object r1 = r6.getTag(r1)
                java.util.List r1 = (java.util.List) r1
                if (r1 != 0) goto L14
                java.util.List r1 = java.util.Collections.emptyList()
            L14:
                r2 = 0
                r3 = r2
            L16:
                int r4 = r1.size()
                if (r3 >= r4) goto L30
                java.lang.Object r4 = r1.get(r3)
                androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r4 = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat) r4
                java.lang.Object r4 = r4.mAction
                android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r4 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r4
                int r4 = r4.getId()
                if (r4 != r7) goto L2d
                goto L30
            L2d:
                int r3 = r3 + 1
                goto L16
            L30:
                android.view.View$AccessibilityDelegate r0 = r0.mOriginalDelegate
                boolean r0 = androidx.core.view.AccessibilityDelegateCompat.Api16Impl.performAccessibilityAction(r0, r6, r7, r8)
                if (r0 != 0) goto L99
                r1 = 2131099648(0x7f060000, float:1.7811655E38)
                if (r7 != r1) goto L99
                if (r8 == 0) goto L99
                java.lang.String r7 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
                r0 = -1
                int r7 = r8.getInt(r7, r0)
                r8 = 2131099712(0x7f060040, float:1.7811785E38)
                java.lang.Object r8 = r6.getTag(r8)
                android.util.SparseArray r8 = (android.util.SparseArray) r8
                if (r8 == 0) goto L98
                java.lang.Object r7 = r8.get(r7)
                java.lang.ref.WeakReference r7 = (java.lang.ref.WeakReference) r7
                if (r7 == 0) goto L98
                java.lang.Object r7 = r7.get()
                android.text.style.ClickableSpan r7 = (android.text.style.ClickableSpan) r7
                r8 = 1
                if (r7 == 0) goto L91
                android.view.accessibility.AccessibilityNodeInfo r0 = r6.createAccessibilityNodeInfo()
                java.lang.CharSequence r0 = r0.getText()
                boolean r1 = r0 instanceof android.text.Spanned
                if (r1 == 0) goto L7d
                r1 = r0
                android.text.Spanned r1 = (android.text.Spanned) r1
                int r0 = r0.length()
                java.lang.Class<android.text.style.ClickableSpan> r3 = android.text.style.ClickableSpan.class
                java.lang.Object[] r0 = r1.getSpans(r2, r0, r3)
                android.text.style.ClickableSpan[] r0 = (android.text.style.ClickableSpan[]) r0
                goto L7e
            L7d:
                r0 = 0
            L7e:
                r1 = r2
            L7f:
                if (r0 == 0) goto L91
                int r3 = r0.length
                if (r1 >= r3) goto L91
                r3 = r0[r1]
                boolean r3 = r7.equals(r3)
                if (r3 == 0) goto L8e
                r0 = r8
                goto L92
            L8e:
                int r1 = r1 + 1
                goto L7f
            L91:
                r0 = r2
            L92:
                if (r0 == 0) goto L98
                r7.onClick(r6)
                r2 = r8
            L98:
                r0 = r2
            L99:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.AccessibilityDelegateCompat.AccessibilityDelegateAdapter.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(View view, int i) {
            this.mCompat.mOriginalDelegate.sendAccessibilityEvent(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.mCompat.mOriginalDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }

    public abstract class Api16Impl {
        public static AccessibilityNodeProvider getAccessibilityNodeProvider(View.AccessibilityDelegate accessibilityDelegate, View view) {
            return accessibilityDelegate.getAccessibilityNodeProvider(view);
        }

        public static boolean performAccessibilityAction(View.AccessibilityDelegate accessibilityDelegate, View view, int i, Bundle bundle) {
            return accessibilityDelegate.performAccessibilityAction(view, i, bundle);
        }
    }

    public abstract VectorizedFloatAnimationSpec.AnonymousClass1 getAccessibilityNodeProvider(View view);
}
