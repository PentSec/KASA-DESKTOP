package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f90833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f90834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f90835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f90836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f90837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ii0.a f90838f;

    public a(int i11, int i12, gk0.b bVar, gk0.i iVar, gk0.h hVar, ii0.a aVar) {
        this.f90833a = i11;
        this.f90834b = i12;
        this.f90835c = bVar.e();
        this.f90836d = iVar.h();
        this.f90837e = hVar.a();
        this.f90838f = aVar;
    }

    public static a j(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(this.f90833a));
        eVar.a(new org.bouncycastle.asn1.j(this.f90834b));
        eVar.a(new v0(this.f90835c));
        eVar.a(new v0(this.f90836d));
        eVar.a(new v0(this.f90837e));
        eVar.a(this.f90838f);
        return new z0(eVar);
    }

    public ii0.a g() {
        return this.f90838f;
    }

    public gk0.b h() {
        return new gk0.b(this.f90835c);
    }

    public gk0.i i() {
        return new gk0.i(h(), this.f90836d);
    }

    public int k() {
        return this.f90834b;
    }

    public int l() {
        return this.f90833a;
    }

    public gk0.h m() {
        return new gk0.h(this.f90837e);
    }

    private a(q qVar) {
        this.f90833a = ((org.bouncycastle.asn1.j) qVar.q(0)).q().intValue();
        this.f90834b = ((org.bouncycastle.asn1.j) qVar.q(1)).q().intValue();
        this.f90835c = ((org.bouncycastle.asn1.n) qVar.q(2)).p();
        this.f90836d = ((org.bouncycastle.asn1.n) qVar.q(3)).p();
        this.f90837e = ((org.bouncycastle.asn1.n) qVar.q(4)).p();
        this.f90838f = ii0.a.h(qVar.q(5));
    }
}
