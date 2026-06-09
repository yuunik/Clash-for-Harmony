package kotlinx.serialization.internal;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.AbstractMap;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt___MapsJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonNames;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ObjectSerializer$descriptor$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $serialName;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ObjectSerializer$descriptor$2(Object obj, int i, Object obj2) {
        super(0);
        this.$r8$classId = i;
        this.$serialName = obj;
        this.this$0 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String[] strArrNames;
        int i = this.$r8$classId;
        Object obj = this.this$0;
        Object obj2 = this.$serialName;
        switch (i) {
            case 0:
                return Sui.buildSerialDescriptor((String) obj2, StructureKind.MAP.INSTANCE$3, new SerialDescriptor[0], new AbstractMap.AnonymousClass1(10, (EnumSerializer) obj));
            case 1:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Utf8.namingStrategy(serialDescriptor, (Json) obj);
                int elementsCount = serialDescriptor.getElementsCount();
                for (int i2 = 0; i2 < elementsCount; i2++) {
                    List elementAnnotations = serialDescriptor.getElementAnnotations(i2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : elementAnnotations) {
                        if (obj3 instanceof JsonNames) {
                            arrayList.add(obj3);
                        }
                    }
                    JsonNames jsonNames = (JsonNames) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (jsonNames != null && (strArrNames = jsonNames.names()) != null) {
                        for (String str : strArrNames) {
                            if (linkedHashMap.containsKey(str)) {
                                throw new UnknownFieldException("The suggested name '" + str + "' for property " + serialDescriptor.getElementName(i2) + " is already one of the names for property " + serialDescriptor.getElementName(((Number) MapsKt___MapsJvmKt.getValue(str, linkedHashMap)).intValue()) + " in " + serialDescriptor, 1);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i2));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? EmptyMap.INSTANCE : linkedHashMap;
            default:
                SerialDescriptor serialDescriptor2 = (SerialDescriptor) obj2;
                int elementsCount2 = serialDescriptor2.getElementsCount();
                String[] strArr = new String[elementsCount2];
                if (elementsCount2 <= 0) {
                    return strArr;
                }
                serialDescriptor2.getElementName(0);
                _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                throw null;
        }
    }
}
