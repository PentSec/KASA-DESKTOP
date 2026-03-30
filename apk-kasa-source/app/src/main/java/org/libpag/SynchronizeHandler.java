package org.libpag;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes8.dex */
class SynchronizeHandler extends Handler {

    private static final class BlockingRunnable implements Runnable {
        private boolean isTimeout = false;
        private boolean mDone;
        private final TimeoutRunnable mTask;

        public BlockingRunnable(TimeoutRunnable timeoutRunnable) {
            this.mTask = timeoutRunnable;
        }

        public boolean postAndWait(Handler handler, long j11) {
            if (!handler.post(this)) {
                return false;
            }
            synchronized (this) {
                if (j11 > 0) {
                    long jUptimeMillis = SystemClock.uptimeMillis() + j11;
                    while (!this.mDone) {
                        long jUptimeMillis2 = jUptimeMillis - SystemClock.uptimeMillis();
                        if (jUptimeMillis2 <= 0) {
                            this.isTimeout = true;
                            return false;
                        }
                        try {
                            wait(jUptimeMillis2);
                        } catch (InterruptedException unused) {
                        }
                    }
                } else {
                    while (!this.mDone) {
                        try {
                            wait();
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
                return true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.mTask.run();
                synchronized (this) {
                    this.mDone = true;
                    notifyAll();
                    this.mTask.afterRun(this.isTimeout);
                }
            } catch (Throwable th2) {
                synchronized (this) {
                    this.mDone = true;
                    notifyAll();
                    this.mTask.afterRun(this.isTimeout);
                    throw th2;
                }
            }
        }
    }

    interface TimeoutRunnable extends Runnable {
        void afterRun(boolean z11);
    }

    public SynchronizeHandler(Looper looper) {
        super(looper);
    }

    public final boolean runSync(TimeoutRunnable timeoutRunnable, long j11) {
        if (timeoutRunnable == null) {
            throw new IllegalArgumentException("runnable must not be null");
        }
        if (j11 < 0) {
            throw new IllegalArgumentException("timeout must be non-negative");
        }
        if (Looper.myLooper() != getLooper()) {
            return new BlockingRunnable(timeoutRunnable).postAndWait(this, j11);
        }
        timeoutRunnable.run();
        return true;
    }
}
