package gj0;

import java.math.BigInteger;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: classes8.dex */
public class c extends ECParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f76668a;

    public c(String str, EllipticCurve ellipticCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        super(ellipticCurve, eCPoint, bigInteger, bigInteger2.intValue());
        this.f76668a = str;
    }

    public String a() {
        return this.f76668a;
    }
}
