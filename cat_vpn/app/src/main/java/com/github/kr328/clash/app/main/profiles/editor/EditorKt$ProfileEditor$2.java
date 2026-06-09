package com.github.kr328.clash.app.main.profiles.editor;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class EditorKt$ProfileEditor$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Function0 $onCloseRequest;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ UUID $sessionId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorKt$ProfileEditor$2(Function0 function0, int i, UUID uuid) {
        super(2);
        this.$onCloseRequest = function0;
        this.$$dirty = i;
        this.$sessionId = uuid;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorKt$ProfileEditor$2(Function0 function0, UUID uuid, int i) {
        super(2);
        this.$onCloseRequest = function0;
        this.$sessionId = uuid;
        this.$$dirty = i;
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.profiles.editor.EditorKt$ProfileEditor$2$5, reason: invalid class name */
    public final class AnonymousClass5 extends Lambda implements Function2 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ String $title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass5(String str, int i) {
            super(2);
            this.$r8$classId = i;
            this.$title = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 1:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                default:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
            }
            return unit;
        }

        public final void invoke(Composer composer, int i) {
            switch (this.$r8$classId) {
                case 0:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    TextKt.m161TextfLXpl1I(this.$title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
                case 1:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        }
                    }
                    String str = this.$title;
                    if (str == null) {
                        str = "";
                    }
                    TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                        }
                    }
                    TextKt.m161TextfLXpl1I(this.$title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0309  */
    /* JADX WARN: Type inference failed for: r0v24, types: [com.github.kr328.clash.app.main.profiles.editor.EditorKt$ProfileEditor$2$7, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instruction units count: 924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.profiles.editor.EditorKt$ProfileEditor$2.invoke(androidx.compose.runtime.Composer, int):void");
    }
}
