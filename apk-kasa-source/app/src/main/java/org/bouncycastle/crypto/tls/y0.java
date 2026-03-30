package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
class y0 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f85241a = new byte[1];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d1 f85242b;

    y0(d1 d1Var) {
        this.f85242b = d1Var;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f85242b.g();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f85242b.m();
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        byte[] bArr = this.f85241a;
        bArr[0] = (byte) i11;
        write(bArr, 0, 1);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f85242b.U(bArr, i11, i12);
    }
}
