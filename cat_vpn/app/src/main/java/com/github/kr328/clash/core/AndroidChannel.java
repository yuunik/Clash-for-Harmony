package com.github.kr328.clash.core;

import android.os.ParcelFileDescriptor;
import com.github.kr328.clash.core.bridge.Channel;
import com.github.kr328.clash.core.bridge.Transport;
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
import kotlinx.coroutines.Dispatchers;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidChannel implements Channel {
    public static final Companion Companion = new Companion();
    public final ParcelFileDescriptor channelFd;

    public final class AndroidFileDescriptor implements Channel.FileDescriptor {
        public final ParcelFileDescriptor fd;

        public AndroidFileDescriptor(ParcelFileDescriptor parcelFileDescriptor) {
            this.fd = parcelFileDescriptor;
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws IOException {
            this.fd.close();
        }
    }

    public static final class Companion {
        public static final /* synthetic */ int access$nativeWriteMessage(int i, byte[] bArr, int i2, int i3, int[] iArr) {
            return AndroidChannel.Companion.nativeWriteMessage(i, bArr, i2, i3, iArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int nativeReadMessage(int i, byte[] bArr, int i2, int i3, int[] iArr) {
            return AndroidChannel.nativeReadMessage(i, bArr, i2, i3, iArr);
        }

        private final int nativeWriteMessage(int i, byte[] bArr, int i2, int i3, int[] iArr) {
            return AndroidChannel.nativeWriteMessage(i, bArr, i2, i3, iArr);
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.core.AndroidChannel$writeFully$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ByteBuffer $buf;
        public final /* synthetic */ Channel.FileDescriptor $fd;
        public Ref$ObjectRef L$0;
        public int label;
        public final /* synthetic */ AndroidChannel this$0;

        /* JADX INFO: renamed from: com.github.kr328.clash.core.AndroidChannel$writeFully$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function1 {
            public final /* synthetic */ ByteBuffer $buf;
            public final /* synthetic */ Ref$ObjectRef $pendingFd;
            public final /* synthetic */ AndroidChannel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidChannel androidChannel, ByteBuffer byteBuffer, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
                super(1, continuation);
                this.this$0 = androidChannel;
                this.$buf = byteBuffer;
                this.$pendingFd = ref$ObjectRef;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$buf, this.$pendingFd, (Continuation) obj);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ParcelFileDescriptor parcelFileDescriptor;
                ResultKt.throwOnFailure(obj);
                Companion companion = AndroidChannel.Companion;
                int fd = this.this$0.channelFd.getFd();
                ByteBuffer byteBuffer = this.$buf;
                byte[] bArrArray = byteBuffer.array();
                int iPosition = byteBuffer.position();
                int iRemaining = byteBuffer.remaining();
                int[] iArr = new int[1];
                Ref$ObjectRef ref$ObjectRef = this.$pendingFd;
                AndroidFileDescriptor androidFileDescriptor = (AndroidFileDescriptor) ref$ObjectRef.element;
                iArr[0] = (androidFileDescriptor == null || (parcelFileDescriptor = androidFileDescriptor.fd) == null) ? -1 : parcelFileDescriptor.getFd();
                byteBuffer.position(byteBuffer.position() + Companion.access$nativeWriteMessage(fd, bArrArray, iPosition, iRemaining, iArr));
                ref$ObjectRef.element = null;
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Channel.FileDescriptor fileDescriptor, ByteBuffer byteBuffer, AndroidChannel androidChannel, Continuation continuation) {
            super(2, continuation);
            this.$fd = fileDescriptor;
            this.$buf = byteBuffer;
            this.this$0 = androidChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$fd, this.$buf, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                ref$ObjectRef.element = this.$fd;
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
                    return Unit.INSTANCE;
                }
                poller = Poller.INSTANCE;
                AndroidChannel androidChannel = this.this$0;
                fileDescriptor = androidChannel.channelFd.getFileDescriptor();
                anonymousClass1 = new AnonymousClass1(androidChannel, byteBuffer, ref$ObjectRef, null);
                this.L$0 = ref$ObjectRef;
                this.label = 1;
            } while (poller.withFileDescriptorEvents(fileDescriptor, 2, anonymousClass1, this) != coroutineSingletons);
            return coroutineSingletons;
        }
    }

    static {
        System.loadLibrary("compat");
    }

    public AndroidChannel(ParcelFileDescriptor parcelFileDescriptor) {
        this.channelFd = parcelFileDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeReadMessage(int i, byte[] bArr, int i2, int i3, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeWriteMessage(int i, byte[] bArr, int i2, int i3, int[] iArr);

    public final Object writeFully(ByteBuffer byteBuffer, Channel.FileDescriptor fileDescriptor, Transport.C00421 c00421) throws Throwable {
        Object objWithContext = Sui.withContext(Dispatchers.IO, new AnonymousClass2(fileDescriptor, byteBuffer, this, null), c00421);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
