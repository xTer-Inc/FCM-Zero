package androidx.lifecycle;

import defpackage.A2;
import defpackage.C1330y2;
import defpackage.C9;
import defpackage.EnumC1153u9;
import defpackage.InterfaceC1383z9;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements InterfaceC1383z9 {
    public final Object a;
    public final C1330y2 b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.b = A2.c.b(obj.getClass());
    }

    @Override // defpackage.InterfaceC1383z9
    public final void c(C9 c9, EnumC1153u9 enumC1153u9) {
        HashMap map = this.b.a;
        List list = (List) map.get(enumC1153u9);
        Object obj = this.a;
        C1330y2.a(list, c9, enumC1153u9, obj);
        C1330y2.a((List) map.get(EnumC1153u9.ON_ANY), c9, enumC1153u9, obj);
    }
}
