package i30;

import android.annotation.SuppressLint;
import com.google.gson.h;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.TPIoTResponse;
import com.tplink.tmp.enumerate.EnumTMPClientStatus;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import df0.g;
import df0.l;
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

/* JADX INFO: compiled from: IoTBLETransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends h30.a implements h1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<Long, r<TPIoTResponse>> f77764h = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i30.c f77765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g1 f77766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i30.b f77767d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f77769f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<TPIoTRequest> f77768e = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ExecutorService f77770g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: i30.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IoTBLETransport.java */
    class C0521a implements s<TPIoTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f77771a;

        C0521a(TPIoTRequest tPIoTRequest) {
            this.f77771a = tPIoTRequest;
        }

        @Override // ze0.s
        public void subscribe(r<TPIoTResponse> rVar) throws Exception {
            a.f77764h.put(Long.valueOf(this.f77771a.getRequestID()), rVar);
            a.this.t(this.f77771a);
        }
    }

    /* JADX INFO: compiled from: IoTBLETransport.java */
    class b implements g<TPIoTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f77773a;

        b(TPIoTRequest tPIoTRequest) {
            this.f77773a = tPIoTRequest;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(TPIoTResponse tPIoTResponse) throws Exception {
            r rVar = (r) a.f77764h.remove(Long.valueOf(this.f77773a.getRequestID()));
            if (rVar != null) {
                rVar.onNext(tPIoTResponse);
                rVar.onComplete();
            }
            a.this.n();
        }
    }

    /* JADX INFO: compiled from: IoTBLETransport.java */
    class c implements g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f77775a;

        c(TPIoTRequest tPIoTRequest) {
            this.f77775a = tPIoTRequest;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            r rVar = (r) a.f77764h.remove(Long.valueOf(this.f77775a.getRequestID()));
            if (rVar != null) {
                rVar.onError(th2);
            }
            a.this.n();
        }
    }

    /* JADX INFO: compiled from: IoTBLETransport.java */
    class d implements l<je0.e, TPIoTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f77777a;

        d(TPIoTRequest tPIoTRequest) {
            this.f77777a = tPIoTRequest;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPIoTResponse apply(je0.e eVar) throws Exception {
            TPIoTResponse tPIoTResponse = new TPIoTResponse();
            tPIoTResponse.setErrorCode(eVar.a());
            tPIoTResponse.setErrorMsg(eVar.b());
            if (eVar.c() != null) {
                tPIoTResponse.setResult(new String(eVar.c()));
            }
            a.this.s(this.f77777a, tPIoTResponse);
            return tPIoTResponse;
        }
    }

    /* JADX INFO: compiled from: IoTBLETransport.java */
    class e implements df0.a {
        e() {
        }

        @Override // df0.a
        public void run() throws Exception {
            a.this.f77769f = false;
            a.this.o();
        }
    }

    public a(i30.c cVar) {
        this.f77765b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void n() {
        ze0.a.e().G(jf0.a.b(this.f77770g)).D(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        synchronized (this.f77768e) {
            if (this.f77768e.isEmpty()) {
                return;
            }
            TPIoTRequest tPIoTRequestRemove = this.f77768e.remove(0);
            if (tPIoTRequestRemove == null) {
                return;
            }
            u(tPIoTRequestRemove);
        }
    }

    private void r(TPIoTRequest<?> tPIoTRequest) {
        qb0.a.d("IOT_BLE", "BleDeviceAddress: [" + this.f77765b.a() + "]\nRequest@[" + tPIoTRequest.hashCode() + "]\n" + xc0.b.k(tPIoTRequest) + "\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(TPIoTRequest<?> tPIoTRequest, TPIoTResponse tPIoTResponse) {
        int iHashCode = tPIoTRequest.hashCode();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BleDeviceAddress: [");
        sb2.append(this.f77765b.a());
        sb2.append("]\n");
        sb2.append("Response of Request@[");
        sb2.append(iHashCode);
        sb2.append("] {\n");
        sb2.append("    method=");
        sb2.append(tPIoTRequest.getMethod());
        sb2.append("\n}\n");
        sb2.append("Response Start ====>\n");
        try {
            sb2.append(xc0.b.k(xc0.b.b(tPIoTResponse.getResult(), h.class)));
            sb2.append("\n");
        } catch (Exception unused) {
            sb2.append("errorCode: ");
            sb2.append(tPIoTResponse.getErrorCode());
            sb2.append("\n");
            sb2.append("errorMsg: ");
            sb2.append(tPIoTResponse.getErrorMsg());
            sb2.append("\n");
            sb2.append("result: ");
            sb2.append(tPIoTResponse.getResult());
            sb2.append("\n");
        }
        sb2.append("<=============== END\n");
        qb0.a.d("IOT_BLE", sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void t(TPIoTRequest tPIoTRequest) {
        if (this.f77766c != null && d()) {
            this.f77768e.add(tPIoTRequest);
            if (this.f77769f) {
                return;
            }
            o();
            return;
        }
        r<TPIoTResponse> rVarRemove = f77764h.remove(Long.valueOf(tPIoTRequest.getRequestID()));
        if (rVarRemove != null) {
            TPIoTResponse tPIoTResponse = new TPIoTResponse();
            tPIoTResponse.setErrorCode(1);
            rVarRemove.onNext(tPIoTResponse);
            rVarRemove.onComplete();
        }
    }

    @SuppressLint({"CheckResult"})
    private void u(TPIoTRequest tPIoTRequest) {
        if (this.f77766c == null) {
            this.f77769f = false;
            return;
        }
        this.f77769f = true;
        r(tPIoTRequest);
        this.f77766c.X(new je0.d((short) 0, xc0.b.h(tPIoTRequest, TPIoTRequest.class).getBytes())).i0(new d(tPIoTRequest)).N0(new b(tPIoTRequest), new c(tPIoTRequest));
    }

    @Override // ie0.h1
    public void a(ne0.b bVar, g1 g1Var) {
        i30.b bVar2 = this.f77767d;
        if (bVar2 != null) {
            bVar2.a(bVar);
        }
        Iterator<r<TPIoTResponse>> it = f77764h.values().iterator();
        while (it.hasNext()) {
            it.next().onError(new TPGeneralNetworkException(bVar.a(), bVar.b()));
        }
        f77764h.clear();
        p();
    }

    @Override // h30.a
    public void e() {
        super.e();
        this.f77765b = null;
        p();
    }

    @Override // h30.a
    public <P> q<TPIoTResponse> f(TPIoTRequest<P> tPIoTRequest) {
        return q.o(new C0521a(tPIoTRequest)).R0(jf0.a.b(this.f77770g));
    }

    public void p() {
        g1 g1Var = this.f77766c;
        if (g1Var != null) {
            g1Var.y();
            this.f77766c = null;
        }
    }

    public boolean q() {
        g1 g1Var = this.f77766c;
        return g1Var != null && g1Var.B() == EnumTMPClientStatus.TMPCLIENT_STATUS_CONNECTED;
    }

    public void v(i30.b bVar) {
        this.f77767d = bVar;
    }

    public void w(g1 g1Var) {
        this.f77766c = g1Var;
        if (g1Var != null) {
            g1Var.Z(this);
        }
    }

    public void x(i30.c cVar) {
        this.f77765b = cVar;
    }

    @Override // ie0.h1
    public void b(g1 g1Var) {
    }

    @Override // ie0.h1
    public void c(g1 g1Var) {
    }
}
