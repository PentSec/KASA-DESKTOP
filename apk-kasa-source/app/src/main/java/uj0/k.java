package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class k extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.j f90905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ii0.a f90908d;

    public k(int i11, int i12, ii0.a aVar) {
        this.f90905a = new org.bouncycastle.asn1.j(0L);
        this.f90906b = i11;
        this.f90907c = i12;
        this.f90908d = aVar;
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
        eVar.a(this.f90905a);
        eVar.a(new org.bouncycastle.asn1.j(this.f90906b));
        eVar.a(new org.bouncycastle.asn1.j(this.f90907c));
        eVar.a(this.f90908d);
        return new z0(eVar);
    }

    public int g() {
        return this.f90906b;
    }

    public int i() {
        return this.f90907c;
    }

    public ii0.a j() {
        return this.f90908d;
    }

    private k(q qVar) {
        this.f90905a = org.bouncycastle.asn1.j.n(qVar.q(0));
        this.f90906b = org.bouncycastle.asn1.j.n(qVar.q(1)).q().intValue();
        this.f90907c = org.bouncycastle.asn1.j.n(qVar.q(2)).q().intValue();
        this.f90908d = ii0.a.h(qVar.q(3));
    }
}
