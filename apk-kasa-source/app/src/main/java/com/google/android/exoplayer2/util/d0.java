package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: ParsableByteArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f6590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6592c;

    public d0() {
        this.f6590a = s0.f6674f;
    }

    public String A(int length) {
        return B(length, com.google.common.base.c.f7131c);
    }

    public String B(int length, Charset charset) {
        String str = new String(this.f6590a, this.f6591b, length, charset);
        this.f6591b += length;
        return str;
    }

    public int C() {
        return (D() << 21) | (D() << 14) | (D() << 7) | D();
    }

    public int D() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        this.f6591b = i11 + 1;
        return bArr[i11] & 255;
    }

    public int E() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = (bArr[i12] & 255) | ((bArr[i11] & 255) << 8);
        this.f6591b = i12 + 1 + 2;
        return i13;
    }

    public long F() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        long j11 = (((long) bArr[i11]) & 255) << 24;
        int i13 = i12 + 1;
        int i14 = i13 + 1;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16) | ((((long) bArr[i13]) & 255) << 8);
        this.f6591b = i14 + 1;
        return j12 | (((long) bArr[i14]) & 255);
    }

    public int G() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        int i14 = ((bArr[i11] & 255) << 16) | ((bArr[i12] & 255) << 8);
        this.f6591b = i13 + 1;
        return (bArr[i13] & 255) | i14;
    }

    public int H() {
        int iN = n();
        if (iN >= 0) {
            return iN;
        }
        StringBuilder sb2 = new StringBuilder(29);
        sb2.append("Top bit not zero: ");
        sb2.append(iN);
        throw new IllegalStateException(sb2.toString());
    }

    public long I() {
        long jW = w();
        if (jW >= 0) {
            return jW;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Top bit not zero: ");
        sb2.append(jW);
        throw new IllegalStateException(sb2.toString());
    }

    public int J() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = (bArr[i11] & 255) << 8;
        this.f6591b = i12 + 1;
        return (bArr[i12] & 255) | i13;
    }

    public long K() {
        int i11;
        int i12;
        long j11 = this.f6590a[this.f6591b];
        int i13 = 7;
        while (true) {
            if (i13 < 0) {
                break;
            }
            int i14 = 1 << i13;
            if ((((long) i14) & j11) != 0) {
                i13--;
            } else if (i13 < 6) {
                j11 &= (long) (i14 - 1);
                i12 = 7 - i13;
            } else if (i13 == 7) {
                i12 = 1;
            }
        }
        i12 = 0;
        if (i12 == 0) {
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("Invalid UTF-8 sequence first byte: ");
            sb2.append(j11);
            throw new NumberFormatException(sb2.toString());
        }
        for (i11 = 1; i11 < i12; i11++) {
            byte b11 = this.f6590a[this.f6591b + i11];
            if ((b11 & 192) != 128) {
                StringBuilder sb3 = new StringBuilder(62);
                sb3.append("Invalid UTF-8 sequence continuation byte: ");
                sb3.append(j11);
                throw new NumberFormatException(sb3.toString());
            }
            j11 = (j11 << 6) | ((long) (b11 & 63));
        }
        this.f6591b += i12;
        return j11;
    }

    public void L(int limit) {
        N(b() < limit ? new byte[limit] : this.f6590a, limit);
    }

    public void M(byte[] data) {
        N(data, data.length);
    }

    public void N(byte[] data, int limit) {
        this.f6590a = data;
        this.f6592c = limit;
        this.f6591b = 0;
    }

    public void O(int limit) {
        a.a(limit >= 0 && limit <= this.f6590a.length);
        this.f6592c = limit;
    }

    public void P(int position) {
        a.a(position >= 0 && position <= this.f6592c);
        this.f6591b = position;
    }

    public void Q(int bytes) {
        P(this.f6591b + bytes);
    }

    public int a() {
        return this.f6592c - this.f6591b;
    }

    public int b() {
        return this.f6590a.length;
    }

    public void c(int requiredCapacity) {
        if (requiredCapacity > b()) {
            this.f6590a = Arrays.copyOf(this.f6590a, requiredCapacity);
        }
    }

    public byte[] d() {
        return this.f6590a;
    }

    public int e() {
        return this.f6591b;
    }

    public int f() {
        return this.f6592c;
    }

    public char g() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        return (char) ((bArr[i11 + 1] & 255) | ((bArr[i11] & 255) << 8));
    }

    public int h() {
        return this.f6590a[this.f6591b] & 255;
    }

    public void i(c0 bitArray, int length) {
        j(bitArray.f6584a, 0, length);
        bitArray.p(0);
    }

    public void j(byte[] buffer, int offset, int length) {
        System.arraycopy(this.f6590a, this.f6591b, buffer, offset, length);
        this.f6591b += length;
    }

    @Nullable
    public String k(char delimiter) {
        if (a() == 0) {
            return null;
        }
        int i11 = this.f6591b;
        while (i11 < this.f6592c && this.f6590a[i11] != delimiter) {
            i11++;
        }
        byte[] bArr = this.f6590a;
        int i12 = this.f6591b;
        String strD = s0.D(bArr, i12, i11 - i12);
        this.f6591b = i11;
        if (i11 < this.f6592c) {
            this.f6591b = i11 + 1;
        }
        return strD;
    }

    public double l() {
        return Double.longBitsToDouble(w());
    }

    public float m() {
        return Float.intBitsToFloat(n());
    }

    public int n() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        int i14 = ((bArr[i11] & 255) << 24) | ((bArr[i12] & 255) << 16);
        int i15 = i13 + 1;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f6591b = i15 + 1;
        return (bArr[i15] & 255) | i16;
    }

    public int o() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        int i14 = (((bArr[i11] & 255) << 24) >> 8) | ((bArr[i12] & 255) << 8);
        this.f6591b = i13 + 1;
        return (bArr[i13] & 255) | i14;
    }

    @Nullable
    public String p() {
        if (a() == 0) {
            return null;
        }
        int i11 = this.f6591b;
        while (i11 < this.f6592c && !s0.n0(this.f6590a[i11])) {
            i11++;
        }
        int i12 = this.f6591b;
        if (i11 - i12 >= 3) {
            byte[] bArr = this.f6590a;
            if (bArr[i12] == -17 && bArr[i12 + 1] == -69 && bArr[i12 + 2] == -65) {
                this.f6591b = i12 + 3;
            }
        }
        byte[] bArr2 = this.f6590a;
        int i13 = this.f6591b;
        String strD = s0.D(bArr2, i13, i11 - i13);
        this.f6591b = i11;
        int i14 = this.f6592c;
        if (i11 == i14) {
            return strD;
        }
        byte[] bArr3 = this.f6590a;
        if (bArr3[i11] == 13) {
            int i15 = i11 + 1;
            this.f6591b = i15;
            if (i15 == i14) {
                return strD;
            }
        }
        int i16 = this.f6591b;
        if (bArr3[i16] == 10) {
            this.f6591b = i16 + 1;
        }
        return strD;
    }

    public int q() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        int i14 = (bArr[i11] & 255) | ((bArr[i12] & 255) << 8);
        int i15 = i13 + 1;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f6591b = i15 + 1;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    public long r() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        long j11 = ((long) bArr[i11]) & 255;
        int i13 = i12 + 1;
        int i14 = i13 + 1;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8) | ((((long) bArr[i13]) & 255) << 16);
        int i15 = i14 + 1;
        long j13 = j12 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i15 + 1;
        long j14 = j13 | ((((long) bArr[i15]) & 255) << 32);
        int i17 = i16 + 1;
        long j15 = j14 | ((((long) bArr[i16]) & 255) << 40);
        int i18 = i17 + 1;
        long j16 = j15 | ((((long) bArr[i17]) & 255) << 48);
        this.f6591b = i18 + 1;
        return j16 | ((((long) bArr[i18]) & 255) << 56);
    }

    public short s() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = bArr[i11] & 255;
        this.f6591b = i12 + 1;
        return (short) (((bArr[i12] & 255) << 8) | i13);
    }

    public long t() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        long j11 = ((long) bArr[i11]) & 255;
        int i13 = i12 + 1;
        int i14 = i13 + 1;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8) | ((((long) bArr[i13]) & 255) << 16);
        this.f6591b = i14 + 1;
        return j12 | ((((long) bArr[i14]) & 255) << 24);
    }

    public int u() {
        int iQ = q();
        if (iQ >= 0) {
            return iQ;
        }
        StringBuilder sb2 = new StringBuilder(29);
        sb2.append("Top bit not zero: ");
        sb2.append(iQ);
        throw new IllegalStateException(sb2.toString());
    }

    public int v() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = bArr[i11] & 255;
        this.f6591b = i12 + 1;
        return ((bArr[i12] & 255) << 8) | i13;
    }

    public long w() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        long j11 = (((long) bArr[i11]) & 255) << 56;
        int i13 = i12 + 1;
        int i14 = i13 + 1;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 48) | ((((long) bArr[i13]) & 255) << 40);
        int i15 = i14 + 1;
        long j13 = j12 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i15 + 1;
        long j14 = j13 | ((((long) bArr[i15]) & 255) << 24);
        int i17 = i16 + 1;
        long j15 = j14 | ((((long) bArr[i16]) & 255) << 16);
        int i18 = i17 + 1;
        long j16 = j15 | ((((long) bArr[i17]) & 255) << 8);
        this.f6591b = i18 + 1;
        return j16 | (((long) bArr[i18]) & 255);
    }

    @Nullable
    public String x() {
        return k((char) 0);
    }

    public String y(int length) {
        if (length == 0) {
            return "";
        }
        int i11 = this.f6591b;
        int i12 = (i11 + length) - 1;
        String strD = s0.D(this.f6590a, i11, (i12 >= this.f6592c || this.f6590a[i12] != 0) ? length : length - 1);
        this.f6591b += length;
        return strD;
    }

    public short z() {
        byte[] bArr = this.f6590a;
        int i11 = this.f6591b;
        int i12 = i11 + 1;
        int i13 = (bArr[i11] & 255) << 8;
        this.f6591b = i12 + 1;
        return (short) ((bArr[i12] & 255) | i13);
    }

    public d0(int limit) {
        this.f6590a = new byte[limit];
        this.f6592c = limit;
    }

    public d0(byte[] data) {
        this.f6590a = data;
        this.f6592c = data.length;
    }

    public d0(byte[] data, int limit) {
        this.f6590a = data;
        this.f6592c = limit;
    }
}
