package org.quartz;

import org.quartz.impl.JobDetailImpl;
import org.quartz.utils.Key;

/* JADX INFO: compiled from: JobBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JobKey f85856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f85857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<? extends e> f85858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f85859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f85860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private JobDataMap f85861f = new JobDataMap();

    protected f() {
    }

    public static f b() {
        return new f();
    }

    public JobDetail a() {
        JobDetailImpl jobDetailImpl = new JobDetailImpl();
        jobDetailImpl.setJobClass(this.f85858c);
        jobDetailImpl.setDescription(this.f85857b);
        if (this.f85856a == null) {
            this.f85856a = new JobKey(Key.createUniqueName(null), null);
        }
        jobDetailImpl.setKey(this.f85856a);
        jobDetailImpl.setDurability(this.f85859d);
        jobDetailImpl.setRequestsRecovery(this.f85860e);
        if (!this.f85861f.isEmpty()) {
            jobDetailImpl.setJobDataMap(this.f85861f);
        }
        return jobDetailImpl;
    }

    public f c(Class<? extends e> cls) {
        this.f85858c = cls;
        return this;
    }

    public f d(boolean z11) {
        this.f85860e = z11;
        return this;
    }

    public f e(JobDataMap jobDataMap) {
        this.f85861f = jobDataMap;
        return this;
    }

    public f f(boolean z11) {
        this.f85859d = z11;
        return this;
    }

    public f g(JobDataMap jobDataMap) {
        this.f85861f.putAll(jobDataMap);
        return this;
    }

    public f h(String str) {
        this.f85857b = str;
        return this;
    }

    public f i(JobKey jobKey) {
        this.f85856a = jobKey;
        return this;
    }
}
