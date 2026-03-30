package ck0;

import java.util.HashMap;
import java.util.Map;
import mi0.i;
import mi0.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.crypto.g;

/* JADX INFO: loaded from: classes8.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ii0.a f2058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final ii0.a f2059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final ii0.a f2060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final ii0.a f2061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ii0.a f2062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final ii0.a f2063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final ii0.a f2064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final ii0.a f2065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final ii0.a f2066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final ii0.a f2067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final ii0.a f2068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Map f2069l;

    static {
        m mVar = uj0.e.X;
        f2058a = new ii0.a(mVar);
        m mVar2 = uj0.e.Y;
        f2059b = new ii0.a(mVar2);
        m mVar3 = uj0.e.Z;
        f2060c = new ii0.a(mVar3);
        m mVar4 = uj0.e.f90854a0;
        f2061d = new ii0.a(mVar4);
        m mVar5 = uj0.e.f90856b0;
        f2062e = new ii0.a(mVar5);
        f2063f = new ii0.a(wh0.b.f92141j);
        f2064g = new ii0.a(wh0.b.f92137h);
        f2065h = new ii0.a(wh0.b.f92127c);
        f2066i = new ii0.a(wh0.b.f92131e);
        f2067j = new ii0.a(wh0.b.f92144m);
        f2068k = new ii0.a(wh0.b.f92145n);
        HashMap map = new HashMap();
        f2069l = map;
        map.put(mVar, org.bouncycastle.util.d.b(0));
        map.put(mVar2, org.bouncycastle.util.d.b(1));
        map.put(mVar3, org.bouncycastle.util.d.b(2));
        map.put(mVar4, org.bouncycastle.util.d.b(3));
        map.put(mVar5, org.bouncycastle.util.d.b(4));
    }

    static g a(m mVar) {
        if (mVar.equals(wh0.b.f92127c)) {
            return new mi0.g();
        }
        if (mVar.equals(wh0.b.f92131e)) {
            return new i();
        }
        if (mVar.equals(wh0.b.f92144m)) {
            return new j(128);
        }
        if (mVar.equals(wh0.b.f92145n)) {
            return new j(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + mVar);
    }

    static ii0.a b(int i11) {
        if (i11 == 0) {
            return f2058a;
        }
        if (i11 == 1) {
            return f2059b;
        }
        if (i11 == 2) {
            return f2060c;
        }
        if (i11 == 3) {
            return f2061d;
        }
        if (i11 == 4) {
            return f2062e;
        }
        throw new IllegalArgumentException("unknown security category: " + i11);
    }

    static int c(ii0.a aVar) {
        return ((Integer) f2069l.get(aVar.g())).intValue();
    }

    static ii0.a d(String str) {
        if (str.equals("SHA3-256")) {
            return f2063f;
        }
        if (str.equals("SHA-512/256")) {
            return f2064g;
        }
        throw new IllegalArgumentException("unknown tree digest: " + str);
    }

    static String e(uj0.i iVar) {
        ii0.a aVarH = iVar.h();
        if (aVarH.g().equals(f2063f.g())) {
            return "SHA3-256";
        }
        if (aVarH.g().equals(f2064g.g())) {
            return "SHA-512/256";
        }
        throw new IllegalArgumentException("unknown tree digest: " + aVarH.g());
    }

    static ii0.a f(String str) {
        if (str.equals("SHA-256")) {
            return f2065h;
        }
        if (str.equals("SHA-512")) {
            return f2066i;
        }
        if (str.equals("SHAKE128")) {
            return f2067j;
        }
        if (str.equals("SHAKE256")) {
            return f2068k;
        }
        throw new IllegalArgumentException("unknown tree digest: " + str);
    }
}
