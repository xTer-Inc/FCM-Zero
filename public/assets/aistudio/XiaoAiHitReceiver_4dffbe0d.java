package com.hh1059.hhtool;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC1246wA;
import defpackage.C0026Ci;
import defpackage.C0892oe;
import defpackage.X8;

/* JADX INFO: loaded from: classes.dex */
public final class XiaoAiHitReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        X8.e(context, "c");
        X8.e(intent, "i");
        if (X8.a(intent.getAction(), "com.hh1059.hhtool.XA_HIT")) {
            String stringExtra = intent.getStringExtra("k");
            C0026Ci c0026Ci = C0026Ci.a;
            if (X8.a(stringExtra, C0026Ci.p(context))) {
                AbstractC1246wA.a(false, null, new C0892oe(context.getApplicationContext(), goAsync(), 2), 31);
            }
        }
    }
}
