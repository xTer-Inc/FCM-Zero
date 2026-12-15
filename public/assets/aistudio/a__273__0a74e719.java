package androidx.lifecycle;

import android.os.Looper;
import defpackage.AbstractC0023Cf;
import defpackage.B9;
import defpackage.C0049Fe;
import defpackage.C0058Ge;
import defpackage.C0067He;
import defpackage.C0640j1;
import defpackage.C1061s9;
import defpackage.C9;
import defpackage.D5;
import defpackage.D9;
import defpackage.E9;
import defpackage.EnumC1153u9;
import defpackage.EnumC1199v9;
import defpackage.InterfaceC1383z9;
import defpackage.K3;
import defpackage.W6;
import defpackage.X8;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final boolean a;
    public D5 b;
    public EnumC1199v9 c;
    public final WeakReference d;
    public int e;
    public boolean f;
    public boolean g;
    public final ArrayList h;

    public a(C9 c9) {
        X8.e(c9, "provider");
        new AtomicReference();
        this.a = true;
        this.b = new D5();
        this.c = EnumC1199v9.b;
        this.h = new ArrayList();
        this.d = new WeakReference(c9);
    }

    public final void a(B9 b9) {
        InterfaceC1383z9 reflectiveGenericLifecycleObserver;
        C9 c9;
        ArrayList arrayList = this.h;
        c("addObserver");
        EnumC1199v9 enumC1199v9 = this.c;
        EnumC1199v9 enumC1199v10 = EnumC1199v9.a;
        if (enumC1199v9 != enumC1199v10) {
            enumC1199v10 = EnumC1199v9.b;
        }
        D9 d9 = new D9();
        HashMap map = E9.a;
        boolean z = b9 instanceof InterfaceC1383z9;
        boolean z2 = b9 instanceof K3;
        if (z && z2) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((K3) b9, (InterfaceC1383z9) b9);
        } else if (z2) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((K3) b9, null);
        } else if (z) {
            reflectiveGenericLifecycleObserver = (InterfaceC1383z9) b9;
        } else {
            Class<?> cls = b9.getClass();
            if (E9.b(cls) == 2) {
                Object obj = E9.b.get(cls);
                X8.b(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    E9.a((Constructor) list.get(0), b9);
                    throw null;
                }
                int size = list.size();
                W6[] w6Arr = new W6[size];
                if (size > 0) {
                    E9.a((Constructor) list.get(0), b9);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(w6Arr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(b9);
            }
        }
        d9.b = reflectiveGenericLifecycleObserver;
        d9.a = enumC1199v10;
        if (((D9) this.b.d(b9, d9)) == null && (c9 = (C9) this.d.get()) != null) {
            boolean z3 = this.e != 0 || this.f;
            EnumC1199v9 enumC1199v9B = b(b9);
            this.e++;
            while (d9.a.compareTo(enumC1199v9B) < 0 && this.b.e.containsKey(b9)) {
                arrayList.add(d9.a);
                C1061s9 c1061s9 = EnumC1153u9.Companion;
                EnumC1199v9 enumC1199v11 = d9.a;
                c1061s9.getClass();
                EnumC1153u9 enumC1153u9A = C1061s9.a(enumC1199v11);
                if (enumC1153u9A == null) {
                    throw new IllegalStateException("no event up from " + d9.a);
                }
                d9.a(c9, enumC1153u9A);
                arrayList.remove(arrayList.size() - 1);
                enumC1199v9B = b(b9);
            }
            if (!z3) {
                f();
            }
            this.e--;
        }
    }

    public final EnumC1199v9 b(B9 b9) {
        D9 d9;
        HashMap map = this.b.e;
        C0058Ge c0058Ge = map.containsKey(b9) ? ((C0058Ge) map.get(b9)).d : null;
        EnumC1199v9 enumC1199v9 = (c0058Ge == null || (d9 = (D9) c0058Ge.b) == null) ? null : d9.a;
        ArrayList arrayList = this.h;
        EnumC1199v9 enumC1199v10 = arrayList.isEmpty() ^ true ? (EnumC1199v9) arrayList.get(arrayList.size() - 1) : null;
        EnumC1199v9 enumC1199v11 = this.c;
        X8.e(enumC1199v11, "state1");
        if (enumC1199v9 == null || enumC1199v9.compareTo(enumC1199v11) >= 0) {
            enumC1199v9 = enumC1199v11;
        }
        return (enumC1199v10 == null || enumC1199v10.compareTo(enumC1199v9) >= 0) ? enumC1199v9 : enumC1199v10;
    }

    public final void c(String str) {
        C0640j1 c0640j1;
        if (this.a) {
            if (C0640j1.b != null) {
                c0640j1 = C0640j1.b;
            } else {
                synchronized (C0640j1.class) {
                    try {
                        if (C0640j1.b == null) {
                            C0640j1.b = new C0640j1(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c0640j1 = C0640j1.b;
            }
            ((C0640j1) c0640j1.a).getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC0023Cf.x("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(EnumC1153u9 enumC1153u9) {
        X8.e(enumC1153u9, "event");
        c("handleLifecycleEvent");
        EnumC1199v9 enumC1199v9A = enumC1153u9.a();
        EnumC1199v9 enumC1199v9 = this.c;
        if (enumC1199v9 == enumC1199v9A) {
            return;
        }
        EnumC1199v9 enumC1199v10 = EnumC1199v9.b;
        EnumC1199v9 enumC1199v11 = EnumC1199v9.a;
        if (enumC1199v9 == enumC1199v10 && enumC1199v9A == enumC1199v11) {
            throw new IllegalStateException(("no event down from " + this.c + " in component " + this.d.get()).toString());
        }
        this.c = enumC1199v9A;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        f();
        this.f = false;
        if (this.c == enumC1199v11) {
            this.b = new D5();
        }
    }

    public final void e(B9 b9) {
        X8.e(b9, "observer");
        c("removeObserver");
        this.b.c(b9);
    }

    public final void f() {
        EnumC1153u9 enumC1153u9;
        C9 c9 = (C9) this.d.get();
        if (c9 == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            D5 d5 = this.b;
            if (d5.d != 0) {
                C0058Ge c0058Ge = d5.a;
                X8.b(c0058Ge);
                EnumC1199v9 enumC1199v9 = ((D9) c0058Ge.b).a;
                C0058Ge c0058Ge2 = this.b.b;
                X8.b(c0058Ge2);
                EnumC1199v9 enumC1199v10 = ((D9) c0058Ge2.b).a;
                if (enumC1199v9 == enumC1199v10 && this.c == enumC1199v10) {
                    break;
                }
                this.g = false;
                EnumC1199v9 enumC1199v11 = this.c;
                C0058Ge c0058Ge3 = this.b.a;
                X8.b(c0058Ge3);
                if (enumC1199v11.compareTo(((D9) c0058Ge3.b).a) < 0) {
                    D5 d6 = this.b;
                    C0049Fe c0049Fe = new C0049Fe(d6.b, d6.a, 1);
                    d6.c.put(c0049Fe, Boolean.FALSE);
                    while (c0049Fe.hasNext() && !this.g) {
                        Map.Entry entry = (Map.Entry) c0049Fe.next();
                        X8.d(entry, "next()");
                        B9 b9 = (B9) entry.getKey();
                        D9 d9 = (D9) entry.getValue();
                        while (d9.a.compareTo(this.c) > 0 && !this.g && this.b.e.containsKey(b9)) {
                            C1061s9 c1061s9 = EnumC1153u9.Companion;
                            EnumC1199v9 enumC1199v12 = d9.a;
                            c1061s9.getClass();
                            X8.e(enumC1199v12, "state");
                            int iOrdinal = enumC1199v12.ordinal();
                            if (iOrdinal == 2) {
                                enumC1153u9 = EnumC1153u9.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                enumC1153u9 = iOrdinal != 4 ? null : EnumC1153u9.ON_PAUSE;
                            } else {
                                enumC1153u9 = EnumC1153u9.ON_STOP;
                            }
                            if (enumC1153u9 == null) {
                                throw new IllegalStateException("no event down from " + d9.a);
                            }
                            this.h.add(enumC1153u9.a());
                            d9.a(c9, enumC1153u9);
                            ArrayList arrayList = this.h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                C0058Ge c0058Ge4 = this.b.b;
                if (!this.g && c0058Ge4 != null && this.c.compareTo(((D9) c0058Ge4.b).a) > 0) {
                    D5 d7 = this.b;
                    d7.getClass();
                    C0067He c0067He = new C0067He(d7);
                    d7.c.put(c0067He, Boolean.FALSE);
                    while (c0067He.hasNext() && !this.g) {
                        Map.Entry entry2 = (Map.Entry) c0067He.next();
                        B9 b10 = (B9) entry2.getKey();
                        D9 d10 = (D9) entry2.getValue();
                        while (d10.a.compareTo(this.c) < 0 && !this.g && this.b.e.containsKey(b10)) {
                            this.h.add(d10.a);
                            C1061s9 c1061s10 = EnumC1153u9.Companion;
                            EnumC1199v9 enumC1199v13 = d10.a;
                            c1061s10.getClass();
                            EnumC1153u9 enumC1153u9A = C1061s9.a(enumC1199v13);
                            if (enumC1153u9A == null) {
                                throw new IllegalStateException("no event up from " + d10.a);
                            }
                            d10.a(c9, enumC1153u9A);
                            ArrayList arrayList2 = this.h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.g = false;
    }
}
