package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class q extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    r f78525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f78526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    u f78527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78528d;

    private q(org.bouncycastle.asn1.q qVar) {
        this.f78528d = 1;
        if (qVar.size() > 3) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        for (int i11 = 0; i11 != qVar.size(); i11++) {
            org.bouncycastle.asn1.w wVarN = org.bouncycastle.asn1.w.n(qVar.q(i11));
            int iQ = wVarN.q();
            if (iQ == 0) {
                this.f78525a = r.h(wVarN, false);
            } else if (iQ == 1) {
                this.f78526b = p.h(wVarN, false);
            } else {
                if (iQ != 2) {
                    throw new IllegalArgumentException("unknown tag in Holder");
                }
                this.f78527c = u.h(wVarN, false);
            }
        }
        this.f78528d = 1;
    }

    public static q g(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj instanceof org.bouncycastle.asn1.w) {
            return new q(org.bouncycastle.asn1.w.n(obj));
        }
        if (obj != null) {
            return new q(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        if (this.f78528d != 1) {
            return this.f78526b != null ? new e1(true, 1, this.f78526b) : new e1(true, 0, this.f78525a);
        }
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        if (this.f78525a != null) {
            eVar.a(new e1(false, 0, this.f78525a));
        }
        if (this.f78526b != null) {
            eVar.a(new e1(false, 1, this.f78526b));
        }
        if (this.f78527c != null) {
            eVar.a(new e1(false, 2, this.f78527c));
        }
        return new z0(eVar);
    }

    private q(org.bouncycastle.asn1.w wVar) {
        this.f78528d = 1;
        int iQ = wVar.q();
        if (iQ == 0) {
            this.f78525a = r.h(wVar, true);
        } else {
            if (iQ != 1) {
                throw new IllegalArgumentException("unknown tag in Holder");
            }
            this.f78526b = p.h(wVar, true);
        }
        this.f78528d = 0;
    }
}
