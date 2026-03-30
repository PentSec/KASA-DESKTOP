package nh0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.w;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f83504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ASN1Encodable f83505b;

    public a(q qVar) {
        if (qVar.size() < 1 || qVar.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        this.f83504a = (m) qVar.q(0);
        if (qVar.size() > 1) {
            w wVar = (w) qVar.q(1);
            if (!wVar.r() || wVar.q() != 0) {
                throw new IllegalArgumentException("Bad tag for 'content'");
            }
            this.f83505b = wVar.p();
        }
    }

    public static a g(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        e eVar = new e();
        eVar.a(this.f83504a);
        ASN1Encodable aSN1Encodable = this.f83505b;
        if (aSN1Encodable != null) {
            eVar.a(new h0(0, aSN1Encodable));
        }
        return new d0(eVar);
    }
}
