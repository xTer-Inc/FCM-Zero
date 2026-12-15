package com.hh1059.hhtool;

import android.app.job.JobParameters;
import android.app.job.JobService;
import defpackage.AbstractC1246wA;
import defpackage.C0916p1;
import defpackage.X8;

/* JADX INFO: loaded from: classes.dex */
public final class GuardJob extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        X8.e(jobParameters, "params");
        AbstractC1246wA.a(false, null, new C0916p1((Object) getApplicationContext(), (Object) this, (Object) jobParameters, 1), 31);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        X8.e(jobParameters, "params");
        return false;
    }
}
