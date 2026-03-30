package com.google.mlkit.common.sdkinternal;

import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f8343a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @KeepForSdk
    protected final m f8344b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8345c;

    @KeepForSdk
    public <T> Task<T> a(final Executor executor, final Callable<T> callable, final CancellationToken cancellationToken) {
        Preconditions.checkState(this.f8343a.get() > 0);
        Executor executor2 = new Executor(this, executor) { // from class: com.google.mlkit.common.sdkinternal.v

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f8363a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Executor f8364b;

            {
                this.f8363a = this;
                this.f8364b = executor;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                k kVar = this.f8363a;
                kVar.f8344b.a(this.f8364b, runnable);
            }
        };
        final Callable callable2 = new Callable(this, cancellationToken, callable) { // from class: com.google.mlkit.common.sdkinternal.y

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f8370a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CancellationToken f8371b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Callable f8372c;

            {
                this.f8370a = this;
                this.f8371b = cancellationToken;
                this.f8372c = callable;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f8370a.f(this.f8371b, this.f8372c);
            }
        };
        if (cancellationToken == null) {
            return Tasks.call(executor2, callable2);
        }
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        executor2.execute(new Runnable(cancellationToken, cancellationTokenSource, callable2, taskCompletionSource) { // from class: com.google.mlkit.common.sdkinternal.x

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CancellationToken f8366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CancellationTokenSource f8367b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Callable f8368c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final TaskCompletionSource f8369d;

            {
                this.f8366a = cancellationToken;
                this.f8367b = cancellationTokenSource;
                this.f8368c = callable2;
                this.f8369d = taskCompletionSource;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CancellationToken cancellationToken2 = this.f8366a;
                CancellationTokenSource cancellationTokenSource2 = this.f8367b;
                Callable callable3 = this.f8368c;
                TaskCompletionSource taskCompletionSource2 = this.f8369d;
                if (cancellationToken2.isCancellationRequested()) {
                    cancellationTokenSource2.cancel();
                    return;
                }
                try {
                    Object objCall = callable3.call();
                    if (cancellationToken2.isCancellationRequested()) {
                        cancellationTokenSource2.cancel();
                    } else {
                        taskCompletionSource2.setResult(objCall);
                    }
                } catch (Exception e11) {
                    if (cancellationToken2.isCancellationRequested()) {
                        cancellationTokenSource2.cancel();
                    } else {
                        taskCompletionSource2.setException(e11);
                    }
                }
            }
        });
        return taskCompletionSource.getTask();
    }

    @KeepForSdk
    @VisibleForTesting
    @WorkerThread
    public abstract void b() throws MlKitException;

    @KeepForSdk
    public void c() {
        this.f8343a.incrementAndGet();
    }

    @KeepForSdk
    @WorkerThread
    protected abstract void d();

    @KeepForSdk
    public void e(Executor executor) {
        Preconditions.checkState(this.f8343a.get() > 0);
        this.f8344b.a(executor, new Runnable(this) { // from class: com.google.mlkit.common.sdkinternal.w

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f8365a;

            {
                this.f8365a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f8365a.g();
            }
        });
    }

    final /* synthetic */ Object f(CancellationToken cancellationToken, Callable callable) throws Exception {
        try {
            if (!this.f8345c) {
                b();
                this.f8345c = true;
            }
            if (cancellationToken.isCancellationRequested()) {
                throw new Exception();
            }
            return callable.call();
        } catch (RuntimeException e11) {
            throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e11);
        }
    }

    final /* synthetic */ void g() {
        int iDecrementAndGet = this.f8343a.decrementAndGet();
        Preconditions.checkState(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            d();
            this.f8345c = false;
        }
    }
}
