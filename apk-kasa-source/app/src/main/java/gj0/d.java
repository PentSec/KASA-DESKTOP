package gj0;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes8.dex */
public class d implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private hj0.d f76669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f76670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private hj0.h f76671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f76672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BigInteger f76673e;

    public d(hj0.d dVar, hj0.h hVar, BigInteger bigInteger) {
        this.f76669a = dVar;
        this.f76671c = hVar.A();
        this.f76672d = bigInteger;
        this.f76673e = BigInteger.valueOf(1L);
        this.f76670b = null;
    }

    public hj0.d a() {
        return this.f76669a;
    }

    public hj0.h b() {
        return this.f76671c;
    }

    public BigInteger c() {
        return this.f76673e;
    }

    public BigInteger d() {
        return this.f76672d;
    }

    public byte[] e() {
        return this.f76670b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return a().m(dVar.a()) && b().e(dVar.b());
    }

    public int hashCode() {
        return a().hashCode() ^ b().hashCode();
    }

    public d(hj0.d dVar, hj0.h hVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f76669a = dVar;
        this.f76671c = hVar.A();
        this.f76672d = bigInteger;
        this.f76673e = bigInteger2;
        this.f76670b = bArr;
    }
}
