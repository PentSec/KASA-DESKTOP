package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class l1 extends b {
    public l1(byte[] bArr, int i11) {
        super(bArr, i11);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        byte[] bArr = this.f84862a;
        int length = bArr.length + 1;
        byte[] bArr2 = new byte[length];
        bArr2[0] = (byte) r();
        System.arraycopy(bArr, 0, bArr2, 1, length - 1);
        pVar.g(3, bArr2);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84862a.length + 1) + 1 + this.f84862a.length + 1;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }
}
