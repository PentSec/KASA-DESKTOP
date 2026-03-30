package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.math.BigInteger;
import org.bouncycastle.util.c;
import org.bouncycastle.util.i;
import vi0.e;

/* JADX INFO: loaded from: classes8.dex */
class a {
    private static String a(BigInteger bigInteger, e eVar) {
        return new c(org.bouncycastle.util.a.m(bigInteger.toByteArray(), eVar.f().toByteArray(), eVar.b().toByteArray())).toString();
    }

    static String b(String str, BigInteger bigInteger, e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        BigInteger bigIntegerModPow = eVar.b().modPow(bigInteger, eVar.f());
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(a(bigIntegerModPow, eVar));
        stringBuffer.append("]");
        stringBuffer.append(strD);
        stringBuffer.append("              Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }

    static String c(String str, BigInteger bigInteger, e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(a(bigInteger, eVar));
        stringBuffer.append("]");
        stringBuffer.append(strD);
        stringBuffer.append("             Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }
}
