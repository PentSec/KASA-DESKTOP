package com.google.mlkit.common.sdkinternal;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzu;
import java.util.Deque;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class j extends zzu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<Deque<Runnable>> f8339d = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f8340a = new ThreadPoolExecutor(0, Runtime.getRuntime().availableProcessors(), 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(this) { // from class: com.google.mlkit.common.sdkinternal.s

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f8361a;

        {
            this.f8361a = this;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return this.f8361a.b(runnable);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f8341b = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("threadPoolThreads")
    private final WeakHashMap<Thread, Void> f8342c = new WeakHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Thread b(Runnable runnable) {
        Thread threadNewThread = this.f8341b.newThread(runnable);
        synchronized (this.f8342c) {
            this.f8342c.put(threadNewThread, null);
        }
        return threadNewThread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Runnable runnable) {
        Deque<Runnable> deque = f8339d.get();
        deque.add(runnable);
        if (deque.size() > 1) {
            return;
        }
        do {
            runnable.run();
            deque.removeFirst();
            runnable = deque.peekFirst();
        } while (runnable != null);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzu, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        boolean zContainsKey;
        synchronized (this.f8342c) {
            zContainsKey = this.f8342c.containsKey(Thread.currentThread());
        }
        if (zContainsKey) {
            d(runnable);
        } else {
            this.f8340a.execute(new Runnable(runnable) { // from class: com.google.mlkit.common.sdkinternal.u

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Runnable f8362a;

                {
                    this.f8362a = runnable;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    j.d(this.f8362a);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzu, com.google.android.gms.internal.mlkit_common.zzj
    protected final /* synthetic */ Object zza() {
        return zza();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_common.zzu
    /* JADX INFO: renamed from: zzb */
    public final ExecutorService zza() {
        return this.f8340a;
    }
}
