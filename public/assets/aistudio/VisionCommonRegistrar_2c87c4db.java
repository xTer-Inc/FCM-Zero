package com.google.mlkit.vision.common.internal;

import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0478fc;
import defpackage.C0524gc;
import defpackage.C1254wI;
import defpackage.DI;
import defpackage.R3;
import defpackage.T2;
import defpackage.U2;
import defpackage.UE;
import defpackage.VF;
import defpackage.W2;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VisionCommonRegistrar implements W2 {
    @Override // defpackage.W2
    public final List a() {
        T2 t2A = U2.a(C0524gc.class);
        t2A.a(new R3(2, 0, AbstractC0478fc.class));
        t2A.e = DI.d;
        Object[] objArr = {t2A.b()};
        for (int i = 0; i < 1; i++) {
            UE ue = VF.b;
            if (objArr[i] == null) {
                throw new NullPointerException(AbstractC0023Cf.d(i, "at index "));
            }
        }
        UE ue2 = VF.b;
        return new C1254wI(objArr, 1);
    }
}
