package androidx.savedstate;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleController;
import androidx.lifecycle.SavedStateHandlesVM;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Recreator implements LifecycleEventObserver {
    public final SavedStateRegistryOwner owner;

    public final class SavedStateProvider implements SavedStateRegistry.SavedStateProvider {
        public final /* synthetic */ int $r8$classId;
        public final Object classes;

        public SavedStateProvider(SaveableStateRegistryImpl saveableStateRegistryImpl) {
            this.$r8$classId = 1;
            this.classes = saveableStateRegistryImpl;
        }

        @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
        public final Bundle saveState() {
            int i = this.$r8$classId;
            Object obj = this.classes;
            switch (i) {
                case 0:
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("classes_to_restore", new ArrayList<>((Set) obj));
                    return bundle;
                default:
                    Map mapPerformSave = ((SaveableStateRegistry) obj).performSave();
                    Bundle bundle2 = new Bundle();
                    for (Map.Entry entry : mapPerformSave.entrySet()) {
                        String str = (String) entry.getKey();
                        List list = (List) entry.getValue();
                        bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                    }
                    return bundle2;
            }
        }

        public SavedStateProvider(SavedStateRegistry savedStateRegistry) {
            this.$r8$classId = 0;
            this.classes = new LinkedHashSet();
            savedStateRegistry.registerSavedStateProvider("androidx.savedstate.Restarter", this);
        }
    }

    public Recreator(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.owner = savedStateRegistryOwner;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Object obj;
        boolean z;
        if (event != Lifecycle.Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
        Bundle bundleConsumeRestoredStateForKey = ((ComponentActivity) this.owner).mSavedStateRegistryController.savedStateRegistry.consumeRestoredStateForKey("androidx.savedstate.Restarter");
        if (bundleConsumeRestoredStateForKey == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleConsumeRestoredStateForKey.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.AutoRecreated.class);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        SavedStateRegistryOwner savedStateRegistryOwner = this.owner;
                        if (!(savedStateRegistryOwner instanceof ViewModelStoreOwner)) {
                            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                        }
                        ViewModelStore viewModelStore = ((ComponentActivity) ((ViewModelStoreOwner) savedStateRegistryOwner)).getViewModelStore();
                        ComponentActivity componentActivity = (ComponentActivity) savedStateRegistryOwner;
                        SavedStateRegistry savedStateRegistry = componentActivity.mSavedStateRegistryController.savedStateRegistry;
                        viewModelStore.getClass();
                        Iterator it = new HashSet(viewModelStore.map.keySet()).iterator();
                        while (it.hasNext()) {
                            SavedStateHandlesVM savedStateHandlesVM = (SavedStateHandlesVM) viewModelStore.map.get((String) it.next());
                            LifecycleRegistry lifecycleRegistry = componentActivity.mLifecycleRegistry;
                            HashMap map = savedStateHandlesVM.mBagOfTags;
                            if (map == null) {
                                obj = null;
                            } else {
                                synchronized (map) {
                                    obj = savedStateHandlesVM.mBagOfTags.get("androidx.lifecycle.savedstate.vm.tag");
                                }
                            }
                            SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                            if (savedStateHandleController != null && !(z = savedStateHandleController.isAttached)) {
                                if (!(!z)) {
                                    throw new IllegalStateException("Already attached to lifecycleOwner".toString());
                                }
                                savedStateHandleController.isAttached = true;
                                lifecycleRegistry.addObserver(savedStateHandleController);
                                throw null;
                            }
                        }
                        if (!new HashSet(viewModelStore.map.keySet()).isEmpty()) {
                            savedStateRegistry.runOnNextRecreation();
                        }
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to instantiate " + str, e);
                    }
                } catch (NoSuchMethodException e2) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                }
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException("Class " + str + " wasn't found", e3);
            }
        }
    }
}
