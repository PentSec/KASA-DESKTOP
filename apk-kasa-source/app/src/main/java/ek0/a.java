package ek0;

import ii0.w;
import org.bouncycastle.asn1.ASN1Encodable;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static byte[] a(ii0.a aVar, ASN1Encodable aSN1Encodable) {
        try {
            return b(new w(aVar, aSN1Encodable));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] b(w wVar) {
        try {
            return wVar.f("DER");
        } catch (Exception unused) {
            return null;
        }
    }
}
