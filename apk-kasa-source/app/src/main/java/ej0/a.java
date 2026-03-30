package ej0;

import org.bouncycastle.asn1.m;
import vi0.n;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static gj0.b a(String str) {
        n nVarA = ph0.b.a(str);
        if (nVarA == null) {
            try {
                nVarA = ph0.b.b(new m(str));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if (nVarA == null) {
            return null;
        }
        return new gj0.b(str, nVarA.a(), nVarA.b(), nVarA.e(), nVarA.c(), nVarA.f());
    }
}
