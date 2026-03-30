package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
class s1 extends x1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f84953e = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f84954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f84955d;

    s1(InputStream inputStream, int i11) {
        super(inputStream, i11);
        if (i11 < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this.f84954c = i11;
        this.f84955d = i11;
        if (i11 == 0) {
            b(true);
        }
    }

    @Override // org.bouncycastle.asn1.x1
    int a() {
        return this.f84955d;
    }

    byte[] c() throws IOException {
        int i11 = this.f84955d;
        if (i11 == 0) {
            return f84953e;
        }
        byte[] bArr = new byte[i11];
        int iC = i11 - hk0.b.c(this.f84975a, bArr);
        this.f84955d = iC;
        if (iC == 0) {
            b(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this.f84954c + " object truncated by " + this.f84955d);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f84955d == 0) {
            return -1;
        }
        int i11 = this.f84975a.read();
        if (i11 >= 0) {
            int i12 = this.f84955d - 1;
            this.f84955d = i12;
            if (i12 == 0) {
                b(true);
            }
            return i11;
        }
        throw new EOFException("DEF length " + this.f84954c + " object truncated by " + this.f84955d);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f84955d;
        if (i13 == 0) {
            return -1;
        }
        int i14 = this.f84975a.read(bArr, i11, Math.min(i12, i13));
        if (i14 >= 0) {
            int i15 = this.f84955d - i14;
            this.f84955d = i15;
            if (i15 == 0) {
                b(true);
            }
            return i14;
        }
        throw new EOFException("DEF length " + this.f84954c + " object truncated by " + this.f84955d);
    }
}
