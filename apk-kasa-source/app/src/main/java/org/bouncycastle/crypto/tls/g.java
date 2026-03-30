package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f85130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f85132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f85133d;

    public g(int i11) {
        this.f85131b = 0;
        this.f85132c = 0;
        this.f85133d = false;
        this.f85130a = i11 == 0 ? i1.f85145a : new byte[i11];
    }

    public static int d(int i11) {
        int i12 = i11 | (i11 >> 1);
        int i13 = i12 | (i12 >> 2);
        int i14 = i13 | (i13 >> 4);
        int i15 = i14 | (i14 >> 8);
        return (i15 | (i15 >> 16)) + 1;
    }

    public void a(byte[] bArr, int i11, int i12) {
        if (this.f85133d) {
            throw new IllegalStateException("Cannot add data to read-only buffer");
        }
        int i13 = this.f85131b;
        int i14 = this.f85132c;
        if (i13 + i14 + i12 > this.f85130a.length) {
            int iD = d(i14 + i12);
            byte[] bArr2 = this.f85130a;
            if (iD > bArr2.length) {
                byte[] bArr3 = new byte[iD];
                System.arraycopy(bArr2, this.f85131b, bArr3, 0, this.f85132c);
                this.f85130a = bArr3;
            } else {
                System.arraycopy(bArr2, this.f85131b, bArr2, 0, this.f85132c);
            }
            this.f85131b = 0;
        }
        System.arraycopy(bArr, i11, this.f85130a, this.f85131b + this.f85132c, i12);
        this.f85132c += i12;
    }

    public int b() {
        return this.f85132c;
    }

    public void c(OutputStream outputStream, int i11) throws IOException {
        if (i11 <= this.f85132c) {
            outputStream.write(this.f85130a, this.f85131b, i11);
            return;
        }
        throw new IllegalStateException("Cannot copy " + i11 + " bytes, only got " + this.f85132c);
    }

    public void e(byte[] bArr, int i11, int i12, int i13) {
        if (bArr.length - i11 >= i12) {
            if (this.f85132c - i13 < i12) {
                throw new IllegalStateException("Not enough data to read");
            }
            System.arraycopy(this.f85130a, this.f85131b + i13, bArr, i11, i12);
        } else {
            throw new IllegalArgumentException("Buffer size of " + bArr.length + " is too small for a read of " + i12 + " bytes");
        }
    }

    public ByteArrayInputStream f(int i11) {
        int i12 = this.f85132c;
        if (i11 <= i12) {
            int i13 = this.f85131b;
            this.f85132c = i12 - i11;
            this.f85131b = i13 + i11;
            return new ByteArrayInputStream(this.f85130a, i13, i11);
        }
        throw new IllegalStateException("Cannot read " + i11 + " bytes, only got " + this.f85132c);
    }

    public void g(int i11) {
        int i12 = this.f85132c;
        if (i11 <= i12) {
            this.f85132c = i12 - i11;
            this.f85131b += i11;
            return;
        }
        throw new IllegalStateException("Cannot remove " + i11 + " bytes, only got " + this.f85132c);
    }

    public void h(byte[] bArr, int i11, int i12, int i13) {
        e(bArr, i11, i12, i13);
        g(i13 + i12);
    }

    public byte[] i(int i11, int i12) {
        byte[] bArr = new byte[i11];
        h(bArr, 0, i11, i12);
        return bArr;
    }

    public void j() {
        int i11 = this.f85132c;
        if (i11 == 0) {
            this.f85130a = i1.f85145a;
        } else {
            int iD = d(i11);
            byte[] bArr = this.f85130a;
            if (iD >= bArr.length) {
                return;
            }
            byte[] bArr2 = new byte[iD];
            System.arraycopy(bArr, this.f85131b, bArr2, 0, this.f85132c);
            this.f85130a = bArr2;
        }
        this.f85131b = 0;
    }

    public g(byte[] bArr, int i11, int i12) {
        this.f85130a = bArr;
        this.f85131b = i11;
        this.f85132c = i12;
        this.f85133d = true;
    }
}
