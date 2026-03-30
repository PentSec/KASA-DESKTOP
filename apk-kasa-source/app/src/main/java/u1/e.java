package u1;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import d2.m0;
import d2.n0;
import d2.u0;
import java.util.concurrent.Executor;
import u1.u;

/* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private lf0.a<Executor> f90363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lf0.a<Context> f90364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private lf0.a f90365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private lf0.a f90366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private lf0.a f90367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private lf0.a<String> f90368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private lf0.a<m0> f90369g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private lf0.a<SchedulerConfig> f90370i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private lf0.a<c2.u> f90371k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private lf0.a<b2.c> f90372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private lf0.a<c2.o> f90373p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private lf0.a<c2.s> f90374q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private lf0.a<t> f90375r;

    /* JADX INFO: compiled from: DaggerTransportRuntimeComponent.java */
    private static final class b implements u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f90376a;

        private b() {
        }

        @Override // u1.u.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f90376a = (Context) x1.d.b(context);
            return this;
        }

        @Override // u1.u.a
        public u build() {
            x1.d.a(this.f90376a, Context.class);
            return new e(this.f90376a);
        }
    }

    public static u.a c() {
        return new b();
    }

    private void d(Context context) {
        this.f90363a = x1.a.b(k.a());
        x1.b bVarA = x1.c.a(context);
        this.f90364b = bVarA;
        v1.h hVarA = v1.h.a(bVarA, f2.c.a(), f2.d.a());
        this.f90365c = hVarA;
        this.f90366d = x1.a.b(v1.j.a(this.f90364b, hVarA));
        this.f90367e = u0.a(this.f90364b, d2.g.a(), d2.i.a());
        this.f90368f = d2.h.a(this.f90364b);
        this.f90369g = x1.a.b(n0.a(f2.c.a(), f2.d.a(), d2.j.a(), this.f90367e, this.f90368f));
        b2.g gVarB = b2.g.b(f2.c.a());
        this.f90370i = gVarB;
        b2.i iVarA = b2.i.a(this.f90364b, this.f90369g, gVarB, f2.d.a());
        this.f90371k = iVarA;
        lf0.a<Executor> aVar = this.f90363a;
        lf0.a aVar2 = this.f90366d;
        lf0.a<m0> aVar3 = this.f90369g;
        this.f90372o = b2.d.a(aVar, aVar2, iVarA, aVar3, aVar3);
        lf0.a<Context> aVar4 = this.f90364b;
        lf0.a aVar5 = this.f90366d;
        lf0.a<m0> aVar6 = this.f90369g;
        this.f90373p = c2.p.a(aVar4, aVar5, aVar6, this.f90371k, this.f90363a, aVar6, f2.c.a(), f2.d.a(), this.f90369g);
        lf0.a<Executor> aVar7 = this.f90363a;
        lf0.a<m0> aVar8 = this.f90369g;
        this.f90374q = c2.t.a(aVar7, aVar8, this.f90371k, aVar8);
        this.f90375r = x1.a.b(v.a(f2.c.a(), f2.d.a(), this.f90372o, this.f90373p, this.f90374q));
    }

    @Override // u1.u
    d2.d a() {
        return this.f90369g.get();
    }

    @Override // u1.u
    t b() {
        return this.f90375r.get();
    }

    private e(Context context) {
        d(context);
    }
}
