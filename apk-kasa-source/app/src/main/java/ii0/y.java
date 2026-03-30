package ii0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;

/* JADX INFO: loaded from: classes8.dex */
public class y extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.q f78558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.bouncycastle.asn1.j f78559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    org.bouncycastle.asn1.j f78560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    a f78561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    gi0.c f78562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    z f78563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    z f78564g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    gi0.c f78565i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    w f78566k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    l0 f78567o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    l0 f78568p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    m f78569q;

    private y(org.bouncycastle.asn1.q qVar) {
        int i11;
        boolean z11;
        boolean z12;
        this.f78558a = qVar;
        if (qVar.q(0) instanceof org.bouncycastle.asn1.w) {
            this.f78559b = org.bouncycastle.asn1.j.o((org.bouncycastle.asn1.w) qVar.q(0), true);
            i11 = 0;
        } else {
            this.f78559b = new org.bouncycastle.asn1.j(0L);
            i11 = -1;
        }
        if (this.f78559b.q().equals(BigInteger.valueOf(0L))) {
            z12 = false;
            z11 = true;
        } else if (this.f78559b.q().equals(BigInteger.valueOf(1L))) {
            z11 = false;
            z12 = true;
        } else {
            if (!this.f78559b.q().equals(BigInteger.valueOf(2L))) {
                throw new IllegalArgumentException("version number not recognised");
            }
            z11 = false;
            z12 = false;
        }
        this.f78560c = org.bouncycastle.asn1.j.n(qVar.q(i11 + 1));
        this.f78561d = a.h(qVar.q(i11 + 2));
        this.f78562e = gi0.c.i(qVar.q(i11 + 3));
        org.bouncycastle.asn1.q qVar2 = (org.bouncycastle.asn1.q) qVar.q(i11 + 4);
        this.f78563f = z.h(qVar2.q(0));
        this.f78564g = z.h(qVar2.q(1));
        this.f78565i = gi0.c.i(qVar.q(i11 + 5));
        int i12 = i11 + 6;
        this.f78566k = w.i(qVar.q(i12));
        int size = (qVar.size() - i12) - 1;
        if (size != 0 && z11) {
            throw new IllegalArgumentException("version 1 certificate contains extra data");
        }
        while (size > 0) {
            org.bouncycastle.asn1.w wVar = (org.bouncycastle.asn1.w) qVar.q(i12 + size);
            int iQ = wVar.q();
            if (iQ == 1) {
                this.f78567o = l0.u(wVar, false);
            } else if (iQ == 2) {
                this.f78568p = l0.u(wVar, false);
            } else {
                if (iQ != 3) {
                    throw new IllegalArgumentException("Unknown tag encountered in structure: " + wVar.q());
                }
                if (z12) {
                    throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                }
                this.f78569q = m.l(org.bouncycastle.asn1.q.o(wVar, true));
            }
            size--;
        }
    }

    public static y i(Object obj) {
        if (obj instanceof y) {
            return (y) obj;
        }
        if (obj != null) {
            return new y(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f78558a;
    }

    public z g() {
        return this.f78564g;
    }

    public m h() {
        return this.f78569q;
    }

    public gi0.c j() {
        return this.f78562e;
    }

    public l0 k() {
        return this.f78567o;
    }

    public org.bouncycastle.asn1.j l() {
        return this.f78560c;
    }

    public a m() {
        return this.f78561d;
    }

    public z n() {
        return this.f78563f;
    }

    public gi0.c o() {
        return this.f78565i;
    }

    public w p() {
        return this.f78566k;
    }

    public l0 q() {
        return this.f78568p;
    }

    public int r() {
        return this.f78559b.q().intValue() + 1;
    }
}
