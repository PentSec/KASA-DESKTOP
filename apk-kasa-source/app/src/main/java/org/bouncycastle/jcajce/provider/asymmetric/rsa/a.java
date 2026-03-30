package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import ai0.g;
import ii0.e0;
import java.math.BigInteger;
import org.bouncycastle.asn1.m;
import org.bouncycastle.util.c;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m[] f85276a = {g.f543j, e0.f78461m, g.C, g.F};

    static String a(BigInteger bigInteger) {
        return new c(bigInteger.toByteArray(), 32).toString();
    }

    static String b(BigInteger bigInteger) {
        return new c(bigInteger.toByteArray()).toString();
    }
}
