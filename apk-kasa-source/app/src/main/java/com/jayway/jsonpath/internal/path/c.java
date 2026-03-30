package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.PathNotFoundException;
import java.util.List;

/* JADX INFO: compiled from: PathToken.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f9644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f9645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f9646c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f9647d = null;

    private static boolean f(String str, Object obj, d5.c cVar) {
        return cVar.e().c(obj).contains(str);
    }

    private static Object m(String str, Object obj, d5.c cVar) {
        return cVar.e().h(obj, str);
    }

    c a(c cVar) {
        this.f9645b = cVar;
        cVar.f9644a = this;
        return cVar;
    }

    public abstract void b(String str, x4.f fVar, Object obj, d5.c cVar);

    protected abstract String c();

    protected void d(int i11, String str, Object obj, d5.c cVar) {
        String strA = x4.g.a(str, "[", String.valueOf(i11), "]");
        x4.f fVarB = cVar.d() ? x4.f.b(obj, i11) : x4.f.f92465b;
        try {
            Object objE = cVar.e().e(obj, i11);
            if (g()) {
                cVar.b(strA, fVarB, objE);
            } else {
                l().b(strA, fVarB, objE, cVar);
            }
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    void e(String str, Object obj, d5.c cVar, List<String> list) {
        Object objM;
        Object obj2 = null;
        if (list.size() != 1) {
            String str2 = str + "[" + x4.g.e(", ", "'", list) + "]";
            Object objL = cVar.e().l();
            for (String str3 : list) {
                if (f(str3, obj, cVar)) {
                    objM = m(str3, obj, cVar);
                    if (objM == f5.c.f75672a) {
                        if (cVar.f().contains(Option.DEFAULT_PATH_LEAF_TO_NULL)) {
                            objM = null;
                        }
                    }
                } else if (cVar.f().contains(Option.DEFAULT_PATH_LEAF_TO_NULL)) {
                    objM = null;
                } else if (cVar.f().contains(Option.REQUIRE_PROPERTIES)) {
                    throw new PathNotFoundException("Missing property in path " + str2);
                }
                cVar.e().a(objL, str3, objM);
            }
            cVar.b(str2, cVar.d() ? x4.f.d(obj, list) : x4.f.f92465b, objL);
            return;
        }
        String str4 = list.get(0);
        String strA = x4.g.a(str, "['", str4, "']");
        Object objM2 = m(str4, obj, cVar);
        if (objM2 != f5.c.f75672a) {
            obj2 = objM2;
        } else {
            if (!g()) {
                if (!((k() && j()) || cVar.f().contains(Option.REQUIRE_PROPERTIES)) || cVar.f().contains(Option.SUPPRESS_EXCEPTIONS)) {
                    return;
                }
                throw new PathNotFoundException("Missing property in path " + strA);
            }
            if (!cVar.f().contains(Option.DEFAULT_PATH_LEAF_TO_NULL)) {
                if (cVar.f().contains(Option.SUPPRESS_EXCEPTIONS) || !cVar.f().contains(Option.REQUIRE_PROPERTIES)) {
                    return;
                }
                throw new PathNotFoundException("No results for path: " + strA);
            }
        }
        x4.f fVarC = cVar.d() ? x4.f.c(obj, str4) : x4.f.f92465b;
        if (g()) {
            cVar.b(strA, fVarC, obj2);
        } else {
            l().b(strA, fVarC, obj2, cVar);
        }
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    boolean g() {
        return this.f9645b == null;
    }

    public boolean h() {
        Boolean bool = this.f9646c;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zJ = j();
        if (zJ && !g()) {
            zJ = this.f9645b.h();
        }
        this.f9646c = Boolean.valueOf(zJ);
        return zJ;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    boolean i() {
        return this.f9644a == null;
    }

    public abstract boolean j();

    boolean k() {
        if (this.f9647d == null) {
            this.f9647d = Boolean.valueOf(i() || (this.f9644a.j() && this.f9644a.k()));
        }
        return this.f9647d.booleanValue();
    }

    c l() {
        if (g()) {
            throw new IllegalStateException("Current path token is a leaf");
        }
        return this.f9645b;
    }

    public String toString() {
        if (g()) {
            return c();
        }
        return c() + l().toString();
    }
}
