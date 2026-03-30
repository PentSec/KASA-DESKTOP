package a50;

import c50.a;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;

/* JADX INFO: compiled from: TPAudioPostProcess.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c50.a<AudioFrame> f116a;

    /* JADX INFO: compiled from: TPAudioPostProcess.java */
    public interface a {
        void e(AudioFrame frame);
    }

    public b(int sampleRate, final a callback) {
        c50.a<AudioFrame> aVar = new c50.a<>();
        this.f116a = aVar;
        aVar.s(sampleRate);
        callback.getClass();
        aVar.p(new a.InterfaceC0045a() { // from class: a50.a
            @Override // c50.a.InterfaceC0045a
            public final void a(AudioProcessFrame audioProcessFrame) {
                callback.e((AudioFrame) audioProcessFrame);
            }
        });
    }

    public void a() {
        this.f116a.d();
    }

    public void b(int algorithm) {
        if (algorithm == 2) {
            this.f116a.c(2);
            return;
        }
        if (algorithm == 4) {
            this.f116a.c(3);
            this.f116a.x(true);
        } else if (algorithm == 8) {
            this.f116a.c(6);
        } else {
            if (algorithm != 16) {
                return;
            }
            this.f116a.c(7);
        }
    }

    public void c(int mode) {
        d(mode, false, false);
    }

    public void d(int mode, boolean reduce, boolean useVad) {
        this.f116a.i(mode, reduce, useVad);
    }

    public void e(boolean isRunning) {
        this.f116a.j(isRunning);
    }

    public void f(AudioFrame frame) {
        this.f116a.l(frame);
    }

    public void g(int size) {
        this.f116a.t(size);
    }

    public void h() {
        this.f116a.y();
    }

    public void i() {
        this.f116a.A();
    }
}
