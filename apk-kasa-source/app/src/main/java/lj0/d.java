package lj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BigInteger f81976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final BigInteger f81977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final BigInteger f81978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final BigInteger f81979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final BigInteger f81980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final BigInteger f81981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final BigInteger f81982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final BigInteger f81983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final int f81984i;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger3, BigInteger bigInteger4, int i11) {
        a(bigIntegerArr, "v1");
        a(bigIntegerArr2, "v2");
        this.f81976a = bigInteger;
        this.f81977b = bigInteger2;
        this.f81978c = bigIntegerArr[0];
        this.f81979d = bigIntegerArr[1];
        this.f81980e = bigIntegerArr2[0];
        this.f81981f = bigIntegerArr2[1];
        this.f81982g = bigInteger3;
        this.f81983h = bigInteger4;
        this.f81984i = i11;
    }

    private static void a(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr == null || bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new IllegalArgumentException("'" + str + "' must consist of exactly 2 (non-null) values");
        }
    }

    public BigInteger b() {
        return this.f81976a;
    }

    public int c() {
        return this.f81984i;
    }

    public BigInteger d() {
        return this.f81982g;
    }

    public BigInteger e() {
        return this.f81983h;
    }

    public BigInteger f() {
        return this.f81978c;
    }

    public BigInteger g() {
        return this.f81979d;
    }

    public BigInteger h() {
        return this.f81980e;
    }

    public BigInteger i() {
        return this.f81981f;
    }
}
