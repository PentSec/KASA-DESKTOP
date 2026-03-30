package gk0;

/* JADX INFO: loaded from: classes8.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f76698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f76699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f76700c;

    public i(b bVar, int i11) {
        this.f76698a = bVar;
        this.f76699b = i11;
        int[] iArr = new int[i11 + 1];
        this.f76700c = iArr;
        iArr[i11] = 1;
    }

    private int[] a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr3[length] = this.f76698a.a(iArr3[length], iArr[length]);
        }
        return iArr3;
    }

    private static int c(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    private void d() {
        int length = this.f76700c.length;
        do {
            this.f76699b = length - 1;
            length = this.f76699b;
            if (length < 0) {
                return;
            }
        } while (this.f76700c[length] == 0);
    }

    private static int i(int[] iArr) {
        int iC = c(iArr);
        if (iC == -1) {
            return 0;
        }
        return iArr[iC];
    }

    private static boolean j(int[] iArr, int[] iArr2) {
        int iC = c(iArr);
        if (iC != c(iArr2)) {
            return false;
        }
        for (int i11 = 0; i11 <= iC; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private int[] l(int[] iArr, int[] iArr2) {
        int iC = c(iArr2);
        if (iC == -1) {
            throw new ArithmeticException("Division by zero");
        }
        int length = iArr.length;
        int[] iArrA = new int[length];
        int iF = this.f76698a.f(i(iArr2));
        System.arraycopy(iArr, 0, iArrA, 0, length);
        while (iC <= c(iArrA)) {
            iArrA = a(o(p(iArr2, c(iArrA) - iC), this.f76698a.h(i(iArrA), iF)), iArrA);
        }
        return iArrA;
    }

    private int[] o(int[] iArr, int i11) {
        int iC = c(iArr);
        if (iC == -1 || i11 == 0) {
            return new int[1];
        }
        if (i11 == 1) {
            return d.a(iArr);
        }
        int[] iArr2 = new int[iC + 1];
        while (iC >= 0) {
            iArr2[iC] = this.f76698a.h(iArr[iC], i11);
            iC--;
        }
        return iArr2;
    }

    private static int[] p(int[] iArr, int i11) {
        int iC = c(iArr);
        if (iC == -1) {
            return new int[1];
        }
        int[] iArr2 = new int[iC + i11 + 1];
        System.arraycopy(iArr, 0, iArr2, i11, iC + 1);
        return iArr2;
    }

    private static int[] q(int[] iArr) {
        int iC = c(iArr);
        if (iC == -1) {
            return new int[1];
        }
        int i11 = iC + 1;
        if (iArr.length == i11) {
            return d.a(iArr);
        }
        int[] iArr2 = new int[i11];
        System.arraycopy(iArr, 0, iArr2, 0, i11);
        return iArr2;
    }

    public void b(i iVar) {
        this.f76700c = a(this.f76700c, iVar.f76700c);
        d();
    }

    public int e(int i11) {
        int[] iArr = this.f76700c;
        int i12 = this.f76699b;
        int iH = iArr[i12];
        for (int i13 = i12 - 1; i13 >= 0; i13--) {
            iH = this.f76698a.h(iH, i11) ^ this.f76700c[i13];
        }
        return iH;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.f76698a.equals(iVar.f76698a) && this.f76699b == iVar.f76699b && j(this.f76700c, iVar.f76700c)) {
                return true;
            }
        }
        return false;
    }

    public int f(int i11) {
        if (i11 < 0 || i11 > this.f76699b) {
            return 0;
        }
        return this.f76700c[i11];
    }

    public int g() {
        int[] iArr = this.f76700c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    public byte[] h() {
        int i11 = 8;
        int i12 = 1;
        while (this.f76698a.d() > i11) {
            i12++;
            i11 += 8;
        }
        byte[] bArr = new byte[this.f76700c.length * i12];
        int i13 = 0;
        for (int i14 = 0; i14 < this.f76700c.length; i14++) {
            int i15 = 0;
            while (i15 < i11) {
                bArr[i13] = (byte) (this.f76700c[i14] >>> i15);
                i15 += 8;
                i13++;
            }
        }
        return bArr;
    }

    public int hashCode() {
        int iHashCode = this.f76698a.hashCode();
        int i11 = 0;
        while (true) {
            int[] iArr = this.f76700c;
            if (i11 >= iArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + iArr[i11];
            i11++;
        }
    }

    public i k(i iVar) {
        return new i(this.f76698a, l(this.f76700c, iVar.f76700c));
    }

    public void m(int i11) {
        if (!this.f76698a.g(i11)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        this.f76700c = o(this.f76700c, i11);
        d();
    }

    public i n(int i11) {
        if (!this.f76698a.g(i11)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        return new i(this.f76698a, o(this.f76700c, i11));
    }

    public String toString() {
        String str = " Polynomial over " + this.f76698a.toString() + ": \n";
        for (int i11 = 0; i11 < this.f76700c.length; i11++) {
            str = str + this.f76698a.b(this.f76700c[i11]) + "Y^" + i11 + "+";
        }
        return str + ";";
    }

    public i(b bVar, byte[] bArr) {
        this.f76698a = bVar;
        int i11 = 8;
        int i12 = 1;
        while (bVar.d() > i11) {
            i12++;
            i11 += 8;
        }
        if (bArr.length % i12 != 0) {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
        this.f76700c = new int[bArr.length / i12];
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.f76700c;
            if (i13 >= iArr.length) {
                if (iArr.length != 1 && iArr[iArr.length - 1] == 0) {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
                d();
                return;
            }
            int i15 = 0;
            while (i15 < i11) {
                int[] iArr2 = this.f76700c;
                iArr2[i13] = ((bArr[i14] & 255) << i15) ^ iArr2[i13];
                i15 += 8;
                i14++;
            }
            if (!this.f76698a.g(this.f76700c[i13])) {
                throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
            }
            i13++;
        }
    }

    public i(b bVar, int[] iArr) {
        this.f76698a = bVar;
        this.f76700c = q(iArr);
        d();
    }

    public i(i iVar) {
        this.f76698a = iVar.f76698a;
        this.f76699b = iVar.f76699b;
        this.f76700c = d.a(iVar.f76700c);
    }
}
