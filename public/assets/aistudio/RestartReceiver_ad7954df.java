package com.hh1059.hhtool;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0422eB;
import defpackage.AbstractC0755lf;
import defpackage.AbstractC1246wA;
import defpackage.C0026Ci;
import defpackage.C0363cy;
import defpackage.C0892oe;
import defpackage.DI;
import defpackage.Qt;
import defpackage.Wt;
import defpackage.X8;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class RestartReceiver extends BroadcastReceiver {
    public static final Set a = AbstractC0755lf.e("bar", "block", "xa");
    public static final long[] b = {2000, 4000, 7000};
    public static final long[] c = {700, 2000, 5000};

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i = 1;
        X8.e(context, "c");
        X8.e(intent, "intent");
        Context applicationContext = context.getApplicationContext();
        int i2 = 0;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("granter", 0);
        String stringExtra = intent.getStringExtra("which");
        int intExtra = intent.getIntExtra("attempt", 0);
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -905826493:
                    if (stringExtra.equals("server")) {
                        AbstractC1246wA.a(false, null, new C0892oe(applicationContext, goAsync(), i2), 31);
                        break;
                    }
                    break;
                case -793354525:
                    if (stringExtra.equals("apphide") && applicationContext.getSharedPreferences("granter", 0).getBoolean("apphide_on", false)) {
                        int i3 = AppHideWatchService.j;
                        Qt.a(applicationContext);
                    }
                    break;
                case 3817:
                    if (stringExtra.equals("xa")) {
                        C0026Ci c0026Ci = C0026Ci.a;
                        if (C0026Ci.g(applicationContext)) {
                            if (intExtra == 9) {
                                C0363cy.o(applicationContext);
                            }
                            boolean z = XaLogService.a;
                            if (!XaLogService.a) {
                                if (!C0026Ci.f(applicationContext)) {
                                    AbstractC1246wA.a(false, null, new C0892oe(applicationContext, goAsync(), i), 31);
                                } else {
                                    c0026Ci.q(applicationContext, intExtra == 9 ? "canh sống: dịch vụ đọc log đã chết, bật lại" : AbstractC0023Cf.e("báo thức khởi động lại (lần ", intExtra + 1, "): bật lại dịch vụ đọc log"));
                                    AbstractC0422eB.a(applicationContext);
                                }
                            }
                        }
                        break;
                    }
                    break;
                case 97299:
                    if (stringExtra.equals("bar")) {
                        BarService barService = BarService.o;
                        X8.b(sharedPreferences);
                        if (Wt.e(sharedPreferences)) {
                            if (intExtra == 9) {
                                C0363cy.l(applicationContext);
                            }
                            if (!Wt.a(applicationContext)) {
                                Wt.c(applicationContext);
                            }
                        }
                        break;
                    }
                    break;
                case 93832333:
                    if (stringExtra.equals("block")) {
                        List list = BlockService.b;
                        if (DI.h(applicationContext)) {
                            if (intExtra == 9) {
                                C0363cy.m(applicationContext);
                                if (!DI.i(applicationContext)) {
                                    DI.r(applicationContext);
                                }
                            } else if (intExtra != 3) {
                                if (!DI.i(applicationContext)) {
                                    DI.r(applicationContext);
                                } else {
                                    C0363cy.c(applicationContext);
                                }
                            } else if (!DI.i(applicationContext)) {
                                DI.n(applicationContext, "Không bật lại được dịch vụ sau 3 lần thử");
                                DI.o(applicationContext, 0L);
                            }
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
