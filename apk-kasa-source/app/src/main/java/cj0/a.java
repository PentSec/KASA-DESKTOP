package cj0;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import vi0.e;
import vi0.h;

/* JADX INFO: loaded from: classes8.dex */
public class a extends DHParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BigInteger f2041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f2042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f2044d;

    public a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i11) {
        this(bigInteger, bigInteger2, bigInteger3, bigInteger4, 0, i11);
    }

    public e a() {
        return new e(getP(), getG(), this.f2041a, this.f2043c, getL(), this.f2042b, this.f2044d);
    }

    public BigInteger b() {
        return this.f2041a;
    }

    public a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i11, int i12) {
        super(bigInteger, bigInteger3, i12);
        this.f2041a = bigInteger2;
        this.f2042b = bigInteger4;
        this.f2043c = i11;
    }

    public a(e eVar) {
        this(eVar.f(), eVar.g(), eVar.b(), eVar.c(), eVar.e(), eVar.d());
        this.f2044d = eVar.h();
    }
}
