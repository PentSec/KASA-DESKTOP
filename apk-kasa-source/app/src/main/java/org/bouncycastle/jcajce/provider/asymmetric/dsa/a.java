package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import ji0.p;
import org.bouncycastle.asn1.m;
import org.bouncycastle.util.c;
import vi0.j;
import zh0.b;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m[] f85263a = {p.I3, b.f93871j, p.J3};

    static String a(BigInteger bigInteger, DSAParams dSAParams) {
        return new c(org.bouncycastle.util.a.n(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray())).toString();
    }

    static j b(DSAParams dSAParams) {
        if (dSAParams != null) {
            return new j(dSAParams.getP(), dSAParams.getQ(), dSAParams.getG());
        }
        return null;
    }
}
