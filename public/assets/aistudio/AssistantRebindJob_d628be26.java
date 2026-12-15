package com.hh1059.hhtool;

import android.app.job.JobParameters;
import android.app.job.JobService;
import defpackage.AbstractC1246wA;
import defpackage.C0916p1;
import defpackage.X8;

/* JADX INFO: loaded from: classes.dex */
public final class AssistantRebindJob extends JobService {
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        X8.e(jobParameters, "params");
        AbstractC1246wA.a(false, null, new C0916p1((Object) getApplicationContext(), (Object) this, (Object) jobParameters, 0), 31);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        X8.e(jobParameters, "params");
        return false;
    }
}
