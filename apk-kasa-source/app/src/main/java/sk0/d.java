package sk0;

import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f89116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f89117b;

    public d() {
        this.f89116a = new byte[64];
    }

    private void b(int i11) {
        byte[] bArr = this.f89116a;
        int length = bArr.length * 2;
        int i12 = this.f89117b;
        int i13 = i11 + i12;
        if (length <= i13) {
            length = i13;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i12);
        this.f89116a = bArr2;
    }

    d a(int i11, int i12) {
        int i13 = this.f89117b;
        if (i13 + 2 > this.f89116a.length) {
            b(2);
        }
        byte[] bArr = this.f89116a;
        int i14 = i13 + 1;
        bArr[i13] = (byte) i11;
        bArr[i14] = (byte) i12;
        this.f89117b = i14 + 1;
        return this;
    }

    d c(int i11, int i12) {
        int i13 = this.f89117b;
        if (i13 + 3 > this.f89116a.length) {
            b(3);
        }
        byte[] bArr = this.f89116a;
        int i14 = i13 + 1;
        bArr[i13] = (byte) i11;
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i12 >>> 8);
        bArr[i15] = (byte) i12;
        this.f89117b = i15 + 1;
        return this;
    }

    d d(String str, int i11, int i12) {
        int i13;
        int length = str.length();
        int i14 = i11;
        int i15 = i14;
        while (i14 < length) {
            char cCharAt = str.charAt(i14);
            i15 = (cCharAt < 1 || cCharAt > 127) ? cCharAt > 2047 ? i15 + 3 : i15 + 2 : i15 + 1;
            i14++;
        }
        if (i15 > i12) {
            throw new IllegalArgumentException();
        }
        int i16 = this.f89117b;
        int i17 = (i16 - i11) - 2;
        if (i17 >= 0) {
            byte[] bArr = this.f89116a;
            bArr[i17] = (byte) (i15 >>> 8);
            bArr[i17 + 1] = (byte) i15;
        }
        if ((i16 + i15) - i11 > this.f89116a.length) {
            b(i15 - i11);
        }
        int i18 = this.f89117b;
        while (i11 < length) {
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 1 || cCharAt2 > 127) {
                byte[] bArr2 = this.f89116a;
                int i19 = i18 + 1;
                if (cCharAt2 > 2047) {
                    bArr2[i18] = (byte) (((cCharAt2 >> '\f') & 15) | BR.visible);
                    int i21 = i19 + 1;
                    bArr2[i19] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    i13 = i21 + 1;
                    bArr2[i21] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    bArr2[i18] = (byte) (((cCharAt2 >> 6) & 31) | BR.speedTagValue);
                    i18 = i19 + 1;
                    bArr2[i19] = (byte) ((cCharAt2 & '?') | 128);
                    i11++;
                }
            } else {
                i13 = i18 + 1;
                this.f89116a[i18] = (byte) cCharAt2;
            }
            i18 = i13;
            i11++;
        }
        this.f89117b = i18;
        return this;
    }

    public d e(int i11) {
        int i12 = this.f89117b;
        int i13 = i12 + 1;
        if (i13 > this.f89116a.length) {
            b(1);
        }
        this.f89116a[i12] = (byte) i11;
        this.f89117b = i13;
        return this;
    }

    public d f(byte[] bArr, int i11, int i12) {
        if (this.f89117b + i12 > this.f89116a.length) {
            b(i12);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i11, this.f89116a, this.f89117b, i12);
        }
        this.f89117b += i12;
        return this;
    }

    public d g(int i11) {
        int i12 = this.f89117b;
        if (i12 + 4 > this.f89116a.length) {
            b(4);
        }
        byte[] bArr = this.f89116a;
        int i13 = i12 + 1;
        bArr[i12] = (byte) (i11 >>> 24);
        int i14 = i13 + 1;
        bArr[i13] = (byte) (i11 >>> 16);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i11 >>> 8);
        bArr[i15] = (byte) i11;
        this.f89117b = i15 + 1;
        return this;
    }

    public d h(long j11) {
        int i11 = this.f89117b;
        if (i11 + 8 > this.f89116a.length) {
            b(8);
        }
        byte[] bArr = this.f89116a;
        int i12 = (int) (j11 >>> 32);
        int i13 = i11 + 1;
        bArr[i11] = (byte) (i12 >>> 24);
        int i14 = i13 + 1;
        bArr[i13] = (byte) (i12 >>> 16);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i12 >>> 8);
        int i16 = i15 + 1;
        bArr[i15] = (byte) i12;
        int i17 = (int) j11;
        int i18 = i16 + 1;
        bArr[i16] = (byte) (i17 >>> 24);
        int i19 = i18 + 1;
        bArr[i18] = (byte) (i17 >>> 16);
        int i21 = i19 + 1;
        bArr[i19] = (byte) (i17 >>> 8);
        bArr[i21] = (byte) i17;
        this.f89117b = i21 + 1;
        return this;
    }

    public d i(int i11) {
        int i12 = this.f89117b;
        if (i12 + 2 > this.f89116a.length) {
            b(2);
        }
        byte[] bArr = this.f89116a;
        int i13 = i12 + 1;
        bArr[i12] = (byte) (i11 >>> 8);
        bArr[i13] = (byte) i11;
        this.f89117b = i13 + 1;
        return this;
    }

    public d j(String str) {
        int length = str.length();
        if (length > 65535) {
            throw new IllegalArgumentException();
        }
        int i11 = this.f89117b;
        if (i11 + 2 + length > this.f89116a.length) {
            b(length + 2);
        }
        byte[] bArr = this.f89116a;
        int i12 = i11 + 1;
        bArr[i11] = (byte) (length >>> 8);
        int i13 = i12 + 1;
        bArr[i12] = (byte) length;
        int i14 = 0;
        while (i14 < length) {
            char cCharAt = str.charAt(i14);
            if (cCharAt < 1 || cCharAt > 127) {
                this.f89117b = i13;
                return d(str, i14, 65535);
            }
            bArr[i13] = (byte) cCharAt;
            i14++;
            i13++;
        }
        this.f89117b = i13;
        return this;
    }

    public d(int i11) {
        this.f89116a = new byte[i11];
    }
}
