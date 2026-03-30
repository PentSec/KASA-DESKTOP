package gk0;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes8.dex */
public class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[][] f76684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f76685d;

    public a(int i11, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length != ((i11 + 31) >> 5)) {
            throw new ArithmeticException("Int array does not match given number of columns.");
        }
        this.f76696b = i11;
        this.f76695a = iArr.length;
        this.f76685d = iArr2.length;
        int i12 = i11 & 31;
        int i13 = i12 == 0 ? -1 : (1 << i12) - 1;
        for (int i14 = 0; i14 < this.f76695a; i14++) {
            int[] iArr3 = iArr[i14];
            int i15 = this.f76685d - 1;
            iArr3[i15] = iArr3[i15] & i13;
        }
        this.f76684c = iArr;
    }

    public byte[] c() {
        int i11 = (this.f76696b + 7) >>> 3;
        int i12 = this.f76695a;
        int i13 = 8;
        byte[] bArr = new byte[(i11 * i12) + 8];
        f.a(i12, bArr, 0);
        f.a(this.f76696b, bArr, 4);
        int i14 = this.f76696b;
        int i15 = i14 >>> 5;
        int i16 = i14 & 31;
        for (int i17 = 0; i17 < this.f76695a; i17++) {
            int i18 = 0;
            while (i18 < i15) {
                f.a(this.f76684c[i17][i18], bArr, i13);
                i18++;
                i13 += 4;
            }
            int i19 = 0;
            while (i19 < i16) {
                bArr[i13] = (byte) ((this.f76684c[i17][i15] >>> i19) & 255);
                i19 += 8;
                i13++;
            }
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f76695a != aVar.f76695a || this.f76696b != aVar.f76696b || this.f76685d != aVar.f76685d) {
            return false;
        }
        for (int i11 = 0; i11 < this.f76695a; i11++) {
            if (!d.b(this.f76684c[i11], aVar.f76684c[i11])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iY = (((this.f76695a * 31) + this.f76696b) * 31) + this.f76685d;
        for (int i11 = 0; i11 < this.f76695a; i11++) {
            iY = (iY * 31) + org.bouncycastle.util.a.y(this.f76684c[i11]);
        }
        return iY;
    }

    public String toString() {
        int i11 = this.f76696b & 31;
        int i12 = this.f76685d;
        if (i11 != 0) {
            i12--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i13 = 0; i13 < this.f76695a; i13++) {
            stringBuffer.append(i13 + ": ");
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = this.f76684c[i13][i14];
                for (int i16 = 0; i16 < 32; i16++) {
                    if (((i15 >>> i16) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i17 = this.f76684c[i13][this.f76685d - 1];
            for (int i18 = 0; i18 < i11; i18++) {
                if (((i17 >>> i18) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public a(a aVar) {
        this.f76696b = aVar.a();
        this.f76695a = aVar.b();
        this.f76685d = aVar.f76685d;
        this.f76684c = new int[aVar.f76684c.length][];
        int i11 = 0;
        while (true) {
            int[][] iArr = this.f76684c;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = d.a(aVar.f76684c[i11]);
            i11++;
        }
    }

    public a(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.f76695a = f.e(bArr, 0);
        int iE = f.e(bArr, 4);
        this.f76696b = iE;
        int i11 = this.f76695a;
        int i12 = ((iE + 7) >>> 3) * i11;
        if (i11 > 0) {
            int i13 = 8;
            if (i12 == bArr.length - 8) {
                int i14 = (iE + 31) >>> 5;
                this.f76685d = i14;
                this.f76684c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11, i14);
                int i15 = this.f76696b;
                int i16 = i15 >> 5;
                int i17 = i15 & 31;
                for (int i18 = 0; i18 < this.f76695a; i18++) {
                    int i19 = 0;
                    while (i19 < i16) {
                        this.f76684c[i18][i19] = f.e(bArr, i13);
                        i19++;
                        i13 += 4;
                    }
                    int i21 = 0;
                    while (i21 < i17) {
                        int[] iArr = this.f76684c[i18];
                        iArr[i16] = ((bArr[i13] & 255) << i21) ^ iArr[i16];
                        i21 += 8;
                        i13++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }
}
