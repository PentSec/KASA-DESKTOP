package sk0;

/* JADX INFO: loaded from: classes8.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f89271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f89272b;

    u(byte[] bArr, int i11) {
        this.f89271a = bArr;
        this.f89272b = i11;
    }

    public int a() {
        return this.f89271a[this.f89272b];
    }

    public int b(int i11) {
        return this.f89271a[this.f89272b + (i11 * 2) + 1];
    }

    public int c(int i11) {
        return this.f89271a[this.f89272b + (i11 * 2) + 2];
    }

    public String toString() {
        char c11;
        int iA = a();
        StringBuffer stringBuffer = new StringBuffer(iA * 2);
        for (int i11 = 0; i11 < iA; i11++) {
            int iB = b(i11);
            if (iB == 0) {
                c11 = '[';
            } else if (iB == 1) {
                c11 = '.';
            } else if (iB == 2) {
                c11 = '*';
            } else if (iB != 3) {
                c11 = '_';
            } else {
                stringBuffer.append(c(i11));
            }
            stringBuffer.append(c11);
        }
        return stringBuffer.toString();
    }
}
