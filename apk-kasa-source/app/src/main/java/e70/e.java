package e70;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import f70.f0;
import f70.i0;
import f70.k;
import f70.s;
import f70.v;
import f70.w;
import j70.g;
import j70.i;
import j70.j;
import j70.l;
import l70.f;
import ze0.q;

/* JADX INFO: compiled from: TPInAppMessaging.java */
/* JADX INFO: loaded from: classes6.dex */
public final class e implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f74974k = "e";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static i f74975l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile boolean f74976m = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f0 f74977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i0 f74978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private v f74979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f74980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s f74981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w f74982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IAMRepository f74983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f74984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewGroup f74985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k70.c f74986j;

    static {
        u();
        if0.a.B(new bb.d());
    }

    private e() {
    }

    private void A() {
        this.f74977a.v();
        this.f74983g.V1().E(new bb.d()).R0(jf0.a.b(i70.a.a())).o0(l70.b.a()).B(new df0.a() { // from class: e70.d
            @Override // df0.a
            public final void run() throws Exception {
                this.f74973a.w();
            }
        }).L0();
    }

    private void B() {
        if (TextUtils.isEmpty(this.f74983g.L0())) {
            return;
        }
        this.f74983g.V1().E(new bb.d()).G(new df0.g() { // from class: e70.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74971a.x((Boolean) obj);
            }
        }).B(new df0.a() { // from class: e70.c
            @Override // df0.a
            public final void run() throws Exception {
                this.f74972a.y();
            }
        }).L0();
    }

    private void D(n7.b bVar) {
        this.f74986j.o(bVar);
        IAMRepository iAMRepository = (IAMRepository) s7.b.c(this.f74986j.g()).a(IAMRepository.class);
        this.f74983g = iAMRepository;
        iAMRepository.e2(this.f74986j.c(), this.f74986j.a(), this.f74986j.e(), this.f74986j.g().e().getToken(), this.f74986j.g().j().t());
        this.f74977a = new f0(this.f74983g, this.f74986j.f());
        this.f74978b = new i0(this.f74983g);
        this.f74979c = new v(this.f74983g);
        this.f74980d = new k(this.f74983g);
        this.f74981e = new s(this.f74983g);
    }

    private boolean r() {
        if (!f74976m) {
            l70.g.a("please call init(...) method first!!");
        }
        return f74976m;
    }

    private boolean s(k70.c cVar) {
        if (cVar == null) {
            l70.g.a(f74974k + " iamContext is null!!");
            return false;
        }
        if (cVar.c() == null) {
            l70.g.a(f74974k + " application is null!!");
            return false;
        }
        if (cVar.d() == null) {
            l70.g.a(f74974k + " iamLogEventHandler is null!!");
            return false;
        }
        if (cVar.g() == null) {
            l70.g.a(f74974k + " tcAccountContext is null!!");
            return false;
        }
        if (TextUtils.isEmpty(cVar.b())) {
            l70.g.a(f74974k + " appType is empty!!");
            return false;
        }
        if (!TextUtils.isEmpty(cVar.a())) {
            return true;
        }
        l70.g.a(f74974k + " appEnvironment is empty!!");
        return true;
    }

    public static i t() {
        if (f74975l == null) {
            synchronized (e.class) {
                if (f74975l == null) {
                    f74975l = new e();
                }
            }
        }
        return f74975l;
    }

    private static void u() {
        System.setProperty("rx2.purge-enabled", "true");
        System.setProperty("rx2.purge-period-seconds", "6000");
    }

    private boolean v(n7.b bVar) {
        n7.b bVarG = this.f74986j.g();
        return (bVarG == null || bVar == null || bVarG.hashCode() != bVar.hashCode()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() throws Exception {
        this.f74980d.l();
        ViewGroup viewGroup = this.f74985i;
        if (viewGroup != null) {
            this.f74984h.e(viewGroup);
        }
        this.f74983g.Z1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(Boolean bool) throws Exception {
        this.f74980d.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() throws Exception {
        this.f74983g.Z1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f74980d.l();
        ViewGroup viewGroup = this.f74985i;
        if (viewGroup != null) {
            this.f74984h.e(viewGroup);
        }
        this.f74983g.Z1();
    }

    @Deprecated
    public void C(String str) {
        if (r()) {
            if (TextUtils.isEmpty(str)) {
                l70.g.a(f74974k + " accountId is empty!!");
                return;
            }
            if (str.equals(this.f74983g.L0())) {
                return;
            }
            f.f().l(str);
            this.f74983g.c2(str);
            this.f74977a.v();
            this.f74983g.V1().E(new bb.d()).R0(jf0.a.b(i70.a.a())).o0(l70.b.a()).B(new df0.a() { // from class: e70.a
                @Override // df0.a
                public final void run() throws Exception {
                    this.f74970a.z();
                }
            }).L0();
        }
    }

    @Override // j70.i
    public void a() {
        if (r()) {
            this.f74984h.a();
        }
    }

    @Override // j70.i
    public void b(j jVar) {
        if (r()) {
            if (jVar != null) {
                this.f74984h.b(jVar);
                return;
            }
            l70.g.a(f74974k + " splashMessageListener is null!!");
        }
    }

    @Override // j70.i
    public void c(k70.c cVar) {
        if (s(cVar)) {
            this.f74986j = cVar;
            l70.a.b().d(cVar.c());
            f.f().o(cVar.d());
            f.f().m(cVar.b());
            IAMRepository iAMRepository = (IAMRepository) s7.b.c(cVar.g()).a(IAMRepository.class);
            this.f74983g = iAMRepository;
            iAMRepository.e2(cVar.c(), cVar.a(), cVar.e(), cVar.g().e().getToken(), cVar.g().j().t());
            this.f74984h = new h70.f(cVar.c(), cVar.h(), cVar.b(), this.f74983g);
            this.f74977a = new f0(this.f74983g, cVar.f());
            this.f74978b = new i0(this.f74983g);
            this.f74979c = new v(this.f74983g);
            this.f74980d = new k(this.f74983g);
            this.f74981e = new s(this.f74983g);
            this.f74982f = new w(this.f74983g);
            this.f74977a.k();
            B();
            f74976m = true;
        }
    }

    @Override // j70.i
    public void clear() {
        if (r()) {
            this.f74983g.x0();
            this.f74980d.j();
            this.f74981e.i();
            f.f().d();
        }
    }

    @Override // j70.i
    public void d(String str) {
        if (r()) {
            if (!TextUtils.isEmpty(str)) {
                this.f74978b.e(str);
                return;
            }
            l70.g.a(f74974k + " pageId is empty!!");
        }
    }

    @Override // j70.i
    public void e(String str) {
        if (r()) {
            if (!TextUtils.isEmpty(str)) {
                this.f74979c.d(str);
                return;
            }
            l70.g.a(f74974k + " taskId is empty!!");
        }
    }

    @Override // j70.i
    public q<CanaryUserStatus> f(String str) {
        if (!r() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f74983g.Q0(str);
    }

    @Override // j70.i
    public void g(String str, String str2) {
        f.f().g(str, str2);
    }

    @Override // j70.i
    public void h() {
        if (r()) {
            this.f74983g.a2();
        }
    }

    @Override // j70.i
    public void i(String str) {
        if (r()) {
            if (!TextUtils.isEmpty(str)) {
                this.f74981e.l(str);
                return;
            }
            l70.g.a(f74974k + " pageId is empty!!");
        }
    }

    @Override // j70.i
    public void j(Activity activity) {
        if (r()) {
            if (activity != null) {
                this.f74984h.c(activity);
                return;
            }
            l70.g.a(f74974k + " context is null!!");
        }
    }

    @Override // j70.i
    public void k(j70.d dVar) {
        if (!r() || dVar == null) {
            return;
        }
        this.f74983g.r0(dVar);
    }

    @Override // j70.i
    public void l(n7.b bVar) {
        if (r()) {
            if (bVar == null || bVar.e() == null) {
                l70.g.a(f74974k + " accountContext or account is null");
                return;
            }
            TCAccountBean tCAccountBeanE = bVar.e();
            if (!v(bVar)) {
                String accountId = bVar.e().getAccountId();
                if (TextUtils.isEmpty(accountId)) {
                    l70.g.a(f74974k + " accountId is empty!!");
                    return;
                }
                D(bVar);
                f.f().l(accountId);
                this.f74983g.c2(accountId);
                A();
                return;
            }
            String accountId2 = tCAccountBeanE.getAccountId();
            if (TextUtils.isEmpty(accountId2)) {
                l70.g.a(f74974k + " accountId is empty!!");
                return;
            }
            if (!accountId2.equals(this.f74983g.L0())) {
                l70.g.a(f74974k + "updateAccountContextAndRefresh setAccountId!!!");
                C(accountId2);
                return;
            }
            String token = tCAccountBeanE.getToken();
            if (TextUtils.isEmpty(token) || TextUtils.equals(token, this.f74983g.R0())) {
                return;
            }
            this.f74983g.c2(accountId2);
            this.f74983g.d2(token);
            A();
        }
    }

    @Override // j70.i
    public void m(l lVar) {
        if (!r()) {
            if (lVar != null) {
                lVar.onFinish();
            }
        } else {
            if (lVar != null) {
                this.f74984h.d(lVar);
                return;
            }
            l70.g.a(f74974k + " splashMessageListener is null!!");
        }
    }
}
