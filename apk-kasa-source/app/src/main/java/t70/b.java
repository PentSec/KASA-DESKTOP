package t70;

import android.util.Log;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CameraLiveConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f89967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f89968b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private t70.e f89974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private t70.e f89975i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BitStreamType f89982p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89971e = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f89977k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f89978l = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f89981o = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f89984r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AtomicBoolean f89985s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AtomicBoolean f89986t = new AtomicBoolean(true);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicInteger f89987u = new AtomicInteger(0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AtomicBoolean f89988v = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private t70.e f89989w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private t70.e f89990x = new C0736b();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private t70.e f89991y = new c();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final g f89992z = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<t70.d> f89969c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<t70.d> f89970d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f89972f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicBoolean f89973g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f89979m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f89980n = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f89983q = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AtomicBoolean f89976j = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CameraLiveConnection.java */
    class a implements t70.e {
        a() {
        }

        @Override // t70.e
        public void q(List<t70.d> connections) {
            b.this.f89971e = true;
            b.this.f89985s.set(false);
            b.t(b.this);
            if (!b.this.f89976j.get() || b.this.f89968b) {
                if (b.this.f89974h != null) {
                    b.this.f89974h.q(connections);
                }
            } else if (b.this.f89975i != null) {
                b.this.f89975i.q(connections);
            }
        }

        @Override // t70.e
        public void r(NatBean natBean) {
            b.this.f89973g.set(false);
            b.this.f89971e = true;
            b.this.f89985s.set(false);
            b.t(b.this);
            if (!b.this.f89976j.get() || b.this.f89972f.get() || b.this.f89970d.size() > 0 || b.this.f89975i == null) {
                return;
            }
            b.this.f89975i.r(natBean);
        }

        @Override // t70.e
        public void u(List<t70.d> connections) {
            v70.d.e("CameraLiveConnection", b.this.f89967a + " onLiveConnectionSuccess");
            b.this.A();
            synchronized (b.this.f89977k) {
                Iterator<t70.d> it = connections.iterator();
                while (it.hasNext()) {
                    b.this.f89969c.add(it.next().mo112clone());
                }
            }
            b.this.f89973g.set(false);
            b.this.f89971e = false;
            if (b.this.f89976j.get()) {
                if (b.this.f89975i != null) {
                    b.this.f89975i.u(connections);
                }
            } else if (b.this.f89974h != null) {
                b.this.f89974h.u(connections);
            }
        }
    }

    /* JADX INFO: renamed from: t70.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraLiveConnection.java */
    class C0736b implements t70.e {
        C0736b() {
        }

        @Override // t70.e
        public void q(List<t70.d> connections) {
            if (!b.this.f89976j.get() || b.this.f89968b || b.this.f89975i == null) {
                return;
            }
            b.this.f89975i.q(connections);
        }

        @Override // t70.e
        public void r(NatBean natBean) {
            b.this.f89972f.set(false);
            if (!b.this.f89976j.get() || b.this.f89968b) {
                return;
            }
            if (m40.c.v(b.this.f89967a) && natBean != null && MediaException.isSpecifiedError(natBean.getErrorCode())) {
                if (b.this.f89975i != null) {
                    b.this.f89975i.r(natBean);
                }
            } else {
                if (b.this.f89973g.get() || b.this.f89969c.size() > 0 || b.this.f89975i == null) {
                    return;
                }
                b.this.f89975i.r(natBean);
            }
        }

        @Override // t70.e
        public void u(List<t70.d> connections) {
            b.this.f89972f.set(false);
            if (b.this.f89968b || !b.this.f89976j.get()) {
                for (t70.d dVar : connections) {
                    v70.d.e("CameraLiveConnection", b.this.f89967a + " connection destroy" + dVar.toString());
                    db0.a.d().b(dVar.getPortId(), dVar.getDeviceModel());
                }
                return;
            }
            b.this.D(0);
            synchronized (b.this.f89978l) {
                Iterator<t70.d> it = connections.iterator();
                while (it.hasNext()) {
                    b.this.f89970d.add(it.next().mo112clone());
                }
            }
            if (b.this.f89975i != null) {
                b.this.f89975i.u(connections);
            }
        }
    }

    /* JADX INFO: compiled from: CameraLiveConnection.java */
    class c implements t70.e {
        c() {
        }

        @Override // t70.e
        public void q(List<t70.d> connections) {
            if (!b.this.f89976j.get() || b.this.f89968b || b.this.f89975i == null) {
                return;
            }
            b.this.f89975i.q(connections);
        }

        @Override // t70.e
        public void r(NatBean natBean) {
            if (!b.this.f89976j.get() || b.this.f89968b || b.this.f89975i == null) {
                return;
            }
            b.this.f89975i.r(natBean);
        }

        @Override // t70.e
        public void u(List<t70.d> connections) {
            if (!b.this.f89976j.get() || b.this.f89968b || b.this.f89975i == null) {
                return;
            }
            b.this.f89975i.u(connections);
        }
    }

    /* JADX INFO: compiled from: CameraLiveConnection.java */
    class d implements g {
        d() {
        }

        @Override // t70.g
        public void finish() {
            synchronized (b.this.f89981o) {
                b.this.f89979m = false;
                if (!b.this.f89980n) {
                    v70.d.c("PreRelayConnection", "relay预连接创建完成，没有正在等待relay预连接的请求，不做任何操作！！！");
                    return;
                }
                b.this.f89980n = false;
                v70.d.c("PreRelayConnection", "relay预连接创建完成，有正在等待relay预连接的请求，即将开始创建relay连接！！！");
                b.this.x();
            }
        }
    }

    /* JADX INFO: compiled from: CameraLiveConnection.java */
    class e implements Comparator<t70.d> {
        e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(t70.d o12, t70.d o22) {
            return Long.compare(o12.getCreateTime(), o22.getCreateTime()) * (-1);
        }
    }

    public b(String deviceIdMD5) {
        this.f89967a = deviceIdMD5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        t70.c.a(this.f89967a, 17, this.f89991y, this.f89982p);
    }

    static /* synthetic */ int t(b bVar) {
        int i11 = bVar.f89983q;
        bVar.f89983q = i11 + 1;
        return i11;
    }

    private void v() {
        boolean z11;
        if (this.f89973g.get()) {
            v70.d.e("CameraLiveConnection", this.f89967a + " p2pRequesting reject this one " + Log.getStackTraceString(new Exception("")));
            return;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this.f89977k) {
            if (this.f89969c.size() > 0) {
                Iterator<t70.d> it = this.f89969c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            z11 = false;
                            break;
                        }
                    } else {
                        z11 = true;
                        break;
                    }
                }
                if (z11) {
                    if (!this.f89976j.get()) {
                        return;
                    }
                    for (t70.d dVar : this.f89969c) {
                        if (dVar.b()) {
                            t70.d dVarMo112clone = dVar.mo112clone();
                            BitStreamType bitStreamType = this.f89982p;
                            if (bitStreamType != null) {
                                dVarMo112clone.setBitStreamType(bitStreamType);
                            }
                            dVarMo112clone.setP2PPreConnection(true);
                            arrayList.add(dVarMo112clone);
                        }
                    }
                }
            }
            if (arrayList.size() <= 0) {
                this.f89973g.set(true);
                t70.c.a(this.f89967a, 16, this.f89989w, this.f89982p);
            } else {
                t70.e eVar = this.f89975i;
                if (eVar != null) {
                    eVar.u(arrayList);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f89978l) {
            if (this.f89970d.size() > 0) {
                Iterator<t70.d> it = this.f89970d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = true;
                        break;
                    } else if (it.next() == null) {
                        z11 = false;
                        break;
                    }
                }
                if (z11) {
                    if (!this.f89976j.get()) {
                        return;
                    }
                    Iterator<t70.d> it2 = this.f89970d.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next().mo112clone());
                    }
                }
            }
            if (arrayList.size() > 0) {
                t70.e eVar = this.f89975i;
                if (eVar != null) {
                    eVar.u(arrayList);
                    return;
                }
                return;
            }
            if (this.f89972f.get()) {
                return;
            }
            synchronized (this.f89981o) {
                if (this.f89979m) {
                    v70.d.c("PreRelayConnection", "有正在创建的relay预连接，将等待relay预连接创建完成！！！");
                    this.f89980n = true;
                } else {
                    v70.d.c("PreRelayConnection", "没有正在创建的relay预连接，即将开始创建relay连接！！！");
                    this.f89972f.set(true);
                    t70.c.a(this.f89967a, 0, this.f89990x, this.f89982p);
                }
            }
        }
    }

    void A() {
        synchronized (this.f89977k) {
            if (this.f89969c.size() > 0) {
                for (t70.d dVar : this.f89969c) {
                    if (dVar != null) {
                        v70.d.e("CameraLiveConnection", this.f89967a + " connection destroy" + dVar.toString());
                        db0.a.d().b(dVar.getPortId(), dVar.getDeviceModel());
                    }
                }
                this.f89969c.clear();
            }
        }
    }

    void B() {
        synchronized (this.f89978l) {
            if (this.f89970d.size() > 0) {
                for (t70.d dVar : this.f89970d) {
                    if (dVar != null) {
                        v70.d.e("CameraLiveConnection", this.f89967a + " connection destroy" + dVar.toString());
                        db0.a.d().b(dVar.getPortId(), dVar.getDeviceModel());
                    }
                }
                this.f89970d.clear();
            }
        }
    }

    void C() {
        P(false);
        M(true);
        this.f89972f.set(false);
        B();
        synchronized (this.f89977k) {
            if (this.f89969c.isEmpty()) {
                return;
            }
            this.f89973g.set(false);
            E();
        }
    }

    void D(int connectionType) {
        if (connectionType == 0) {
            this.f89972f.set(false);
            M(true);
            B();
        } else if (16 == connectionType) {
            this.f89973g.set(false);
            A();
        }
    }

    void E() {
        synchronized (this.f89977k) {
            if (!this.f89969c.isEmpty()) {
                Collections.sort(this.f89969c, new e());
                ArrayList arrayList = new ArrayList();
                Iterator<t70.d> it = this.f89969c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    t70.d next = it.next();
                    if (next != null && next.c()) {
                        it.remove();
                        next.setCreateTime(System.currentTimeMillis());
                        arrayList.add(next);
                        break;
                    }
                }
                if (this.f89969c.size() > 0) {
                    for (t70.d dVar : this.f89969c) {
                        if (dVar != null) {
                            v70.d.e("CameraLiveConnection", this.f89967a + " connection destroy" + dVar.toString());
                            db0.a.d().b(dVar.getPortId(), dVar.getDeviceModel());
                        }
                    }
                    this.f89969c.clear();
                }
                this.f89969c.addAll(arrayList);
            }
        }
    }

    void F() {
        if (this.f89976j.get()) {
            return;
        }
        A();
    }

    String G() {
        return this.f89967a;
    }

    boolean H() {
        boolean zIsEmpty;
        synchronized (this.f89977k) {
            zIsEmpty = this.f89969c.isEmpty();
        }
        return zIsEmpty;
    }

    boolean I() {
        boolean z11;
        synchronized (this.f89977k) {
            z11 = false;
            boolean z12 = this.f89969c.size() > 0;
            if (z12) {
                for (t70.d dVar : this.f89969c) {
                    if (dVar == null || !dVar.b()) {
                        break;
                    }
                }
                z11 = z12;
            } else {
                z11 = z12;
            }
        }
        return z11;
    }

    public void K() {
        this.f89971e = false;
    }

    public void L() {
        this.f89983q = 1;
        this.f89985s.set(false);
    }

    void M(boolean destroy) {
        this.f89968b = destroy;
    }

    public void N(boolean isForce) {
        this.f89988v.set(isForce);
        if (this.f89983q > 3) {
            this.f89983q = 3;
        }
    }

    public void O(boolean isForce) {
        this.f89987u.set(isForce ? this.f89987u.get() + 1 : 0);
    }

    public void P(boolean live) {
        this.f89976j.set(live);
    }

    void Q(t70.e liveConnectionCallback) {
        this.f89975i = liveConnectionCallback;
    }

    void R(t70.e preConnectionCallback) {
        this.f89974h = preConnectionCallback;
    }

    public void S(BitStreamType resolutionType) {
        this.f89982p = resolutionType;
    }

    public void T(boolean skip) {
        this.f89985s.set(skip);
        U(skip);
        if (skip) {
            this.f89983q = 1;
        } else {
            this.f89983q++;
        }
    }

    void U(boolean connectSuccess) {
        synchronized (this.f89977k) {
            if (this.f89969c.size() == 1) {
                t70.d dVar = this.f89969c.get(0);
                if (connectSuccess) {
                    dVar.setCreateTime(System.currentTimeMillis());
                } else {
                    dVar.setCreateTime(0L);
                }
            }
        }
    }

    void u() {
        P(true);
        M(false);
        if (m40.c.k(this.f89967a)) {
            if (this.f89975i != null) {
                NatBean natBean = new NatBean();
                natBean.setDeviceIdMD5(this.f89967a);
                this.f89975i.r(natBean);
                return;
            }
            return;
        }
        if (m40.c.l(this.f89967a) && this.f89987u.get() < 2) {
            t70.c.a(this.f89967a, 256, this.f89991y, this.f89982p);
            return;
        }
        if (gb0.c.i(this.f89967a) && gb0.c.j(this.f89967a)) {
            this.f89986t.set(false);
            t70.c.a(this.f89967a, 17, this.f89991y, this.f89982p);
            return;
        }
        if (!m40.c.n(this.f89967a) && this.f89987u.get() < 2) {
            if (this.f89975i != null) {
                NatBean natBean2 = new NatBean();
                natBean2.setDeviceIdMD5(this.f89967a);
                this.f89975i.r(natBean2);
                return;
            }
            return;
        }
        this.f89987u.set(0);
        if (m40.c.r(this.f89967a) && k40.a.o() && !this.f89988v.get()) {
            v();
        }
        if (k40.a.p() && (this.f89988v.get() || !this.f89985s.get())) {
            this.f89988v.set(false);
            x();
        }
        if (gb0.c.i(this.f89967a) && gb0.c.k(this.f89967a) && this.f89986t.get()) {
            this.f89986t.set(false);
            gb0.c.c(this.f89967a, 0, new Runnable() { // from class: t70.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f89966a.J();
                }
            });
        }
    }

    void w() {
        if (!k40.a.s() || this.f89971e || this.f89976j.get()) {
            return;
        }
        if (this.f89983q <= 3) {
            v();
            return;
        }
        v70.d.e("CameraLiveConnection", "PreConnection p2pInvalid RetryTime " + this.f89983q);
        this.f89971e = true;
        this.f89985s.set(false);
    }

    void y() {
        if (this.f89972f.get()) {
            v70.d.c("PreRelayConnection", "有正在创建的relay连接, 暂时不对这种情况进行处理");
        }
        synchronized (this.f89981o) {
            if (this.f89979m) {
                v70.d.c("PreRelayConnection", "有正在创建的relay预连接，不再进行创建！！！");
                return;
            }
            v70.d.c("PreRelayConnection", "没有正在创建的relay预连接，即将开始创建！！！");
            this.f89979m = true;
            t70.c.b(this.f89967a, 0, this.f89982p, this.f89992z);
        }
    }

    void z() {
        P(false);
        M(true);
        this.f89972f.set(false);
        B();
        this.f89973g.set(false);
        A();
    }
}
