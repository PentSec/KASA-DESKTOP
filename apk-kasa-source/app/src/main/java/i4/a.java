package i4;

import java.util.Arrays;

/* JADX INFO: compiled from: BitArray.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f77781c = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f77782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77783b;

    public a() {
        this.f77783b = 0;
        this.f77782a = f77781c;
    }

    private void h(int i11) {
        if (i11 > this.f77782a.length * 32) {
            int[] iArrN = n((int) Math.ceil(i11 / 0.75f));
            int[] iArr = this.f77782a;
            System.arraycopy(iArr, 0, iArrN, 0, iArr.length);
            this.f77782a = iArrN;
        }
    }

    private static int[] n(int i11) {
        return new int[(i11 + 31) / 32];
    }

    public void d(boolean z11) {
        h(this.f77783b + 1);
        if (z11) {
            int[] iArr = this.f77782a;
            int i11 = this.f77783b;
            int i12 = i11 / 32;
            iArr[i12] = (1 << (i11 & 31)) | iArr[i12];
        }
        this.f77783b++;
    }

    public void e(a aVar) {
        int i11 = aVar.f77783b;
        h(this.f77783b + i11);
        for (int i12 = 0; i12 < i11; i12++) {
            d(aVar.j(i12));
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f77783b == aVar.f77783b && Arrays.equals(this.f77782a, aVar.f77782a);
    }

    public void f(int i11, int i12) {
        if (i12 < 0 || i12 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i13 = this.f77783b;
        h(i13 + i12);
        for (int i14 = i12 - 1; i14 >= 0; i14--) {
            if (((1 << i14) & i11) != 0) {
                int[] iArr = this.f77782a;
                int i15 = i13 / 32;
                iArr[i15] = iArr[i15] | (1 << (i13 & 31));
            }
            i13++;
        }
        this.f77783b = i13;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a((int[]) this.f77782a.clone(), this.f77783b);
    }

    public int hashCode() {
        return (this.f77783b * 31) + Arrays.hashCode(this.f77782a);
    }

    public boolean j(int i11) {
        return ((1 << (i11 & 31)) & this.f77782a[i11 / 32]) != 0;
    }

    public int k() {
        return this.f77783b;
    }

    public int m() {
        return (this.f77783b + 7) / 8;
    }

    public void o(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < 8; i16++) {
                if (j(i11)) {
                    i15 |= 1 << (7 - i16);
                }
                i11++;
            }
            bArr[i12 + i14] = (byte) i15;
        }
    }

    public void r(a aVar) {
        if (this.f77783b != aVar.f77783b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i11 = 0;
        while (true) {
            int[] iArr = this.f77782a;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = iArr[i11] ^ aVar.f77782a[i11];
            i11++;
        }
    }

    public String toString() {
        int i11 = this.f77783b;
        StringBuilder sb2 = new StringBuilder(i11 + (i11 / 8) + 1);
        for (int i12 = 0; i12 < this.f77783b; i12++) {
            if ((i12 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(j(i12) ? 'X' : '.');
        }
        return sb2.toString();
    }

    a(int[] iArr, int i11) {
        this.f77782a = iArr;
        this.f77783b = i11;
    }
}
