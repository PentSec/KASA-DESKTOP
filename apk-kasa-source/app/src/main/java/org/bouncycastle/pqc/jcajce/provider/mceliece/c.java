package org.bouncycastle.pqc.jcajce.provider.mceliece;

import org.bouncycastle.asn1.t0;
import org.bouncycastle.crypto.g;

/* JADX INFO: loaded from: classes8.dex */
class c {
    static ii0.a a(String str) {
        if (str.equals("SHA-1")) {
            return new ii0.a(zh0.b.f93870i, t0.f84956a);
        }
        if (str.equals("SHA-224")) {
            return new ii0.a(wh0.b.f92133f, t0.f84956a);
        }
        if (str.equals("SHA-256")) {
            return new ii0.a(wh0.b.f92127c, t0.f84956a);
        }
        if (str.equals("SHA-384")) {
            return new ii0.a(wh0.b.f92129d, t0.f84956a);
        }
        if (str.equals("SHA-512")) {
            return new ii0.a(wh0.b.f92131e, t0.f84956a);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + str);
    }

    static g b(ii0.a aVar) {
        if (aVar.g().equals(zh0.b.f93870i)) {
            return xi0.a.a();
        }
        if (aVar.g().equals(wh0.b.f92133f)) {
            return xi0.a.b();
        }
        if (aVar.g().equals(wh0.b.f92127c)) {
            return xi0.a.c();
        }
        if (aVar.g().equals(wh0.b.f92129d)) {
            return xi0.a.d();
        }
        if (aVar.g().equals(wh0.b.f92131e)) {
            return xi0.a.e();
        }
        throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + aVar.g());
    }
}
