package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gk0.a f90841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ii0.a f90842d;

    public b(int i11, int i12, gk0.a aVar, ii0.a aVar2) {
        this.f90839a = i11;
        this.f90840b = i12;
        this.f90841c = new gk0.a(aVar.c());
        this.f90842d = aVar2;
    }

    public static b i(Object obj) {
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
        eVar.a(new org.bouncycastle.asn1.j(this.f90839a));
        eVar.a(new org.bouncycastle.asn1.j(this.f90840b));
        eVar.a(new v0(this.f90841c.c()));
        eVar.a(this.f90842d);
        return new z0(eVar);
    }

    public ii0.a g() {
        return this.f90842d;
    }

    public gk0.a h() {
        return this.f90841c;
    }

    public int j() {
        return this.f90839a;
    }

    public int k() {
        return this.f90840b;
    }

    private b(q qVar) {
        this.f90839a = ((org.bouncycastle.asn1.j) qVar.q(0)).q().intValue();
        this.f90840b = ((org.bouncycastle.asn1.j) qVar.q(1)).q().intValue();
        this.f90841c = new gk0.a(((org.bouncycastle.asn1.n) qVar.q(2)).p());
        this.f90842d = ii0.a.h(qVar.q(3));
    }
}
