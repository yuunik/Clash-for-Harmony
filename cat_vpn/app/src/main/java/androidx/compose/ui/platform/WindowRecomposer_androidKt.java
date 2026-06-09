package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.compose.runtime.CompositionContext;
import com.github.kr328.clash.R;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class WindowRecomposer_androidKt {
    public static final LinkedHashMap animationScale = new LinkedHashMap();

    public static final StateFlow access$getAnimationScaleFlowFor(Context context) {
        StateFlow stateFlow;
        LinkedHashMap linkedHashMap = animationScale;
        synchronized (linkedHashMap) {
            Object objStateIn = linkedHashMap.get(context);
            if (objStateIn == null) {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                BufferedChannel bufferedChannelChannel$default = UnsignedKt.Channel$default(-1, null, 6);
                objStateIn = ResultKt.stateIn(new SafeFlow(new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(contentResolver, uriFor, new ContentObserver(_UtilKt.createAsync(Looper.getMainLooper())) { // from class: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.1
                    public final /* synthetic */ int $r8$classId;
                    public final /* synthetic */ Object this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public /* synthetic */ AnonymousClass1(BufferedChannel bufferedChannelChannel$default2, Handler handler, int i) {
                        super(handler);
                        i = i;
                        bufferedChannel = bufferedChannelChannel$default2;
                    }

                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z, Uri uri) {
                        int i = i;
                        Object obj = bufferedChannel;
                        switch (i) {
                            case 0:
                                ((FontRequestMetadataLoader) obj).loadInternal();
                                break;
                            default:
                                ((Channel) obj).mo581trySendJP2dKIU(Unit.INSTANCE);
                                break;
                        }
                    }
                }, bufferedChannelChannel$default2, context, null)), UnsignedKt.MainScope(), UInt.Companion.WhileSubscribed$default(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                linkedHashMap.put(context, objStateIn);
            }
            stateFlow = (StateFlow) objStateIn;
        }
        return stateFlow;
    }

    public static final CompositionContext getCompositionContext(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof CompositionContext) {
            return (CompositionContext) tag;
        }
        return null;
    }
}
