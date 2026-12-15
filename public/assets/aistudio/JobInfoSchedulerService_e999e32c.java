package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.AbstractC0707kd;
import defpackage.C0043Eh;
import defpackage.C0575hh;
import defpackage.EnumC0661jd;
import defpackage.N1;
import defpackage.RunnableC0034Dh;
import defpackage.Z;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        C0575hh.b(getApplicationContext());
        if (string == null) {
            throw new NullPointerException("Null backendName");
        }
        EnumC0661jd enumC0661jdB = AbstractC0707kd.b(i);
        byte[] bArrDecode = string2 != null ? Base64.decode(string2, 0) : null;
        C0043Eh c0043Eh = C0575hh.a().d;
        N1 n1 = new N1(string, bArrDecode, enumC0661jdB);
        Z z = new Z(this, jobParameters, 4, false);
        c0043Eh.getClass();
        c0043Eh.e.execute(new RunnableC0034Dh(c0043Eh, n1, i2, z));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
