package vi0;

import androidx.databinding.library.baseAdapters.BR;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class e implements org.bouncycastle.crypto.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f91554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f91555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f91556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f91557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f91558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f91559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f91560g;

    public e(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    private static int a(int i11) {
        return (i11 != 0 && i11 < 160) ? i11 : BR.playbackViewModel;
    }

    public BigInteger b() {
        return this.f91554a;
    }

    public BigInteger c() {
        return this.f91557d;
    }

    public int d() {
        return this.f91559f;
    }

    public int e() {
        return this.f91558e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (g() != null) {
            if (!g().equals(eVar.g())) {
                return false;
            }
        } else if (eVar.g() != null) {
            return false;
        }
        return eVar.f().equals(this.f91555b) && eVar.b().equals(this.f91554a);
    }

    public BigInteger f() {
        return this.f91555b;
    }

    public BigInteger g() {
        return this.f91556c;
    }

    public h h() {
        return this.f91560g;
    }

    public int hashCode() {
        return (f().hashCode() ^ b().hashCode()) ^ (g() != null ? g().hashCode() : 0);
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, 0);
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i11) {
        this(bigInteger, bigInteger2, bigInteger3, a(i11), i11, null, null);
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i11, int i12, BigInteger bigInteger4, h hVar) {
        if (i12 != 0) {
            if (i12 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i12 < i11) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i11 > bigInteger.bitLength()) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.f91554a = bigInteger2;
        this.f91555b = bigInteger;
        this.f91556c = bigInteger3;
        this.f91558e = i11;
        this.f91559f = i12;
        this.f91557d = bigInteger4;
        this.f91560g = hVar;
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, h hVar) {
        this(bigInteger, bigInteger2, bigInteger3, BR.playbackViewModel, 0, bigInteger4, hVar);
    }
}
