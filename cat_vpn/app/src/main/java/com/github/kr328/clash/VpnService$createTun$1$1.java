package com.github.kr328.clash;

import android.os.Binder;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistryOwner;
import com.github.kr328.clash.app.api.Events;
import com.github.kr328.clash.app.api.Providers$Provider;
import com.github.kr328.clash.app.api.Vehicle$Type;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import com.github.kr328.clash.model.Subnet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.JsonBuilder;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class VpnService$createTun$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final VpnService$createTun$1$1 INSTANCE$1 = new VpnService$createTun$1$1(1);
    public static final VpnService$createTun$1$1 INSTANCE$2 = new VpnService$createTun$1$1(2);
    public static final VpnService$createTun$1$1 INSTANCE$3 = new VpnService$createTun$1$1(3);
    public static final VpnService$createTun$1$1 INSTANCE$4 = new VpnService$createTun$1$1(4);
    public static final VpnService$createTun$1$1 INSTANCE$5 = new VpnService$createTun$1$1(5);
    public static final VpnService$createTun$1$1 INSTANCE$6 = new VpnService$createTun$1$1(6);
    public static final VpnService$createTun$1$1 INSTANCE$7 = new VpnService$createTun$1$1(7);
    public static final VpnService$createTun$1$1 INSTANCE = new VpnService$createTun$1$1(0);
    public static final VpnService$createTun$1$1 INSTANCE$8 = new VpnService$createTun$1$1(8);
    public static final VpnService$createTun$1$1 INSTANCE$9 = new VpnService$createTun$1$1(9);
    public static final VpnService$createTun$1$1 INSTANCE$10 = new VpnService$createTun$1$1(10);
    public static final VpnService$createTun$1$1 INSTANCE$11 = new VpnService$createTun$1$1(11);
    public static final VpnService$createTun$1$1 INSTANCE$12 = new VpnService$createTun$1$1(12);
    public static final VpnService$createTun$1$1 INSTANCE$13 = new VpnService$createTun$1$1(13);
    public static final VpnService$createTun$1$1 INSTANCE$14 = new VpnService$createTun$1$1(14);
    public static final VpnService$createTun$1$1 INSTANCE$15 = new VpnService$createTun$1$1(15);
    public static final VpnService$createTun$1$1 INSTANCE$16 = new VpnService$createTun$1$1(16);
    public static final VpnService$createTun$1$1 INSTANCE$17 = new VpnService$createTun$1$1(17);
    public static final VpnService$createTun$1$1 INSTANCE$18 = new VpnService$createTun$1$1(18);
    public static final VpnService$createTun$1$1 INSTANCE$19 = new VpnService$createTun$1$1(19);
    public static final VpnService$createTun$1$1 INSTANCE$20 = new VpnService$createTun$1$1(20);
    public static final VpnService$createTun$1$1 INSTANCE$21 = new VpnService$createTun$1$1(21);
    public static final VpnService$createTun$1$1 INSTANCE$22 = new VpnService$createTun$1$1(22);
    public static final VpnService$createTun$1$1 INSTANCE$23 = new VpnService$createTun$1$1(23);
    public static final VpnService$createTun$1$1 INSTANCE$24 = new VpnService$createTun$1$1(24);
    public static final VpnService$createTun$1$1 INSTANCE$25 = new VpnService$createTun$1$1(25);
    public static final VpnService$createTun$1$1 INSTANCE$26 = new VpnService$createTun$1$1(26);
    public static final VpnService$createTun$1$1 INSTANCE$27 = new VpnService$createTun$1$1(27);
    public static final VpnService$createTun$1$1 INSTANCE$28 = new VpnService$createTun$1$1(28);
    public static final VpnService$createTun$1$1 INSTANCE$29 = new VpnService$createTun$1$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VpnService$createTun$1$1(int i) {
        super(1);
        this.$r8$classId = i;
    }

    public final View invoke(View view) {
        switch (this.$r8$classId) {
            case 1:
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 2:
            default:
                Object parent2 = view.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            case 3:
                Object parent3 = view.getParent();
                if (parent3 instanceof View) {
                    return (View) parent3;
                }
                return null;
        }
    }

    public final Boolean invoke(Events.Event event) {
        Events.Event.Executor.Type type = Events.Event.Executor.Type.StatusChanged;
        switch (this.$r8$classId) {
            case 14:
                return Boolean.valueOf((event instanceof Events.Event.Executor) && ((Events.Event.Executor) event).type == type);
            case 15:
            case 16:
            case 17:
            case 22:
            default:
                return Boolean.valueOf((event instanceof Events.Event.Profile) && Utf8.setOf(Events.Event.Profile.Type.Added, Events.Event.Profile.Type.Modified, Events.Event.Profile.Type.Removed).contains(((Events.Event.Profile) event).type));
            case 18:
                return Boolean.valueOf(event instanceof Events.Event.Network);
            case 19:
                return Boolean.valueOf((event instanceof Events.Event.Executor) && ((Events.Event.Executor) event).type == Events.Event.Executor.Type.GeneralChanged);
            case 20:
                return Boolean.valueOf((event instanceof Events.Event.Listener) && ((Events.Event.Listener) event).type == Events.Event.Listener.Type.StatusChanged);
            case 21:
                return Boolean.valueOf((event instanceof Events.Event.Executor) && ((Events.Event.Executor) event).type == type);
            case 23:
                return Boolean.valueOf((event instanceof Events.Event.Executor) && ((Events.Event.Executor) event).type == Events.Event.Executor.Type.ConfigChanged);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean invoke(java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.VpnService$createTun$1$1.invoke(java.lang.String):java.lang.Boolean");
    }

    public final Comparable invoke(Providers$Provider providers$Provider) {
        switch (this.$r8$classId) {
            case 15:
                return Boolean.valueOf(!(providers$Provider.vehicleType == Vehicle$Type.HTTP));
            case 16:
                return providers$Provider.type;
            default:
                return providers$Provider.name;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                List listSplit$default = StringsKt__StringsKt.split$default((String) obj, new String[]{"/"}, 2, 2);
                if (listSplit$default.size() == 2) {
                    return new Subnet((String) listSplit$default.get(0), Integer.parseInt((String) listSplit$default.get(1)));
                }
                throw new IllegalArgumentException("Invalid address");
            case 1:
                return invoke((View) obj);
            case 2:
                Object tag = ((View) obj).getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof LifecycleOwner) {
                    return (LifecycleOwner) tag;
                }
                return null;
            case 3:
                return invoke((View) obj);
            case 4:
                Object tag2 = ((View) obj).getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof ViewModelStoreOwner) {
                    return (ViewModelStoreOwner) tag2;
                }
                return null;
            case 5:
                return invoke((View) obj);
            case 6:
                Object tag3 = ((View) obj).getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag3 instanceof SavedStateRegistryOwner) {
                    return (SavedStateRegistryOwner) tag3;
                }
                return null;
            case 7:
                Logger$log$builder$1 logger$log$builder$1 = (Logger$log$builder$1) obj;
                logger$log$builder$1.value(Integer.valueOf(Binder.getCallingPid()), "pid");
                logger$log$builder$1.value(Integer.valueOf(Binder.getCallingUid()), "uid");
                return unit;
            case 8:
                return unit;
            case 9:
                return unit;
            case 10:
                JsonBuilder jsonBuilder = (JsonBuilder) obj;
                jsonBuilder.ignoreUnknownKeys = true;
                jsonBuilder.encodeDefaults = true;
                return unit;
            case 11:
                return unit;
            case 12:
            case 13:
                return null;
            case 14:
                return invoke((Events.Event) obj);
            case 15:
                return invoke((Providers$Provider) obj);
            case 16:
                return invoke((Providers$Provider) obj);
            case 17:
                return invoke((Providers$Provider) obj);
            case 18:
                return invoke((Events.Event) obj);
            case 19:
                return invoke((Events.Event) obj);
            case 20:
                return invoke((Events.Event) obj);
            case 21:
                return invoke((Events.Event) obj);
            case 22:
                return null;
            case 23:
                return invoke((Events.Event) obj);
            case 24:
                return invoke((Events.Event) obj);
            case 25:
                return null;
            case 26:
                return invoke((String) obj);
            case 27:
                return invoke((String) obj);
            case 28:
                return invoke((String) obj);
            default:
                return invoke((String) obj);
        }
    }
}
