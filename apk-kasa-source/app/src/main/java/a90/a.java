package a90;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.google.gson.h;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.TPRobotResponse;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import com.tplink.tmp.enumerate.EnumTMPClientStatus;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import df0.l;
import e90.g;
import ie0.g1;
import ie0.h1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: compiled from: RobotBLETransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends y80.a implements h1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<Long, r<TPRobotResponse>> f162h = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a90.b f163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g1 f164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i30.b f165d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f167f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Request> f166e = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ExecutorService f168g = Executors.newSingleThreadExecutor();

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: a90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RobotBLETransport.java */
    class C0005a<R> implements l<TPRobotResponse, Response<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Request f170b;

        C0005a(Class cls, Request request) {
            this.f169a = cls;
            this.f170b = request;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response<R> apply(@NonNull TPRobotResponse tPRobotResponse) throws Exception {
            if (tPRobotResponse.getErrorCode() != 0) {
                throw new RobotException(tPRobotResponse.getErrorCode(), tPRobotResponse.getErrorMsg());
            }
            Response<R> response = (Response) g.n(tPRobotResponse.getResult(), new g80.f(Response.class, new Class[]{this.f169a}, null));
            return response == null ? new Response<>(tPRobotResponse.getErrorCode(), this.f170b.getMethod(), null) : response;
        }
    }

    /* JADX INFO: compiled from: RobotBLETransport.java */
    class b implements s<TPRobotResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Request f172a;

        b(Request request) {
            this.f172a = request;
        }

        @Override // ze0.s
        public void subscribe(r<TPRobotResponse> rVar) throws Exception {
            a.f162h.put(this.f172a.getRequestID(), rVar);
            a.this.r(this.f172a);
        }
    }

    /* JADX INFO: compiled from: RobotBLETransport.java */
    class c implements df0.g<TPRobotResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Request f174a;

        c(Request request) {
            this.f174a = request;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(TPRobotResponse tPRobotResponse) throws Exception {
            r rVar = (r) a.f162h.remove(this.f174a.getRequestID());
            if (rVar != null) {
                rVar.onNext(tPRobotResponse);
                rVar.onComplete();
            }
            a.this.n();
        }
    }

    /* JADX INFO: compiled from: RobotBLETransport.java */
    class d implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Request f176a;

        d(Request request) {
            this.f176a = request;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            r rVar = (r) a.f162h.remove(this.f176a.getRequestID());
            if (rVar != null) {
                rVar.onError(th2);
            }
            qb0.a.e("realPostRequestInner Throwable");
            a.this.n();
        }
    }

    /* JADX INFO: compiled from: RobotBLETransport.java */
    class e implements l<je0.e, TPRobotResponse> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPRobotResponse apply(je0.e eVar) throws Exception {
            TPRobotResponse tPRobotResponse = new TPRobotResponse();
            tPRobotResponse.setErrorCode(eVar.a());
            tPRobotResponse.setErrorMsg(eVar.b());
            if (eVar.c() != null) {
                tPRobotResponse.setResult((h) xc0.b.d(new String(eVar.c()), h.class));
            }
            qb0.a.n("BLE", xc0.b.i(tPRobotResponse));
            return tPRobotResponse;
        }
    }

    /* JADX INFO: compiled from: RobotBLETransport.java */
    class f implements df0.a {
        f() {
        }

        @Override // df0.a
        public void run() throws Exception {
            a.this.f167f = false;
            a.this.o();
        }
    }

    public a(a90.b bVar) {
        this.f163b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void n() {
        ze0.a.e().G(jf0.a.b(this.f168g)).D(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        synchronized (this.f166e) {
            if (this.f166e.isEmpty()) {
                return;
            }
            Request requestRemove = this.f166e.remove(0);
            if (requestRemove == null) {
                return;
            }
            s(requestRemove);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void r(Request request) {
        if (this.f164c != null && d()) {
            this.f166e.add(request);
            if (this.f167f) {
                return;
            }
            o();
            return;
        }
        r<TPRobotResponse> rVarRemove = f162h.remove(request.getRequestID());
        if (rVarRemove != null) {
            TPRobotResponse tPRobotResponse = new TPRobotResponse();
            tPRobotResponse.setErrorCode(1);
            rVarRemove.onNext(tPRobotResponse);
            rVarRemove.onComplete();
        }
    }

    @SuppressLint({"CheckResult"})
    private void s(Request request) {
        if (this.f164c == null) {
            this.f167f = false;
            return;
        }
        this.f167f = true;
        qb0.a.n("BLE", xc0.b.i(request));
        this.f164c.X(new je0.d((short) 0, xc0.b.h(request, Request.class).getBytes())).i0(new e()).N0(new c(request), new d(request));
    }

    @Override // ie0.h1
    public void a(ne0.b bVar, g1 g1Var) {
        i30.b bVar2 = this.f165d;
        if (bVar2 != null) {
            bVar2.a(bVar);
        }
        Iterator<r<TPRobotResponse>> it = f162h.values().iterator();
        while (it.hasNext()) {
            it.next().onError(new TPGeneralNetworkException(bVar.a(), bVar.b()));
        }
        f162h.clear();
        p();
    }

    @Override // y80.a
    public void e() {
        super.e();
        this.f163b = null;
        p();
    }

    @Override // y80.a
    public q<Response<MultipleResponse>> f(Request<MultipleRequest> request) {
        return null;
    }

    @Override // y80.a
    public <R, T> q<Response<R>> g(Request<T> request, Class<R> cls) {
        return q.o(new b(request)).i0(new C0005a(cls, request)).R0(jf0.a.b(this.f168g));
    }

    public void p() {
        g1 g1Var = this.f164c;
        if (g1Var != null) {
            g1Var.y();
            this.f164c = null;
        }
    }

    public boolean q() {
        g1 g1Var = this.f164c;
        return g1Var != null && g1Var.B() == EnumTMPClientStatus.TMPCLIENT_STATUS_CONNECTED;
    }

    public void t(i30.b bVar) {
        this.f165d = bVar;
    }

    public void u(g1 g1Var) {
        this.f164c = g1Var;
        if (g1Var != null) {
            g1Var.Z(this);
        }
    }

    public void v(a90.b bVar) {
        this.f163b = bVar;
    }

    @Override // ie0.h1
    public void b(g1 g1Var) {
    }

    @Override // ie0.h1
    public void c(g1 g1Var) {
    }
}
