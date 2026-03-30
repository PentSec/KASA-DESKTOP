package jc0;

import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import mc0.e;
import mc0.f;
import nc0.c;

/* JADX INFO: compiled from: TPVideoOutputEngine.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements c, nc0.b, nc0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f79952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f79953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private mc0.b f79954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f79955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f79956e;

    public b(int dataSource) {
        this.f79952a = dataSource;
        this.f79956e = 0;
        k();
    }

    private void k() {
        int i11 = this.f79952a;
        if (i11 == 1) {
            this.f79953b = new e(this.f79956e);
        } else if (i11 == 2) {
            this.f79954c = new mc0.b();
        } else {
            if (i11 != 3) {
                return;
            }
            this.f79955d = new f();
        }
    }

    @Override // nc0.b, nc0.a
    public void a(StreamMediaData esBuffer) {
        mc0.b bVar = this.f79954c;
        if (bVar != null) {
            bVar.u(esBuffer);
        }
        e eVar = this.f79953b;
        if (eVar != null) {
            eVar.z(esBuffer);
        }
    }

    @Override // nc0.b
    public void b() {
        e eVar = this.f79953b;
        if (eVar != null) {
            eVar.l();
        }
    }

    @Override // nc0.b
    public boolean c() {
        e eVar = this.f79953b;
        if (eVar != null) {
            return eVar.v();
        }
        return false;
    }

    @Override // nc0.c
    @Nullable
    public byte[] d(byte[] data) {
        f fVar = this.f79955d;
        if (fVar != null) {
            return fVar.b(data);
        }
        return null;
    }

    @Override // nc0.c, nc0.b, nc0.a
    public void destroy() {
        f fVar = this.f79955d;
        if (fVar != null) {
            fVar.a();
        }
        mc0.b bVar = this.f79954c;
        if (bVar != null) {
            bVar.l();
        }
        e eVar = this.f79953b;
        if (eVar != null) {
            eVar.k();
        }
    }

    @Override // nc0.b
    public void e() {
        e eVar = this.f79953b;
        if (eVar != null) {
            eVar.C();
        }
    }

    @Override // nc0.a
    public void f(String mp4FileName) {
        mc0.b bVar = this.f79954c;
        if (bVar != null) {
            bVar.i(mp4FileName);
        }
    }

    @Override // nc0.a
    public void flush() {
        mc0.b bVar = this.f79954c;
        if (bVar != null) {
            bVar.n();
        }
    }

    @Override // nc0.a
    public void g(lc0.c callback) {
        mc0.b bVar = this.f79954c;
        if (bVar != null) {
            bVar.v(callback);
        }
    }

    @Override // nc0.b
    public void h() {
        e eVar = this.f79953b;
        if (eVar != null) {
            eVar.B(true);
        }
    }

    @Override // nc0.b
    public void i() {
        e eVar = this.f79953b;
        if (eVar != null) {
            eVar.G();
        }
    }

    @Override // nc0.b
    public void j(lc0.a callback) {
        e eVar = this.f79953b;
        if (eVar != null) {
            eVar.A(callback);
        }
    }

    public b(int dataSource, int trackInfo) {
        this.f79952a = dataSource;
        this.f79956e = trackInfo;
        k();
    }
}
