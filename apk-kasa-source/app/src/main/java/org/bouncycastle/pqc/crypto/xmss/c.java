package org.bouncycastle.pqc.crypto.xmss;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, org.bouncycastle.asn1.m> f85368a;

    static {
        HashMap map = new HashMap();
        f85368a = map;
        map.put("SHA-256", wh0.b.f92127c);
        f85368a.put("SHA-512", wh0.b.f92131e);
        f85368a.put("SHAKE128", wh0.b.f92144m);
        f85368a.put("SHAKE256", wh0.b.f92145n);
    }

    static org.bouncycastle.crypto.g a(org.bouncycastle.asn1.m mVar) {
        if (mVar.equals(wh0.b.f92127c)) {
            return new mi0.g();
        }
        if (mVar.equals(wh0.b.f92131e)) {
            return new mi0.i();
        }
        if (mVar.equals(wh0.b.f92144m)) {
            return new mi0.j(128);
        }
        if (mVar.equals(wh0.b.f92145n)) {
            return new mi0.j(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + mVar);
    }

    static org.bouncycastle.asn1.m b(String str) {
        org.bouncycastle.asn1.m mVar = f85368a.get(str);
        if (mVar != null) {
            return mVar;
        }
        throw new IllegalArgumentException("unrecognized digest name: " + str);
    }
}
