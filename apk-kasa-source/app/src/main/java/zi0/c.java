package zi0;

import hj0.h;
import java.math.BigInteger;
import ji0.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.util.i;
import vi0.n;
import vi0.r;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    private static h a(BigInteger bigInteger, gj0.d dVar) {
        return dVar.b().y(bigInteger).A();
    }

    static int[] b(int[] iArr) {
        int i11;
        int[] iArr2 = new int[3];
        if (iArr.length == 1) {
            iArr2[0] = iArr[0];
        } else {
            if (iArr.length != 3) {
                throw new IllegalArgumentException("Only Trinomials and pentanomials supported");
            }
            int i12 = iArr[0];
            int i13 = iArr[1];
            if (i12 >= i13 || i12 >= (i11 = iArr[2])) {
                int i14 = iArr[2];
                if (i13 < i14) {
                    iArr2[0] = i13;
                    int i15 = iArr[0];
                    if (i15 < i14) {
                        iArr2[1] = i15;
                        iArr2[2] = i14;
                    } else {
                        iArr2[1] = i14;
                        iArr2[2] = i15;
                    }
                } else {
                    iArr2[0] = i14;
                    int i16 = iArr[0];
                    if (i16 < i13) {
                        iArr2[1] = i16;
                        iArr2[2] = iArr[1];
                    } else {
                        iArr2[1] = i13;
                        iArr2[2] = i16;
                    }
                }
            } else {
                iArr2[0] = i12;
                if (i13 < i11) {
                    iArr2[1] = i13;
                    iArr2[2] = i11;
                } else {
                    iArr2[1] = i11;
                    iArr2[2] = iArr[1];
                }
            }
        }
        return iArr2;
    }

    public static String c(h hVar, gj0.d dVar) {
        hj0.d dVarA = dVar.a();
        return dVarA != null ? new org.bouncycastle.util.c(org.bouncycastle.util.a.n(hVar.l(false), dVarA.o().e(), dVarA.p().e(), dVar.b().l(false))).toString() : new org.bouncycastle.util.c(hVar.l(false)).toString();
    }

    public static String d(m mVar) {
        return ji0.e.d(mVar);
    }

    public static n e(aj0.b bVar, gj0.d dVar) {
        if (dVar instanceof gj0.b) {
            gj0.b bVar2 = (gj0.b) dVar;
            return new r(h(bVar2.f()), bVar2.a(), bVar2.b(), bVar2.d(), bVar2.c(), bVar2.e());
        }
        if (dVar != null) {
            return new n(dVar.a(), dVar.b(), dVar.d(), dVar.c(), dVar.e());
        }
        gj0.d dVarA = bVar.a();
        return new n(dVarA.a(), dVarA.b(), dVarA.d(), dVarA.c(), dVarA.e());
    }

    public static n f(aj0.b bVar, ji0.h hVar) {
        n nVar;
        if (hVar.j()) {
            m mVarS = m.s(hVar.h());
            j jVarG = g(mVarS);
            if (jVarG == null) {
                jVarG = (j) bVar.c().get(mVarS);
            }
            return new r(mVarS, jVarG.g(), jVarG.h(), jVarG.k(), jVarG.i(), jVarG.l());
        }
        if (hVar.i()) {
            gj0.d dVarA = bVar.a();
            nVar = new n(dVarA.a(), dVarA.b(), dVarA.d(), dVarA.c(), dVarA.e());
        } else {
            j jVarJ = j.j(hVar.h());
            nVar = new n(jVarJ.g(), jVarJ.h(), jVarJ.k(), jVarJ.i(), jVarJ.l());
        }
        return nVar;
    }

    public static j g(m mVar) {
        j jVarH = ni0.a.h(mVar);
        return jVarH == null ? ji0.e.c(mVar) : jVarH;
    }

    public static m h(String str) {
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 1);
        }
        try {
            if (str.charAt(0) >= '0' && str.charAt(0) <= '2') {
                return new m(str);
            }
        } catch (IllegalArgumentException unused) {
        }
        return ji0.e.e(str);
    }

    public static int i(aj0.b bVar, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger != null) {
            return bigInteger.bitLength();
        }
        gj0.d dVarA = bVar.a();
        return dVarA == null ? bigInteger2.bitLength() : dVarA.d().bitLength();
    }

    public static String j(String str, BigInteger bigInteger, gj0.d dVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        h hVarA = a(bigInteger, dVar);
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(c(hVarA, dVar));
        stringBuffer.append("]");
        stringBuffer.append(strD);
        stringBuffer.append("            X: ");
        stringBuffer.append(hVarA.f().t().toString(16));
        stringBuffer.append(strD);
        stringBuffer.append("            Y: ");
        stringBuffer.append(hVarA.g().t().toString(16));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }

    public static String k(String str, h hVar, gj0.d dVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(c(hVar, dVar));
        stringBuffer.append("]");
        stringBuffer.append(strD);
        stringBuffer.append("            X: ");
        stringBuffer.append(hVar.f().t().toString(16));
        stringBuffer.append(strD);
        stringBuffer.append("            Y: ");
        stringBuffer.append(hVar.g().t().toString(16));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }
}
