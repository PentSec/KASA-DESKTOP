package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class q0 extends h {
    public q0(String str) {
        super(str);
    }

    private byte[] x() {
        byte[] bArr = this.f84913a;
        if (bArr[bArr.length - 1] != 90) {
            return bArr;
        }
        if (!t()) {
            byte[] bArr2 = this.f84913a;
            byte[] bArr3 = new byte[bArr2.length + 4];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
            System.arraycopy(org.bouncycastle.util.i.e("0000Z"), 0, bArr3, this.f84913a.length - 1, 5);
            return bArr3;
        }
        if (!u()) {
            byte[] bArr4 = this.f84913a;
            byte[] bArr5 = new byte[bArr4.length + 2];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
            System.arraycopy(org.bouncycastle.util.i.e("00Z"), 0, bArr5, this.f84913a.length - 1, 3);
            return bArr5;
        }
        if (!s()) {
            return this.f84913a;
        }
        int length = this.f84913a.length - 2;
        while (length > 0 && this.f84913a[length] == 48) {
            length--;
        }
        byte[] bArr6 = this.f84913a;
        if (bArr6[length] == 46) {
            byte[] bArr7 = new byte[length + 1];
            System.arraycopy(bArr6, 0, bArr7, 0, length);
            bArr7[length] = 90;
            return bArr7;
        }
        byte[] bArr8 = new byte[length + 2];
        int i11 = length + 1;
        System.arraycopy(bArr6, 0, bArr8, 0, i11);
        bArr8[i11] = 90;
        return bArr8;
    }

    @Override // org.bouncycastle.asn1.h, org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(24, x());
    }

    @Override // org.bouncycastle.asn1.h, org.bouncycastle.asn1.ASN1Primitive
    int i() {
        int length = x().length;
        return z1.a(length) + 1 + length;
    }

    public q0(byte[] bArr) {
        super(bArr);
    }
}
