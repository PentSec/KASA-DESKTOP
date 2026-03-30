package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BufferedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final OutputStream f2755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f2756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a0.b f2757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2758d;

    public c(@NonNull OutputStream outputStream, @NonNull a0.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i11 = this.f2758d;
        if (i11 > 0) {
            this.f2755a.write(this.f2756b, 0, i11);
            this.f2758d = 0;
        }
    }

    private void b() throws IOException {
        if (this.f2758d == this.f2756b.length) {
            a();
        }
    }

    private void release() {
        byte[] bArr = this.f2756b;
        if (bArr != null) {
            this.f2757c.put(bArr);
            this.f2756b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f2755a.close();
            release();
        } catch (Throwable th2) {
            this.f2755a.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f2755a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        byte[] bArr = this.f2756b;
        int i12 = this.f2758d;
        this.f2758d = i12 + 1;
        bArr[i12] = (byte) i11;
        b();
    }

    @VisibleForTesting
    c(@NonNull OutputStream outputStream, a0.b bVar, int i11) {
        this.f2755a = outputStream;
        this.f2757c = bVar;
        this.f2756b = (byte[]) bVar.c(i11, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        do {
            int i14 = i12 - i13;
            int i15 = i11 + i13;
            int i16 = this.f2758d;
            if (i16 == 0 && i14 >= this.f2756b.length) {
                this.f2755a.write(bArr, i15, i14);
                return;
            }
            int iMin = Math.min(i14, this.f2756b.length - i16);
            System.arraycopy(bArr, i15, this.f2756b, this.f2758d, iMin);
            this.f2758d += iMin;
            i13 += iMin;
            b();
        } while (i13 < i12);
    }
}
