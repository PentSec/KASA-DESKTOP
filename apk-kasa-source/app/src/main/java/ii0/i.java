package ii0;

import ii0.x;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class i extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    x f78485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f78486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    l0 f78487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f78488d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f78489e;

    public i(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() != 3) {
            throw new IllegalArgumentException("sequence wrong size for CertificateList");
        }
        this.f78485a = x.h(qVar.q(0));
        this.f78486b = a.h(qVar.q(1));
        this.f78487c = l0.t(qVar.q(2));
    }

    public static i g(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78485a);
        eVar.a(this.f78486b);
        eVar.a(this.f78487c);
        return new z0(eVar);
    }

    public gi0.c h() {
        return this.f78485a.i();
    }

    @Override // org.bouncycastle.asn1.l
    public int hashCode() {
        if (!this.f78488d) {
            this.f78489e = super.hashCode();
            this.f78488d = true;
        }
        return this.f78489e;
    }

    public z i() {
        return this.f78485a.j();
    }

    public Enumeration j() {
        return this.f78485a.k();
    }

    public x.b[] k() {
        return this.f78485a.l();
    }

    public a l() {
        return this.f78486b;
    }

    public x m() {
        return this.f78485a;
    }

    public z n() {
        return this.f78485a.n();
    }
}
