package com.hh1059.hhtool;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC0422eB;
import defpackage.C0026Ci;
import defpackage.X8;

/* JADX INFO: loaded from: classes.dex */
public final class XaBootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        X8.e(context, "c");
        X8.e(intent, "i");
        if (X8.a(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
            try {
                C0026Ci c0026Ci = C0026Ci.a;
                if (C0026Ci.g(context) && C0026Ci.f(context)) {
                    boolean z = XaLogService.a;
                    Context applicationContext = context.getApplicationContext();
                    X8.d(applicationContext, "getApplicationContext(...)");
                    AbstractC0422eB.a(applicationContext);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
