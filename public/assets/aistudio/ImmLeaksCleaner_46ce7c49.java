package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import defpackage.C9;
import defpackage.EnumC1153u9;
import defpackage.InterfaceC1383z9;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements InterfaceC1383z9 {
    public static int a;

    @Override // defpackage.InterfaceC1383z9
    public final void c(C9 c9, EnumC1153u9 enumC1153u9) {
        if (enumC1153u9 != EnumC1153u9.ON_DESTROY) {
            return;
        }
        if (a == 0) {
            try {
                a = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                a = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (a == 1) {
            throw null;
        }
    }
}
