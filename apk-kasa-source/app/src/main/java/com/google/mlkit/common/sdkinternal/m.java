package com.google.mlkit.common.sdkinternal;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzw;
import com.google.mlkit.common.sdkinternal.m;
import com.tplinkra.iot.devices.lock.AbstractLock;
import java.io.Closeable;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private boolean f8349b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8348a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private final Queue<b> f8350c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<Thread> f8351d = new AtomicReference<>();

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    class a implements Closeable {
        private a() {
            Preconditions.checkState(((Thread) m.this.f8351d.getAndSet(Thread.currentThread())) == null);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            m.this.f8351d.set(null);
            m.this.c();
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Executor f8353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f8354b;

        private b(Executor executor, Runnable runnable) {
            this.f8353a = executor;
            this.f8354b = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        synchronized (this.f8348a) {
            if (this.f8350c.isEmpty()) {
                this.f8349b = false;
            } else {
                b bVarRemove = this.f8350c.remove();
                d(bVarRemove.f8353a, bVarRemove.f8354b);
            }
        }
    }

    private final void d(Executor executor, final Runnable runnable) {
        executor.execute(new Runnable(this, runnable) { // from class: com.google.mlkit.common.sdkinternal.b0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final m f8330a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Runnable f8331b;

            {
                this.f8330a = this;
                this.f8331b = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m mVar = this.f8330a;
                Runnable runnable2 = this.f8331b;
                m.a aVar = new m.a();
                try {
                    runnable2.run();
                    aVar.close();
                } catch (Throwable th2) {
                    try {
                        aVar.close();
                    } catch (Throwable th3) {
                        zzw.zza(th2, th3);
                    }
                    throw th2;
                }
            }
        });
    }

    @KeepForSdk
    public void a(Executor executor, Runnable runnable) {
        synchronized (this.f8348a) {
            if (this.f8349b) {
                this.f8350c.add(new b(executor, runnable));
            } else {
                this.f8349b = true;
                d(executor, runnable);
            }
        }
    }
}
