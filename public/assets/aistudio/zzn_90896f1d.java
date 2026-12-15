package com.google.mlkit.vision.text.internal;

import com.google.mlkit.vision.common.internal.MobileVisionBase;
import defpackage.AI;
import defpackage.AbstractC0137Pc;
import defpackage.BH;
import defpackage.C0550h1;
import defpackage.C1077sg;
import defpackage.C1169ug;
import defpackage.C1259we;
import defpackage.D0;
import defpackage.E5;
import defpackage.EH;
import defpackage.EnumC0501fz;
import defpackage.FH;
import defpackage.H0;
import defpackage.InterfaceC1031rg;
import defpackage.InterfaceC1123tg;
import defpackage.QF;
import defpackage.RunnableC0963q2;
import defpackage.SF;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zzn extends MobileVisionBase implements InterfaceC1031rg {
    public final InterfaceC1123tg f;

    public zzn(C1169ug c1169ug, Executor executor, AI ai, InterfaceC1123tg interfaceC1123tg) {
        super(c1169ug, executor);
        this.f = interfaceC1123tg;
        D0 d0 = new D0();
        d0.c = ((C1077sg) interfaceC1123tg).a() ? QF.TYPE_THICK : QF.TYPE_THIN;
        C0550h1 c0550h1 = new C0550h1(15, false);
        C1259we c1259we = new C1259we();
        c1259we.a = EH.LATIN;
        c0550h1.d = new FH(c1259we);
        d0.d = new BH(c0550h1);
        EnumC0501fz.a.execute(new RunnableC0963q2(ai, new H0(d0, 1), SF.ON_DEVICE_TEXT_CREATE, ai.c()));
    }

    @Override // defpackage.InterfaceC0128Oc
    public final E5[] b() {
        return ((C1077sg) this.f).a() ? AbstractC0137Pc.a : new E5[]{AbstractC0137Pc.b};
    }
}
