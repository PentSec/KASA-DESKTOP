package ii0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e1 f78369a = new e1(true, 0, new org.bouncycastle.asn1.j(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.bouncycastle.asn1.j f78370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f78371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    gi0.c f78372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    z f78373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    z f78374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    gi0.c f78375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    w f78376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    m f78377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f78378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l0 f78379k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l0 f78380l;

    public y a() {
        if (this.f78370b == null || this.f78371c == null || this.f78372d == null || this.f78373e == null || this.f78374f == null || ((this.f78375g == null && !this.f78378j) || this.f78376h == null)) {
            throw new IllegalStateException("not all mandatory fields set in V3 TBScertificate generator");
        }
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78369a);
        eVar.a(this.f78370b);
        eVar.a(this.f78371c);
        eVar.a(this.f78372d);
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        eVar2.a(this.f78373e);
        eVar2.a(this.f78374f);
        eVar.a(new z0(eVar2));
        ASN1Encodable z0Var = this.f78375g;
        if (z0Var == null) {
            z0Var = new z0();
        }
        eVar.a(z0Var);
        eVar.a(this.f78376h);
        if (this.f78379k != null) {
            eVar.a(new e1(false, 1, this.f78379k));
        }
        if (this.f78380l != null) {
            eVar.a(new e1(false, 2, this.f78380l));
        }
        if (this.f78377i != null) {
            eVar.a(new e1(true, 3, this.f78377i));
        }
        return y.i(new z0(eVar));
    }

    public void b(z zVar) {
        this.f78374f = zVar;
    }

    public void c(m mVar) {
        l lVarH;
        this.f78377i = mVar;
        if (mVar == null || (lVarH = mVar.h(l.f78500i)) == null || !lVarH.l()) {
            return;
        }
        this.f78378j = true;
    }

    public void d(gi0.c cVar) {
        this.f78372d = cVar;
    }

    public void e(org.bouncycastle.asn1.j jVar) {
        this.f78370b = jVar;
    }

    public void f(a aVar) {
        this.f78371c = aVar;
    }

    public void g(z zVar) {
        this.f78373e = zVar;
    }

    public void h(gi0.c cVar) {
        this.f78375g = cVar;
    }

    public void i(w wVar) {
        this.f78376h = wVar;
    }
}
