package com.google.android.exoplayer2.util;

import androidx.core.view.MotionEventCompat;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: ParsableBitArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f6584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6587d;

    public c0() {
        this.f6584a = s0.f6674f;
    }

    private void a() {
        int i11;
        int i12 = this.f6585b;
        a.g(i12 >= 0 && (i12 < (i11 = this.f6587d) || (i12 == i11 && this.f6586c == 0)));
    }

    public int b() {
        return ((this.f6587d - this.f6585b) * 8) - this.f6586c;
    }

    public void c() {
        if (this.f6586c == 0) {
            return;
        }
        this.f6586c = 0;
        this.f6585b++;
        a();
    }

    public int d() {
        a.g(this.f6586c == 0);
        return this.f6585b;
    }

    public int e() {
        return (this.f6585b * 8) + this.f6586c;
    }

    public void f(int value, int numBits) {
        if (numBits < 32) {
            value &= (1 << numBits) - 1;
        }
        int iMin = Math.min(8 - this.f6586c, numBits);
        int i11 = this.f6586c;
        int i12 = (8 - i11) - iMin;
        int i13 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i11) | ((1 << i12) - 1);
        byte[] bArr = this.f6584a;
        int i14 = this.f6585b;
        byte b11 = (byte) (i13 & bArr[i14]);
        bArr[i14] = b11;
        int i15 = numBits - iMin;
        bArr[i14] = (byte) (b11 | ((value >>> i15) << i12));
        int i16 = i14 + 1;
        while (i15 > 8) {
            this.f6584a[i16] = (byte) (value >>> (i15 - 8));
            i15 -= 8;
            i16++;
        }
        int i17 = 8 - i15;
        byte[] bArr2 = this.f6584a;
        byte b12 = (byte) (bArr2[i16] & ((1 << i17) - 1));
        bArr2[i16] = b12;
        bArr2[i16] = (byte) (((value & ((1 << i15) - 1)) << i17) | b12);
        r(numBits);
        a();
    }

    public boolean g() {
        boolean z11 = (this.f6584a[this.f6585b] & (128 >> this.f6586c)) != 0;
        q();
        return z11;
    }

    public int h(int numBits) {
        int i11;
        if (numBits == 0) {
            return 0;
        }
        this.f6586c += numBits;
        int i12 = 0;
        while (true) {
            i11 = this.f6586c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f6586c = i13;
            byte[] bArr = this.f6584a;
            int i14 = this.f6585b;
            this.f6585b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f6584a;
        int i15 = this.f6585b;
        int i16 = ((-1) >>> (32 - numBits)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f6586c = 0;
            this.f6585b = i15 + 1;
        }
        a();
        return i16;
    }

    public void i(byte[] buffer, int offset, int numBits) {
        int i11 = (numBits >> 3) + offset;
        while (offset < i11) {
            byte[] bArr = this.f6584a;
            int i12 = this.f6585b;
            int i13 = i12 + 1;
            this.f6585b = i13;
            byte b11 = bArr[i12];
            int i14 = this.f6586c;
            byte b12 = (byte) (b11 << i14);
            buffer[offset] = b12;
            buffer[offset] = (byte) (((255 & bArr[i13]) >> (8 - i14)) | b12);
            offset++;
        }
        int i15 = numBits & 7;
        if (i15 == 0) {
            return;
        }
        byte b13 = (byte) (buffer[i11] & (255 >> i15));
        buffer[i11] = b13;
        int i16 = this.f6586c;
        if (i16 + i15 > 8) {
            byte[] bArr2 = this.f6584a;
            int i17 = this.f6585b;
            this.f6585b = i17 + 1;
            buffer[i11] = (byte) (b13 | ((bArr2[i17] & 255) << i16));
            this.f6586c = i16 - 8;
        }
        int i18 = this.f6586c + i15;
        this.f6586c = i18;
        byte[] bArr3 = this.f6584a;
        int i19 = this.f6585b;
        buffer[i11] = (byte) (((byte) (((255 & bArr3[i19]) >> (8 - i18)) << (8 - i15))) | buffer[i11]);
        if (i18 == 8) {
            this.f6586c = 0;
            this.f6585b = i19 + 1;
        }
        a();
    }

    public long j(int numBits) {
        return numBits <= 32 ? s0.Q0(h(numBits)) : s0.P0(h(numBits - 32), h(32));
    }

    public void k(byte[] buffer, int offset, int length) {
        a.g(this.f6586c == 0);
        System.arraycopy(this.f6584a, this.f6585b, buffer, offset, length);
        this.f6585b += length;
        a();
    }

    public String l(int length, Charset charset) {
        byte[] bArr = new byte[length];
        k(bArr, 0, length);
        return new String(bArr, charset);
    }

    public void m(d0 parsableByteArray) {
        o(parsableByteArray.d(), parsableByteArray.f());
        p(parsableByteArray.e() * 8);
    }

    public void n(byte[] data) {
        o(data, data.length);
    }

    public void o(byte[] data, int limit) {
        this.f6584a = data;
        this.f6585b = 0;
        this.f6586c = 0;
        this.f6587d = limit;
    }

    public void p(int position) {
        int i11 = position / 8;
        this.f6585b = i11;
        this.f6586c = position - (i11 * 8);
        a();
    }

    public void q() {
        int i11 = this.f6586c + 1;
        this.f6586c = i11;
        if (i11 == 8) {
            this.f6586c = 0;
            this.f6585b++;
        }
        a();
    }

    public void r(int numBits) {
        int i11 = numBits / 8;
        int i12 = this.f6585b + i11;
        this.f6585b = i12;
        int i13 = this.f6586c + (numBits - (i11 * 8));
        this.f6586c = i13;
        if (i13 > 7) {
            this.f6585b = i12 + 1;
            this.f6586c = i13 - 8;
        }
        a();
    }

    public void s(int length) {
        a.g(this.f6586c == 0);
        this.f6585b += length;
        a();
    }

    public c0(byte[] data) {
        this(data, data.length);
    }

    public c0(byte[] data, int limit) {
        this.f6584a = data;
        this.f6587d = limit;
    }
}
