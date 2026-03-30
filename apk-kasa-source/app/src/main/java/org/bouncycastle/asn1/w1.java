package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
class w1 extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f84973b;

    w1(byte[] bArr) throws IOException {
        this.f84973b = bArr;
    }

    private void t() {
        v1 v1Var = new v1(this.f84973b);
        while (v1Var.hasMoreElements()) {
            this.f84944a.addElement(v1Var.nextElement());
        }
        this.f84973b = null;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        byte[] bArr = this.f84973b;
        if (bArr != null) {
            pVar.g(48, bArr);
        } else {
            super.m().h(pVar);
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        byte[] bArr = this.f84973b;
        return bArr != null ? z1.a(bArr.length) + 1 + this.f84973b.length : super.m().i();
    }

    @Override // org.bouncycastle.asn1.q, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive l() {
        if (this.f84973b != null) {
            t();
        }
        return super.l();
    }

    @Override // org.bouncycastle.asn1.q, org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive m() {
        if (this.f84973b != null) {
            t();
        }
        return super.m();
    }

    @Override // org.bouncycastle.asn1.q
    public synchronized ASN1Encodable q(int i11) {
        if (this.f84973b != null) {
            t();
        }
        return super.q(i11);
    }

    @Override // org.bouncycastle.asn1.q
    public synchronized Enumeration r() {
        byte[] bArr = this.f84973b;
        if (bArr == null) {
            return super.r();
        }
        return new v1(bArr);
    }

    @Override // org.bouncycastle.asn1.q
    public synchronized int size() {
        if (this.f84973b != null) {
            t();
        }
        return super.size();
    }
}
