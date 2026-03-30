package s3;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;
import s3.d;

/* JADX INFO: compiled from: BandwidthMeter.java */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: compiled from: BandwidthMeter.java */
    public interface a {

        /* JADX INFO: renamed from: s3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BandwidthMeter.java */
        public static final class C0718a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList<C0719a> f88613a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: s3.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BandwidthMeter.java */
            static final class C0719a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f88614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f88615b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f88616c;

                public C0719a(Handler handler, a eventListener) {
                    this.f88614a = handler;
                    this.f88615b = eventListener;
                }

                public void d() {
                    this.f88616c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void d(C0719a c0719a, int i11, long j11, long j12) {
                c0719a.f88615b.C(i11, j11, j12);
            }

            public void b(Handler eventHandler, a eventListener) {
                com.google.android.exoplayer2.util.a.e(eventHandler);
                com.google.android.exoplayer2.util.a.e(eventListener);
                e(eventListener);
                this.f88613a.add(new C0719a(eventHandler, eventListener));
            }

            public void c(final int elapsedMs, final long bytesTransferred, final long bitrateEstimate) {
                for (final C0719a c0719a : this.f88613a) {
                    if (!c0719a.f88616c) {
                        c0719a.f88614a.post(new Runnable() { // from class: s3.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                d.a.C0718a.d(c0719a, elapsedMs, bytesTransferred, bitrateEstimate);
                            }
                        });
                    }
                }
            }

            public void e(a eventListener) {
                for (C0719a c0719a : this.f88613a) {
                    if (c0719a.f88615b == eventListener) {
                        c0719a.d();
                        this.f88613a.remove(c0719a);
                    }
                }
            }
        }

        void C(int elapsedMs, long bytesTransferred, long bitrateEstimate);
    }

    long b();

    void e(a eventListener);

    default long f() {
        return -9223372036854775807L;
    }

    @Nullable
    r g();

    void h(Handler eventHandler, a eventListener);
}
