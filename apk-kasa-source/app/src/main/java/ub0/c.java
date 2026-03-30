package ub0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LogSampleBean.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f90722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeUnit f90723c;

    public String a() {
        return this.f90721a;
    }

    public long b() {
        return this.f90723c.toMillis(this.f90722b);
    }

    public boolean c() {
        String str = this.f90721a;
        return (str == null || str.isEmpty() || this.f90722b <= 0) ? false : true;
    }
}
