package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.g;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class MobileVisionBase<DetectionResultT> implements LifecycleObserver, Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final GmsLogger f8384e = new GmsLogger("MobileVisionBase", "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f8385a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<DetectionResultT, g4.a> f8386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CancellationTokenSource f8387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f8388d;

    @KeepForSdk
    public MobileVisionBase(@NonNull g<DetectionResultT, g4.a> gVar, @NonNull Executor executor) {
        this.f8386b = gVar;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.f8387c = cancellationTokenSource;
        this.f8388d = executor;
        gVar.c();
        gVar.a(executor, b.f8397a, cancellationTokenSource.getToken()).addOnFailureListener(d.f8400a);
    }

    static final /* synthetic */ Object b() throws Exception {
        return null;
    }

    @KeepForSdk
    public synchronized Task<DetectionResultT> a(@NonNull final g4.a aVar) {
        Preconditions.checkNotNull(aVar, "InputImage can not be null");
        if (this.f8385a.get()) {
            return Tasks.forException(new MlKitException("This detector is already closed!", 14));
        }
        if (aVar.h() < 32 || aVar.e() < 32) {
            return Tasks.forException(new MlKitException("InputImage width and height should be at least 32!", 3));
        }
        return this.f8386b.a(this.f8388d, new Callable(this, aVar) { // from class: com.google.mlkit.vision.common.internal.c

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final MobileVisionBase f8398a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final g4.a f8399b;

            {
                this.f8398a = this;
                this.f8399b = aVar;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f8398a.c(this.f8399b);
            }
        }, this.f8387c.getToken());
    }

    final /* synthetic */ Object c(g4.a aVar) throws Exception {
        return this.f8386b.h(aVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public synchronized void close() {
        if (!this.f8385a.getAndSet(true)) {
            this.f8387c.cancel();
            this.f8386b.e(this.f8388d);
        }
    }
}
