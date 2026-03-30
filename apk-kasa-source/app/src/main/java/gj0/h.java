package gj0;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes8.dex */
public class h implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f76674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f76675b;

    public h(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f76674a = bigInteger;
        this.f76675b = bigInteger2;
    }

    public BigInteger a() {
        return this.f76675b;
    }

    public BigInteger b() {
        return this.f76674a;
    }
}
