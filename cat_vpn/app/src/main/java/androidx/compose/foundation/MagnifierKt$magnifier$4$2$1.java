package androidx.compose.foundation;

import android.content.res.Configuration;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.startup.StartupException;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.main.settings.Category;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class MagnifierKt$magnifier$4$2$1 extends Lambda implements Function1 {
    public final /* synthetic */ MutableState $anchorPositionInRoot$delegate;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MagnifierKt$magnifier$4$2$1(MutableState mutableState, int i) {
        super(1);
        this.$r8$classId = i;
        this.$anchorPositionInRoot$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        MutableState mutableState = this.$anchorPositionInRoot$delegate;
        switch (i) {
            case 0:
                mutableState.setValue(new Offset(((LayoutCoordinates) obj).mo337localToRootMKHz9U(Offset.Zero)));
                return unit;
            case 1:
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalConfiguration;
                mutableState.setValue((Configuration) obj);
                return unit;
            case 2:
                invoke((String) obj);
                return unit;
            case 3:
                mutableState.setValue((Profiles.Profile) obj);
                return unit;
            case 4:
                int iOrdinal = ((FocusStateImpl) ((FocusState) obj)).ordinal();
                boolean z = true;
                if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new StartupException();
                    }
                    z = false;
                }
                mutableState.setValue(Boolean.valueOf(z));
                return unit;
            case 5:
                mutableState.setValue(Boolean.valueOf(((Boolean) obj).booleanValue()));
                return unit;
            case 6:
                invoke((String) obj);
                return unit;
            case 7:
                invoke((String) obj);
                return unit;
            case 8:
                invoke((String) obj);
                return unit;
            case 9:
                invoke((String) obj);
                return unit;
            case 10:
                Category category = (Category) obj;
                switch (i) {
                    case 10:
                        mutableState.setValue(category);
                        return unit;
                    default:
                        mutableState.setValue(category);
                        return unit;
                }
            case 11:
                Category category2 = (Category) obj;
                switch (i) {
                    case 10:
                        mutableState.setValue(category2);
                        return unit;
                    default:
                        mutableState.setValue(category2);
                        return unit;
                }
            case 12:
                invoke((String) obj);
                return unit;
            default:
                invoke((String) obj);
                return unit;
        }
    }

    public final void invoke(String str) {
        int i = this.$r8$classId;
        MutableState mutableState = this.$anchorPositionInRoot$delegate;
        switch (i) {
            case 2:
                mutableState.setValue(str);
                break;
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            default:
                mutableState.setValue(str);
                break;
            case 6:
                mutableState.setValue(str);
                break;
            case 7:
                mutableState.setValue(str);
                break;
            case 8:
                mutableState.setValue(str);
                break;
            case 9:
                mutableState.setValue(str);
                break;
            case 12:
                mutableState.setValue(str);
                break;
        }
    }
}
