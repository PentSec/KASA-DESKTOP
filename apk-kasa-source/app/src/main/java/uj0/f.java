package uj0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class f extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f90881e = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f90882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f90883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f90884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f90885d;

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        org.bouncycastle.asn1.e eVar3 = new org.bouncycastle.asn1.e();
        int i11 = 0;
        while (true) {
            if (i11 >= this.f90883b.length) {
                org.bouncycastle.asn1.e eVar4 = new org.bouncycastle.asn1.e();
                eVar4.a(new org.bouncycastle.asn1.j(this.f90882a));
                eVar4.a(new z0(eVar));
                eVar4.a(new z0(eVar2));
                eVar4.a(new z0(eVar3));
                return new z0(eVar4);
            }
            eVar.a(new org.bouncycastle.asn1.j(r4[i11]));
            eVar2.a(new org.bouncycastle.asn1.j(this.f90884c[i11]));
            eVar3.a(new org.bouncycastle.asn1.j(this.f90885d[i11]));
            i11++;
        }
    }
}
