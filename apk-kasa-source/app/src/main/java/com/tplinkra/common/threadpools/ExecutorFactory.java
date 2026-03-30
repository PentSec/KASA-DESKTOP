package com.tplinkra.common.threadpools;

import com.tplinkra.common.logging.ConsoleLogger;
import com.tplinkra.common.utils.Utils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes7.dex */
public class ExecutorFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConsoleLogger f72454a = ConsoleLogger.c("ExecutorFactory");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, ExecutorService> f72455b = new ConcurrentHashMap();

    private static void a(String str) {
        if (Utils.h0(str)) {
            throw new IllegalArgumentException("key is required");
        }
    }

    private static ExecutorService b(String str) {
        f72454a.f("Retrieving executor: " + str);
        ExecutorService executorService = f72455b.get(str);
        if (executorService == null) {
            return null;
        }
        if (!executorService.isShutdown() && !executorService.isTerminated()) {
            return executorService;
        }
        i(str);
        return null;
    }

    public static ExecutorService c(String str) {
        a(str);
        ExecutorService executorServiceB = b(str);
        if (executorServiceB != null) {
            return executorServiceB;
        }
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        h(str, executorServiceNewCachedThreadPool);
        return executorServiceNewCachedThreadPool;
    }

    public static ExecutorService d(String str, int i11) {
        a(str);
        ExecutorService executorServiceB = b(str);
        if (executorServiceB != null) {
            return executorServiceB;
        }
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(i11);
        h(str, executorServiceNewFixedThreadPool);
        return executorServiceNewFixedThreadPool;
    }

    public static ScheduledExecutorService e(String str, int i11) {
        a(str);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) b(str);
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i11);
        h(str, scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    public static ExecutorService f(String str) {
        a(str);
        ExecutorService executorServiceB = b(str);
        if (executorServiceB != null) {
            return executorServiceB;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        h(str, executorServiceNewSingleThreadExecutor);
        return executorServiceNewSingleThreadExecutor;
    }

    public static ScheduledExecutorService g(String str) {
        a(str);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) b(str);
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        h(str, scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        return scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    public static ExecutorFactoryStats getStats() {
        ExecutorFactoryStats executorFactoryStats = new ExecutorFactoryStats();
        for (String str : f72455b.keySet()) {
            executorFactoryStats.a(str, f72455b.get(str));
        }
        return executorFactoryStats;
    }

    private static void h(String str, ExecutorService executorService) {
        if (f72455b.containsKey(str)) {
            ExecutorService executorService2 = f72455b.get(str);
            if (!executorService2.isShutdown() || !executorService2.isTerminated()) {
                throw new IllegalStateException("Executor service already exists");
            }
        }
        f72454a.f("Registering executor: " + str);
        f72455b.put(str, executorService);
    }

    private static ExecutorService i(String str) {
        f72454a.f("De-registering executor: " + str);
        return f72455b.remove(str);
    }

    public static void j(String str) {
        a(str);
        ExecutorService executorServiceB = b(str);
        if (executorServiceB == null) {
            return;
        }
        executorServiceB.shutdown();
        i(str);
    }
}
