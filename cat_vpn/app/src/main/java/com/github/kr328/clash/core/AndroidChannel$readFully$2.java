package com.github.kr328.clash.core;

import android.os.ParcelFileDescriptor;
import com.github.kr328.clash.core.AndroidChannel;
import com.github.kr328.clash.core.bridge.Channel;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidChannel$readFully$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ByteBuffer $buf;
    public Ref$ObjectRef L$0;
    public int label;
    public final /* synthetic */ AndroidChannel this$0;

    /* JADX INFO: renamed from: com.github.kr328.clash.core.AndroidChannel$readFully$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function1 {
        public final /* synthetic */ ByteBuffer $buf;
        public final /* synthetic */ Ref$ObjectRef $fd;
        public final /* synthetic */ AndroidChannel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AndroidChannel androidChannel, ByteBuffer byteBuffer, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
            super(1, continuation);
            this.this$0 = androidChannel;
            this.$buf = byteBuffer;
            this.$fd = ref$ObjectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws IOException {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$buf, this.$fd, (Continuation) obj);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            ResultKt.throwOnFailure(obj);
            int[] iArr = {-1};
            AndroidChannel.Companion companion = AndroidChannel.Companion;
            int fd = this.this$0.channelFd.getFd();
            ByteBuffer byteBuffer = this.$buf;
            int iNativeReadMessage = AndroidChannel.Companion.nativeReadMessage(fd, byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining(), iArr);
            if (iNativeReadMessage == 0) {
                throw new EOFException();
            }
            byteBuffer.position(byteBuffer.position() + iNativeReadMessage);
            if (iArr[0] >= 0) {
                Ref$ObjectRef ref$ObjectRef = this.$fd;
                Channel.FileDescriptor fileDescriptor = (Channel.FileDescriptor) ref$ObjectRef.element;
                if (fileDescriptor != null) {
                    ((AndroidChannel.AndroidFileDescriptor) fileDescriptor).close();
                }
                ref$ObjectRef.element = new AndroidChannel.AndroidFileDescriptor(ParcelFileDescriptor.adoptFd(iArr[0]));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidChannel$readFully$2(ByteBuffer byteBuffer, AndroidChannel androidChannel, Continuation continuation) {
        super(2, continuation);
        this.$buf = byteBuffer;
        this.this$0 = androidChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AndroidChannel$readFully$2(this.$buf, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidChannel$readFully$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        Poller poller;
        FileDescriptor fileDescriptor;
        AnonymousClass1 anonymousClass1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ref$ObjectRef = new Ref$ObjectRef();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            ByteBuffer byteBuffer = this.$buf;
            if (!byteBuffer.hasRemaining()) {
                return ref$ObjectRef.element;
            }
            poller = Poller.INSTANCE;
            AndroidChannel androidChannel = this.this$0;
            fileDescriptor = androidChannel.channelFd.getFileDescriptor();
            anonymousClass1 = new AnonymousClass1(androidChannel, byteBuffer, ref$ObjectRef, null);
            this.L$0 = ref$ObjectRef;
            this.label = 1;
        } while (poller.withFileDescriptorEvents(fileDescriptor, 1, anonymousClass1, this) != coroutineSingletons);
        return coroutineSingletons;
    }
}
