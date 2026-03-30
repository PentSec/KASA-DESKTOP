package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlinx.coroutines.a1;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b$\u0010\u0019J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\u0014\u0010\f\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\u0002j\u0002`\u0003H\u0016J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u0014\u0010\u0015\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\"¨\u0006%"}, d2 = {"Lkotlinx/coroutines/m0;", "Lkotlinx/coroutines/a1;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Lpf0/j;", "g0", "Ljava/lang/Thread;", "c0", "", "f0", "b0", "task", "P", "", "now", "Lkotlinx/coroutines/a1$b;", "delayedTask", "J", EnumTRVState.TRV_SHUTDOWN, "run", "g", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "()V", "", "debugStatus", "I", "d0", "()Z", "isShutDown", "e0", "isShutdownRequested", "()Ljava/lang/Thread;", "thread", "<init>", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class m0 extends a1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m0 f81471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final long KEEP_ALIVE_NANOS;

    static {
        Long l11;
        m0 m0Var = new m0();
        f81471f = m0Var;
        z0.z(m0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l11 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l11 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l11.longValue());
    }

    private m0() {
    }

    private final synchronized void b0() {
        if (e0()) {
            debugStatus = 3;
            V();
            notifyAll();
        }
    }

    private final synchronized Thread c0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean d0() {
        return debugStatus == 4;
    }

    private final boolean e0() {
        int i11 = debugStatus;
        return i11 == 2 || i11 == 3;
    }

    private final synchronized boolean f0() {
        if (e0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private final void g0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.b1
    /* JADX INFO: renamed from: I */
    protected Thread getThread() {
        Thread thread = _thread;
        return thread == null ? c0() : thread;
    }

    @Override // kotlinx.coroutines.b1
    protected void J(long j11, a1.b bVar) {
        g0();
    }

    @Override // kotlinx.coroutines.a1
    public void P(Runnable runnable) {
        if (d0()) {
            g0();
        }
        super.P(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zT;
        l2.f81468a.d(this);
        c.a();
        try {
            if (!f0()) {
                if (zT) {
                    return;
                } else {
                    return;
                }
            }
            long j11 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jE = E();
                if (jE == LocationRequestCompat.PASSIVE_INTERVAL) {
                    c.a();
                    long jNanoTime = System.nanoTime();
                    if (j11 == LocationRequestCompat.PASSIVE_INTERVAL) {
                        j11 = KEEP_ALIVE_NANOS + jNanoTime;
                    }
                    long j12 = j11 - jNanoTime;
                    if (j12 <= 0) {
                        _thread = null;
                        b0();
                        c.a();
                        if (T()) {
                            return;
                        }
                        getThread();
                        return;
                    }
                    jE = eg0.g.e(jE, j12);
                } else {
                    j11 = Long.MAX_VALUE;
                }
                if (jE > 0) {
                    if (e0()) {
                        _thread = null;
                        b0();
                        c.a();
                        if (T()) {
                            return;
                        }
                        getThread();
                        return;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jE);
                }
            }
        } finally {
            _thread = null;
            b0();
            c.a();
            if (!T()) {
                getThread();
            }
        }
    }

    @Override // kotlinx.coroutines.a1, kotlinx.coroutines.z0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
