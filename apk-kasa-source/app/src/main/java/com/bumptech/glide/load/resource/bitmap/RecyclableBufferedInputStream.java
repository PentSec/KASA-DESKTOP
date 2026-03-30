package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f2992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0.b f2997f;

    static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        InvalidMarkException(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull a0.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i11 = this.f2995d;
        if (i11 != -1) {
            int i12 = this.f2996e - i11;
            int i13 = this.f2994c;
            if (i12 < i13) {
                if (i11 == 0 && i13 > bArr.length && this.f2993b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i13) {
                        i13 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f2997f.c(i13, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f2992a = bArr2;
                    this.f2997f.put(bArr);
                    bArr = bArr2;
                } else if (i11 > 0) {
                    System.arraycopy(bArr, i11, bArr, 0, bArr.length - i11);
                }
                int i14 = this.f2996e - this.f2995d;
                this.f2996e = i14;
                this.f2995d = 0;
                this.f2993b = 0;
                int i15 = inputStream.read(bArr, i14, bArr.length - i14);
                int i16 = this.f2996e;
                if (i15 > 0) {
                    i16 += i15;
                }
                this.f2993b = i16;
                return i15;
            }
        }
        int i17 = inputStream.read(bArr);
        if (i17 > 0) {
            this.f2995d = -1;
            this.f2996e = 0;
            this.f2993b = i17;
        }
        return i17;
    }

    private static IOException c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f2992a == null || inputStream == null) {
            throw c();
        }
        return (this.f2993b - this.f2996e) + inputStream.available();
    }

    public synchronized void b() {
        this.f2994c = this.f2992a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f2992a != null) {
            this.f2997f.put(this.f2992a);
            this.f2992a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i11) {
        this.f2994c = Math.max(this.f2994c, i11);
        this.f2995d = this.f2996e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f2992a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw c();
        }
        if (this.f2996e >= this.f2993b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f2992a && (bArr = this.f2992a) == null) {
            throw c();
        }
        int i11 = this.f2993b;
        int i12 = this.f2996e;
        if (i11 - i12 <= 0) {
            return -1;
        }
        this.f2996e = i12 + 1;
        return bArr[i12] & 255;
    }

    public synchronized void release() {
        if (this.f2992a != null) {
            this.f2997f.put(this.f2992a);
            this.f2992a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f2992a == null) {
            throw new IOException("Stream is closed");
        }
        int i11 = this.f2995d;
        if (-1 == i11) {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f2996e + " markLimit: " + this.f2994c);
        }
        this.f2996e = i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j11) throws IOException {
        if (j11 < 1) {
            return 0L;
        }
        byte[] bArr = this.f2992a;
        if (bArr == null) {
            throw c();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw c();
        }
        int i11 = this.f2993b;
        int i12 = this.f2996e;
        if (i11 - i12 >= j11) {
            this.f2996e = (int) (((long) i12) + j11);
            return j11;
        }
        long j12 = ((long) i11) - ((long) i12);
        this.f2996e = i11;
        if (this.f2995d == -1 || j11 > this.f2994c) {
            long jSkip = inputStream.skip(j11 - j12);
            if (jSkip > 0) {
                this.f2995d = -1;
            }
            return j12 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j12;
        }
        int i13 = this.f2993b;
        int i14 = this.f2996e;
        if (i13 - i14 >= j11 - j12) {
            this.f2996e = (int) ((((long) i14) + j11) - j12);
            return j11;
        }
        long j13 = (j12 + ((long) i13)) - ((long) i14);
        this.f2996e = i13;
        return j13;
    }

    @VisibleForTesting
    RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull a0.b bVar, int i11) {
        super(inputStream);
        this.f2995d = -1;
        this.f2997f = bVar;
        this.f2992a = (byte[]) bVar.c(i11, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        int i14;
        byte[] bArr2 = this.f2992a;
        if (bArr2 == null) {
            throw c();
        }
        if (i12 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i15 = this.f2996e;
            int i16 = this.f2993b;
            if (i15 < i16) {
                int i17 = i16 - i15 >= i12 ? i12 : i16 - i15;
                System.arraycopy(bArr2, i15, bArr, i11, i17);
                this.f2996e += i17;
                if (i17 == i12 || inputStream.available() == 0) {
                    return i17;
                }
                i11 += i17;
                i13 = i12 - i17;
            } else {
                i13 = i12;
            }
            while (true) {
                if (this.f2995d == -1 && i13 >= bArr2.length) {
                    i14 = inputStream.read(bArr, i11, i13);
                    if (i14 == -1) {
                        return i13 != i12 ? i12 - i13 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i13 != i12 ? i12 - i13 : -1;
                    }
                    if (bArr2 != this.f2992a && (bArr2 = this.f2992a) == null) {
                        throw c();
                    }
                    int i18 = this.f2993b;
                    int i19 = this.f2996e;
                    i14 = i18 - i19 >= i13 ? i13 : i18 - i19;
                    System.arraycopy(bArr2, i19, bArr, i11, i14);
                    this.f2996e += i14;
                }
                i13 -= i14;
                if (i13 == 0) {
                    return i12;
                }
                if (inputStream.available() == 0) {
                    return i12 - i13;
                }
                i11 += i14;
            }
        } else {
            throw c();
        }
    }
}
