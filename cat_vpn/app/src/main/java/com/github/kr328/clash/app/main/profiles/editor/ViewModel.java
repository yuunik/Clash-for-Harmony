package com.github.kr328.clash.app.main.profiles.editor;

import android.net.Uri;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.startup.StartupException;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.Providers$Type;
import com.github.kr328.clash.app.api.Sessions$getConfig$$inlined$request$default$1;
import com.github.kr328.clash.app.api.Sessions$getProvider$$inlined$request$default$1;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import com.github.kr328.clash.app.main.profiles.editor.FileID;
import com.github.kr328.clash.app.shell.ShellFile;
import com.github.kr328.clash.app.util.TaskRunner;
import com.github.kr328.clash.app.vm.BaseViewModel;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.misc.Logger;
import java.util.List;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel extends BaseViewModel {
    public final ParcelableSnapshotMutableState attributes$delegate;
    public final ParcelableSnapshotMutableState providers$delegate;
    public final UUID sessionId;
    public final TaskRunner tasks;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.profiles.editor.ViewModel$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public ViewModel L$0;
        public int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ViewModel viewModel;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            ViewModel viewModel2 = ViewModel.this;
            try {
            } catch (Exception e) {
                Logger.warn$default("Sessions", "Update session info failed", e, null, 8);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                General general = viewModel2.context.api.sessions;
                UUID uuid = viewModel2.sessionId;
                this.L$0 = viewModel2;
                this.label = 1;
                obj = general.getAttributes(uuid, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                viewModel = viewModel2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    viewModel2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    viewModel2.providers$delegate.setValue((List) obj);
                    return Unit.INSTANCE;
                }
                viewModel = this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            viewModel.attributes$delegate.setValue((Profiles.Profile.Attributes) obj);
            General general2 = viewModel2.context.api.sessions;
            UUID uuid2 = viewModel2.sessionId;
            this.L$0 = viewModel2;
            this.label = 2;
            obj = general2.getProviders(uuid2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            viewModel2.providers$delegate.setValue((List) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.profiles.editor.ViewModel$viewFileAtTemp$1, reason: invalid class name and case insensitive filesystem */
    public final class C00381 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public ShellFile L$3;
        public int label;
        public /* synthetic */ Object result;

        public C00381(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ViewModel.this.viewFileAtTemp(null, null, this);
        }
    }

    public ViewModel(ViewModelContext viewModelContext, UUID uuid) {
        super(viewModelContext);
        this.sessionId = uuid;
        this.attributes$delegate = _UtilKt.mutableStateOf$default(null);
        this.providers$delegate = _UtilKt.mutableStateOf$default(null);
        Sui.launch$default(this, null, 0, new AnonymousClass1(null), 3);
        this.tasks = new TaskRunner(this, new FlowKt__ZipKt$combine$1$1(this, (Continuation) null, 2));
    }

    public final Profiles.Profile.Attributes getAttributes() {
        return (Profiles.Profile.Attributes) this.attributes$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isWritable(com.github.kr328.clash.app.main.profiles.editor.FileID r8) {
        /*
            r7 = this;
            com.github.kr328.clash.app.main.profiles.editor.FileID$Config r0 = com.github.kr328.clash.app.main.profiles.editor.FileID.Config.INSTANCE
            boolean r0 = kotlin.UnsignedKt.areEqual(r8, r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L13
            com.github.kr328.clash.app.api.Profiles$Profile$Attributes r8 = r7.getAttributes()
            com.github.kr328.clash.app.api.Vehicle$Type r8 = r8.getVehicleType()
            goto L49
        L13:
            boolean r0 = r8 instanceof com.github.kr328.clash.app.main.profiles.editor.FileID.Provider
            if (r0 == 0) goto L58
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r7.providers$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L50
            java.lang.Object r3 = r0.next()
            com.github.kr328.clash.app.api.Sessions$ProviderDescriptor r3 = (com.github.kr328.clash.app.api.Sessions$ProviderDescriptor) r3
            com.github.kr328.clash.app.api.Providers$Type r4 = r3.type
            r5 = r8
            com.github.kr328.clash.app.main.profiles.editor.FileID$Provider r5 = (com.github.kr328.clash.app.main.profiles.editor.FileID.Provider) r5
            com.github.kr328.clash.app.api.Providers$Type r6 = r5.type
            if (r4 != r6) goto L44
            java.lang.String r4 = r5.name
            java.lang.String r5 = r3.name
            boolean r4 = kotlin.UnsignedKt.areEqual(r5, r4)
            if (r4 == 0) goto L44
            r4 = r1
            goto L45
        L44:
            r4 = r2
        L45:
            if (r4 == 0) goto L23
            com.github.kr328.clash.app.api.Vehicle$Type r8 = r3.vehicleType
        L49:
            com.github.kr328.clash.app.api.Vehicle$Type r0 = com.github.kr328.clash.app.api.Vehicle$Type.File
            if (r8 != r0) goto L4e
            goto L4f
        L4e:
            r1 = r2
        L4f:
            return r1
        L50:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r8.<init>(r0)
            throw r8
        L58:
            androidx.startup.StartupException r8 = new androidx.startup.StartupException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.profiles.editor.ViewModel.isWritable(com.github.kr328.clash.app.main.profiles.editor.FileID):boolean");
    }

    public final Object readFile(FileID fileID, C00381 c00381) {
        String str;
        boolean zAreEqual = UnsignedKt.areEqual(fileID, FileID.Config.INSTANCE);
        VpnService$createTun$1$1 vpnService$createTun$1$1 = VpnService$createTun$1$1.INSTANCE$9;
        RequestBuilder.Method method = RequestBuilder.Method.GET;
        UUID uuid = this.sessionId;
        ViewModelContext viewModelContext = this.context;
        if (zAreEqual) {
            return Sui.withContext(Dispatchers.IO, new Sessions$getConfig$$inlined$request$default$1(viewModelContext.api.sessions.api.http, "/profiles/sessions/" + uuid + "/config", method, vpnService$createTun$1$1, null), c00381);
        }
        if (!(fileID instanceof FileID.Provider)) {
            throw new StartupException();
        }
        General general = viewModelContext.api.sessions;
        FileID.Provider provider = (FileID.Provider) fileID;
        Providers$Type providers$Type = provider.type;
        general.getClass();
        int iOrdinal = providers$Type.ordinal();
        if (iOrdinal == 0) {
            str = "proxies";
        } else {
            if (iOrdinal != 1) {
                throw new StartupException();
            }
            str = "rules";
        }
        String strEncode = Uri.encode(provider.name);
        return Sui.withContext(Dispatchers.IO, new Sessions$getProvider$$inlined$request$default$1(general.api.http, "/profiles/sessions/" + uuid + "/providers/" + str + "/" + strEncode, method, vpnService$createTun$1$1, null), c00381);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0135 A[Catch: all -> 0x0176, TryCatch #0 {all -> 0x0176, blocks: (B:15:0x0048, B:66:0x014d, B:18:0x005a, B:59:0x012d, B:61:0x0135, B:63:0x013b, B:21:0x006d, B:55:0x0111, B:24:0x0080, B:48:0x00ef), top: B:86:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0174 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0175 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object viewFileAtTemp(com.github.kr328.clash.app.main.profiles.editor.FileID r11, com.github.kr328.clash.app.main.profiles.editor.EditPageKt$EditPage$1$1$1$1.AnonymousClass1 r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.profiles.editor.ViewModel.viewFileAtTemp(com.github.kr328.clash.app.main.profiles.editor.FileID, com.github.kr328.clash.app.main.profiles.editor.EditPageKt$EditPage$1$1$1$1$1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
