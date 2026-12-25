package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.do7;
import defpackage.ic1;
import defpackage.io7;
import defpackage.kd;
import defpackage.mi7;
import defpackage.nu5;
import defpackage.nx;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int U = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        mi7.b(getApplicationContext());
        ic1 ic1VarA = nx.a();
        ic1VarA.D(string);
        ic1VarA.X = nu5.b(i);
        if (string2 != null) {
            ic1VarA.W = Base64.decode(string2, 0);
        }
        io7 io7Var = mi7.a().d;
        io7Var.e.execute(new do7(io7Var, ic1VarA.j(), i2, new kd(20, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
