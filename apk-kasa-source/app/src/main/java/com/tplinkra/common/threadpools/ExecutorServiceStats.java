package com.tplinkra.common.threadpools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class ExecutorServiceStats {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f72459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f72460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f72461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f72462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f72463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f72464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f72465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f72466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f72467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f72468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f72469l;

    ExecutorServiceStats() {
    }

    void a(int i11) {
        this.f72461d += i11;
    }

    void b(long j11) {
        this.f72462e += j11;
    }

    void c(long j11) {
        this.f72467j = j11;
    }

    public int getActiveCount() {
        return this.f72461d;
    }

    public String getClz() {
        return this.f72468k;
    }

    public long getCompletedTaskCount() {
        return this.f72462e;
    }

    public int getCorePoolSize() {
        return this.f72463f;
    }

    public long getKeepAliveTime() {
        return this.f72464g;
    }

    public String getKey() {
        return this.f72458a;
    }

    public int getLargestPoolSize() {
        return this.f72465h;
    }

    public int getMaximumPoolSize() {
        return this.f72466i;
    }

    public long getTaskCount() {
        return this.f72467j;
    }

    public int getWaitingQueueSize() {
        return this.f72469l;
    }

    public ExecutorServiceStats(String str, ExecutorService executorService) {
        this.f72458a = str;
        if (!(executorService instanceof ThreadPoolExecutor)) {
            this.f72468k = executorService.getClass().getCanonicalName();
            return;
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        this.f72460c = threadPoolExecutor.isTerminated();
        this.f72459b = threadPoolExecutor.isShutdown();
        this.f72461d = threadPoolExecutor.getActiveCount();
        this.f72462e = threadPoolExecutor.getCompletedTaskCount();
        this.f72463f = threadPoolExecutor.getCorePoolSize();
        this.f72464g = threadPoolExecutor.getKeepAliveTime(TimeUnit.SECONDS);
        this.f72465h = threadPoolExecutor.getLargestPoolSize();
        this.f72466i = threadPoolExecutor.getMaximumPoolSize();
        this.f72467j = threadPoolExecutor.getTaskCount();
        this.f72468k = threadPoolExecutor.getClass().getCanonicalName();
        if (threadPoolExecutor.getQueue() != null) {
            this.f72469l = threadPoolExecutor.getQueue().size();
        }
    }
}
