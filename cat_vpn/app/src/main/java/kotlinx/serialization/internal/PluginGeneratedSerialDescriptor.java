package kotlinx.serialization.internal;

import androidx.compose.ui.ActualKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import okio.Okio;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public class PluginGeneratedSerialDescriptor implements SerialDescriptor, CachedNames {
    public final Lazy _hashCode$delegate;
    public int added = -1;
    public final Lazy childSerializers$delegate;
    public final int elementsCount;
    public final boolean[] elementsOptionality;
    public final GeneratedSerializer generatedSerializer;
    public Map indices;
    public final String[] names;
    public final List[] propertiesAnnotations;
    public final String serialName;
    public final Lazy typeParameterDescriptors$delegate;

    public PluginGeneratedSerialDescriptor(String str, GeneratedSerializer generatedSerializer, int i) {
        this.serialName = str;
        this.generatedSerializer = generatedSerializer;
        this.elementsCount = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.names = strArr;
        int i4 = this.elementsCount;
        this.propertiesAnnotations = new List[i4];
        this.elementsOptionality = new boolean[i4];
        this.indices = EmptyMap.INSTANCE;
        final int i5 = 1;
        Function0 function0 = new Function0(this) { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$_hashCode$2
            public final /* synthetic */ PluginGeneratedSerialDescriptor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList arrayList;
                KSerializer[] kSerializerArrChildSerializers;
                int i6 = i5;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this.this$0;
                switch (i6) {
                    case 0:
                        return Integer.valueOf(Sui.hashCodeImpl(pluginGeneratedSerialDescriptor, (SerialDescriptor[]) pluginGeneratedSerialDescriptor.typeParameterDescriptors$delegate.getValue()));
                    case 1:
                        GeneratedSerializer generatedSerializer2 = pluginGeneratedSerialDescriptor.generatedSerializer;
                        return (generatedSerializer2 == null || (kSerializerArrChildSerializers = generatedSerializer2.childSerializers()) == null) ? Okio.EMPTY_SERIALIZER_ARRAY : kSerializerArrChildSerializers;
                    default:
                        GeneratedSerializer generatedSerializer3 = pluginGeneratedSerialDescriptor.generatedSerializer;
                        if (generatedSerializer3 != null) {
                            generatedSerializer3.typeParametersSerializers();
                            arrayList = new ArrayList(0);
                        } else {
                            arrayList = null;
                        }
                        return ActualKt.compactArray(arrayList);
                }
            }
        };
        final int i6 = 2;
        this.childSerializers$delegate = Utf8.lazy(2, function0);
        this.typeParameterDescriptors$delegate = Utf8.lazy(2, new Function0(this) { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$_hashCode$2
            public final /* synthetic */ PluginGeneratedSerialDescriptor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList arrayList;
                KSerializer[] kSerializerArrChildSerializers;
                int i62 = i6;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this.this$0;
                switch (i62) {
                    case 0:
                        return Integer.valueOf(Sui.hashCodeImpl(pluginGeneratedSerialDescriptor, (SerialDescriptor[]) pluginGeneratedSerialDescriptor.typeParameterDescriptors$delegate.getValue()));
                    case 1:
                        GeneratedSerializer generatedSerializer2 = pluginGeneratedSerialDescriptor.generatedSerializer;
                        return (generatedSerializer2 == null || (kSerializerArrChildSerializers = generatedSerializer2.childSerializers()) == null) ? Okio.EMPTY_SERIALIZER_ARRAY : kSerializerArrChildSerializers;
                    default:
                        GeneratedSerializer generatedSerializer3 = pluginGeneratedSerialDescriptor.generatedSerializer;
                        if (generatedSerializer3 != null) {
                            generatedSerializer3.typeParametersSerializers();
                            arrayList = new ArrayList(0);
                        } else {
                            arrayList = null;
                        }
                        return ActualKt.compactArray(arrayList);
                }
            }
        });
        this._hashCode$delegate = Utf8.lazy(2, new Function0(this) { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$_hashCode$2
            public final /* synthetic */ PluginGeneratedSerialDescriptor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList arrayList;
                KSerializer[] kSerializerArrChildSerializers;
                int i62 = i2;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this.this$0;
                switch (i62) {
                    case 0:
                        return Integer.valueOf(Sui.hashCodeImpl(pluginGeneratedSerialDescriptor, (SerialDescriptor[]) pluginGeneratedSerialDescriptor.typeParameterDescriptors$delegate.getValue()));
                    case 1:
                        GeneratedSerializer generatedSerializer2 = pluginGeneratedSerialDescriptor.generatedSerializer;
                        return (generatedSerializer2 == null || (kSerializerArrChildSerializers = generatedSerializer2.childSerializers()) == null) ? Okio.EMPTY_SERIALIZER_ARRAY : kSerializerArrChildSerializers;
                    default:
                        GeneratedSerializer generatedSerializer3 = pluginGeneratedSerialDescriptor.generatedSerializer;
                        if (generatedSerializer3 != null) {
                            generatedSerializer3.typeParametersSerializers();
                            arrayList = new ArrayList(0);
                        } else {
                            arrayList = null;
                        }
                        return ActualKt.compactArray(arrayList);
                }
            }
        });
    }

    public final void addElement(String str, boolean z) {
        int i = this.added + 1;
        this.added = i;
        String[] strArr = this.names;
        strArr[i] = str;
        this.elementsOptionality[i] = z;
        this.propertiesAnnotations[i] = null;
        if (i == this.elementsCount - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.indices = map;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof PluginGeneratedSerialDescriptor)) {
                return false;
            }
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (!UnsignedKt.areEqual(this.serialName, serialDescriptor.getSerialName()) || !Arrays.equals((SerialDescriptor[]) this.typeParameterDescriptors$delegate.getValue(), (SerialDescriptor[]) ((PluginGeneratedSerialDescriptor) obj).typeParameterDescriptors$delegate.getValue())) {
                return false;
            }
            int elementsCount = serialDescriptor.getElementsCount();
            int i = this.elementsCount;
            if (i != elementsCount) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (!UnsignedKt.areEqual(getElementDescriptor(i2).getSerialName(), serialDescriptor.getElementDescriptor(i2).getSerialName()) || !UnsignedKt.areEqual(getElementDescriptor(i2).getKind(), serialDescriptor.getElementDescriptor(i2).getKind())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getElementAnnotations(int i) {
        List list = this.propertiesAnnotations[i];
        return list == null ? EmptyList.INSTANCE : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor getElementDescriptor(int i) {
        return ((KSerializer[]) this.childSerializers$delegate.getValue())[i].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int getElementIndex(String str) {
        Integer num = (Integer) this.indices.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String getElementName(int i) {
        return this.names[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int getElementsCount() {
        return this.elementsCount;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialKind getKind() {
        return StructureKind.MAP.INSTANCE$1;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String getSerialName() {
        return this.serialName;
    }

    @Override // kotlinx.serialization.internal.CachedNames
    public final Set getSerialNames() {
        return this.indices.keySet();
    }

    public int hashCode() {
        return ((Number) this._hashCode$delegate.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isElementOptional(int i) {
        return this.elementsOptionality[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isNullable() {
        return false;
    }

    public String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(Utf8.until(0, this.elementsCount), ", ", this.serialName + '(', ")", new AbstractMap.AnonymousClass1(11, this), 24);
    }
}
