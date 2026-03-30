package com.google.android.exoplayer2.drm;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.util.s0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: DrmSessionEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface q {

    /* JADX INFO: compiled from: DrmSessionEventListener.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final k.a f4549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0076a> f4550c;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DrmSessionEventListener.java */
        private static final class C0076a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f4551a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public q f4552b;

            public C0076a(Handler handler, q listener) {
                this.f4551a = handler;
                this.f4552b = listener;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(q qVar) {
            qVar.N(this.f4548a, this.f4549b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(q qVar) {
            qVar.V(this.f4548a, this.f4549b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(q qVar) {
            qVar.R(this.f4548a, this.f4549b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(q qVar, int i11) {
            qVar.W(this.f4548a, this.f4549b);
            qVar.P(this.f4548a, this.f4549b, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(q qVar, Exception exc) {
            qVar.e0(this.f4548a, this.f4549b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(q qVar) {
            qVar.l0(this.f4548a, this.f4549b);
        }

        public void g(Handler handler, q eventListener) {
            com.google.android.exoplayer2.util.a.e(handler);
            com.google.android.exoplayer2.util.a.e(eventListener);
            this.f4550c.add(new C0076a(handler, eventListener));
        }

        public void h() {
            for (C0076a c0076a : this.f4550c) {
                final q qVar = c0076a.f4552b;
                s0.B0(c0076a.f4551a, new Runnable() { // from class: com.google.android.exoplayer2.drm.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4544a.n(qVar);
                    }
                });
            }
        }

        public void i() {
            for (C0076a c0076a : this.f4550c) {
                final q qVar = c0076a.f4552b;
                s0.B0(c0076a.f4551a, new Runnable() { // from class: com.google.android.exoplayer2.drm.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4542a.o(qVar);
                    }
                });
            }
        }

        public void j() {
            for (C0076a c0076a : this.f4550c) {
                final q qVar = c0076a.f4552b;
                s0.B0(c0076a.f4551a, new Runnable() { // from class: com.google.android.exoplayer2.drm.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4546a.p(qVar);
                    }
                });
            }
        }

        public void k(final int state) {
            for (C0076a c0076a : this.f4550c) {
                final q qVar = c0076a.f4552b;
                s0.B0(c0076a.f4551a, new Runnable() { // from class: com.google.android.exoplayer2.drm.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4539a.q(qVar, state);
                    }
                });
            }
        }

        public void l(final Exception error) {
            for (C0076a c0076a : this.f4550c) {
                final q qVar = c0076a.f4552b;
                s0.B0(c0076a.f4551a, new Runnable() { // from class: com.google.android.exoplayer2.drm.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4536a.r(qVar, error);
                    }
                });
            }
        }

        public void m() {
            for (C0076a c0076a : this.f4550c) {
                final q qVar = c0076a.f4552b;
                s0.B0(c0076a.f4551a, new Runnable() { // from class: com.google.android.exoplayer2.drm.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4534a.s(qVar);
                    }
                });
            }
        }

        public void t(q eventListener) {
            for (C0076a c0076a : this.f4550c) {
                if (c0076a.f4552b == eventListener) {
                    this.f4550c.remove(c0076a);
                }
            }
        }

        @CheckResult
        public a u(int windowIndex, @Nullable k.a mediaPeriodId) {
            return new a(this.f4550c, windowIndex, mediaPeriodId);
        }

        private a(CopyOnWriteArrayList<C0076a> listenerAndHandlers, int windowIndex, @Nullable k.a mediaPeriodId) {
            this.f4550c = listenerAndHandlers;
            this.f4548a = windowIndex;
            this.f4549b = mediaPeriodId;
        }
    }

    default void N(int windowIndex, @Nullable k.a mediaPeriodId) {
    }

    default void R(int windowIndex, @Nullable k.a mediaPeriodId) {
    }

    default void V(int windowIndex, @Nullable k.a mediaPeriodId) {
    }

    @Deprecated
    default void W(int windowIndex, @Nullable k.a mediaPeriodId) {
    }

    default void l0(int windowIndex, @Nullable k.a mediaPeriodId) {
    }

    default void P(int windowIndex, @Nullable k.a mediaPeriodId, int state) {
    }

    default void e0(int windowIndex, @Nullable k.a mediaPeriodId, Exception error) {
    }
}
