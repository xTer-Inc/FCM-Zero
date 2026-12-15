package com.google.mlkit.common.internal;

import defpackage.B2;
import defpackage.B5;
import defpackage.C0156Rd;
import defpackage.C0165Sd;
import defpackage.C0189Vb;
import defpackage.C0205Xb;
import defpackage.C0213Yb;
import defpackage.C0363cy;
import defpackage.C0524gc;
import defpackage.C0692k7;
import defpackage.C0801mf;
import defpackage.DI;
import defpackage.F2;
import defpackage.Hs;
import defpackage.IB;
import defpackage.OE;
import defpackage.Os;
import defpackage.R3;
import defpackage.T2;
import defpackage.U2;
import defpackage.W2;
import defpackage.Ys;
import defpackage.ZH;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CommonComponentRegistrar implements W2 {
    @Override // defpackage.W2
    public final List a() {
        U2 u2 = C0801mf.b;
        T2 t2A = U2.a(C0213Yb.class);
        t2A.a(new R3(1, 0, C0189Vb.class));
        t2A.e = new C0524gc(8);
        U2 u2B = t2A.b();
        T2 t2A2 = U2.a(C0205Xb.class);
        t2A2.e = new OE(8);
        U2 u2B2 = t2A2.b();
        T2 t2A3 = U2.a(C0165Sd.class);
        t2A3.a(new R3(2, 0, C0156Rd.class));
        t2A3.e = new ZH(8);
        U2 u2B3 = t2A3.b();
        T2 t2A4 = U2.a(B5.class);
        t2A4.a(new R3(1, 1, C0205Xb.class));
        t2A4.e = new F2();
        U2 u2B4 = t2A4.b();
        T2 t2A5 = U2.a(B2.class);
        t2A5.e = new C0524gc(9);
        U2 u2B5 = t2A5.b();
        T2 t2A6 = U2.a(F2.class);
        t2A6.a(new R3(1, 0, B2.class));
        t2A6.e = new OE(9);
        U2 u2B6 = t2A6.b();
        T2 t2A7 = U2.a(C0363cy.class);
        t2A7.a(new R3(1, 0, C0189Vb.class));
        t2A7.e = new DI(9);
        U2 u2B7 = t2A7.b();
        T2 t2A8 = U2.a(C0156Rd.class);
        t2A8.a = 1;
        t2A8.a(new R3(1, 1, C0363cy.class));
        t2A8.e = new C0692k7(10);
        U2 u2B8 = t2A8.b();
        Hs hs = Os.e;
        Object[] objArr = {u2, u2B, u2B2, u2B3, u2B4, u2B5, u2B6, u2B7, u2B8};
        IB.a(objArr, 9);
        return new Ys(objArr, 9);
    }
}
