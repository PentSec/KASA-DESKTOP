package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.asn1.m;

/* JADX INFO: loaded from: classes8.dex */
class a {
    public static String a(m mVar) {
        if (mVar.equals(wh0.b.f92127c)) {
            return "SHA256";
        }
        if (mVar.equals(wh0.b.f92131e)) {
            return "SHA512";
        }
        if (mVar.equals(wh0.b.f92144m)) {
            return "SHAKE128";
        }
        if (mVar.equals(wh0.b.f92145n)) {
            return "SHAKE256";
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + mVar);
    }
}
