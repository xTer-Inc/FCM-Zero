package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.a;
import defpackage.AbstractC0278b3;
import defpackage.C0326c6;
import defpackage.C0550h1;
import defpackage.C9;
import defpackage.K3;
import defpackage.P8;
import defpackage.RunnableC1052s0;
import defpackage.S4;
import defpackage.V4;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements P8 {
    @Override // defpackage.P8
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.P8
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object objF;
        C0326c6 c0326c6 = new C0326c6(new V4(context, 0));
        c0326c6.b = 1;
        if (S4.j == null) {
            synchronized (S4.i) {
                try {
                    if (S4.j == null) {
                        S4.j = new S4(c0326c6);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0550h1 c0550h1L = C0550h1.l(context);
        c0550h1L.getClass();
        synchronized (C0550h1.f) {
            try {
                objF = ((HashMap) c0550h1L.b).get(ProcessLifecycleInitializer.class);
                if (objF == null) {
                    objF = c0550h1L.f(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        final a aVarA = ((C9) objF).a();
        aVarA.a(new K3() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // defpackage.K3
            public final void a() {
                EmojiCompatInitializer.this.getClass();
                (Build.VERSION.SDK_INT >= 28 ? AbstractC0278b3.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC1052s0(1), 500L);
                aVarA.e(this);
            }
        });
    }
}
