package com.github.kr328.clash.app.shell;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ShellFile {
    public final Context context;
    public final Uri uri;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.shell.ShellFile$readBytes$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShellFile.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            ResultKt.throwOnFailure(obj);
            ShellFile shellFile = ShellFile.this;
            ContentResolver contentResolver = shellFile.context.getContentResolver();
            Uri uri = shellFile.uri;
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("File " + uri + " not found");
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStreamOpenInputStream.available()));
                Sui.copyTo$default(inputStreamOpenInputStream, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                UnsignedKt.closeFinally(inputStreamOpenInputStream, null);
                return byteArray;
            } finally {
            }
        }
    }

    public ShellFile(Context context, Uri uri) {
        this.context = context;
        this.uri = uri;
    }

    public final Object readBytes(Continuation continuation) {
        return Sui.withContext(Dispatchers.IO, new AnonymousClass2(null), continuation);
    }
}
