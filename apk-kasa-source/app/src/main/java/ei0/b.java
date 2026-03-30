package ei0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    BigInteger f75216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f75217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    j f75218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    n f75219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    j f75220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    n f75221f;

    private b(q qVar) {
        this.f75216a = BigInteger.valueOf(0L);
        int i11 = 0;
        if (qVar.q(0) instanceof w) {
            w wVar = (w) qVar.q(0);
            if (!wVar.r() || wVar.q() != 0) {
                throw new IllegalArgumentException("object parse error");
            }
            this.f75216a = j.n(wVar.a()).q();
            i11 = 1;
        }
        this.f75217b = a.g(qVar.q(i11));
        int i12 = i11 + 1;
        this.f75218c = j.n(qVar.q(i12));
        int i13 = i12 + 1;
        this.f75219d = n.n(qVar.q(i13));
        int i14 = i13 + 1;
        this.f75220e = j.n(qVar.q(i14));
        this.f75221f = n.n(qVar.q(i14 + 1));
    }

    public static b k(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        if (this.f75216a.compareTo(BigInteger.valueOf(0L)) != 0) {
            eVar.a(new e1(true, 0, new j(this.f75216a)));
        }
        eVar.a(this.f75217b);
        eVar.a(this.f75218c);
        eVar.a(this.f75219d);
        eVar.a(this.f75220e);
        eVar.a(this.f75221f);
        return new z0(eVar);
    }

    public BigInteger g() {
        return this.f75218c.q();
    }

    public byte[] h() {
        return org.bouncycastle.util.a.g(this.f75219d.p());
    }

    public a i() {
        return this.f75217b;
    }

    public byte[] j() {
        return org.bouncycastle.util.a.g(this.f75221f.p());
    }

    public BigInteger l() {
        return this.f75220e.q();
    }
}
