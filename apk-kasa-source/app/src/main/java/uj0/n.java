package uj0;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class n extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f90918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f90919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f90920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f90921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f90922f;

    public n(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f90917a = i11;
        this.f90918b = org.bouncycastle.util.a.g(bArr);
        this.f90919c = org.bouncycastle.util.a.g(bArr2);
        this.f90920d = org.bouncycastle.util.a.g(bArr3);
        this.f90921e = org.bouncycastle.util.a.g(bArr4);
        this.f90922f = org.bouncycastle.util.a.g(bArr5);
    }

    public static n h(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.j(0L));
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        eVar2.a(new org.bouncycastle.asn1.j(this.f90917a));
        eVar2.a(new v0(this.f90918b));
        eVar2.a(new v0(this.f90919c));
        eVar2.a(new v0(this.f90920d));
        eVar2.a(new v0(this.f90921e));
        eVar.a(new z0(eVar2));
        eVar.a(new e1(true, 0, new v0(this.f90922f)));
        return new z0(eVar);
    }

    public byte[] g() {
        return org.bouncycastle.util.a.g(this.f90922f);
    }

    public int getIndex() {
        return this.f90917a;
    }

    public byte[] i() {
        return org.bouncycastle.util.a.g(this.f90920d);
    }

    public byte[] j() {
        return org.bouncycastle.util.a.g(this.f90921e);
    }

    public byte[] k() {
        return org.bouncycastle.util.a.g(this.f90919c);
    }

    public byte[] l() {
        return org.bouncycastle.util.a.g(this.f90918b);
    }

    private n(q qVar) {
        if (!org.bouncycastle.asn1.j.n(qVar.q(0)).q().equals(BigInteger.valueOf(0L))) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        if (qVar.size() != 2 && qVar.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        q qVarN = q.n(qVar.q(1));
        this.f90917a = org.bouncycastle.asn1.j.n(qVarN.q(0)).q().intValue();
        this.f90918b = org.bouncycastle.util.a.g(org.bouncycastle.asn1.n.n(qVarN.q(1)).p());
        this.f90919c = org.bouncycastle.util.a.g(org.bouncycastle.asn1.n.n(qVarN.q(2)).p());
        this.f90920d = org.bouncycastle.util.a.g(org.bouncycastle.asn1.n.n(qVarN.q(3)).p());
        this.f90921e = org.bouncycastle.util.a.g(org.bouncycastle.asn1.n.n(qVarN.q(4)).p());
        if (qVar.size() == 3) {
            this.f90922f = org.bouncycastle.util.a.g(org.bouncycastle.asn1.n.o(w.n(qVar.q(2)), true).p());
        } else {
            this.f90922f = null;
        }
    }
}
