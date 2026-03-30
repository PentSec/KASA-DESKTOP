package uj0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class h extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.j f90894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.m f90895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.bouncycastle.asn1.j f90896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[][] f90897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[][] f90898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f90899f;

    public h(int i11, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f90894a = new org.bouncycastle.asn1.j(0L);
        this.f90896c = new org.bouncycastle.asn1.j(i11);
        this.f90897d = ak0.a.c(sArr);
        this.f90898e = ak0.a.c(sArr2);
        this.f90899f = ak0.a.a(sArr3);
    }

    public static h k(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        ASN1Encodable aSN1Encodable = this.f90894a;
        if (aSN1Encodable == null) {
            aSN1Encodable = this.f90895b;
        }
        eVar.a(aSN1Encodable);
        eVar.a(this.f90896c);
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[][] bArr = this.f90897d;
            if (i12 >= bArr.length) {
                break;
            }
            eVar2.a(new v0(bArr[i12]));
            i12++;
        }
        eVar.a(new z0(eVar2));
        org.bouncycastle.asn1.e eVar3 = new org.bouncycastle.asn1.e();
        while (true) {
            byte[][] bArr2 = this.f90898e;
            if (i11 >= bArr2.length) {
                eVar.a(new z0(eVar3));
                org.bouncycastle.asn1.e eVar4 = new org.bouncycastle.asn1.e();
                eVar4.a(new v0(this.f90899f));
                eVar.a(new z0(eVar4));
                return new z0(eVar);
            }
            eVar3.a(new v0(bArr2[i11]));
            i11++;
        }
    }

    public short[][] g() {
        return ak0.a.d(this.f90897d);
    }

    public short[] h() {
        return ak0.a.b(this.f90899f);
    }

    public short[][] i() {
        return ak0.a.d(this.f90898e);
    }

    public int j() {
        return this.f90896c.q().intValue();
    }

    private h(q qVar) {
        if (qVar.q(0) instanceof org.bouncycastle.asn1.j) {
            this.f90894a = org.bouncycastle.asn1.j.n(qVar.q(0));
        } else {
            this.f90895b = org.bouncycastle.asn1.m.s(qVar.q(0));
        }
        this.f90896c = org.bouncycastle.asn1.j.n(qVar.q(1));
        q qVarN = q.n(qVar.q(2));
        this.f90897d = new byte[qVarN.size()][];
        for (int i11 = 0; i11 < qVarN.size(); i11++) {
            this.f90897d[i11] = org.bouncycastle.asn1.n.n(qVarN.q(i11)).p();
        }
        q qVar2 = (q) qVar.q(3);
        this.f90898e = new byte[qVar2.size()][];
        for (int i12 = 0; i12 < qVar2.size(); i12++) {
            this.f90898e[i12] = org.bouncycastle.asn1.n.n(qVar2.q(i12)).p();
        }
        this.f90899f = org.bouncycastle.asn1.n.n(((q) qVar.q(4)).q(0)).p();
    }
}
