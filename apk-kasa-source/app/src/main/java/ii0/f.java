package ii0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class f extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.j f78470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q f78471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f78472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f78473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private org.bouncycastle.asn1.j f78474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f78475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private org.bouncycastle.asn1.q f78476g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l0 f78477i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private m f78478k;

    private f(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() < 6 || qVar.size() > 9) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        int i11 = 0;
        if (qVar.q(0) instanceof org.bouncycastle.asn1.j) {
            this.f78470a = org.bouncycastle.asn1.j.n(qVar.q(0));
            i11 = 1;
        } else {
            this.f78470a = new org.bouncycastle.asn1.j(0L);
        }
        this.f78471b = q.g(qVar.q(i11));
        this.f78472c = b.g(qVar.q(i11 + 1));
        this.f78473d = a.h(qVar.q(i11 + 2));
        this.f78474e = org.bouncycastle.asn1.j.n(qVar.q(i11 + 3));
        this.f78475f = c.g(qVar.q(i11 + 4));
        this.f78476g = org.bouncycastle.asn1.q.n(qVar.q(i11 + 5));
        for (int i12 = i11 + 6; i12 < qVar.size(); i12++) {
            ASN1Encodable aSN1EncodableQ = qVar.q(i12);
            if (aSN1EncodableQ instanceof l0) {
                this.f78477i = l0.t(qVar.q(i12));
            } else if ((aSN1EncodableQ instanceof org.bouncycastle.asn1.q) || (aSN1EncodableQ instanceof m)) {
                this.f78478k = m.l(qVar.q(i12));
            }
        }
    }

    public static f k(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        if (this.f78470a.q().intValue() != 0) {
            eVar.a(this.f78470a);
        }
        eVar.a(this.f78471b);
        eVar.a(this.f78472c);
        eVar.a(this.f78473d);
        eVar.a(this.f78474e);
        eVar.a(this.f78475f);
        eVar.a(this.f78476g);
        l0 l0Var = this.f78477i;
        if (l0Var != null) {
            eVar.a(l0Var);
        }
        m mVar = this.f78478k;
        if (mVar != null) {
            eVar.a(mVar);
        }
        return new z0(eVar);
    }

    public c g() {
        return this.f78475f;
    }

    public org.bouncycastle.asn1.q h() {
        return this.f78476g;
    }

    public m i() {
        return this.f78478k;
    }

    public q j() {
        return this.f78471b;
    }

    public b l() {
        return this.f78472c;
    }

    public l0 m() {
        return this.f78477i;
    }

    public org.bouncycastle.asn1.j n() {
        return this.f78474e;
    }

    public a o() {
        return this.f78473d;
    }

    public org.bouncycastle.asn1.j p() {
        return this.f78470a;
    }
}
