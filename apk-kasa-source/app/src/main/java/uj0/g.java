package uj0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class g extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.j f90886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.m f90887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[][] f90888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f90889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[][] f90890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f90891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f90892g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private zj0.a[] f90893i;

    private g(q qVar) {
        int i11 = 0;
        if (qVar.q(0) instanceof org.bouncycastle.asn1.j) {
            this.f90886a = org.bouncycastle.asn1.j.n(qVar.q(0));
        } else {
            this.f90887b = org.bouncycastle.asn1.m.s(qVar.q(0));
        }
        q qVar2 = (q) qVar.q(1);
        this.f90888c = new byte[qVar2.size()][];
        for (int i12 = 0; i12 < qVar2.size(); i12++) {
            this.f90888c[i12] = ((org.bouncycastle.asn1.n) qVar2.q(i12)).p();
        }
        this.f90889d = ((org.bouncycastle.asn1.n) ((q) qVar.q(2)).q(0)).p();
        q qVar3 = (q) qVar.q(3);
        this.f90890e = new byte[qVar3.size()][];
        for (int i13 = 0; i13 < qVar3.size(); i13++) {
            this.f90890e[i13] = ((org.bouncycastle.asn1.n) qVar3.q(i13)).p();
        }
        this.f90891f = ((org.bouncycastle.asn1.n) ((q) qVar.q(4)).q(0)).p();
        this.f90892g = ((org.bouncycastle.asn1.n) ((q) qVar.q(5)).q(0)).p();
        q qVar4 = (q) qVar.q(6);
        byte[][][][] bArr = new byte[qVar4.size()][][][];
        byte[][][][] bArr2 = new byte[qVar4.size()][][][];
        byte[][][] bArr3 = new byte[qVar4.size()][][];
        byte[][] bArr4 = new byte[qVar4.size()][];
        int i14 = 0;
        while (i14 < qVar4.size()) {
            q qVar5 = (q) qVar4.q(i14);
            q qVar6 = (q) qVar5.q(i11);
            bArr[i14] = new byte[qVar6.size()][][];
            for (int i15 = i11; i15 < qVar6.size(); i15++) {
                q qVar7 = (q) qVar6.q(i15);
                bArr[i14][i15] = new byte[qVar7.size()][];
                for (int i16 = 0; i16 < qVar7.size(); i16++) {
                    bArr[i14][i15][i16] = ((org.bouncycastle.asn1.n) qVar7.q(i16)).p();
                }
            }
            q qVar8 = (q) qVar5.q(1);
            bArr2[i14] = new byte[qVar8.size()][][];
            for (int i17 = 0; i17 < qVar8.size(); i17++) {
                q qVar9 = (q) qVar8.q(i17);
                bArr2[i14][i17] = new byte[qVar9.size()][];
                for (int i18 = 0; i18 < qVar9.size(); i18++) {
                    bArr2[i14][i17][i18] = ((org.bouncycastle.asn1.n) qVar9.q(i18)).p();
                }
            }
            q qVar10 = (q) qVar5.q(2);
            bArr3[i14] = new byte[qVar10.size()][];
            for (int i19 = 0; i19 < qVar10.size(); i19++) {
                bArr3[i14][i19] = ((org.bouncycastle.asn1.n) qVar10.q(i19)).p();
            }
            bArr4[i14] = ((org.bouncycastle.asn1.n) qVar5.q(3)).p();
            i14++;
            i11 = 0;
        }
        int length = this.f90892g.length - 1;
        this.f90893i = new zj0.a[length];
        int i21 = 0;
        while (i21 < length) {
            byte[] bArr5 = this.f90892g;
            int i22 = i21 + 1;
            this.f90893i[i21] = new zj0.a(bArr5[i21], bArr5[i22], ak0.a.f(bArr[i21]), ak0.a.f(bArr2[i21]), ak0.a.d(bArr3[i21]), ak0.a.b(bArr4[i21]));
            i21 = i22;
        }
    }

    public static g i(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        ASN1Encodable aSN1Encodable = this.f90886a;
        if (aSN1Encodable == null) {
            aSN1Encodable = this.f90887b;
        }
        eVar.a(aSN1Encodable);
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        int i11 = 0;
        while (true) {
            byte[][] bArr = this.f90888c;
            if (i11 >= bArr.length) {
                break;
            }
            eVar2.a(new v0(bArr[i11]));
            i11++;
        }
        eVar.a(new z0(eVar2));
        org.bouncycastle.asn1.e eVar3 = new org.bouncycastle.asn1.e();
        eVar3.a(new v0(this.f90889d));
        eVar.a(new z0(eVar3));
        org.bouncycastle.asn1.e eVar4 = new org.bouncycastle.asn1.e();
        int i12 = 0;
        while (true) {
            byte[][] bArr2 = this.f90890e;
            if (i12 >= bArr2.length) {
                break;
            }
            eVar4.a(new v0(bArr2[i12]));
            i12++;
        }
        eVar.a(new z0(eVar4));
        org.bouncycastle.asn1.e eVar5 = new org.bouncycastle.asn1.e();
        eVar5.a(new v0(this.f90891f));
        eVar.a(new z0(eVar5));
        org.bouncycastle.asn1.e eVar6 = new org.bouncycastle.asn1.e();
        eVar6.a(new v0(this.f90892g));
        eVar.a(new z0(eVar6));
        org.bouncycastle.asn1.e eVar7 = new org.bouncycastle.asn1.e();
        for (int i13 = 0; i13 < this.f90893i.length; i13++) {
            org.bouncycastle.asn1.e eVar8 = new org.bouncycastle.asn1.e();
            byte[][][] bArrE = ak0.a.e(this.f90893i[i13].a());
            org.bouncycastle.asn1.e eVar9 = new org.bouncycastle.asn1.e();
            for (byte[][] bArr3 : bArrE) {
                org.bouncycastle.asn1.e eVar10 = new org.bouncycastle.asn1.e();
                int i14 = 0;
                while (true) {
                    if (i14 < bArr3.length) {
                        eVar10.a(new v0(bArr3[i14]));
                        i14++;
                    }
                }
                eVar9.a(new z0(eVar10));
            }
            eVar8.a(new z0(eVar9));
            byte[][][] bArrE2 = ak0.a.e(this.f90893i[i13].b());
            org.bouncycastle.asn1.e eVar11 = new org.bouncycastle.asn1.e();
            for (byte[][] bArr4 : bArrE2) {
                org.bouncycastle.asn1.e eVar12 = new org.bouncycastle.asn1.e();
                int i15 = 0;
                while (true) {
                    if (i15 < bArr4.length) {
                        eVar12.a(new v0(bArr4[i15]));
                        i15++;
                    }
                }
                eVar11.a(new z0(eVar12));
            }
            eVar8.a(new z0(eVar11));
            byte[][] bArrC = ak0.a.c(this.f90893i[i13].d());
            org.bouncycastle.asn1.e eVar13 = new org.bouncycastle.asn1.e();
            for (byte[] bArr5 : bArrC) {
                eVar13.a(new v0(bArr5));
            }
            eVar8.a(new z0(eVar13));
            eVar8.a(new v0(ak0.a.a(this.f90893i[i13].c())));
            eVar7.a(new z0(eVar8));
        }
        eVar.a(new z0(eVar7));
        return new z0(eVar);
    }

    public short[] g() {
        return ak0.a.b(this.f90889d);
    }

    public short[] h() {
        return ak0.a.b(this.f90891f);
    }

    public short[][] j() {
        return ak0.a.d(this.f90888c);
    }

    public short[][] k() {
        return ak0.a.d(this.f90890e);
    }

    public zj0.a[] l() {
        return this.f90893i;
    }

    public int[] m() {
        return ak0.a.g(this.f90892g);
    }

    public g(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, zj0.a[] aVarArr) {
        this.f90886a = new org.bouncycastle.asn1.j(1L);
        this.f90888c = ak0.a.c(sArr);
        this.f90889d = ak0.a.a(sArr2);
        this.f90890e = ak0.a.c(sArr3);
        this.f90891f = ak0.a.a(sArr4);
        this.f90892g = ak0.a.h(iArr);
        this.f90893i = aVarArr;
    }
}
