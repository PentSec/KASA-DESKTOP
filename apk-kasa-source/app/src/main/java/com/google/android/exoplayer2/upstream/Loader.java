package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.p0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class Loader {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f6375d = g(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f6376e = g(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f6377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f6378g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f6379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private d<? extends e> f6380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private IOException f6381c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable cause) {
            String simpleName = cause.getClass().getSimpleName();
            String message = cause.getMessage();
            StringBuilder sb2 = new StringBuilder(simpleName.length() + 13 + String.valueOf(message).length());
            sb2.append("Unexpected ");
            sb2.append(simpleName);
            sb2.append(": ");
            sb2.append(message);
            super(sb2.toString(), cause);
        }
    }

    public interface b<T extends e> {
        void o(T loadable, long elapsedRealtimeMs, long loadDurationMs, boolean released);

        void p(T loadable, long elapsedRealtimeMs, long loadDurationMs);

        c s(T loadable, long elapsedRealtimeMs, long loadDurationMs, IOException error, int errorCount);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f6383b;

        public boolean c() {
            int i11 = this.f6382a;
            return i11 == 0 || i11 == 1;
        }

        private c(int type, long retryDelayMillis) {
            this.f6382a = type;
            this.f6383b = retryDelayMillis;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f6385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f6386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private b<T> f6387d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private IOException f6388e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f6389f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        private Thread f6390g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f6391i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private volatile boolean f6392k;

        public d(Looper looper, T loadable, b<T> callback, int defaultMinRetryCount, long startTimeMs) {
            super(looper);
            this.f6385b = loadable;
            this.f6387d = callback;
            this.f6384a = defaultMinRetryCount;
            this.f6386c = startTimeMs;
        }

        private void b() {
            this.f6388e = null;
            Loader.this.f6379a.execute((Runnable) com.google.android.exoplayer2.util.a.e(Loader.this.f6380b));
        }

        private void c() {
            Loader.this.f6380b = null;
        }

        private long d() {
            return Math.min((this.f6389f - 1) * 1000, 5000);
        }

        public void a(boolean released) {
            this.f6392k = released;
            this.f6388e = null;
            if (hasMessages(0)) {
                this.f6391i = true;
                removeMessages(0);
                if (!released) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f6391i = true;
                    this.f6385b.c();
                    Thread thread = this.f6390g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (released) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) com.google.android.exoplayer2.util.a.e(this.f6387d)).o(this.f6385b, jElapsedRealtime, jElapsedRealtime - this.f6386c, true);
                this.f6387d = null;
            }
        }

        public void e(int minRetryCount) throws IOException {
            IOException iOException = this.f6388e;
            if (iOException != null && this.f6389f > minRetryCount) {
                throw iOException;
            }
        }

        public void f(long delayMillis) {
            com.google.android.exoplayer2.util.a.g(Loader.this.f6380b == null);
            Loader.this.f6380b = this;
            if (delayMillis > 0) {
                sendEmptyMessageDelayed(0, delayMillis);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (this.f6392k) {
                return;
            }
            int i11 = msg.what;
            if (i11 == 0) {
                b();
                return;
            }
            if (i11 == 3) {
                throw ((Error) msg.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j11 = jElapsedRealtime - this.f6386c;
            b bVar = (b) com.google.android.exoplayer2.util.a.e(this.f6387d);
            if (this.f6391i) {
                bVar.o(this.f6385b, jElapsedRealtime, j11, false);
                return;
            }
            int i12 = msg.what;
            if (i12 == 1) {
                try {
                    bVar.p(this.f6385b, jElapsedRealtime, j11);
                    return;
                } catch (RuntimeException e11) {
                    s.d("LoadTask", "Unexpected exception handling load completed", e11);
                    Loader.this.f6381c = new UnexpectedLoaderException(e11);
                    return;
                }
            }
            if (i12 != 2) {
                return;
            }
            IOException iOException = (IOException) msg.obj;
            this.f6388e = iOException;
            int i13 = this.f6389f + 1;
            this.f6389f = i13;
            c cVarS = bVar.s(this.f6385b, jElapsedRealtime, j11, iOException, i13);
            if (cVarS.f6382a == 3) {
                Loader.this.f6381c = this.f6388e;
            } else if (cVarS.f6382a != 2) {
                if (cVarS.f6382a == 1) {
                    this.f6389f = 1;
                }
                f(cVarS.f6383b != -9223372036854775807L ? cVarS.f6383b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            try {
                synchronized (this) {
                    z11 = !this.f6391i;
                    this.f6390g = Thread.currentThread();
                }
                if (z11) {
                    String simpleName = this.f6385b.getClass().getSimpleName();
                    p0.a(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f6385b.a();
                        p0.c();
                    } catch (Throwable th2) {
                        p0.c();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.f6390g = null;
                    Thread.interrupted();
                }
                if (this.f6392k) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e11) {
                if (this.f6392k) {
                    return;
                }
                obtainMessage(2, e11).sendToTarget();
            } catch (Exception e12) {
                if (this.f6392k) {
                    return;
                }
                s.d("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(2, new UnexpectedLoaderException(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f6392k) {
                    return;
                }
                s.d("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(2, new UnexpectedLoaderException(e13)).sendToTarget();
            } catch (Error e14) {
                if (!this.f6392k) {
                    s.d("LoadTask", "Unexpected error loading stream", e14);
                    obtainMessage(3, e14).sendToTarget();
                }
                throw e14;
            }
        }
    }

    public interface e {
        void a() throws IOException;

        void c();
    }

    public interface f {
        void k();
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f6394a;

        public g(f callback) {
            this.f6394a = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6394a.k();
        }
    }

    static {
        long j11 = -9223372036854775807L;
        f6377f = new c(2, j11);
        f6378g = new c(3, j11);
    }

    public Loader(String threadNameSuffix) {
        String strValueOf = String.valueOf(threadNameSuffix);
        this.f6379a = s0.u0(strValueOf.length() != 0 ? "ExoPlayer:Loader:".concat(strValueOf) : new String("ExoPlayer:Loader:"));
    }

    public static c g(boolean z11, long j11) {
        return new c(z11 ? 1 : 0, j11);
    }

    public void e() {
        ((d) com.google.android.exoplayer2.util.a.i(this.f6380b)).a(false);
    }

    public void f() {
        this.f6381c = null;
    }

    public boolean h() {
        return this.f6381c != null;
    }

    public boolean i() {
        return this.f6380b != null;
    }

    public void j() throws IOException {
        k(Integer.MIN_VALUE);
    }

    public void k(int minRetryCount) throws IOException {
        IOException iOException = this.f6381c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f6380b;
        if (dVar != null) {
            if (minRetryCount == Integer.MIN_VALUE) {
                minRetryCount = dVar.f6384a;
            }
            dVar.e(minRetryCount);
        }
    }

    public void l() {
        m(null);
    }

    public void m(@Nullable f callback) {
        d<? extends e> dVar = this.f6380b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (callback != null) {
            this.f6379a.execute(new g(callback));
        }
        this.f6379a.shutdown();
    }

    public <T extends e> long n(T loadable, b<T> callback, int defaultMinRetryCount) {
        Looper looper = (Looper) com.google.android.exoplayer2.util.a.i(Looper.myLooper());
        this.f6381c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, loadable, callback, defaultMinRetryCount, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }
}
