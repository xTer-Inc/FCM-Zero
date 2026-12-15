package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.AbstractC0707kd;
import defpackage.C0043Eh;
import defpackage.C0575hh;
import defpackage.EnumC0661jd;
import defpackage.N1;
import defpackage.RunnableC0034Dh;
import defpackage.RunnableC1052s0;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        C0575hh.b(context);
        if (queryParameter == null) {
            throw new NullPointerException("Null backendName");
        }
        EnumC0661jd enumC0661jdB = AbstractC0707kd.b(iIntValue);
        byte[] bArrDecode = queryParameter2 != null ? Base64.decode(queryParameter2, 0) : null;
        C0043Eh c0043Eh = C0575hh.a().d;
        N1 n1 = new N1(queryParameter, bArrDecode, enumC0661jdB);
        RunnableC1052s0 runnableC1052s0 = RunnableC1052s0.b;
        c0043Eh.getClass();
        c0043Eh.e.execute(new RunnableC0034Dh(c0043Eh, n1, i, runnableC1052s0));
    }
}
