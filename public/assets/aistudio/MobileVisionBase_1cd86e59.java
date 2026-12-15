package com.google.mlkit.vision.common.internal;

import defpackage.AbstractC0430ea;
import defpackage.AbstractC0664jg;
import defpackage.At;
import defpackage.B9;
import defpackage.C0121Ne;
import defpackage.C0455ez;
import defpackage.C0619ig;
import defpackage.C1259we;
import defpackage.C1282x0;
import defpackage.EnumC1153u9;
import defpackage.InterfaceC0101Lc;
import defpackage.QI;
import defpackage.Z;
import defpackage.ZH;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, B9 {
    public static final C1282x0 e = new C1282x0("MobileVisionBase", 6);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AbstractC0430ea b;
    public final C1259we c;
    public final Executor d;

    public MobileVisionBase(AbstractC0430ea abstractC0430ea, Executor executor) {
        this.b = abstractC0430ea;
        C1259we c1259we = new C1259we(6);
        this.c = c1259we;
        this.d = executor;
        ((AtomicInteger) abstractC0430ea.b).incrementAndGet();
        QI qiA = abstractC0430ea.a(executor, At.a, (C1259we) c1259we.a);
        ZH zh = ZH.d;
        qiA.getClass();
        qiA.b.a(new C0455ez(AbstractC0664jg.a, zh));
        qiA.j();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @InterfaceC0101Lc(EnumC1153u9.ON_DESTROY)
    public synchronized void close() {
        if (this.a.getAndSet(true)) {
            return;
        }
        this.c.h();
        AbstractC0430ea abstractC0430ea = this.b;
        Executor executor = this.d;
        if (((AtomicInteger) abstractC0430ea.b).get() <= 0) {
            throw new IllegalStateException();
        }
        ((C0121Ne) abstractC0430ea.a).e(executor, new Z(abstractC0430ea, new C0619ig(), 14, false));
    }
}
