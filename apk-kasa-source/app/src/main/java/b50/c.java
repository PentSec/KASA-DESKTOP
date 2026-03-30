package b50;

import c50.a;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import java.util.Queue;

/* JADX INFO: compiled from: TPAudioPreProcess.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c50.a<AudioFrame> f1020a;

    /* JADX INFO: compiled from: TPAudioPreProcess.java */
    public interface a {
        void a(long updateTimeMs);

        void e(AudioFrame frame);
    }

    public c(int sampleRate, final a callback) {
        c50.a<AudioFrame> aVar = new c50.a<>();
        this.f1020a = aVar;
        aVar.s(sampleRate);
        callback.getClass();
        aVar.v(new a.b() { // from class: b50.a
            @Override // c50.a.b
            public final void a(long j11) {
                callback.a(j11);
            }
        });
        aVar.p(new a.InterfaceC0045a() { // from class: b50.b
            @Override // c50.a.InterfaceC0045a
            public final void a(AudioProcessFrame audioProcessFrame) {
                callback.e((AudioFrame) audioProcessFrame);
            }
        });
    }

    public void a(int algorithm) {
        if (algorithm == 1) {
            this.f1020a.c(1);
            this.f1020a.w(true);
            return;
        }
        if (algorithm == 2) {
            this.f1020a.c(2);
            return;
        }
        if (algorithm == 4) {
            this.f1020a.c(3);
            this.f1020a.x(true);
        } else {
            if (algorithm == 8) {
                this.f1020a.c(6);
                return;
            }
            if (algorithm == 16) {
                this.f1020a.m(true, 3, 30);
                this.f1020a.c(5);
            } else {
                if (algorithm != 32) {
                    return;
                }
                this.f1020a.c(7);
            }
        }
    }

    public void b(boolean disable) {
        this.f1020a.h(disable);
    }

    public void c(int mode) {
        d(mode, false, false);
    }

    public void d(int mode, boolean reduce, boolean useVad) {
        this.f1020a.i(mode, reduce, useVad);
    }

    public void e(AudioFrame frame) {
        this.f1020a.k(frame);
    }

    public void f() {
        this.f1020a.z();
        this.f1020a.p(null);
        this.f1020a.d();
    }

    public void g(float farValue) {
        this.f1020a.o(farValue);
    }

    public void h(Queue<AudioFrame> refQueue) {
        this.f1020a.u(refQueue);
    }
}
