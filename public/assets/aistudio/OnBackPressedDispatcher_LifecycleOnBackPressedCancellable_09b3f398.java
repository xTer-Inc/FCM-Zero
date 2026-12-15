package androidx.activity;

import defpackage.C9;
import defpackage.EnumC1153u9;
import defpackage.InterfaceC1383z9;

/* JADX INFO: loaded from: classes.dex */
class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements InterfaceC1383z9 {
    @Override // defpackage.InterfaceC1383z9
    public final void c(C9 c9, EnumC1153u9 enumC1153u9) {
        if (enumC1153u9 == EnumC1153u9.ON_START) {
            throw null;
        }
        if (enumC1153u9 != EnumC1153u9.ON_STOP && enumC1153u9 == EnumC1153u9.ON_DESTROY) {
            throw null;
        }
    }
}
