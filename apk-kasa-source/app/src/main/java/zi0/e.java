package zi0;

import ai0.h;
import ii0.w;
import org.bouncycastle.asn1.ASN1Encodable;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    public static byte[] a(h hVar) {
        try {
            return hVar.f("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] b(ii0.a aVar, ASN1Encodable aSN1Encodable) {
        try {
            return a(new h(aVar, aSN1Encodable.c()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] c(ii0.a aVar, ASN1Encodable aSN1Encodable) {
        try {
            return d(new w(aVar, aSN1Encodable));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] d(w wVar) {
        try {
            return wVar.f("DER");
        } catch (Exception unused) {
            return null;
        }
    }
}
