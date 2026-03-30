package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ExifOrientationStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f2762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2764e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f2765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2766b;

    static {
        byte[] bArr = {-1, -31, 0, BinaryMemcacheOpcodes.TOUCH, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, BinaryMemcacheOpcodes.ADDQ, 0, 2, 0, 0, 0, 1, 0};
        f2762c = bArr;
        int length = bArr.length;
        f2763d = length;
        f2764e = length + 2;
    }

    public g(InputStream inputStream, int i11) {
        super(inputStream);
        if (i11 >= -1 && i11 <= 8) {
            this.f2765a = (byte) i11;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i11;
        int i12 = this.f2766b;
        int i13 = (i12 < 2 || i12 > (i11 = f2764e)) ? super.read() : i12 == i11 ? this.f2765a : f2762c[i12 - 2] & 255;
        if (i13 != -1) {
            this.f2766b++;
        }
        return i13;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        long jSkip = super.skip(j11);
        if (jSkip > 0) {
            this.f2766b = (int) (((long) this.f2766b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        int i14 = this.f2766b;
        int i15 = f2764e;
        if (i14 > i15) {
            i13 = super.read(bArr, i11, i12);
        } else if (i14 == i15) {
            bArr[i11] = this.f2765a;
            i13 = 1;
        } else if (i14 < 2) {
            i13 = super.read(bArr, i11, 2 - i14);
        } else {
            int iMin = Math.min(i15 - i14, i12);
            System.arraycopy(f2762c, this.f2766b - 2, bArr, i11, iMin);
            i13 = iMin;
        }
        if (i13 > 0) {
            this.f2766b += i13;
        }
        return i13;
    }
}
