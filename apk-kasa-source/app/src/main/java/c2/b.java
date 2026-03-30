package c2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: JobInfoScheduler.java */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 21)
public class b implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d2.d f1547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SchedulerConfig f1548c;

    public b(Context context, d2.d dVar, SchedulerConfig schedulerConfig) {
        this.f1546a = context;
        this.f1547b = dVar;
        this.f1548c = schedulerConfig;
    }

    private boolean d(JobScheduler jobScheduler, int i11, int i12) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i13 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i11) {
                return i13 >= i12;
            }
        }
        return false;
    }

    @Override // c2.u
    public void a(u1.o oVar, int i11) {
        b(oVar, i11, false);
    }

    @Override // c2.u
    public void b(u1.o oVar, int i11, boolean z11) {
        ComponentName componentName = new ComponentName(this.f1546a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f1546a.getSystemService("jobscheduler");
        int iC = c(oVar);
        if (!z11 && d(jobScheduler, iC, i11)) {
            z1.a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long jV = this.f1547b.v(oVar);
        JobInfo.Builder builderC = this.f1548c.c(new JobInfo.Builder(iC, componentName), oVar.d(), jV, i11);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i11);
        persistableBundle.putString("backendName", oVar.b());
        persistableBundle.putInt("priority", g2.a.a(oVar.d()));
        if (oVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        z1.a.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", oVar, Integer.valueOf(iC), Long.valueOf(this.f1548c.g(oVar.d(), jV, i11)), Long.valueOf(jV), Integer.valueOf(i11));
        jobScheduler.schedule(builderC.build());
    }

    @VisibleForTesting
    int c(u1.o oVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f1546a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(oVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(g2.a.a(oVar.d())).array());
        if (oVar.c() != null) {
            adler32.update(oVar.c());
        }
        return (int) adler32.getValue();
    }
}
