package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzb;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import com.tplinkra.iot.devices.lock.AbstractLock;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class MLTaskExecutor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f8320b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private static MLTaskExecutor f8321c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f8322a;

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    enum zza implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            MLTaskExecutor.a().f8322a.post(runnable);
        }
    }

    private MLTaskExecutor(Looper looper) {
        this.f8322a = new zzb(looper);
    }

    @KeepForSdk
    public static MLTaskExecutor a() {
        MLTaskExecutor mLTaskExecutor;
        synchronized (f8320b) {
            if (f8321c == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                f8321c = new MLTaskExecutor(handlerThread.getLooper());
            }
            mLTaskExecutor = f8321c;
        }
        return mLTaskExecutor;
    }

    @KeepForSdk
    public static Executor d() {
        return zza.INSTANCE;
    }

    static final /* synthetic */ void f(Callable callable, TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(callable.call());
        } catch (MlKitException e11) {
            taskCompletionSource.setException(e11);
        } catch (Exception e12) {
            taskCompletionSource.setException(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e12));
        }
    }

    @KeepForSdk
    public <ResultT> Task<ResultT> b(final Callable<ResultT> callable) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c(new Runnable(callable, taskCompletionSource) { // from class: com.google.mlkit.common.sdkinternal.r

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Callable f8359a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final TaskCompletionSource f8360b;

            {
                this.f8359a = callable;
                this.f8360b = taskCompletionSource;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MLTaskExecutor.f(this.f8359a, this.f8360b);
            }
        });
        return taskCompletionSource.getTask();
    }

    @KeepForSdk
    public void c(Runnable runnable) {
        d().execute(runnable);
    }
}
