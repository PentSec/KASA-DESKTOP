package fh0;

/* JADX INFO: compiled from: StrBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected char[] f76022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f76023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f76024c;

    public b() {
        this(32);
    }

    public Object clone() throws CloneNotSupportedException {
        b bVar = (b) super.clone();
        char[] cArr = new char[this.f76022a.length];
        bVar.f76022a = cArr;
        char[] cArr2 = this.f76022a;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        return bVar;
    }

    public b d(char c11) {
        n(r() + 1);
        char[] cArr = this.f76022a;
        int i11 = this.f76023b;
        this.f76023b = i11 + 1;
        cArr[i11] = c11;
        return this;
    }

    public b e(double d11) {
        return j(String.valueOf(d11));
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return o((b) obj);
        }
        return false;
    }

    public b f(int i11) {
        return j(String.valueOf(i11));
    }

    public b g(long j11) {
        return j(String.valueOf(j11));
    }

    public b h(Object obj) {
        return obj == null ? m() : j(obj.toString());
    }

    public int hashCode() {
        char[] cArr = this.f76022a;
        int i11 = 0;
        for (int i12 = this.f76023b - 1; i12 >= 0; i12--) {
            i11 = (i11 * 31) + cArr[i12];
        }
        return i11;
    }

    public b j(String str) {
        if (str == null) {
            return m();
        }
        int length = str.length();
        if (length > 0) {
            int iR = r();
            n(iR + length);
            str.getChars(0, length, this.f76022a, iR);
            this.f76023b += length;
        }
        return this;
    }

    public b k(char[] cArr, int i11, int i12) {
        if (cArr == null) {
            return m();
        }
        if (i11 < 0 || i11 > cArr.length) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid startIndex: ");
            stringBuffer.append(i12);
            throw new StringIndexOutOfBoundsException(stringBuffer.toString());
        }
        if (i12 < 0 || i11 + i12 > cArr.length) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Invalid length: ");
            stringBuffer2.append(i12);
            throw new StringIndexOutOfBoundsException(stringBuffer2.toString());
        }
        if (i12 > 0) {
            int iR = r();
            n(iR + i12);
            System.arraycopy(cArr, i11, this.f76022a, iR, i12);
            this.f76023b += i12;
        }
        return this;
    }

    public b m() {
        String str = this.f76024c;
        return str == null ? this : j(str);
    }

    public b n(int i11) {
        char[] cArr = this.f76022a;
        if (i11 > cArr.length) {
            char[] cArr2 = new char[i11 * 2];
            this.f76022a = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.f76023b);
        }
        return this;
    }

    public boolean o(b bVar) {
        if (this == bVar) {
            return true;
        }
        int i11 = this.f76023b;
        if (i11 != bVar.f76023b) {
            return false;
        }
        char[] cArr = this.f76022a;
        char[] cArr2 = bVar.f76022a;
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            if (cArr[i12] != cArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    public int r() {
        return this.f76023b;
    }

    public String toString() {
        return new String(this.f76022a, 0, this.f76023b);
    }

    public b(int i11) {
        this.f76022a = new char[i11 <= 0 ? 32 : i11];
    }
}
