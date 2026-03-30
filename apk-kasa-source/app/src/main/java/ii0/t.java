package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;

/* JADX INFO: loaded from: classes8.dex */
public class t extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l0 f78539a;

    private t(l0 l0Var) {
        this.f78539a = l0Var;
    }

    public static t g(m mVar) {
        return i(mVar.k(l.f78498f));
    }

    public static t i(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(l0.t(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f78539a;
    }

    public byte[] h() {
        return this.f78539a.p();
    }

    public String toString() {
        StringBuilder sb2;
        int i11;
        byte[] bArrP = this.f78539a.p();
        if (bArrP.length == 1) {
            sb2 = new StringBuilder();
            sb2.append("KeyUsage: 0x");
            i11 = bArrP[0] & 255;
        } else {
            sb2 = new StringBuilder();
            sb2.append("KeyUsage: 0x");
            i11 = (bArrP[0] & 255) | ((bArrP[1] & 255) << 8);
        }
        sb2.append(Integer.toHexString(i11));
        return sb2.toString();
    }
}
