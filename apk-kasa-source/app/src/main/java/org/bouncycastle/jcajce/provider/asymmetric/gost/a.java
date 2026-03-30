package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.math.BigInteger;
import org.bouncycastle.util.c;
import org.bouncycastle.util.i;
import vi0.d0;

/* JADX INFO: loaded from: classes8.dex */
class a {
    private static String a(BigInteger bigInteger, d0 d0Var) {
        return new c(org.bouncycastle.util.a.m(bigInteger.toByteArray(), d0Var.b().toByteArray(), d0Var.a().toByteArray())).toString();
    }

    static String b(String str, BigInteger bigInteger, d0 d0Var) {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        BigInteger bigIntegerModPow = d0Var.a().modPow(bigInteger, d0Var.b());
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(a(bigIntegerModPow, d0Var));
        stringBuffer.append("]");
        stringBuffer.append(strD);
        stringBuffer.append("                  Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }

    static String c(String str, BigInteger bigInteger, d0 d0Var) {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(a(bigInteger, d0Var));
        stringBuffer.append("]");
        stringBuffer.append(strD);
        stringBuffer.append("                 Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }
}
