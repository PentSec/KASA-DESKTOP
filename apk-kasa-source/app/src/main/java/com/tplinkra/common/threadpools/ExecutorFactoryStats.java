package com.tplinkra.common.threadpools;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes7.dex */
public class ExecutorFactoryStats {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorServiceStats f72456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ExecutorServiceStats> f72457b;

    public void a(String str, ExecutorService executorService) {
        if (this.f72457b == null) {
            this.f72457b = new ArrayList();
        }
        ExecutorServiceStats executorServiceStats = new ExecutorServiceStats(str, executorService);
        this.f72457b.add(executorServiceStats);
        if (this.f72456a == null) {
            this.f72456a = new ExecutorServiceStats();
        }
        this.f72456a.a(executorServiceStats.getActiveCount());
        this.f72456a.b(executorServiceStats.getCompletedTaskCount());
        this.f72456a.c(executorServiceStats.getTaskCount());
    }

    public List<ExecutorServiceStats> getServiceStats() {
        return this.f72457b;
    }

    public ExecutorServiceStats getTotal() {
        return this.f72456a;
    }
}
