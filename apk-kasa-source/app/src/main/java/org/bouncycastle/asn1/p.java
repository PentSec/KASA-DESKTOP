package org.bouncycastle.asn1;

import androidx.databinding.library.baseAdapters.BR;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f84939a;

    private class a extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f84940b;

        public a(OutputStream outputStream) {
            super(outputStream);
            this.f84940b = true;
        }

        @Override // org.bouncycastle.asn1.p
        public void c(int i11) throws IOException {
            if (this.f84940b) {
                this.f84940b = false;
            } else {
                super.c(i11);
            }
        }
    }

    public p(OutputStream outputStream) {
        this.f84939a = outputStream;
    }

    p a() {
        return new x0(this.f84939a);
    }

    p b() {
        return new n1(this.f84939a);
    }

    void c(int i11) throws IOException {
        this.f84939a.write(i11);
    }

    void d(byte[] bArr) throws IOException {
        this.f84939a.write(bArr);
    }

    void e(byte[] bArr, int i11, int i12) throws IOException {
        this.f84939a.write(bArr, i11, i12);
    }

    void f(int i11, int i12, byte[] bArr) throws IOException {
        k(i11, i12);
        i(bArr.length);
        d(bArr);
    }

    void g(int i11, byte[] bArr) throws IOException {
        c(i11);
        i(bArr.length);
        d(bArr);
    }

    void h(ASN1Primitive aSN1Primitive) throws IOException {
        if (aSN1Primitive == null) {
            throw new IOException("null object detected");
        }
        aSN1Primitive.h(new a(this.f84939a));
    }

    void i(int i11) throws IOException {
        if (i11 <= 127) {
            c((byte) i11);
            return;
        }
        int i12 = i11;
        int i13 = 1;
        while (true) {
            i12 >>>= 8;
            if (i12 == 0) {
                break;
            } else {
                i13++;
            }
        }
        c((byte) (i13 | 128));
        for (int i14 = (i13 - 1) * 8; i14 >= 0; i14 -= 8) {
            c((byte) (i11 >> i14));
        }
    }

    public void j(ASN1Encodable aSN1Encodable) throws IOException {
        if (aSN1Encodable == null) {
            throw new IOException("null object detected");
        }
        aSN1Encodable.c().h(this);
    }

    void k(int i11, int i12) throws IOException {
        if (i12 < 31) {
            c(i11 | i12);
            return;
        }
        c(i11 | 31);
        if (i12 < 128) {
            c(i12);
            return;
        }
        byte[] bArr = new byte[5];
        int i13 = 4;
        bArr[4] = (byte) (i12 & BR.liveTagVisible);
        do {
            i12 >>= 7;
            i13--;
            bArr[i13] = (byte) ((i12 & BR.liveTagVisible) | 128);
        } while (i12 > 127);
        e(bArr, i13, 5 - i13);
    }
}
