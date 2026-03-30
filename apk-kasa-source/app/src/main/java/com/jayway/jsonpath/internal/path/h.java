package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.Option;
import java.util.Iterator;

/* JADX INFO: compiled from: ScanPathToken.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends com.jayway.jsonpath.internal.path.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f9655e = new a();

    /* JADX INFO: compiled from: ScanPathToken.java */
    static class a implements d {
        a() {
        }

        @Override // com.jayway.jsonpath.internal.path.h.d
        public boolean a(Object obj) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ScanPathToken.java */
    private static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d5.c f9656a;

        /* synthetic */ b(d5.c cVar, a aVar) {
            this(cVar);
        }

        @Override // com.jayway.jsonpath.internal.path.h.d
        public boolean a(Object obj) {
            return this.f9656a.e().j(obj);
        }

        private b(d5.c cVar) {
            this.f9656a = cVar;
        }
    }

    /* JADX INFO: compiled from: ScanPathToken.java */
    private static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d5.c f9657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.jayway.jsonpath.internal.path.e f9658b;

        /* synthetic */ c(com.jayway.jsonpath.internal.path.c cVar, d5.c cVar2, a aVar) {
            this(cVar, cVar2);
        }

        @Override // com.jayway.jsonpath.internal.path.h.d
        public boolean a(Object obj) {
            return this.f9658b.n(obj, this.f9657a.g(), this.f9657a.configuration(), this.f9657a);
        }

        private c(com.jayway.jsonpath.internal.path.c cVar, d5.c cVar2) {
            this.f9657a = cVar2;
            this.f9658b = (com.jayway.jsonpath.internal.path.e) cVar;
        }
    }

    /* JADX INFO: compiled from: ScanPathToken.java */
    private interface d {
        boolean a(Object obj);
    }

    /* JADX INFO: compiled from: ScanPathToken.java */
    private static final class e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d5.c f9659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.jayway.jsonpath.internal.path.f f9660b;

        /* synthetic */ e(com.jayway.jsonpath.internal.path.c cVar, d5.c cVar2, a aVar) {
            this(cVar, cVar2);
        }

        @Override // com.jayway.jsonpath.internal.path.h.d
        public boolean a(Object obj) {
            if (!this.f9659a.e().g(obj)) {
                return false;
            }
            if (!this.f9660b.j()) {
                return true;
            }
            if (this.f9660b.g() && this.f9659a.f().contains(Option.DEFAULT_PATH_LEAF_TO_NULL)) {
                return true;
            }
            return this.f9659a.e().c(obj).containsAll(this.f9660b.n());
        }

        private e(com.jayway.jsonpath.internal.path.c cVar, d5.c cVar2) {
            this.f9659a = cVar2;
            this.f9660b = (com.jayway.jsonpath.internal.path.f) cVar;
        }
    }

    /* JADX INFO: compiled from: ScanPathToken.java */
    private static final class f implements d {
        private f() {
        }

        @Override // com.jayway.jsonpath.internal.path.h.d
        public boolean a(Object obj) {
            return true;
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    h() {
    }

    private static d n(com.jayway.jsonpath.internal.path.c cVar, d5.c cVar2) {
        a aVar = null;
        return cVar instanceof com.jayway.jsonpath.internal.path.f ? new e(cVar, cVar2, aVar) : cVar instanceof com.jayway.jsonpath.internal.path.a ? new b(cVar2, aVar) : cVar instanceof i ? new f(aVar) : cVar instanceof com.jayway.jsonpath.internal.path.e ? new c(cVar, cVar2, aVar) : f9655e;
    }

    public static void o(com.jayway.jsonpath.internal.path.c cVar, String str, x4.f fVar, Object obj, d5.c cVar2, d dVar) {
        if (cVar2.e().g(obj)) {
            q(cVar, str, fVar, obj, cVar2, dVar);
        } else if (cVar2.e().j(obj)) {
            p(cVar, str, fVar, obj, cVar2, dVar);
        }
    }

    public static void p(com.jayway.jsonpath.internal.path.c cVar, String str, x4.f fVar, Object obj, d5.c cVar2, d dVar) {
        int i11 = 0;
        if (dVar.a(obj)) {
            if (cVar.g()) {
                cVar.b(str, fVar, obj, cVar2);
            } else {
                com.jayway.jsonpath.internal.path.c cVarL = cVar.l();
                Iterator<?> it = cVar2.e().f(obj).iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    cVarL.b(str + "[" + i12 + "]", fVar, it.next(), cVar2);
                    i12++;
                }
            }
        }
        Iterator<?> it2 = cVar2.e().f(obj).iterator();
        while (it2.hasNext()) {
            o(cVar, str + "[" + i11 + "]", x4.f.b(obj, i11), it2.next(), cVar2, dVar);
            i11++;
        }
    }

    public static void q(com.jayway.jsonpath.internal.path.c cVar, String str, x4.f fVar, Object obj, d5.c cVar2, d dVar) {
        if (dVar.a(obj)) {
            cVar.b(str, fVar, obj, cVar2);
        }
        for (String str2 : cVar2.e().c(obj)) {
            String str3 = str + "['" + str2 + "']";
            Object objH = cVar2.e().h(obj, str2);
            if (objH != f5.c.f75672a) {
                o(cVar, str3, x4.f.c(obj, str2), objH, cVar2, dVar);
            }
        }
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public void b(String str, x4.f fVar, Object obj, d5.c cVar) {
        com.jayway.jsonpath.internal.path.c cVarL = l();
        o(cVarL, str, fVar, obj, cVar, n(cVarL, cVar));
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public String c() {
        return "..";
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public boolean j() {
        return false;
    }
}
