package com.github.kr328.clash.app.api.client;

import androidx.compose.foundation.FocusableKt$focusable$2;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction$Cancel;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import com.github.kr328.clash.MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import com.github.kr328.clash.app.util.TaskState;
import com.github.kr328.clash.app.vm.ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.serialization.KSerializer;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Http {
    public final HttpUrl baseUrl;
    public final Client client;

    public /* synthetic */ Http(HttpUrl httpUrl, Client client) {
        this.baseUrl = httpUrl;
        this.client = client;
    }

    public Object open(String str, KSerializer kSerializer, KSerializer kSerializer2, Function2 function2, Continuation continuation) {
        return Sui.withContext(Dispatchers.IO, new WebSocket$openRaw$3(this, str, VpnService$createTun$1$1.INSTANCE$11, new WebSocket$open$3(kSerializer2, kSerializer, function2, null), null), continuation);
    }

    public Object request(String str, RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2, RequestBuilder.Method method, Function1 function1, Continuation continuation) {
        return Sui.withContext(Dispatchers.IO, new AnonymousClass3(requestBody$Companion$toRequestBody$2, method, this, str, function1, null), continuation);
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.api.client.Http$request$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ RequestBody$Companion$toRequestBody$2 $body;
        public final /* synthetic */ Function1 $builder;
        public final /* synthetic */ RequestBuilder.Method $method;
        public final /* synthetic */ String $path;
        public HttpUrl.Builder L$0;
        public Request.Builder L$1;
        public Http L$2;
        public int label;
        public final /* synthetic */ Http this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2, RequestBuilder.Method method, Http http, String str, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$body = requestBody$Companion$toRequestBody$2;
            this.$method = method;
            this.this$0 = http;
            this.$path = str;
            this.$builder = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$body, this.$method, this.this$0, this.$path, this.$builder, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(1:(1:(1:6)(2:7|8))(11:9|69|10|11|71|25|26|(1:31)|32|67|(2:34|(2:36|75)(1:(2:38|39)(1:76)))(4:73|40|45|46)))(3:14|(2:16|(1:18)(1:19))|20)|65|21|(1:23)(8:24|71|25|26|(2:28|31)(0)|32|67|(0)(0))|(2:(1:64)|(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x014e, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0175, code lost:
        
            return r2;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00e0 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0105  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x010a  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0175 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0173 -> B:65:0x009c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws com.github.kr328.clash.app.api.client.ResponseException {
            /*
                Method dump skipped, instruction units count: 380
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.client.Http.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.github.kr328.clash.app.api.client.Http$request$3$2, reason: invalid class name */
        public final class AnonymousClass2 extends Lambda implements Function1 {
            public final /* synthetic */ Object $method;
            public final /* synthetic */ Object $path;
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ Object $response;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ AnonymousClass2(Object obj, Object obj2, Object obj3, int i) {
                super(1);
                this.$r8$classId = i;
                this.$method = obj;
                this.$path = obj2;
                this.$response = obj3;
            }

            public final DisposableEffectResult invoke() {
                int i = this.$r8$classId;
                final int i2 = 1;
                Object obj = this.$response;
                final Object obj2 = this.$path;
                Object obj3 = this.$method;
                switch (i) {
                    case 2:
                        final MutableState mutableState = (MutableState) obj3;
                        final Map map = (Map) obj2;
                        final MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) obj;
                        final int i3 = 0;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.ClickableKt$PressedInteractionSourceDisposableEffect$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                                int i4 = i3;
                                Object obj4 = map;
                                Object obj5 = mutableInteractionSourceImpl;
                                Object obj6 = mutableState;
                                switch (i4) {
                                    case 0:
                                        MutableState mutableState2 = (MutableState) obj6;
                                        PressInteraction$Press pressInteraction$Press = (PressInteraction$Press) mutableState2.getValue();
                                        if (pressInteraction$Press != null) {
                                            ((MutableInteractionSourceImpl) obj5).tryEmit(new PressInteraction$Cancel(pressInteraction$Press));
                                            mutableState2.setValue(null);
                                        }
                                        Map map2 = (Map) obj4;
                                        Iterator it = map2.values().iterator();
                                        while (it.hasNext()) {
                                            ((MutableInteractionSourceImpl) obj5).tryEmit(new PressInteraction$Cancel((PressInteraction$Press) it.next()));
                                        }
                                        map2.clear();
                                        break;
                                    default:
                                        SaveableStateHolderImpl.RegistryHolder registryHolder = (SaveableStateHolderImpl.RegistryHolder) obj6;
                                        SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) obj4;
                                        Map map3 = saveableStateHolderImpl.savedStates;
                                        if (registryHolder.shouldSave) {
                                            Map mapPerformSave = registryHolder.registry.performSave();
                                            boolean zIsEmpty = mapPerformSave.isEmpty();
                                            Object obj7 = registryHolder.key;
                                            if (zIsEmpty) {
                                                map3.remove(obj7);
                                            } else {
                                                map3.put(obj7, mapPerformSave);
                                            }
                                        }
                                        saveableStateHolderImpl.registryHolders.remove(obj5);
                                        break;
                                }
                            }
                        };
                    case 3:
                        if (FocusableKt$focusable$2.invoke$lambda$2((MutableState) obj2)) {
                            MutableState mutableState2 = (MutableState) obj;
                            LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) obj3;
                            if (lazyLayoutPinnableItem != null) {
                                lazyLayoutPinnableItem.pin();
                            } else {
                                lazyLayoutPinnableItem = null;
                            }
                            mutableState2.setValue(lazyLayoutPinnableItem);
                        }
                        return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(i2, (MutableState) obj);
                    case 10:
                        final SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) obj3;
                        if (!saveableStateHolderImpl.registryHolders.containsKey(obj2)) {
                            saveableStateHolderImpl.savedStates.remove(obj2);
                            final SaveableStateHolderImpl.RegistryHolder registryHolder = (SaveableStateHolderImpl.RegistryHolder) obj;
                            saveableStateHolderImpl.registryHolders.put(obj2, registryHolder);
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.ClickableKt$PressedInteractionSourceDisposableEffect$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public final void dispose() {
                                    int i4 = i2;
                                    Object obj4 = saveableStateHolderImpl;
                                    Object obj5 = obj2;
                                    Object obj6 = registryHolder;
                                    switch (i4) {
                                        case 0:
                                            MutableState mutableState22 = (MutableState) obj6;
                                            PressInteraction$Press pressInteraction$Press = (PressInteraction$Press) mutableState22.getValue();
                                            if (pressInteraction$Press != null) {
                                                ((MutableInteractionSourceImpl) obj5).tryEmit(new PressInteraction$Cancel(pressInteraction$Press));
                                                mutableState22.setValue(null);
                                            }
                                            Map map2 = (Map) obj4;
                                            Iterator it = map2.values().iterator();
                                            while (it.hasNext()) {
                                                ((MutableInteractionSourceImpl) obj5).tryEmit(new PressInteraction$Cancel((PressInteraction$Press) it.next()));
                                            }
                                            map2.clear();
                                            break;
                                        default:
                                            SaveableStateHolderImpl.RegistryHolder registryHolder2 = (SaveableStateHolderImpl.RegistryHolder) obj6;
                                            SaveableStateHolderImpl saveableStateHolderImpl2 = (SaveableStateHolderImpl) obj4;
                                            Map map3 = saveableStateHolderImpl2.savedStates;
                                            if (registryHolder2.shouldSave) {
                                                Map mapPerformSave = registryHolder2.registry.performSave();
                                                boolean zIsEmpty = mapPerformSave.isEmpty();
                                                Object obj7 = registryHolder2.key;
                                                if (zIsEmpty) {
                                                    map3.remove(obj7);
                                                } else {
                                                    map3.put(obj7, mapPerformSave);
                                                }
                                            }
                                            saveableStateHolderImpl2.registryHolders.remove(obj5);
                                            break;
                                    }
                                }
                            };
                        }
                        throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                    default:
                        ((MutableState) obj3).setValue(Boolean.FALSE);
                        return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1((TaskState) obj2, 9, (State) obj);
                }
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:123:0x0272 A[PHI: r2
  0x0272: PHI (r2v26 java.util.List) = 
  (r2v21 java.util.List)
  (r2v22 java.util.List)
  (r2v23 java.util.List)
  (r2v24 java.util.List)
  (r2v25 java.util.List)
  (r2v27 java.util.List)
 binds: [B:122:0x0270, B:119:0x0267, B:116:0x025e, B:113:0x0255, B:110:0x024c, B:107:0x0243] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0113 A[PHI: r8 r10
  0x0113: PHI (r8v8 androidx.compose.ui.text.input.TextFieldValue) = (r8v5 androidx.compose.ui.text.input.TextFieldValue), (r8v9 androidx.compose.ui.text.input.TextFieldValue) binds: [B:35:0x0111, B:23:0x00c9] A[DONT_GENERATE, DONT_INLINE]
  0x0113: PHI (r10v18 androidx.compose.foundation.text.TextFieldKeyInput) = 
  (r10v17 androidx.compose.foundation.text.TextFieldKeyInput)
  (r10v19 androidx.compose.foundation.text.TextFieldKeyInput)
 binds: [B:35:0x0111, B:23:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:97:0x020a  */
            /* JADX WARN: Removed duplicated region for block: B:99:0x020d  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 1726
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.client.Http.AnonymousClass3.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
            }

            public final void invoke(Throwable th) {
                int i = this.$r8$classId;
                Object obj = this.$response;
                Object obj2 = this.$path;
                Object obj3 = this.$method;
                switch (i) {
                    case 15:
                        if (obj3 != BufferedChannelKt.CHANNEL_CLOSED) {
                            Utf8.callUndeliveredElement(((BufferedChannel) obj2).onUndeliveredElement, obj3, ((SelectImplementation) ((SelectInstance) obj)).context);
                        }
                        break;
                    default:
                        Utf8.callUndeliveredElement((Function1) obj3, obj2, (CoroutineContext) obj);
                        break;
                }
            }
        }
    }
}
