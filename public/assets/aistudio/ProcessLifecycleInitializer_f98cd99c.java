package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.AbstractC1337y9;
import defpackage.C0550h1;
import defpackage.C0690k5;
import defpackage.C0845nd;
import defpackage.C0891od;
import defpackage.C1291x9;
import defpackage.EnumC1153u9;
import defpackage.P8;
import defpackage.X8;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements P8 {
    @Override // defpackage.P8
    public final List a() {
        return C0690k5.a;
    }

    @Override // defpackage.P8
    public final Object b(Context context) {
        X8.e(context, "context");
        C0550h1 c0550h1L = C0550h1.l(context);
        X8.d(c0550h1L, "getInstance(context)");
        if (!((HashSet) c0550h1L.c).contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!AbstractC1337y9.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            X8.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C1291x9());
        }
        C0891od c0891od = C0891od.i;
        c0891od.getClass();
        c0891od.e = new Handler();
        c0891od.f.d(EnumC1153u9.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        X8.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C0845nd(c0891od));
        return c0891od;
    }
}
