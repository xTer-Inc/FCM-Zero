package androidx.lifecycle;

import defpackage.C9;
import defpackage.EnumC1153u9;
import defpackage.InterfaceC1383z9;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements InterfaceC1383z9 {
    public boolean a;

    @Override // defpackage.InterfaceC1383z9
    public final void c(C9 c9, EnumC1153u9 enumC1153u9) {
        if (enumC1153u9 == EnumC1153u9.ON_DESTROY) {
            this.a = false;
            c9.a().e(this);
        }
    }
}
