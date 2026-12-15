package androidx.lifecycle;

import defpackage.C9;
import defpackage.EnumC1153u9;
import defpackage.InterfaceC1383z9;
import defpackage.K3;
import defpackage.L3;
import io.github.muntashirakon.adb.LocalServices;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements InterfaceC1383z9 {
    public final K3 a;
    public final InterfaceC1383z9 b;

    public DefaultLifecycleObserverAdapter(K3 k3, InterfaceC1383z9 interfaceC1383z9) {
        this.a = k3;
        this.b = interfaceC1383z9;
    }

    @Override // defpackage.InterfaceC1383z9
    public final void c(C9 c9, EnumC1153u9 enumC1153u9) {
        int i = L3.a[enumC1153u9.ordinal()];
        K3 k3 = this.a;
        switch (i) {
            case 1:
                k3.getClass();
                break;
            case 2:
                k3.getClass();
                break;
            case 3:
                k3.a();
                break;
            case LocalServices.TCP_CONNECT /* 4 */:
                k3.getClass();
                break;
            case 5:
                k3.getClass();
                break;
            case LocalServices.LOCAL_UNIX_SOCKET_RESERVED /* 6 */:
                k3.getClass();
                break;
            case LocalServices.LOCAL_UNIX_SOCKET_ABSTRACT /* 7 */:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC1383z9 interfaceC1383z9 = this.b;
        if (interfaceC1383z9 != null) {
            interfaceC1383z9.c(c9, enumC1153u9);
        }
    }
}
