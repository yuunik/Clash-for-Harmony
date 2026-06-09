package com.github.kr328.clash.core;

import com.github.kr328.clash.core.bridge.Bridge;
import com.google.flatbuffers.FlatBufferBuilder;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class CoreAPI {
    public final Bridge bridge;

    public CoreAPI(Bridge bridge) {
        this.bridge = bridge;
    }

    public final Object initialize(String str, String str2, String str3, String str4, LegacyDatabases legacyDatabases, Continuation continuation) throws Exception {
        FlatBufferBuilder flatBufferBuilder = new FlatBufferBuilder(128);
        int iCreateString = flatBufferBuilder.createString(str);
        int iCreateString2 = flatBufferBuilder.createString(str2);
        int iCreateString3 = flatBufferBuilder.createString(str3);
        int iCreateString4 = flatBufferBuilder.createString(str4);
        int iCreateString5 = flatBufferBuilder.createString(legacyDatabases.filesPath);
        int iCreateString6 = flatBufferBuilder.createString(legacyDatabases.v21xPath);
        int iCreateString7 = flatBufferBuilder.createString(legacyDatabases.v23xPath);
        flatBufferBuilder.startTable(3);
        flatBufferBuilder.addOffset(2, iCreateString7);
        flatBufferBuilder.addOffset(1, iCreateString6);
        flatBufferBuilder.addOffset(0, iCreateString5);
        int iEndTable = flatBufferBuilder.endTable();
        flatBufferBuilder.startTable(5);
        flatBufferBuilder.addOffset(4, iEndTable);
        flatBufferBuilder.addOffset(3, iCreateString4);
        flatBufferBuilder.addOffset(2, iCreateString3);
        flatBufferBuilder.addOffset(1, iCreateString2);
        flatBufferBuilder.addOffset(0, iCreateString);
        flatBufferBuilder.finish(flatBufferBuilder.endTable());
        Serializable serializableCall = this.bridge.call(0, flatBufferBuilder.dataBuffer(), null, continuation);
        return serializableCall == CoroutineSingletons.COROUTINE_SUSPENDED ? serializableCall : Unit.INSTANCE;
    }
}
