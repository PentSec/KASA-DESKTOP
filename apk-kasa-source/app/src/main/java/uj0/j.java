package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class j extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.j f90902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ii0.a f90904c;

    public j(int i11, ii0.a aVar) {
        this.f90902a = new org.bouncycastle.asn1.j(0L);
        this.f90903b = i11;
        this.f90904c = aVar;
    }

    public static j h(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f90902a);
        eVar.a(new org.bouncycastle.asn1.j(this.f90903b));
        eVar.a(this.f90904c);
        return new z0(eVar);
    }

    public int g() {
        return this.f90903b;
    }

    public ii0.a i() {
        return this.f90904c;
    }

    private j(q qVar) {
        this.f90902a = org.bouncycastle.asn1.j.n(qVar.q(0));
        this.f90903b = org.bouncycastle.asn1.j.n(qVar.q(1)).q().intValue();
        this.f90904c = ii0.a.h(qVar.q(2));
    }
}
