package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;

/* JADX INFO: loaded from: classes8.dex */
public class h extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.q f78481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    y f78482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f78483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    l0 f78484d;

    private h(org.bouncycastle.asn1.q qVar) {
        this.f78481a = qVar;
        if (qVar.size() != 3) {
            throw new IllegalArgumentException("sequence wrong size for a certificate");
        }
        this.f78482b = y.i(qVar.q(0));
        this.f78483c = a.h(qVar.q(1));
        this.f78484d = l0.t(qVar.q(2));
    }

    public static h h(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f78481a;
    }

    public z g() {
        return this.f78482b.g();
    }

    public gi0.c i() {
        return this.f78482b.j();
    }

    public org.bouncycastle.asn1.j j() {
        return this.f78482b.l();
    }

    public l0 k() {
        return this.f78484d;
    }

    public a l() {
        return this.f78483c;
    }

    public z m() {
        return this.f78482b.n();
    }

    public gi0.c n() {
        return this.f78482b.o();
    }

    public w o() {
        return this.f78482b.p();
    }

    public y p() {
        return this.f78482b;
    }

    public int q() {
        return this.f78482b.r();
    }
}
