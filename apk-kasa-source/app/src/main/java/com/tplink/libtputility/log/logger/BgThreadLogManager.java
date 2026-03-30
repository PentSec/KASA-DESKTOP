package com.tplink.libtputility.log.logger;

import android.os.Process;
import androidx.annotation.NonNull;
import java.lang.Thread;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class BgThreadLogManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f71365a;

    public static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExecutorService f71370a = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(65536), new TinyThreadFactory("log", 5, false), new ThreadPoolExecutor.DiscardOldestPolicy());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f71370a.execute(runnable);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final BgThreadLogManager f71371a = new BgThreadLogManager();
    }

    public static String a(String str) {
        return "[" + System.currentTimeMillis() + "], [" + Thread.currentThread().getName() + "]" + str;
    }

    public static BgThreadLogManager b() {
        return c.f71371a;
    }

    public b c() {
        return this.f71365a;
    }

    private BgThreadLogManager() {
        this.f71365a = new b();
    }

    private static class TinyThreadFactory extends AtomicLong implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final AtomicInteger f71366a = new AtomicInteger(1);
        private final boolean isDaemon;
        private final String namePrefix;
        private final int priority;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f71367a;

            a(Runnable runnable) {
                this.f71367a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                try {
                    this.f71367a.run();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        public TinyThreadFactory(String str, int i11, boolean z11) {
            this.namePrefix = str + "-pool-" + f71366a.getAndIncrement() + "-thread-";
            this.priority = i11;
            this.isDaemon = z11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(new a(runnable), this.namePrefix + getAndIncrement());
            thread.setDaemon(this.isDaemon);
            thread.setUncaughtExceptionHandler(new b());
            thread.setPriority(this.priority);
            return thread;
        }

        class b implements Thread.UncaughtExceptionHandler {
            b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th2) {
            }
        }
    }
}
