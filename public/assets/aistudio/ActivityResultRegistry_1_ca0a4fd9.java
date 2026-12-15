package androidx.activity.result;

import defpackage.C9;
import defpackage.EnumC1153u9;
import defpackage.InterfaceC1383z9;

/* JADX INFO: loaded from: classes.dex */
class ActivityResultRegistry$1 implements InterfaceC1383z9 {
    @Override // defpackage.InterfaceC1383z9
    public final void c(C9 c9, EnumC1153u9 enumC1153u9) {
        if (EnumC1153u9.ON_START.equals(enumC1153u9) || EnumC1153u9.ON_STOP.equals(enumC1153u9) || EnumC1153u9.ON_DESTROY.equals(enumC1153u9)) {
            throw null;
        }
    }
}
