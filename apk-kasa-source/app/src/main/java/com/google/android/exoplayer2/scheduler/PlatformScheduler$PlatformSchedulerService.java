package com.google.android.exoplayer2.scheduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.PersistableBundle;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class PlatformScheduler$PlatformSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters params) {
        PersistableBundle extras = params.getExtras();
        int iB = new Requirements(extras.getInt("requirements")).b(this);
        if (iB == 0) {
            String str = (String) a.e(extras.getString("service_action"));
            s0.L0(this, new Intent(str).setPackage((String) a.e(extras.getString("service_package"))));
            return false;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("Requirements not met: ");
        sb2.append(iB);
        s.h("PlatformScheduler", sb2.toString());
        jobFinished(params, true);
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters params) {
        return false;
    }
}
