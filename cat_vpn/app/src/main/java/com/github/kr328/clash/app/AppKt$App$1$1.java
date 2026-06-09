package com.github.kr328.clash.app;

import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProduceStateScopeImpl;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.ClashProvider;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.RemoteClash;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.main.overview.ViewModel;
import com.github.kr328.clash.app.main.overview.ViewModel$resetStatistics$1;
import com.github.kr328.clash.app.pref.LaunchMode;
import com.github.kr328.clash.app.pref.PropertiesKt;
import com.github.kr328.clash.app.pref.StoreProvider;
import com.github.kr328.clash.core.UriID;
import com.github.kr328.clash.core.UrisKt;
import java.io.BufferedReader;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.collections.AbstractMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.descriptors.ContextDescriptor;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class AppKt$App$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $store;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppKt$App$1$1(int i, Object obj) {
        super(0);
        this.$r8$classId = i;
        this.$store = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        Object obj = this.$store;
        switch (i) {
            case 0:
                m517invoke();
                return unit;
            case 1:
                return new Clash(((ClashProvider) obj).getContext());
            case 2:
                return new RemoteClash((MainActivity) obj);
            case 3:
                RemoteClash remoteClash = (RemoteClash) obj;
                return remoteClash.providerClient.openFile(UrisKt.buildUri(remoteClash.context, UriID.API), "rw");
            case 4:
                m517invoke();
                return unit;
            case 5:
                m517invoke();
                return unit;
            case 6:
                return new Listeners$Listener.Config[((Flow[]) obj).length];
            case 7:
                m517invoke();
                return unit;
            case 8:
                return ((BufferedReader) obj).readLine();
            case 9:
                return new UIntArray.Iterator((Object[]) obj);
            case 10:
                return obj;
            case 11:
                PolymorphicSerializer polymorphicSerializer = (PolymorphicSerializer) obj;
                return new ContextDescriptor(Sui.buildSerialDescriptor("kotlinx.serialization.Polymorphic", PolymorphicKind.OPEN.INSTANCE, new SerialDescriptor[0], new AbstractMap.AnonymousClass1(8, polymorphicSerializer)), polymorphicSerializer.baseClass);
            default:
                SerialDescriptorImpl serialDescriptorImpl = (SerialDescriptorImpl) obj;
                return Integer.valueOf(Sui.hashCodeImpl(serialDescriptorImpl, serialDescriptorImpl.typeParametersDescriptors));
        }
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m517invoke() {
        int i = this.$r8$classId;
        Object obj = this.$store;
        switch (i) {
            case 0:
                PropertiesKt.PropLaunchMode.put((StoreProvider) obj, LaunchMode.Basic);
                break;
            case 4:
                ProduceStateScopeImpl produceStateScopeImpl = (ProduceStateScopeImpl) ((ProduceStateScope) obj);
                Bitmap bitmap = (Bitmap) produceStateScopeImpl.getValue();
                if (bitmap != null) {
                    bitmap.recycle();
                }
                produceStateScopeImpl.setValue(null);
                break;
            case 5:
                ViewModel viewModel = (ViewModel) obj;
                viewModel.getClass();
                Sui.launch$default(viewModel, null, 0, new ViewModel$resetStatistics$1(viewModel, null), 3);
                break;
            default:
                ((Process) obj).destroy();
                break;
        }
    }
}
