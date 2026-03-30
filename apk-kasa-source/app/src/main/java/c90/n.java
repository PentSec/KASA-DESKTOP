package c90;

import android.text.TextUtils;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Account;
import com.tplink.libtpnetwork.robotnetwork.datamodel.LoginResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.TPRobotResponse;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import retrofit2.HttpException;
import ze0.t;
import ze0.v;

/* JADX INFO: compiled from: RobotHttpsTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class n extends y80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f1835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c90.a f1836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c90.a f1837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Account f1839f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f1841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile long f1842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f1843j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ze0.q<String> f1847n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ze0.q<String> f1848o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.subjects.c<w80.a<String>> f1840g = io.reactivex.subjects.a.x1().v1();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f1844k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private io.reactivex.disposables.a f1845l = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ze0.q<String> f1846m = new a();

    /* JADX INFO: compiled from: RobotHttpsTransport.java */
    class a extends ze0.q<String> {
        a() {
        }

        @Override // ze0.q
        protected void Q0(v<? super String> vVar) {
            vVar.onNext(n.this.f1838e);
            vVar.onComplete();
        }
    }

    /* JADX INFO: compiled from: RobotHttpsTransport.java */
    class b implements df0.l<Integer, t<String>> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<String> apply(Integer num) throws Exception {
            if (n.this.f1835b == null) {
                throw new RobotException(-1, "param is null");
            }
            n nVar = n.this;
            return nVar.N(nVar.f1835b.d(), n.this.f1835b.b());
        }
    }

    /* JADX INFO: compiled from: RobotHttpsTransport.java */
    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            n.this.y(th2);
        }
    }

    /* JADX INFO: compiled from: RobotHttpsTransport.java */
    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) {
            n.this.y(th2);
        }
    }

    /* JADX INFO: compiled from: RobotHttpsTransport.java */
    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            qb0.a.d("robotLogin", "error:" + th2.getMessage());
        }
    }

    public n(o oVar) {
        ze0.q<String> qVarP = ze0.q.h0(0).P(new b());
        this.f1847n = qVarP;
        this.f1848o = ze0.q.l(this.f1846m, qVarP).N(new df0.n() { // from class: c90.b
            @Override // df0.n
            public final boolean test(Object obj) {
                return n.D((String) obj);
            }
        }).O().m();
        this.f1835b = oVar;
        this.f1839f = new Account(oVar.d(), oVar.b());
        r rVar = new r(null);
        this.f1836c = rVar.c(oVar.c(), null, null, oVar.a(), 1, 10);
        this.f1837d = rVar.c(oVar.c(), null, null, oVar.a(), 3, 1800);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A(Throwable th2) {
        qb0.a.f("RobotHttpsTransport", "isTokenExpired=" + th2.getMessage());
        if (!(th2 instanceof RobotException)) {
            return z(th2);
        }
        if (((RobotException) th2).getErrorCode() != 9999) {
            return false;
        }
        if (!this.f1841h) {
            this.f1838e = null;
        }
        return true;
    }

    private boolean B(Throwable th2) {
        if (RobotException.isLocalLoginFail(th2) || (th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof ConnectException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException)) {
            return true;
        }
        return (th2 instanceof HttpException) && ((HttpException) th2).code() >= 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String C(Request request, Response response) throws Exception {
        LoginResult loginResult;
        R(request, response);
        if (!response.isSuccess() || (loginResult = (LoginResult) response.getResult()) == null) {
            throw new RobotException(-1, "login result data is illegal");
        }
        return loginResult.getToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean D(String str) throws Exception {
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(io.reactivex.disposables.b bVar) throws Exception {
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response F(TPRobotResponse tPRobotResponse) throws Exception {
        if (tPRobotResponse.getErrorCode() != 0) {
            throw new RobotException(tPRobotResponse.getErrorCode(), tPRobotResponse.getErrorMsg());
        }
        return new Response(tPRobotResponse.getErrorCode(), null, (MultipleResponse) e90.g.m(tPRobotResponse.getResult(), MultipleResponse.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t G(boolean z11, Request request, w80.a aVar) throws Exception {
        if (aVar.a() == null) {
            return ze0.q.L(aVar.b());
        }
        return (z11 ? this.f1836c : this.f1837d).a((String) aVar.a(), request).i0(new df0.l() { // from class: c90.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return n.F((TPRobotResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(io.reactivex.disposables.b bVar) throws Exception {
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response I(Class cls, Request request, TPRobotResponse tPRobotResponse) throws Exception {
        if (tPRobotResponse.getErrorCode() != 0) {
            throw new RobotException(tPRobotResponse.getErrorCode(), tPRobotResponse.getErrorMsg());
        }
        return new Response(tPRobotResponse.getErrorCode(), request.getMethod(), e90.g.m(tPRobotResponse.getResult(), cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t J(boolean z11, final Request request, final Class cls, w80.a aVar) throws Exception {
        if (aVar.a() == null) {
            return ze0.q.L(aVar.b());
        }
        return (z11 ? this.f1836c : this.f1837d).c((String) aVar.a(), request).i0(new df0.l() { // from class: c90.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return n.I(cls, request, (TPRobotResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(String str) throws Exception {
        this.f1843j = false;
        this.f1838e = str;
        this.f1842i = System.currentTimeMillis();
        this.f1840g.onNext(new w80.a<>(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f1838e = null;
        this.f1840g.onNext(new w80.a<>(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() throws Exception {
        this.f1841h = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<String> N(String str, String str2) {
        final Request<?> request = new Request<>(Method.LOGIN, new Account(str, str2));
        Q(request, "null");
        return this.f1836c.b(request).k(e90.g.j()).i0(new df0.l() { // from class: c90.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1821a.C(request, (Response) obj);
            }
        }).E(new e());
    }

    private void Q(Request<?> request, String str) {
        qb0.a.d("ROBOT_HTTPS", "DeviceIdMD5: [" + this.f1835b.a() + "]\ntoken: [" + str + "]\nRequest@[" + request.hashCode() + "]\n" + xc0.b.k(request) + "\n");
    }

    private void R(Request<?> request, Response response) {
        int iHashCode = request.hashCode();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DeviceIdMD5: [");
        sb2.append(this.f1835b.a());
        sb2.append("]\n");
        sb2.append("Response of Request@[");
        sb2.append(iHashCode);
        sb2.append("] {\n");
        sb2.append("    method=");
        sb2.append(request.getMethod());
        sb2.append("\n}\n");
        sb2.append("Response Start ====>\n");
        try {
            sb2.append(xc0.b.k(response));
            sb2.append("\n");
        } catch (Exception unused) {
            sb2.append("");
            sb2.append("\n");
        }
        sb2.append("<=============== END\n");
        qb0.a.d("ROBOT_HTTPS", sb2.toString());
    }

    private void S() {
        if (!TextUtils.isEmpty(this.f1838e)) {
            this.f1840g.onNext(new w80.a<>(this.f1838e));
            return;
        }
        synchronized (this.f1844k) {
            if (!this.f1841h) {
                this.f1841h = true;
                this.f1845l.c(this.f1848o.A(new df0.a() { // from class: c90.i
                    @Override // df0.a
                    public final void run() throws Exception {
                        this.f1829a.M();
                    }
                }).N0(new df0.g() { // from class: c90.j
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f1830a.K((String) obj);
                    }
                }, new df0.g() { // from class: c90.k
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f1831a.L((Throwable) obj);
                    }
                }));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(Throwable th2) {
        qb0.a.d("ROBOT_HTTPS", "disableIotHttpTransport--" + th2.getMessage());
        if (B(th2)) {
            qb0.a.d("ROBOT_HTTPS", "real disableIotHttpTransport--" + th2.getMessage());
            h(false);
        }
    }

    private boolean z(Throwable th2) {
        if (th2 == null || th2.getMessage() == null) {
            return false;
        }
        return (th2.getMessage().contains("Connection reset") || ((th2 instanceof SocketException) && "Socket closed".equals(th2.getMessage()))) || ((th2 instanceof IOException) && th2.getMessage() != null && (th2.getMessage().startsWith("unexpected end of stream on Connection") || th2.getMessage().startsWith("failed to connect to")));
    }

    public ze0.q<Response<MultipleResponse>> O(final Request<MultipleRequest> request, final boolean z11) {
        return this.f1840g.W0(1L).H(new df0.g() { // from class: c90.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1834a.E((io.reactivex.disposables.b) obj);
            }
        }).P(new df0.l() { // from class: c90.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1818a.G(z11, request, (w80.a) obj);
            }
        }).A0(1L, new h(this)).E(new d());
    }

    public <R, T> ze0.q<Response<R>> P(final Request<T> request, final Class<R> cls, final boolean z11) {
        return this.f1840g.W0(1L).H(new df0.g() { // from class: c90.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1823a.H((io.reactivex.disposables.b) obj);
            }
        }).P(new df0.l() { // from class: c90.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1824a.J(z11, request, cls, (w80.a) obj);
            }
        }).A0(1L, new h(this)).E(new c());
    }

    public void T(o oVar) {
        if (!TextUtils.equals(this.f1835b.c(), oVar.c())) {
            r rVar = new r(null);
            this.f1836c = rVar.c(this.f1835b.c(), null, null, this.f1835b.a(), 1, 10);
            this.f1837d = rVar.c(this.f1835b.c(), null, null, this.f1835b.a(), 3, 1800);
        }
        this.f1835b = oVar;
    }

    @Override // y80.a
    public ze0.q<Response<MultipleResponse>> f(Request<MultipleRequest> request) {
        return O(request, false);
    }

    @Override // y80.a
    public <R, T> ze0.q<Response<R>> g(Request<T> request, Class<R> cls) {
        return P(request, cls, false);
    }
}
