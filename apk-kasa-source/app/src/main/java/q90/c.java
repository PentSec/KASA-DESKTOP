package q90;

import android.text.TextUtils;
import n90.e;
import r90.j;
import v70.d;

/* JADX INFO: compiled from: P2PMiddleWare.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h90.a f87046c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f87048e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o90.a f87052i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p90.b f87047d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f87049f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f87050g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f87051h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f87053j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j90.a<byte[]> f87054k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final j90.a<byte[]> f87055l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final k90.a f87056m = new C0691c();

    /* JADX INFO: compiled from: P2PMiddleWare.java */
    class a implements j90.a<byte[]> {
        a() {
        }

        @Override // j90.a
        public void a() {
            try {
                d.c(c.this.f87044a, "连接失败，线程唤醒" + System.currentTimeMillis());
                synchronized (c.this.f87050g) {
                    if (c.this.f87053j) {
                        d.c(c.this.f87044a, "relay预连接失败");
                        c.this.f87049f = l90.a.f81766c;
                    }
                    c.this.f87050g.notifyAll();
                }
            } catch (IllegalMonitorStateException e11) {
                e11.printStackTrace();
            }
        }

        @Override // j90.a
        public void c() {
            try {
                d.c(c.this.f87044a, "连接成功，线程唤醒" + System.currentTimeMillis());
                if (c.this.f87053j) {
                    c.this.f87048e = l90.a.f81765b;
                    d.c(c.this.f87044a, "relay预连接成功");
                } else {
                    c cVar = c.this;
                    cVar.f87048e = cVar.f87047d.j();
                }
                synchronized (c.this.f87050g) {
                    c cVar2 = c.this;
                    cVar2.f87049f = cVar2.f87048e;
                    c.this.f87050g.notifyAll();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // j90.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(byte[] data) {
            c.this.f87047d.g(data);
        }
    }

    /* JADX INFO: compiled from: P2PMiddleWare.java */
    class b implements j90.a<byte[]> {
        b() {
        }

        @Override // j90.a
        public void a() {
            d.a("local server start failure");
        }

        @Override // j90.a
        public void c() {
            d.a("local server start successfully");
        }

        @Override // j90.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(byte[] data) {
            c.this.f87046c.g(data);
        }
    }

    /* JADX INFO: renamed from: q90.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: P2PMiddleWare.java */
    class C0691c implements k90.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87059a = -2099;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f87060b = -2099;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f87061c;

        C0691c() {
        }

        @Override // k90.a
        public int a() {
            return this.f87059a;
        }

        @Override // k90.a
        public void b(int status, Exception e11) {
            c.this.f87051h = status;
            if (c.this.f87052i != null) {
                c.this.f87052i.c(c.this.f87045b, status, e11);
            }
        }

        @Override // k90.a
        public void c(String message) {
            this.f87061c = message;
            if (c.this.f87049f > 0 && TextUtils.equals(String.valueOf(-11001), this.f87061c)) {
                c.this.n();
                return;
            }
            m90.d dVar = new m90.d("error", message);
            dVar.a(-1);
            c.this.f87054k.b(e.a(dVar).getBytes());
        }

        @Override // k90.a
        public void d(int error) {
            this.f87059a = error;
        }

        @Override // k90.a
        public void e(int error) {
            this.f87060b = error;
        }
    }

    public c(int id2) {
        this.f87045b = id2;
        this.f87044a = "midlleware" + id2;
    }

    protected int A(m90.b device, int streamType, int resolution, int timeout) {
        this.f87046c.j(this.f87053j);
        this.f87046c.b(device, streamType, resolution);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            d.c(this.f87044a, "线程等待" + jCurrentTimeMillis);
            synchronized (this.f87050g) {
                this.f87050g.wait(timeout);
            }
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return this.f87049f;
    }

    protected void n() {
        this.f87047d.e();
        this.f87046c.e();
        synchronized (this.f87050g) {
            this.f87050g.notifyAll();
        }
    }

    protected int o() {
        return this.f87051h;
    }

    protected int p() {
        return this.f87056m.a();
    }

    public k90.a q() {
        return this.f87056m;
    }

    protected j90.a<byte[]> r() {
        return this.f87055l;
    }

    protected j90.a<byte[]> s() {
        return this.f87054k;
    }

    protected com.tplink.libtpp2prelay.bean.c t() {
        h90.a aVar = this.f87046c;
        if (aVar instanceof j) {
            return ((j) aVar).x();
        }
        return null;
    }

    protected aa0.b u() {
        h90.a aVar = this.f87046c;
        if (aVar instanceof z90.a) {
            return ((z90.a) aVar).r();
        }
        return null;
    }

    protected void v(p90.b localProxyServer) {
        this.f87047d = localProxyServer;
    }

    protected void w(h90.a p2pContext) {
        this.f87046c = p2pContext;
    }

    public void x(boolean preConnection) {
        this.f87053j = preConnection;
    }

    protected void y(w90.b callback) {
        h90.a aVar = this.f87046c;
        if (aVar == null || !(aVar instanceof j)) {
            return;
        }
        ((j) aVar).L(callback);
    }

    public void z(o90.a statusCallback) {
        this.f87052i = statusCallback;
    }
}
