package y20;

import android.text.TextUtils;
import com.tplink.libtapocameranetwork.common.CameraErrorCode;
import com.tplink.libtapocameranetwork.model.Account;
import com.tplink.libtapocameranetwork.model.LoginResult;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtapocameranetwork.net.CameraException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import u20.d8;
import u20.z7;
import y20.q;

/* JADX INFO: compiled from: LocalCameraTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class q extends z7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private z f93008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f93009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y f93010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y f93011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Account f93012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f93013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile long f93014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f93015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.subjects.c<o20.a<String>> f93016k = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f93017l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private io.reactivex.disposables.a f93018m = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ze0.q<String> f93019n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ze0.q<String> f93020o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ze0.q<String> f93021p;

    /* JADX INFO: compiled from: LocalCameraTransport.java */
    class a extends ze0.q<String> {
        a() {
        }

        @Override // ze0.q
        protected void Q0(ze0.v<? super String> vVar) {
            vVar.onNext(q.this.f93009d);
            vVar.onComplete();
        }
    }

    /* JADX INFO: compiled from: LocalCameraTransport.java */
    class b implements df0.l<Integer, ze0.t<String>> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String c(Response response) throws Exception {
            return ((LoginResult) response.getResult()).getToken();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(Integer num) throws Exception {
            if (q.this.f93015j) {
                throw new Exception("needSyncPassword");
            }
            if (q.this.f93012g == null || q.this.f93011f == null) {
                throw new Exception("param is null");
            }
            return q.this.f93011f.d(q.this.f93012g).i0(new df0.l() { // from class: y20.r
                @Override // df0.l
                public final Object apply(Object obj) {
                    return q.b.c((Response) obj);
                }
            });
        }
    }

    public q(z zVar) {
        ze0.q<String> qVarP = ze0.q.h0(0).P(new b());
        this.f93020o = qVarP;
        this.f93021p = ze0.q.l(this.f93019n, qVarP).N(new df0.n() { // from class: y20.b
            @Override // df0.n
            public final boolean test(Object obj) {
                return q.dd((String) obj);
            }
        }).O().m();
        this.f93008c = zVar;
        this.f93012g = new Account("admin", zVar.c(), false);
        d8 d8Var = new d8(null);
        this.f93010e = d8Var.c(zVar.d(), null, null, zVar.a(), true);
        this.f93011f = d8Var.c(zVar.d(), null, null, zVar.a(), false);
    }

    private void Sc(Throwable th2) {
        if (Yc(th2)) {
            Va(false);
        }
    }

    private boolean Vc() {
        return System.currentTimeMillis() - this.f93014i <= 5000;
    }

    private boolean Wc(Throwable th2) {
        return (th2 instanceof SocketException) && "Connection reset".equals(th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Xc(Throwable th2) {
        if (th2 instanceof CameraException) {
            CameraException cameraException = (CameraException) th2;
            if (CameraErrorCode.SESSION_EXPIRED.isEqual(cameraException.getErrorCode())) {
                if (!this.f93013h && !Vc()) {
                    this.f93009d = null;
                    this.f93012g = new Account("admin", this.f93008c.c(), false);
                }
                return true;
            }
            if (CameraErrorCode.FFS_NONE_PWD.isEqual(cameraException.getErrorCode())) {
                if (!this.f93013h && !Vc()) {
                    this.f93009d = null;
                    this.f93012g = new Account("admin", this.f93008c.b(), false);
                }
                return true;
            }
        }
        return Wc(th2);
    }

    private boolean Yc(Throwable th2) {
        return (th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof ConnectException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException) || ((th2 instanceof HttpException) && ((HttpException) th2).code() >= 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(io.reactivex.disposables.b bVar) throws Exception {
        qd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t ad(o20.a aVar) throws Exception {
        return aVar.a() == null ? ze0.q.L(aVar.b()) : this.f93010e.b((String) aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void bd(io.reactivex.disposables.b bVar) throws Exception {
        qd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t cd(o20.a aVar) throws Exception {
        return aVar.a() == null ? ze0.q.L(aVar.b()) : ze0.q.h0((String) aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean dd(String str) throws Exception {
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ed(io.reactivex.disposables.b bVar) throws Exception {
        qd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t fd(Request request, o20.a aVar) throws Exception {
        return aVar.a() == null ? ze0.q.L(aVar.b()) : this.f93010e.e((String) aVar.a(), request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(Throwable th2) throws Exception {
        th2.printStackTrace();
        Sc(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hd(io.reactivex.disposables.b bVar) throws Exception {
        qd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t id(Request request, o20.a aVar) throws Exception {
        return aVar.a() == null ? ze0.q.L(aVar.b()) : this.f93010e.f((String) aVar.a(), request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(Throwable th2) throws Exception {
        th2.printStackTrace();
        Sc(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd() throws Exception {
        this.f93013h = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ld(String str) throws Exception {
        this.f93015j = false;
        this.f93009d = str;
        this.f93014i = System.currentTimeMillis();
        this.f93016k.onNext(new o20.a<>(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void md(Throwable th2) throws Exception {
        this.f93009d = null;
        this.f93016k.onNext(new o20.a<>(th2));
        th2.printStackTrace();
        if ((th2 instanceof CameraException) && CameraErrorCode.SESSION_EXPIRED.isEqual(((CameraException) th2).getErrorCode())) {
            this.f93015j = true;
            Va(false);
        }
    }

    private void qd() {
        if (!TextUtils.isEmpty(this.f93009d)) {
            this.f93016k.onNext(new o20.a<>(this.f93009d));
            return;
        }
        synchronized (this.f93017l) {
            if (!this.f93013h || TextUtils.isEmpty(this.f93009d)) {
                this.f93013h = true;
                this.f93018m.c(this.f93021p.A(new df0.a() { // from class: y20.o
                    @Override // df0.a
                    public final void run() throws Exception {
                        this.f93006a.kd();
                    }
                }).N0(new df0.g() { // from class: y20.p
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f93007a.ld((String) obj);
                    }
                }, new df0.g() { // from class: y20.c
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f92993a.md((Throwable) obj);
                    }
                }));
            }
        }
    }

    @Override // u20.z7
    public void Aa() {
        super.Aa();
        this.f93018m.dispose();
    }

    @Override // u20.z7
    public ze0.q<Response<Wrappers>> Ca(final Request<MultipleRequest> request) {
        return this.f93016k.W0(1L).H(new df0.g() { // from class: y20.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93002a.ed((io.reactivex.disposables.b) obj);
            }
        }).P(new df0.l() { // from class: y20.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f93003a.fd(request, (o20.a) obj);
            }
        }).A0(1L, new j(this)).E(new df0.g() { // from class: y20.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93005a.gd((Throwable) obj);
            }
        });
    }

    @Override // u20.z7
    public ze0.q<Response<MultipleResponse>> Da(final Request<MultipleRequest> request) {
        return this.f93016k.W0(1L).H(new df0.g() { // from class: y20.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92997a.hd((io.reactivex.disposables.b) obj);
            }
        }).P(new df0.l() { // from class: y20.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f92998a.id(request, (o20.a) obj);
            }
        }).A0(1L, new j(this)).E(new df0.g() { // from class: y20.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f93001a.jd((Throwable) obj);
            }
        });
    }

    @Override // u20.z7
    protected ze0.q<Response<Wrappers>> Ea(Request request) {
        return this.f93010e.g(request);
    }

    public ze0.q<ResponseBody> Tc() {
        return this.f93016k.W0(1L).H(new df0.g() { // from class: y20.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92995a.Zc((io.reactivex.disposables.b) obj);
            }
        }).P(new df0.l() { // from class: y20.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f92996a.ad((o20.a) obj);
            }
        });
    }

    public z Uc() {
        return this.f93008c;
    }

    public ze0.q<String> nd(Account account) {
        if (account != null && (this.f93012g == null || !account.getPassword().equals(this.f93012g.getPassword()))) {
            this.f93012g = account;
        }
        return this.f93016k.W0(1L).H(new df0.g() { // from class: y20.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92994a.bd((io.reactivex.disposables.b) obj);
            }
        }).P(new df0.l() { // from class: y20.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return q.cd((o20.a) obj);
            }
        });
    }

    public boolean od() {
        return this.f93015j;
    }

    public void pd() {
        this.f93015j = false;
        Va(true);
    }

    public void rd(z zVar) {
        if (!TextUtils.equals(this.f93008c.d(), zVar.d())) {
            d8 d8Var = new d8(null);
            this.f93010e = d8Var.c(zVar.d(), null, null, zVar.a(), true);
            this.f93011f = d8Var.c(zVar.d(), null, null, zVar.a(), false);
        }
        if (!TextUtils.equals(this.f93008c.c(), zVar.c())) {
            this.f93012g = new Account("admin", zVar.c(), false);
            pd();
        }
        this.f93008c = zVar;
    }
}
