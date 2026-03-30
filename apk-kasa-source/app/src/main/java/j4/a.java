package j4;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: GenericGF.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f79843h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f79844i = new a(1033, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f79845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f79846k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f79847l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f79848m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f79849n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f79850o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f79851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f79852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f79853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f79854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f79855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f79856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f79857g;

    static {
        a aVar = new a(67, 64, 1);
        f79845j = aVar;
        f79846k = new a(19, 16, 1);
        f79847l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f79848m = aVar2;
        f79849n = aVar2;
        f79850o = aVar;
    }

    public a(int i11, int i12, int i13) {
        this.f79856f = i11;
        this.f79855e = i12;
        this.f79857g = i13;
        this.f79851a = new int[i12];
        this.f79852b = new int[i12];
        int i14 = 1;
        for (int i15 = 0; i15 < i12; i15++) {
            this.f79851a[i15] = i14;
            i14 *= 2;
            if (i14 >= i12) {
                i14 = (i14 ^ i11) & (i12 - 1);
            }
        }
        for (int i16 = 0; i16 < i12 - 1; i16++) {
            this.f79852b[this.f79851a[i16]] = i16;
        }
        this.f79853c = new b(this, new int[]{0});
        this.f79854d = new b(this, new int[]{1});
    }

    static int a(int i11, int i12) {
        return i11 ^ i12;
    }

    b b(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f79853c;
        }
        int[] iArr = new int[i11 + 1];
        iArr[0] = i12;
        return new b(this, iArr);
    }

    int c(int i11) {
        return this.f79851a[i11];
    }

    public int d() {
        return this.f79857g;
    }

    b e() {
        return this.f79853c;
    }

    int f(int i11) {
        if (i11 != 0) {
            return this.f79851a[(this.f79855e - this.f79852b[i11]) - 1];
        }
        throw new ArithmeticException();
    }

    int g(int i11) {
        if (i11 != 0) {
            return this.f79852b[i11];
        }
        throw new IllegalArgumentException();
    }

    int h(int i11, int i12) {
        if (i11 == 0 || i12 == 0) {
            return 0;
        }
        int[] iArr = this.f79851a;
        int[] iArr2 = this.f79852b;
        return iArr[(iArr2[i11] + iArr2[i12]) % (this.f79855e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f79856f) + StringUtil.COMMA + this.f79855e + ')';
    }
}
