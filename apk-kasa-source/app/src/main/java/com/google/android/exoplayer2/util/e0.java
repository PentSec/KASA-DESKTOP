package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: ParsableNalUnitBitArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f6597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6600d;

    public e0(byte[] data, int offset, int limit) {
        i(data, offset, limit);
    }

    private void a() {
        int i11;
        int i12 = this.f6599c;
        a.g(i12 >= 0 && (i12 < (i11 = this.f6598b) || (i12 == i11 && this.f6600d == 0)));
    }

    private int f() {
        int i11 = 0;
        while (!d()) {
            i11++;
        }
        return ((1 << i11) - 1) + (i11 > 0 ? e(i11) : 0);
    }

    private boolean j(int offset) {
        if (2 <= offset && offset < this.f6598b) {
            byte[] bArr = this.f6597a;
            if (bArr[offset] == 3 && bArr[offset - 2] == 0 && bArr[offset - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean b(int numBits) {
        int i11 = this.f6599c;
        int i12 = numBits / 8;
        int i13 = i11 + i12;
        int i14 = (this.f6600d + numBits) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.f6598b) {
                break;
            }
            if (j(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f6598b;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    public boolean c() {
        int i11 = this.f6599c;
        int i12 = this.f6600d;
        int i13 = 0;
        while (this.f6599c < this.f6598b && !d()) {
            i13++;
        }
        boolean z11 = this.f6599c == this.f6598b;
        this.f6599c = i11;
        this.f6600d = i12;
        return !z11 && b((i13 * 2) + 1);
    }

    public boolean d() {
        boolean z11 = (this.f6597a[this.f6599c] & (128 >> this.f6600d)) != 0;
        k();
        return z11;
    }

    public int e(int numBits) {
        int i11;
        this.f6600d += numBits;
        int i12 = 0;
        while (true) {
            i11 = this.f6600d;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f6600d = i13;
            byte[] bArr = this.f6597a;
            int i14 = this.f6599c;
            i12 |= (bArr[i14] & 255) << i13;
            if (!j(i14 + 1)) {
                i = 1;
            }
            this.f6599c = i14 + i;
        }
        byte[] bArr2 = this.f6597a;
        int i15 = this.f6599c;
        int i16 = ((-1) >>> (32 - numBits)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f6600d = 0;
            this.f6599c = i15 + (j(i15 + 1) ? 2 : 1);
        }
        a();
        return i16;
    }

    public int g() {
        int iF = f();
        return (iF % 2 == 0 ? -1 : 1) * ((iF + 1) / 2);
    }

    public int h() {
        return f();
    }

    public void i(byte[] data, int offset, int limit) {
        this.f6597a = data;
        this.f6599c = offset;
        this.f6598b = limit;
        this.f6600d = 0;
        a();
    }

    public void k() {
        int i11 = this.f6600d + 1;
        this.f6600d = i11;
        if (i11 == 8) {
            this.f6600d = 0;
            int i12 = this.f6599c;
            this.f6599c = i12 + (j(i12 + 1) ? 2 : 1);
        }
        a();
    }

    public void l(int numBits) {
        int i11 = this.f6599c;
        int i12 = numBits / 8;
        int i13 = i11 + i12;
        this.f6599c = i13;
        int i14 = this.f6600d + (numBits - (i12 * 8));
        this.f6600d = i14;
        if (i14 > 7) {
            this.f6599c = i13 + 1;
            this.f6600d = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f6599c) {
                a();
                return;
            } else if (j(i11)) {
                this.f6599c++;
                i11 += 2;
            }
        }
    }
}
