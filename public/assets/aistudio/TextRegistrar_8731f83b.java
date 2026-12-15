package com.google.mlkit.vision.text.internal;

import defpackage.AbstractC0023Cf;
import defpackage.B5;
import defpackage.C0189Vb;
import defpackage.C0692k7;
import defpackage.C1389zF;
import defpackage.DI;
import defpackage.Nt;
import defpackage.R3;
import defpackage.Rt;
import defpackage.T2;
import defpackage.U2;
import defpackage.W2;
import defpackage.XF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TextRegistrar implements W2 {
    @Override // defpackage.W2
    public final List a() {
        T2 t2A = U2.a(XF.class);
        t2A.a(new R3(1, 0, C0189Vb.class));
        t2A.e = new DI(10);
        U2 u2B = t2A.b();
        T2 t2A2 = U2.a(C1389zF.class);
        t2A2.a(new R3(1, 0, XF.class));
        t2A2.a(new R3(1, 0, B5.class));
        t2A2.e = new C0692k7(11);
        Object[] objArr = {u2B, t2A2.b()};
        for (int i = 0; i < 2; i++) {
            Nt nt = Rt.e;
            if (objArr[i] == null) {
                throw new NullPointerException(AbstractC0023Cf.d(i, "at index "));
            }
        }
        return Rt.k(objArr, 2);
    }
}
