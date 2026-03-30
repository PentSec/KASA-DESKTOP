package x7;

import android.app.Application;
import androidx.annotation.NonNull;
import com.tplink.hellotp.util.r;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import ie0.g1;
import ie0.h1;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: BLEConnectServiceManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g1 f92518c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private x7.c f92519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h1 f92520b = new e();

    /* JADX INFO: compiled from: BLEConnectServiceManager.java */
    class a implements df0.l<Boolean, t<ne0.b>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ le0.b f92521a;

        a(le0.b bVar) {
            this.f92521a = bVar;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<ne0.b> apply(Boolean bool) throws Exception {
            g1 unused = b.f92518c = new g1(this.f92521a);
            return b.this.h(b.f92518c);
        }
    }

    /* JADX INFO: renamed from: x7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BLEConnectServiceManager.java */
    class C0796b implements df0.l<Throwable, ne0.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g1 f92523a;

        C0796b(g1 g1Var) {
            this.f92523a = g1Var;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ne0.b apply(Throwable th2) throws Exception {
            this.f92523a.y();
            if (!(th2 instanceof TPGeneralNetworkException)) {
                return new ne0.b(-1, th2.toString());
            }
            TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
            return new ne0.b(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg());
        }
    }

    /* JADX INFO: compiled from: BLEConnectServiceManager.java */
    class c implements df0.g<ne0.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g1 f92525a;

        c(g1 g1Var) {
            this.f92525a = g1Var;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ne0.b bVar) throws Exception {
            if (bVar.a() != 0 || b.this.f92520b == null) {
                return;
            }
            this.f92525a.Z(b.this.f92520b);
        }
    }

    /* JADX INFO: compiled from: BLEConnectServiceManager.java */
    class d implements df0.l<je0.e, TPDeviceResponse> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPDeviceResponse apply(@NonNull je0.e eVar) throws Exception {
            r.a("BLEConnectServiceManager", new String(eVar.c()));
            return new TPDeviceResponse(null, null, new String(eVar.c()));
        }
    }

    /* JADX INFO: compiled from: BLEConnectServiceManager.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f92529a = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<ne0.b> h(g1 g1Var) {
        return g1Var.z().o0(bf0.a.a()).G(new c(g1Var)).s0(new C0796b(g1Var));
    }

    public static b i() {
        return f.f92529a;
    }

    public q<ne0.b> f(Application application, le0.b bVar) {
        return q.h0(Boolean.FALSE).P(new a(bVar));
    }

    public void g() {
        g1 g1Var = f92518c;
        if (g1Var != null) {
            g1Var.x();
            f92518c.y();
        }
    }

    public <T> q<TPDeviceResponse> j(T t11) {
        return f92518c.X(new je0.d((short) 0, JsonUtils.p(t11).getBytes())).R0(jf0.a.c()).i0(new d());
    }

    public <T, R> q<je0.e> k(String str, Class<R> cls) {
        return f92518c.X(new je0.d((short) 0, str.getBytes())).R0(jf0.a.c());
    }

    public void l(x7.c cVar) {
        this.f92519a = cVar;
    }

    /* JADX INFO: compiled from: BLEConnectServiceManager.java */
    class e implements h1 {
        e() {
        }

        @Override // ie0.h1
        public void a(ne0.b bVar, g1 g1Var) {
            b.this.g();
            if (b.this.f92519a != null) {
                b.this.f92519a.E7();
            }
        }

        @Override // ie0.h1
        public void b(g1 g1Var) {
        }

        @Override // ie0.h1
        public void c(g1 g1Var) {
        }
    }
}
