package bf0;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import io.reactivex.disposables.c;
import java.util.concurrent.TimeUnit;
import ze0.w;

/* JADX INFO: compiled from: HandlerScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
final class b extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f1258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f1259d;

    /* JADX INFO: compiled from: HandlerScheduler.java */
    private static final class a extends w.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f1260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f1261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f1262c;

        a(Handler handler, boolean z11) {
            this.f1260a = handler;
            this.f1261b = z11;
        }

        @Override // ze0.w.c
        @SuppressLint({"NewApi"})
        public io.reactivex.disposables.b c(Runnable runnable, long j11, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f1262c) {
                return c.a();
            }
            RunnableC0033b runnableC0033b = new RunnableC0033b(this.f1260a, if0.a.u(runnable));
            Message messageObtain = Message.obtain(this.f1260a, runnableC0033b);
            messageObtain.obj = this;
            if (this.f1261b) {
                messageObtain.setAsynchronous(true);
            }
            this.f1260a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j11));
            if (!this.f1262c) {
                return runnableC0033b;
            }
            this.f1260a.removeCallbacks(runnableC0033b);
            return c.a();
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f1262c = true;
            this.f1260a.removeCallbacksAndMessages(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f1262c;
        }
    }

    /* JADX INFO: renamed from: bf0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HandlerScheduler.java */
    private static final class RunnableC0033b implements Runnable, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f1263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f1264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f1265c;

        RunnableC0033b(Handler handler, Runnable runnable) {
            this.f1263a = handler;
            this.f1264b = runnable;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f1263a.removeCallbacks(this);
            this.f1265c = true;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f1265c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1264b.run();
            } catch (Throwable th2) {
                if0.a.r(th2);
            }
        }
    }

    b(Handler handler, boolean z11) {
        this.f1258c = handler;
        this.f1259d = z11;
    }

    @Override // ze0.w
    public w.c b() {
        return new a(this.f1258c, this.f1259d);
    }

    @Override // ze0.w
    @SuppressLint({"NewApi"})
    public io.reactivex.disposables.b d(Runnable runnable, long j11, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        RunnableC0033b runnableC0033b = new RunnableC0033b(this.f1258c, if0.a.u(runnable));
        Message messageObtain = Message.obtain(this.f1258c, runnableC0033b);
        if (this.f1259d) {
            messageObtain.setAsynchronous(true);
        }
        this.f1258c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j11));
        return runnableC0033b;
    }
}
