package uc0;

import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CameraVodConnection.java */
/* JADX INFO: loaded from: classes6.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f90731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f90732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f90733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f90734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f90735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f90736g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f90740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f90741l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f90742m = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f90744o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicBoolean f90745p = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f90746q = new AtomicBoolean(true);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f90747r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f90748s = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private e f90749t = new C0749b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private e f90750u = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicBoolean f90737h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AtomicBoolean f90738i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AtomicBoolean f90739j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f90743n = 1;

    /* JADX INFO: compiled from: CameraVodConnection.java */
    class a implements e {
        a() {
        }

        @Override // uc0.e
        public void e(d connection) {
            synchronized (b.this.f90741l) {
                if (b.this.f90735f != null) {
                    db0.a.d().b(b.this.f90735f.getPortId(), b.this.f90735f.getDeviceModel());
                }
                b.this.f90735f = null;
                if (b.this.f90739j.get()) {
                    db0.a.d().b(connection.getPortId(), connection.getDeviceModel());
                } else {
                    b.this.f90735f = connection;
                    if (b.this.f90740k != null) {
                        b.this.f90740k.e(connection);
                    }
                }
            }
            b.this.f90737h.set(false);
            b.this.f90743n = 1;
        }

        @Override // uc0.e
        public void l(NatBean natBean) {
            b.this.f90745p.set(false);
            if (!b.this.f90739j.get() && !b.this.f90738i.get() && b.this.f90736g == null && b.this.f90740k != null) {
                b.this.f90740k.l(natBean);
            }
            b.this.f90737h.set(false);
        }

        @Override // uc0.e
        public void n(d connection) {
            b.this.f90745p.set(false);
            if (b.this.f90740k != null) {
                b.this.f90740k.n(connection);
            }
            b.this.f90737h.set(false);
        }
    }

    /* JADX INFO: renamed from: uc0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraVodConnection.java */
    class C0749b implements e {
        C0749b() {
        }

        @Override // uc0.e
        public void e(d connection) {
            synchronized (b.this.f90742m) {
                if (b.this.f90736g != null) {
                    db0.a.d().b(b.this.f90736g.getPortId(), b.this.f90736g.getDeviceModel());
                }
                b.this.f90736g = null;
                if (b.this.f90739j.get()) {
                    db0.a.d().b(connection.getPortId(), connection.getDeviceModel());
                } else {
                    b.this.f90736g = connection;
                    if (b.this.f90740k != null) {
                        b.this.f90740k.e(connection);
                    }
                }
            }
            b.this.f90738i.set(false);
        }

        @Override // uc0.e
        public void l(NatBean natBean) {
            if (m40.c.v(b.this.f90730a) && natBean != null && MediaException.isSpecifiedError(natBean.getErrorCode())) {
                if (b.this.f90740k != null) {
                    b.this.f90740k.l(natBean);
                }
            } else if (!b.this.f90739j.get() && !b.this.f90737h.get() && b.this.f90735f == null && b.this.f90740k != null) {
                b.this.f90740k.l(natBean);
            }
            b.this.f90738i.set(false);
        }

        @Override // uc0.e
        public void n(d connection) {
            if (b.this.f90740k != null) {
                b.this.f90740k.n(connection);
            }
            b.this.f90738i.set(false);
        }
    }

    /* JADX INFO: compiled from: CameraVodConnection.java */
    class c implements e {
        c() {
        }

        @Override // uc0.e
        public void e(d connection) {
            if (b.this.f90740k != null) {
                b.this.f90740k.e(connection);
            }
        }

        @Override // uc0.e
        public void l(NatBean natBean) {
            if (b.this.f90740k != null) {
                b.this.f90740k.l(natBean);
            }
        }

        @Override // uc0.e
        public void n(d connection) {
            if (b.this.f90740k != null) {
                b.this.f90740k.n(connection);
            }
        }
    }

    b(String deviceIdMD5) {
        this.f90730a = deviceIdMD5;
    }

    private void o() {
        synchronized (this.f90741l) {
            d dVar = this.f90735f;
            if (dVar != null) {
                e eVar = this.f90740k;
                if (eVar != null) {
                    eVar.e(dVar);
                }
            } else {
                if (this.f90737h.get()) {
                    return;
                }
                this.f90737h.set(true);
                this.f90743n++;
                uc0.c.b(this.f90730a, 16, this.f90731b, this.f90732c, this.f90733d, this.f90734e, this.f90748s);
            }
        }
    }

    private void p() {
        synchronized (this.f90742m) {
            d dVar = this.f90736g;
            if (dVar != null) {
                e eVar = this.f90740k;
                if (eVar != null) {
                    eVar.e(dVar);
                }
            } else {
                if (this.f90738i.get()) {
                    return;
                }
                this.f90738i.set(true);
                uc0.c.b(this.f90730a, 0, this.f90731b, this.f90732c, this.f90733d, this.f90734e, this.f90749t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        uc0.c.b(this.f90730a, 17, this.f90731b, this.f90732c, this.f90733d, this.f90734e, this.f90750u);
    }

    public void A(boolean supportFilter) {
        this.f90734e = supportFilter;
    }

    void B(e connectionCallback) {
        this.f90740k = connectionCallback;
    }

    public void C(boolean skip) {
        this.f90745p.set(skip);
    }

    void q() {
        this.f90739j.set(false);
        if (m40.c.k(this.f90730a)) {
            if (this.f90740k != null) {
                NatBean natBean = new NatBean();
                natBean.setDeviceIdMD5(this.f90730a);
                this.f90740k.l(natBean);
                return;
            }
            return;
        }
        if (m40.c.l(this.f90730a)) {
            uc0.c.b(this.f90730a, 256, this.f90731b, this.f90732c, this.f90733d, this.f90734e, this.f90750u);
            return;
        }
        if (gb0.c.i(this.f90730a) && gb0.c.j(this.f90730a)) {
            this.f90746q.set(false);
            uc0.c.b(this.f90730a, 17, this.f90731b, this.f90732c, this.f90733d, this.f90734e, this.f90750u);
            return;
        }
        if (!m40.c.n(this.f90730a) && !m40.c.s(this.f90730a)) {
            if (this.f90740k != null) {
                NatBean natBean2 = new NatBean();
                natBean2.setDeviceIdMD5(this.f90730a);
                this.f90740k.l(natBean2);
                return;
            }
            return;
        }
        if (m40.c.r(this.f90730a) && k40.a.v() && !this.f90747r.get()) {
            if (this.f90743n < 3 || !k40.a.w()) {
                o();
            } else {
                v70.d.e("CameraVodConnection", "vod p2p invalid, RetryTime " + this.f90743n);
                this.f90745p.set(false);
            }
        }
        if (k40.a.w() && (this.f90747r.get() || !this.f90745p.get())) {
            this.f90747r.set(false);
            p();
        }
        if (gb0.c.i(this.f90730a) && gb0.c.k(this.f90730a) && this.f90746q.get()) {
            this.f90746q.set(false);
            gb0.c.c(this.f90730a, 1, new Runnable() { // from class: uc0.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f90729a.r();
                }
            });
        }
    }

    void s() {
        t();
        this.f90743n = 1;
        this.f90745p.set(false);
    }

    void t() {
        this.f90739j.set(true);
        u(16);
        u(0);
    }

    void u(int connectionType) {
        if (connectionType == 0) {
            synchronized (this.f90742m) {
                if (this.f90736g != null) {
                    v70.d.e("CameraVodConnection", "release vod video" + this.f90736g.toString());
                    db0.a.d().b(this.f90736g.getPortId(), this.f90736g.getDeviceModel());
                }
                this.f90736g = null;
            }
            return;
        }
        if (connectionType == 16) {
            synchronized (this.f90741l) {
                if (this.f90735f != null) {
                    v70.d.e("CameraVodConnection", "release vod video" + this.f90735f.toString());
                    db0.a.d().b(this.f90735f.getPortId(), this.f90735f.getDeviceModel());
                }
                this.f90735f = null;
            }
        }
    }

    public void v() {
        this.f90743n = 1;
    }

    public void w(long endTime) {
        this.f90732c = endTime;
    }

    public void x(int[] eventType) {
        this.f90733d = eventType;
    }

    public void y(boolean isForce) {
        this.f90747r.set(isForce);
        if (this.f90743n > 3) {
            this.f90743n = 3;
        }
    }

    public void z(long startTime) {
        this.f90731b = startTime;
    }

    b(String deviceIdMD5, long startTime, long endTime, int[] eventType, boolean supportFilter) {
        this.f90730a = deviceIdMD5;
        this.f90731b = startTime;
        this.f90732c = endTime;
        this.f90733d = eventType;
        this.f90734e = supportFilter;
    }
}
