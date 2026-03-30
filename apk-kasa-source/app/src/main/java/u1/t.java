package u1;

import android.content.Context;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile u f90391e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f2.a f90392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.a f90393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b2.e f90394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c2.o f90395d;

    t(f2.a aVar, f2.a aVar2, b2.e eVar, c2.o oVar, c2.s sVar) {
        this.f90392a = aVar;
        this.f90393b = aVar2;
        this.f90394c = eVar;
        this.f90395d = oVar;
        sVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.f90392a.a()).k(this.f90393b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = f90391e;
        if (uVar != null) {
            return uVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<s1.b> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(s1.b.b("proto"));
    }

    public static void f(Context context) {
        if (f90391e == null) {
            synchronized (t.class) {
                if (f90391e == null) {
                    f90391e = e.c().a(context).build();
                }
            }
        }
    }

    @Override // u1.s
    public void a(n nVar, s1.g gVar) {
        this.f90394c.a(nVar.f().f(nVar.c().c()), b(nVar), gVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public c2.o e() {
        return this.f90395d;
    }

    public s1.f g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
