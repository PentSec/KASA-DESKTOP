package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
class t0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f85189a = new byte[1];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d1 f85190b;

    t0(d1 d1Var) {
        this.f85190b = d1Var;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f85190b.a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f85190b.g();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f85189a) < 0) {
            return -1;
        }
        return this.f85189a[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        return this.f85190b.L(bArr, i11, i12);
    }
}
