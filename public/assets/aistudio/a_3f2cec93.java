package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import defpackage.AF;
import defpackage.AbstractC0044Ei;
import defpackage.AbstractC1280wz;
import defpackage.BinderC0451ev;
import defpackage.Bt;
import defpackage.C0107Li;
import defpackage.C0165Sd;
import defpackage.C0272ay;
import defpackage.C0287bC;
import defpackage.C0369d3;
import defpackage.C0418e7;
import defpackage.C0464f7;
import defpackage.C0470fD;
import defpackage.C1172uj;
import defpackage.C1259we;
import defpackage.Cs;
import defpackage.DH;
import defpackage.E5;
import defpackage.F1;
import defpackage.H8;
import defpackage.InterfaceC0368d2;
import defpackage.InterfaceC0510g7;
import defpackage.InterfaceC0556h7;
import defpackage.InterfaceC1236w0;
import defpackage.Ks;
import defpackage.RunnableC1006r0;
import defpackage.ServiceConnectionC0316bw;
import defpackage.Xw;
import defpackage.Y6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements InterfaceC1236w0 {
    public static final E5[] y = new E5[0];
    public volatile String a;
    public C0470fD b;
    public final Context c;
    public final DH d;
    public final Bt e;
    public final Object f;
    public final Object g;
    public Ks h;
    public InterfaceC0368d2 i;
    public IInterface j;
    public final ArrayList k;
    public ServiceConnectionC0316bw l;
    public int m;
    public final C1259we n;
    public final C0165Sd o;
    public final int p;
    public final String q;
    public volatile String r;
    public C0369d3 s;
    public boolean t;
    public volatile C0287bC u;
    public final AtomicInteger v;
    public final Set w;
    public final Account x;

    public a(Context context, Looper looper, int i, F1 f1, InterfaceC0510g7 interfaceC0510g7, InterfaceC0556h7 interfaceC0556h7) {
        synchronized (DH.h) {
            try {
                if (DH.i == null) {
                    DH.i = new DH(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        DH dh = DH.i;
        Object obj = C0418e7.c;
        AbstractC1280wz.d(interfaceC0510g7);
        AbstractC1280wz.d(interfaceC0556h7);
        C1259we c1259we = new C1259we(interfaceC0510g7);
        C0165Sd c0165Sd = new C0165Sd(17, interfaceC0556h7);
        String str = (String) f1.f;
        this.a = null;
        this.f = new Object();
        this.g = new Object();
        this.k = new ArrayList();
        this.m = 1;
        this.s = null;
        this.t = false;
        this.u = null;
        this.v = new AtomicInteger(0);
        AbstractC1280wz.e(context, "Context must not be null");
        this.c = context;
        AbstractC1280wz.e(looper, "Looper must not be null");
        AbstractC1280wz.e(dh, "Supervisor must not be null");
        this.d = dh;
        this.e = new Bt(this, looper);
        this.p = i;
        this.n = c1259we;
        this.o = c0165Sd;
        this.q = str;
        this.x = (Account) f1.c;
        Set set = (Set) f1.e;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.w = set;
    }

    public static /* bridge */ /* synthetic */ boolean u(a aVar, int i, int i2, IInterface iInterface) {
        synchronized (aVar.f) {
            try {
                if (aVar.m != i) {
                    return false;
                }
                aVar.v(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC1236w0
    public final boolean a() {
        boolean z;
        synchronized (this.f) {
            int i = this.m;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.InterfaceC1236w0
    public final E5[] b() {
        C0287bC c0287bC = this.u;
        if (c0287bC == null) {
            return null;
        }
        return c0287bC.b;
    }

    @Override // defpackage.InterfaceC1236w0
    public final boolean c() {
        boolean z;
        synchronized (this.f) {
            z = this.m == 4;
        }
        return z;
    }

    @Override // defpackage.InterfaceC1236w0
    public final void d() {
        this.v.incrementAndGet();
        synchronized (this.k) {
            try {
                int size = this.k.size();
                for (int i = 0; i < size; i++) {
                    Cs cs = (Cs) this.k.get(i);
                    synchronized (cs) {
                        cs.a = null;
                    }
                }
                this.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.g) {
            this.h = null;
        }
        v(1, null);
    }

    @Override // defpackage.InterfaceC1236w0
    public final void e(String str) {
        this.a = str;
        d();
    }

    @Override // defpackage.InterfaceC1236w0
    public final void f() {
        if (!c() || this.b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // defpackage.InterfaceC1236w0
    public boolean g() {
        return false;
    }

    @Override // defpackage.InterfaceC1236w0
    public final void h(InterfaceC0368d2 interfaceC0368d2) {
        this.i = interfaceC0368d2;
        v(2, null);
    }

    @Override // defpackage.InterfaceC1236w0
    public final String i() {
        return this.a;
    }

    @Override // defpackage.InterfaceC1236w0
    public final Set j() {
        return g() ? this.w : Collections.emptySet();
    }

    @Override // defpackage.InterfaceC1236w0
    public final void l(C0165Sd c0165Sd) {
        ((C0107Li) c0165Sd.b).m.m.post(new RunnableC1006r0(15, c0165Sd));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC1236w0
    public final void m(H8 h8, Set set) {
        Bundle bundleP = p();
        String str = this.r;
        int i = C0464f7.a;
        Scope[] scopeArr = Y6.o;
        Bundle bundle = new Bundle();
        int i2 = this.p;
        E5[] e5Arr = Y6.p;
        Y6 y6 = new Y6(6, i2, i, null, null, scopeArr, bundle, null, e5Arr, e5Arr, true, 0, false, str);
        y6.d = this.c.getPackageName();
        y6.g = bundleP;
        if (set != null) {
            y6.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (g()) {
            Account account = this.x;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            y6.h = account;
            if (h8 != 0) {
                y6.e = ((AbstractC0044Ei) h8).b;
            }
        }
        y6.i = y;
        y6.j = o();
        if (this instanceof C1172uj) {
            y6.m = true;
        }
        try {
            synchronized (this.g) {
                try {
                    Ks ks = this.h;
                    if (ks != null) {
                        ks.a(new BinderC0451ev(this, this.v.get()), y6);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i3 = this.v.get();
            Bt bt = this.e;
            bt.sendMessage(bt.obtainMessage(6, i3, 3));
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i4 = this.v.get();
            Xw xw = new Xw(this, 8, null, null);
            Bt bt2 = this.e;
            bt2.sendMessage(bt2.obtainMessage(1, i4, -1, xw));
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i5 = this.v.get();
            Xw xw2 = new Xw(this, 8, null, null);
            Bt bt3 = this.e;
            bt3.sendMessage(bt3.obtainMessage(1, i5, -1, xw2));
        }
    }

    public abstract IInterface n(IBinder iBinder);

    public E5[] o() {
        return y;
    }

    public Bundle p() {
        return new Bundle();
    }

    public final IInterface q() {
        IInterface iInterface;
        synchronized (this.f) {
            try {
                if (this.m == 5) {
                    throw new DeadObjectException();
                }
                if (!c()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.j;
                AbstractC1280wz.e(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String r();

    public abstract String s();

    public boolean t() {
        return k() >= 211700000;
    }

    public final void v(int i, IInterface iInterface) {
        C0470fD c0470fD;
        if ((i == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f) {
            try {
                this.m = i;
                this.j = iInterface;
                if (i == 1) {
                    ServiceConnectionC0316bw serviceConnectionC0316bw = this.l;
                    if (serviceConnectionC0316bw != null) {
                        DH dh = this.d;
                        String str = (String) this.b.b;
                        AbstractC1280wz.d(str);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        dh.a(str, serviceConnectionC0316bw, this.b.a);
                        this.l = null;
                    }
                } else if (i == 2 || i == 3) {
                    ServiceConnectionC0316bw serviceConnectionC0316bw2 = this.l;
                    if (serviceConnectionC0316bw2 != null && (c0470fD = this.b) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) c0470fD.b) + " on com.google.android.gms");
                        DH dh2 = this.d;
                        String str2 = (String) this.b.b;
                        AbstractC1280wz.d(str2);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        dh2.a(str2, serviceConnectionC0316bw2, this.b.a);
                        this.v.incrementAndGet();
                    }
                    ServiceConnectionC0316bw serviceConnectionC0316bw3 = new ServiceConnectionC0316bw(this, this.v.get());
                    this.l = serviceConnectionC0316bw3;
                    String strS = s();
                    boolean zT = t();
                    this.b = new C0470fD(strS, zT);
                    if (zT && k() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.b.b)));
                    }
                    DH dh3 = this.d;
                    String str3 = (String) this.b.b;
                    AbstractC1280wz.d(str3);
                    this.b.getClass();
                    String name = this.q;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    if (!dh3.b(new AF(str3, this.b.a), serviceConnectionC0316bw3, name)) {
                        Log.w("GmsClient", "unable to connect to service: " + ((String) this.b.b) + " on com.google.android.gms");
                        int i2 = this.v.get();
                        C0272ay c0272ay = new C0272ay(this, 16);
                        Bt bt = this.e;
                        bt.sendMessage(bt.obtainMessage(7, i2, -1, c0272ay));
                    }
                } else if (i == 4) {
                    AbstractC1280wz.d(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
