package t0;

/* JADX INFO: compiled from: IntegerParser.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f89487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f89488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f89489c;

    public a(boolean z11, long j11, int i11) {
        this.f89488b = z11;
        this.f89489c = j11;
        this.f89487a = i11;
    }

    public static a b(String str, int i11, int i12) {
        long j11;
        int i13;
        if (i11 >= i12) {
            return null;
        }
        long j12 = 0;
        int i14 = i11;
        while (i14 < i12) {
            char cCharAt = str.charAt(i14);
            if (cCharAt < '0' || cCharAt > '9') {
                if (cCharAt >= 'A' && cCharAt <= 'F') {
                    j11 = j12 * 16;
                    i13 = cCharAt - 'A';
                } else {
                    if (cCharAt < 'a' || cCharAt > 'f') {
                        break;
                    }
                    j11 = j12 * 16;
                    i13 = cCharAt - 'a';
                }
                j12 = j11 + ((long) i13) + 10;
            } else {
                j12 = (j12 * 16) + ((long) (cCharAt - '0'));
            }
            if (j12 > 4294967295L) {
                return null;
            }
            i14++;
        }
        if (i14 == i11) {
            return null;
        }
        return new a(false, j12, i14);
    }

    public int a() {
        return this.f89487a;
    }

    public int c() {
        return (int) this.f89489c;
    }
}
