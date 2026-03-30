package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class l extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f90910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f90911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f90912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f90913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f90914f;

    public l(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f90909a = i11;
        this.f90910b = org.bouncycastle.util.a.g(bArr);
        this.f90911c = org.bouncycastle.util.a.g(bArr2);
        this.f90912d = org.bouncycastle.util.a.g(bArr3);
        this.f90913e = org.bouncycastle.util.a.g(bArr4);
        this.f90914f = org.bouncycastle.util.a.g(bArr5);
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(0L));
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        eVar2.a(new org.bouncycastle.asn1.j(this.f90909a));
        eVar2.a(new v0(this.f90910b));
        eVar2.a(new v0(this.f90911c));
        eVar2.a(new v0(this.f90912d));
        eVar2.a(new v0(this.f90913e));
        eVar.a(new z0(eVar2));
        eVar.a(new e1(true, 0, new v0(this.f90914f)));
        return new z0(eVar);
    }
}
