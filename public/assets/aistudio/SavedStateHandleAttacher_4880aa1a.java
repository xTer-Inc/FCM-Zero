package androidx.lifecycle;

import defpackage.C9;
import defpackage.EnumC1153u9;
import defpackage.InterfaceC1383z9;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleAttacher implements InterfaceC1383z9 {
    @Override // defpackage.InterfaceC1383z9
    public final void c(C9 c9, EnumC1153u9 enumC1153u9) {
        if (enumC1153u9 == EnumC1153u9.ON_CREATE) {
            c9.a().e(this);
            throw null;
        }
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC1153u9).toString());
    }
}
