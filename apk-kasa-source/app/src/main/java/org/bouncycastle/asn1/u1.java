package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
class u1 extends x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f84962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f84963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f84964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f84965f;

    u1(InputStream inputStream, int i11) throws IOException {
        super(inputStream, i11);
        this.f84964e = false;
        this.f84965f = true;
        this.f84962c = inputStream.read();
        int i12 = inputStream.read();
        this.f84963d = i12;
        if (i12 < 0) {
            throw new EOFException();
        }
        c();
    }

    private boolean c() {
        if (!this.f84964e && this.f84965f && this.f84962c == 0 && this.f84963d == 0) {
            this.f84964e = true;
            b(true);
        }
        return this.f84964e;
    }

    void d(boolean z11) {
        this.f84965f = z11;
        c();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (c()) {
            return -1;
        }
        int i11 = this.f84975a.read();
        if (i11 < 0) {
            throw new EOFException();
        }
        int i12 = this.f84962c;
        this.f84962c = this.f84963d;
        this.f84963d = i11;
        return i12;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f84965f || i12 < 3) {
            return super.read(bArr, i11, i12);
        }
        if (this.f84964e) {
            return -1;
        }
        int i13 = this.f84975a.read(bArr, i11 + 2, i12 - 2);
        if (i13 < 0) {
            throw new EOFException();
        }
        bArr[i11] = (byte) this.f84962c;
        bArr[i11 + 1] = (byte) this.f84963d;
        this.f84962c = this.f84975a.read();
        int i14 = this.f84975a.read();
        this.f84963d = i14;
        if (i14 >= 0) {
            return i13 + 2;
        }
        throw new EOFException();
    }
}
