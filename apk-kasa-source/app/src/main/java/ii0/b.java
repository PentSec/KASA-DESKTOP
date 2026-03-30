package ii0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;

/* JADX INFO: loaded from: classes8.dex */
public class b extends org.bouncycastle.asn1.l implements org.bouncycastle.asn1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ASN1Encodable f78367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ASN1Primitive f78368b;

    public b(p pVar) {
        this.f78367a = pVar;
        this.f78368b = pVar.c();
    }

    public static b g(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof a0) {
            return new b(a0.g(obj));
        }
        if (obj instanceof p) {
            return new b((p) obj);
        }
        if (obj instanceof org.bouncycastle.asn1.w) {
            return new b(a0.h((org.bouncycastle.asn1.w) obj, false));
        }
        if (obj instanceof org.bouncycastle.asn1.q) {
            return new b(p.g(obj));
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f78368b;
    }

    public ASN1Encodable h() {
        return this.f78367a;
    }

    public b(a0 a0Var) {
        this.f78367a = a0Var;
        this.f78368b = new e1(false, 0, this.f78367a);
    }
}
