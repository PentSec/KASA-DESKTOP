package i4;

import java.util.Arrays;

/* JADX INFO: compiled from: BitMatrix.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f77787d;

    public b(int i11, int i12) {
        if (i11 < 1 || i12 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f77784a = i11;
        this.f77785b = i12;
        int i13 = (i11 + 31) / 32;
        this.f77786c = i13;
        this.f77787d = new int[i13 * i12];
    }

    private String d(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f77785b * (this.f77784a + 1));
        for (int i11 = 0; i11 < this.f77785b; i11++) {
            for (int i12 = 0; i12 < this.f77784a; i12++) {
                sb2.append(g(i12, i11) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public void e() {
        int length = this.f77787d.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f77787d[i11] = 0;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f77784a == bVar.f77784a && this.f77785b == bVar.f77785b && this.f77786c == bVar.f77786c && Arrays.equals(this.f77787d, bVar.f77787d);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(this.f77784a, this.f77785b, this.f77786c, (int[]) this.f77787d.clone());
    }

    public boolean g(int i11, int i12) {
        return ((this.f77787d[(i12 * this.f77786c) + (i11 / 32)] >>> (i11 & 31)) & 1) != 0;
    }

    public int[] h() {
        int i11 = this.f77784a;
        int i12 = this.f77785b;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < this.f77785b; i15++) {
            int i16 = 0;
            while (true) {
                int i17 = this.f77786c;
                if (i16 < i17) {
                    int i18 = this.f77787d[(i17 * i15) + i16];
                    if (i18 != 0) {
                        if (i15 < i12) {
                            i12 = i15;
                        }
                        if (i15 > i14) {
                            i14 = i15;
                        }
                        int i19 = i16 * 32;
                        if (i19 < i11) {
                            int i21 = 0;
                            while ((i18 << (31 - i21)) == 0) {
                                i21++;
                            }
                            int i22 = i21 + i19;
                            if (i22 < i11) {
                                i11 = i22;
                            }
                        }
                        if (i19 + 31 > i13) {
                            int i23 = 31;
                            while ((i18 >>> i23) == 0) {
                                i23--;
                            }
                            int i24 = i19 + i23;
                            if (i24 > i13) {
                                i13 = i24;
                            }
                        }
                    }
                    i16++;
                }
            }
        }
        if (i13 < i11 || i14 < i12) {
            return null;
        }
        return new int[]{i11, i12, (i13 - i11) + 1, (i14 - i12) + 1};
    }

    public int hashCode() {
        int i11 = this.f77784a;
        return (((((((i11 * 31) + i11) * 31) + this.f77785b) * 31) + this.f77786c) * 31) + Arrays.hashCode(this.f77787d);
    }

    public int j() {
        return this.f77785b;
    }

    public int k() {
        return this.f77784a;
    }

    public void m(int i11, int i12) {
        int i13 = (i12 * this.f77786c) + (i11 / 32);
        int[] iArr = this.f77787d;
        iArr[i13] = (1 << (i11 & 31)) | iArr[i13];
    }

    public void n(int i11, int i12, int i13, int i14) {
        if (i12 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i14 < 1 || i13 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i15 = i13 + i11;
        int i16 = i14 + i12;
        if (i16 > this.f77785b || i15 > this.f77784a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i12 < i16) {
            int i17 = this.f77786c * i12;
            for (int i18 = i11; i18 < i15; i18++) {
                int[] iArr = this.f77787d;
                int i19 = (i18 / 32) + i17;
                iArr[i19] = iArr[i19] | (1 << (i18 & 31));
            }
            i12++;
        }
    }

    public String o(String str, String str2) {
        return d(str, str2, "\n");
    }

    public String toString() {
        return o("X ", "  ");
    }

    private b(int i11, int i12, int i13, int[] iArr) {
        this.f77784a = i11;
        this.f77785b = i12;
        this.f77786c = i13;
        this.f77787d = iArr;
    }
}
