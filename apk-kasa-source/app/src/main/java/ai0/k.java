package ai0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class k extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ii0.a f608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ii0.a f609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final org.bouncycastle.asn1.j f610g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final org.bouncycastle.asn1.j f611i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ii0.a f612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ii0.a f613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.bouncycastle.asn1.j f614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private org.bouncycastle.asn1.j f615d;

    static {
        ii0.a aVar = new ii0.a(zh0.b.f93870i, t0.f84956a);
        f608e = aVar;
        f609f = new ii0.a(g.D, aVar);
        f610g = new org.bouncycastle.asn1.j(20L);
        f611i = new org.bouncycastle.asn1.j(1L);
    }

    public k() {
        this.f612a = f608e;
        this.f613b = f609f;
        this.f614c = f610g;
        this.f615d = f611i;
    }

    public static k h(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        if (!this.f612a.equals(f608e)) {
            eVar.a(new e1(true, 0, this.f612a));
        }
        if (!this.f613b.equals(f609f)) {
            eVar.a(new e1(true, 1, this.f613b));
        }
        if (!this.f614c.equals(f610g)) {
            eVar.a(new e1(true, 2, this.f614c));
        }
        if (!this.f615d.equals(f611i)) {
            eVar.a(new e1(true, 3, this.f615d));
        }
        return new z0(eVar);
    }

    public ii0.a g() {
        return this.f612a;
    }

    public ii0.a i() {
        return this.f613b;
    }

    public BigInteger j() {
        return this.f614c.q();
    }

    public k(ii0.a aVar, ii0.a aVar2, org.bouncycastle.asn1.j jVar, org.bouncycastle.asn1.j jVar2) {
        this.f612a = aVar;
        this.f613b = aVar2;
        this.f614c = jVar;
        this.f615d = jVar2;
    }

    private k(q qVar) {
        this.f612a = f608e;
        this.f613b = f609f;
        this.f614c = f610g;
        this.f615d = f611i;
        for (int i11 = 0; i11 != qVar.size(); i11++) {
            w wVar = (w) qVar.q(i11);
            int iQ = wVar.q();
            if (iQ == 0) {
                this.f612a = ii0.a.i(wVar, true);
            } else if (iQ == 1) {
                this.f613b = ii0.a.i(wVar, true);
            } else if (iQ == 2) {
                this.f614c = org.bouncycastle.asn1.j.o(wVar, true);
            } else {
                if (iQ != 3) {
                    throw new IllegalArgumentException("unknown tag");
                }
                this.f615d = org.bouncycastle.asn1.j.o(wVar, true);
            }
        }
    }
}
