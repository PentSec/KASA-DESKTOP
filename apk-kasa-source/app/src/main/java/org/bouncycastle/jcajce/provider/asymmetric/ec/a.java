package org.bouncycastle.jcajce.provider.asymmetric.ec;

import gj0.c;
import hj0.d;
import java.math.BigInteger;
import java.security.spec.ECParameterSpec;
import ji0.h;
import ji0.j;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.t0;
import zi0.b;

/* JADX INFO: loaded from: classes8.dex */
class a {
    static h a(ECParameterSpec eCParameterSpec, boolean z11) {
        if (!(eCParameterSpec instanceof c)) {
            if (eCParameterSpec == null) {
                return new h((k) t0.f84956a);
            }
            d dVarA = b.a(eCParameterSpec.getCurve());
            return new h(new j(dVarA, b.d(dVarA, eCParameterSpec.getGenerator(), z11), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
        c cVar = (c) eCParameterSpec;
        m mVarH = zi0.c.h(cVar.a());
        if (mVarH == null) {
            mVarH = new m(cVar.a());
        }
        return new h(mVarH);
    }
}
