package com.github.kr328.clash.core;

import android.os.MessageQueue;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Poller$$ExternalSyntheticLambda0 implements MessageQueue.OnFileDescriptorEventListener {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Poller$$ExternalSyntheticLambda0(int i) {
        Poller poller = Poller.INSTANCE;
        this.$r8$classId = i;
    }

    @Override // android.os.MessageQueue.OnFileDescriptorEventListener
    public final int onFileDescriptorEvents(FileDescriptor fileDescriptor, int i) {
        switch (this.$r8$classId) {
        }
        return Poller.$r8$lambda$LMuyros4f2ELiAmhQK5JSH7Ce6I(fileDescriptor, i);
    }
}
