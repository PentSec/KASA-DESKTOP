package s30;

import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.libtpanalytics.net.TPCloudManager;
import com.tplink.libtpanalytics.utils.FragmentStateMonitor;
import i40.a;
import i40.g;
import i40.h;
import i40.i;
import i40.j;
import j40.c;
import j40.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import v30.k;

/* JADX INFO: compiled from: TPAnalytics.java */
/* JADX INFO: loaded from: classes6.dex */
public class e implements g40.a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static g40.a f88685w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w30.e f88686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y30.b f88687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u30.a f88688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x30.b f88689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t30.a f88690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a40.a f88691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z30.a f88692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f88693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g40.b f88694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TPCloudManager f88695j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Application f88697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f88698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f88699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f88700o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f88696k = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f88701p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<s30.a> f88702q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a.b f88703r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final FragmentStateMonitor.b f88704s = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a.c f88705t = new a.c() { // from class: s30.b
        @Override // i40.a.c
        public final void a(String str) {
            this.f88682a.z(str);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g40.e f88706u = new g40.e() { // from class: s30.c
        @Override // g40.e
        public final void a() {
            this.f88683a.B();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g40.e f88707v = new g40.e() { // from class: s30.d
        @Override // g40.e
        public final void a() {
            this.f88684a.v();
        }
    };

    /* JADX INFO: compiled from: TPAnalytics.java */
    class a implements a.b {
        a() {
        }

        @Override // i40.a.b
        public void a() {
            e.this.x();
        }

        @Override // i40.a.b
        public void b() {
            e.this.w();
        }
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(String str, String str2) {
        this.f88691f.d(str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        d40.b bVarA = f40.a.a(new f40.b("user_engagement", this.f88686a));
        if (bVarA != null) {
            this.f88689d.k(bVarA);
        }
    }

    private void C(w30.c cVar) {
        String strL = j.j(this.f88697l).l();
        if (TextUtils.isEmpty(strL)) {
            strL = i40.d.a(this.f88697l);
            if (!TextUtils.isEmpty(strL)) {
                j.j(this.f88697l).s(strL);
            }
        }
        if (TextUtils.isEmpty(strL)) {
            strL = UUID.randomUUID().toString();
            if (!TextUtils.isEmpty(strL)) {
                j.j(this.f88697l).s(strL);
            }
        }
        cVar.B(strL);
    }

    private void n() {
        this.f88688c.d();
    }

    private boolean o() {
        if (!this.f88701p) {
            i.a("please call init first!");
        }
        return this.f88701p;
    }

    public static g40.a p() {
        if (f88685w == null) {
            synchronized (e.class) {
                if (f88685w == null) {
                    f88685w = new e();
                }
            }
        }
        return f88685w;
    }

    private w30.d q() {
        w30.d dVar = new w30.d();
        dVar.f(h.a());
        dVar.g(h.d());
        Application application = this.f88697l;
        if (application != null && application.getResources() != null && this.f88697l.getResources().getDisplayMetrics() != null) {
            DisplayMetrics displayMetrics = this.f88697l.getResources().getDisplayMetrics();
            dVar.h(displayMetrics.heightPixels + "x" + displayMetrics.widthPixels);
            dVar.e(String.valueOf(displayMetrics.densityDpi));
        }
        return dVar;
    }

    private w30.c r(String str) {
        w30.c cVar = new w30.c();
        cVar.o(this.f88698m);
        cVar.A(this.f88699n);
        cVar.s(this.f88700o);
        cVar.r(g.a(this.f88697l));
        cVar.q(this.f88697l.getPackageName());
        cVar.v(h.c());
        cVar.z(h.b());
        cVar.y(h.e());
        cVar.u(true);
        cVar.w(q());
        String strE = j.j(this.f88697l).e();
        if (!strE.isEmpty()) {
            cVar.p(strE);
        }
        if (TextUtils.isEmpty(str)) {
            C(cVar);
        } else {
            cVar.B(str);
            j.j(this.f88697l).s(str);
        }
        return cVar;
    }

    private w30.e s(n7.b bVar) {
        w30.e eVar = new w30.e();
        eVar.h(this.f88697l);
        eVar.f(bVar);
        eVar.i(new c.b().h(j40.d.a(this.f88697l, "tp_analytics_v1.pem")).i(j40.d.b(this.f88697l, "tp_analytics_v1.pem")).a());
        eVar.g(new f());
        eVar.j(r(bVar.j().t()));
        String strO = bVar.j().o();
        if (!TextUtils.isEmpty(strO)) {
            eVar.e().x(strO);
        }
        return eVar;
    }

    private void t() {
        if (this.f88696k) {
            return;
        }
        i40.a.f().e(this.f88703r, this.f88705t);
        FragmentStateMonitor.i().n(this.f88704s);
        this.f88689d.p(true);
        this.f88693h.z(true);
        Iterator<s30.a> it = this.f88702q.iterator();
        while (it.hasNext()) {
            it.next().a(true);
        }
        b40.f.m().a();
        b40.f.m().b(this.f88706u);
        b40.b.m().a();
        b40.b.m().b(this.f88707v);
        this.f88696k = true;
    }

    private void u(w30.e eVar) {
        this.f88686a = eVar;
        c40.c cVar = new c40.c();
        this.f88694i = cVar;
        cVar.c(eVar.c());
        this.f88686a.b().k(this.f88694i);
        this.f88686a.b().l(eVar.d());
        this.f88686a.b().f(eVar.c());
        TPCloudManager tPCloudManager = (TPCloudManager) s7.b.a(eVar.a(), TPCloudManager.class);
        this.f88695j = tPCloudManager;
        tPCloudManager.m(this.f88686a.e(), eVar.c());
        this.f88693h = new k(this.f88694i, this.f88695j, eVar.e(), eVar.b());
        x30.b bVar = new x30.b(this.f88694i, eVar.b());
        this.f88689d = bVar;
        this.f88688c = new u30.a(eVar, bVar);
        this.f88687b = new y30.b(eVar, this.f88689d);
        this.f88690e = new t30.a(eVar, this.f88689d);
        this.f88691f = new a40.a(eVar, this.f88689d);
        this.f88692g = new z30.a(eVar, this.f88689d);
        this.f88702q.add(this.f88688c);
        this.f88702q.add(this.f88687b);
        this.f88702q.add(this.f88690e);
        this.f88702q.add(this.f88691f);
        this.f88702q.add(this.f88692g);
        i40.a.f().h(eVar.c());
        if (eVar.e().n()) {
            t();
        } else {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        this.f88688c.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        this.f88688c.h();
        this.f88691f.b();
        this.f88692g.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        this.f88688c.l();
        this.f88691f.e();
        this.f88692g.f();
    }

    private void y() {
        this.f88690e.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(String str) {
        this.f88691f.c(str);
    }

    @Override // g40.a
    public void a(String str) {
        w30.e eVar;
        if (!o() || (eVar = this.f88686a) == null) {
            return;
        }
        eVar.e().p(str);
        j.j(this.f88697l).m(str);
    }

    @Override // g40.a
    public void b() {
        if (o() && this.f88696k) {
            i40.a.f().d();
            FragmentStateMonitor.i().p(this.f88704s);
            this.f88689d.p(false);
            this.f88693h.z(false);
            Iterator<s30.a> it = this.f88702q.iterator();
            while (it.hasNext()) {
                it.next().a(false);
            }
            b40.f.m().c();
            b40.f.m().e(this.f88706u);
            b40.b.m().c();
            b40.b.m().e(this.f88707v);
            this.f88696k = false;
        }
    }

    @Override // g40.a
    public void c() {
        if (!o() || this.f88696k) {
            return;
        }
        t();
        n();
    }

    @Override // g40.a
    public void d() {
        i40.f.f77807a = true;
    }

    @Override // g40.a
    public void e(w30.g gVar) {
        this.f88697l = gVar.b();
        this.f88700o = gVar.e();
        this.f88698m = gVar.a();
        this.f88699n = gVar.c();
        i.f77808a = gVar.f();
        u(s(gVar.d()));
        y();
        this.f88701p = true;
    }

    @Override // g40.a
    public void f(String str) {
        w30.e eVar;
        if (!o() || (eVar = this.f88686a) == null) {
            return;
        }
        eVar.e().t(str);
    }

    @Override // g40.a
    public void g(@NonNull String str, @NonNull Bundle bundle) {
        z30.a aVar;
        if (!o() || (aVar = this.f88692g) == null) {
            return;
        }
        aVar.c(str, bundle);
    }

    /* JADX INFO: compiled from: TPAnalytics.java */
    class b implements FragmentStateMonitor.b {
        b() {
        }

        @Override // com.tplink.libtpanalytics.utils.FragmentStateMonitor.b
        public void b(Fragment fragment, Fragment fragment2) {
            e.this.A(fragment != null ? fragment.getClass().getSimpleName() : "", fragment2 != null ? fragment2.getClass().getSimpleName() : "");
        }

        @Override // com.tplink.libtpanalytics.utils.FragmentStateMonitor.b
        public void a(Fragment fragment) {
        }
    }
}
