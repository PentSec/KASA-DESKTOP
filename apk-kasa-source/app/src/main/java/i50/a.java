package i50;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;

/* JADX INFO: compiled from: AVSyncImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements g50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h50.a f77829b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f77828a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g50.c f77830c = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g50.b f77831d = new c();

    public a(boolean isRealTime) {
        c(isRealTime);
    }

    private long k() {
        h50.a aVar = this.f77829b;
        if (aVar == null || aVar.g() <= 0) {
            return 0L;
        }
        return this.f77829b.g();
    }

    @Override // g50.c, g50.b
    public void a() {
        this.f77831d.a();
        this.f77830c.a();
        h50.a aVar = this.f77829b;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // g50.c
    public int b() {
        return this.f77830c.b();
    }

    @Override // g50.c, g50.b
    public void c(boolean isRealTime) {
        this.f77828a = isRealTime;
        this.f77830c.c(isRealTime);
        this.f77831d.c(isRealTime);
    }

    @Override // g50.c, g50.b
    public void d(h50.a clock) {
        this.f77829b = clock;
        this.f77830c.d(clock);
        this.f77831d.d(clock);
    }

    @Override // g50.c
    public void e(int ratio) {
        this.f77830c.e(ratio);
    }

    @Override // g50.b
    public void f(@NonNull AudioFrame frame) {
        this.f77831d.f(frame);
    }

    @Override // g50.c
    public void g(YUVBuffer buffer) {
        h50.a aVar = this.f77829b;
        if (aVar != null && aVar.d()) {
            this.f77829b.c(buffer.presentationTimeUs);
            start();
        }
        this.f77830c.g(buffer);
    }

    @Override // g50.b
    public void h(j50.a callback) {
        this.f77831d.h(callback);
    }

    @Override // g50.c
    public void i(j50.b callback) {
        this.f77830c.i(callback);
    }

    @Override // g50.a
    public void j(long ptsUs) {
        h50.a aVar;
        h50.a aVar2;
        if (this.f77828a || (aVar = this.f77829b) == null || aVar.d() || Math.abs(ptsUs - k()) <= 1000000 || (aVar2 = this.f77829b) == null) {
            return;
        }
        aVar2.c(ptsUs);
    }

    @Override // g50.c, g50.b
    public void pause() {
        this.f77831d.pause();
        this.f77830c.pause();
        h50.a aVar = this.f77829b;
        if (aVar != null) {
            aVar.pause();
        }
    }

    @Override // g50.c, g50.b
    public void reset() {
        this.f77831d.reset();
        this.f77830c.reset();
        h50.a aVar = this.f77829b;
        if (aVar != null) {
            aVar.reset();
        }
    }

    @Override // g50.c, g50.b
    public void start() {
        this.f77831d.start();
        this.f77830c.start();
    }
}
