package org.bouncycastle.crypto.tls;

import hj0.d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes8.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Integer f85178a = org.bouncycastle.util.d.b(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Integer f85179b = org.bouncycastle.util.d.b(11);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f85180c = {"sect163k1", "sect163r1", "sect163r2", "sect193r1", "sect193r2", "sect233k1", "sect233r1", "sect239k1", "sect283k1", "sect283r1", "sect409k1", "sect409r1", "sect571k1", "sect571r1", "secp160k1", "secp160r1", "secp160r2", "secp192k1", "secp192r1", "secp224k1", "secp224r1", "secp256k1", "secp256r1", "secp384r1", "secp521r1", "brainpoolP256r1", "brainpoolP384r1", "brainpoolP512r1"};

    public static void A(short[] sArr, hj0.h hVar, OutputStream outputStream) throws IOException {
        i1.s0(y(sArr, hVar), outputStream);
    }

    public static void a(Hashtable hashtable, int[] iArr) throws IOException {
        hashtable.put(f85178a, f(iArr));
    }

    public static void b(Hashtable hashtable, short[] sArr) throws IOException {
        hashtable.put(f85179b, g(sArr));
    }

    public static byte[] c(vi0.t tVar, vi0.s sVar) {
        li0.c cVar = new li0.c();
        cVar.c(sVar);
        return org.bouncycastle.util.b.a(cVar.b(), cVar.a(tVar));
    }

    private static void d(int[] iArr, int i11) throws IOException {
        if (iArr != null && !org.bouncycastle.util.a.p(iArr, i11)) {
            throw new TlsFatalAlert((short) 47);
        }
    }

    public static boolean e(int[] iArr) {
        for (int i11 : iArr) {
            if (q(i11)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] f(int[] iArr) throws IOException {
        if (iArr == null || iArr.length < 1) {
            throw new TlsFatalAlert((short) 80);
        }
        return i1.s(iArr);
    }

    public static byte[] g(short[] sArr) throws IOException {
        if (sArr == null || !org.bouncycastle.util.a.q(sArr, (short) 0)) {
            sArr = org.bouncycastle.util.a.b(sArr, (short) 0);
        }
        return i1.t(sArr);
    }

    public static BigInteger h(int i11, byte[] bArr) throws IOException {
        if (bArr.length == (i11 + 7) / 8) {
            return new BigInteger(1, bArr);
        }
        throw new TlsFatalAlert((short) 50);
    }

    public static hj0.h i(short[] sArr, hj0.d dVar, byte[] bArr) throws IOException {
        if (bArr != null) {
            short s11 = 1;
            if (bArr.length >= 1) {
                byte b11 = bArr[0];
                if (b11 == 2 || b11 == 3) {
                    if (hj0.b.g(dVar)) {
                        s11 = 2;
                    } else if (!hj0.b.i(dVar)) {
                        throw new TlsFatalAlert((short) 47);
                    }
                } else {
                    if (b11 != 4) {
                        throw new TlsFatalAlert((short) 47);
                    }
                    s11 = 0;
                }
                if (s11 == 0 || (sArr != null && org.bouncycastle.util.a.q(sArr, s11))) {
                    return dVar.k(bArr);
                }
                throw new TlsFatalAlert((short) 47);
            }
        }
        throw new TlsFatalAlert((short) 47);
    }

    public static vi0.t j(short[] sArr, vi0.n nVar, byte[] bArr) throws IOException {
        try {
            return new vi0.t(i(sArr, nVar.a(), bArr), nVar);
        } catch (RuntimeException e11) {
            throw new TlsFatalAlert((short) 47, e11);
        }
    }

    public static org.bouncycastle.crypto.b k(SecureRandom secureRandom, vi0.n nVar) {
        qi0.c cVar = new qi0.c();
        cVar.c(new vi0.p(nVar, secureRandom));
        return cVar.b();
    }

    public static vi0.s l(SecureRandom secureRandom, short[] sArr, vi0.n nVar, OutputStream outputStream) throws IOException {
        org.bouncycastle.crypto.b bVarK = k(secureRandom, nVar);
        A(sArr, ((vi0.t) bVarK.b()).c(), outputStream);
        return (vi0.s) bVarK.a();
    }

    public static String m(int i11) {
        if (r(i11)) {
            return f85180c[i11 - 1];
        }
        return null;
    }

    public static vi0.n n(int i11) {
        String strM = m(i11);
        if (strM == null) {
            return null;
        }
        ji0.j jVarG = ni0.a.g(strM);
        if (jVarG == null && (jVarG = ji0.e.b(strM)) == null) {
            return null;
        }
        return new vi0.n(jVarG.g(), jVarG.h(), jVarG.k(), jVarG.i(), jVarG.l());
    }

    public static short[] o(Hashtable hashtable) throws IOException {
        byte[] bArrB = i1.B(hashtable, f85179b);
        if (bArrB == null) {
            return null;
        }
        return x(bArrB);
    }

    public static boolean p(short[] sArr, short s11) {
        short s12;
        if (sArr == null) {
            return false;
        }
        for (int i11 = 0; i11 < sArr.length && (s12 = sArr[i11]) != 0; i11++) {
            if (s12 == s11) {
                return true;
            }
        }
        return false;
    }

    public static boolean q(int i11) {
        if (i11 == 52396) {
            return true;
        }
        switch (i11) {
            case 49153:
            case 49154:
            case 49155:
            case 49156:
            case 49157:
            case 49158:
            case 49159:
            case 49160:
            case 49161:
            case 49162:
            case 49163:
            case 49164:
            case 49165:
            case 49166:
            case 49167:
            case 49168:
            case 49169:
            case 49170:
            case 49171:
            case 49172:
            case 49173:
            case 49174:
            case 49175:
            case 49176:
            case 49177:
                return true;
            default:
                switch (i11) {
                    case 49187:
                    case 49188:
                    case 49189:
                    case 49190:
                    case 49191:
                    case 49192:
                    case 49193:
                    case 49194:
                    case 49195:
                    case 49196:
                    case 49197:
                    case 49198:
                    case 49199:
                    case 49200:
                    case 49201:
                    case 49202:
                    case 49203:
                    case 49204:
                    case 49205:
                    case 49206:
                    case 49207:
                    case 49208:
                    case 49209:
                    case 49210:
                    case 49211:
                        return true;
                    default:
                        switch (i11) {
                            case 49266:
                            case 49267:
                            case 49268:
                            case 49269:
                            case 49270:
                            case 49271:
                            case 49272:
                            case 49273:
                                return true;
                            default:
                                switch (i11) {
                                    case 49286:
                                    case 49287:
                                    case 49288:
                                    case 49289:
                                    case 49290:
                                    case 49291:
                                    case 49292:
                                    case 49293:
                                        return true;
                                    default:
                                        switch (i11) {
                                            case 49306:
                                            case 49307:
                                                return true;
                                            default:
                                                switch (i11) {
                                                    case 49324:
                                                    case 49325:
                                                    case 49326:
                                                    case 49327:
                                                        return true;
                                                    default:
                                                        switch (i11) {
                                                            case 52392:
                                                            case 52393:
                                                                return true;
                                                            default:
                                                                switch (i11) {
                                                                    case 65282:
                                                                    case 65283:
                                                                    case 65284:
                                                                    case 65285:
                                                                        return true;
                                                                    default:
                                                                        switch (i11) {
                                                                            case 65300:
                                                                            case 65301:
                                                                                return true;
                                                                            default:
                                                                                return false;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public static boolean r(int i11) {
        return i11 > 0 && i11 <= f85180c.length;
    }

    public static int s(int i11, InputStream inputStream) throws IOException {
        int iIntValue;
        BigInteger bigIntegerU = u(inputStream);
        if (bigIntegerU.bitLength() >= 32 || (iIntValue = bigIntegerU.intValue()) <= 0 || iIntValue >= i11) {
            throw new TlsFatalAlert((short) 47);
        }
        return iIntValue;
    }

    public static BigInteger t(int i11, InputStream inputStream) throws IOException {
        return h(i11, i1.a0(inputStream));
    }

    public static BigInteger u(InputStream inputStream) throws IOException {
        return new BigInteger(1, i1.a0(inputStream));
    }

    public static vi0.n v(int[] iArr, short[] sArr, InputStream inputStream) throws IOException {
        int iS;
        int iS2;
        BigInteger bigInteger;
        d.e eVar;
        try {
            short sH0 = i1.h0(inputStream);
            if (sH0 == 1) {
                d(iArr, 65281);
                BigInteger bigIntegerU = u(inputStream);
                BigInteger bigIntegerT = t(bigIntegerU.bitLength(), inputStream);
                BigInteger bigIntegerT2 = t(bigIntegerU.bitLength(), inputStream);
                byte[] bArrA0 = i1.a0(inputStream);
                BigInteger bigIntegerU2 = u(inputStream);
                BigInteger bigIntegerU3 = u(inputStream);
                d.f fVar = new d.f(bigIntegerU, bigIntegerT, bigIntegerT2, bigIntegerU2, bigIntegerU3);
                return new vi0.n(fVar, i(sArr, fVar, bArrA0), bigIntegerU2, bigIntegerU3);
            }
            if (sH0 != 2) {
                if (sH0 != 3) {
                    throw new TlsFatalAlert((short) 47);
                }
                int iB0 = i1.b0(inputStream);
                if (!t.a(iB0)) {
                    throw new TlsFatalAlert((short) 47);
                }
                d(iArr, iB0);
                return n(iB0);
            }
            d(iArr, 65282);
            int iB02 = i1.b0(inputStream);
            short sH02 = i1.h0(inputStream);
            if (!r.a(sH02)) {
                throw new TlsFatalAlert((short) 47);
            }
            int iS3 = s(iB02, inputStream);
            if (sH02 == 2) {
                iS = s(iB02, inputStream);
                iS2 = s(iB02, inputStream);
            } else {
                iS = -1;
                iS2 = -1;
            }
            BigInteger bigIntegerT3 = t(iB02, inputStream);
            BigInteger bigIntegerT4 = t(iB02, inputStream);
            byte[] bArrA02 = i1.a0(inputStream);
            BigInteger bigIntegerU4 = u(inputStream);
            BigInteger bigIntegerU5 = u(inputStream);
            if (sH02 == 2) {
                bigInteger = bigIntegerU4;
                eVar = new d.e(iB02, iS3, iS, iS2, bigIntegerT3, bigIntegerT4, bigIntegerU4, bigIntegerU5);
            } else {
                bigInteger = bigIntegerU4;
                eVar = new d.e(iB02, iS3, bigIntegerT3, bigIntegerT4, bigInteger, bigIntegerU5);
            }
            return new vi0.n(eVar, i(sArr, eVar, bArrA02), bigInteger, bigIntegerU5);
        } catch (RuntimeException e11) {
            throw new TlsFatalAlert((short) 47, e11);
        }
    }

    public static int[] w(byte[] bArr) throws IOException {
        if (bArr == null) {
            throw new IllegalArgumentException("'extensionData' cannot be null");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        int iB0 = i1.b0(byteArrayInputStream);
        if (iB0 < 2 || (iB0 & 1) != 0) {
            throw new TlsFatalAlert((short) 50);
        }
        int[] iArrD0 = i1.d0(iB0 / 2, byteArrayInputStream);
        d1.c(byteArrayInputStream);
        return iArrD0;
    }

    public static short[] x(byte[] bArr) throws IOException {
        if (bArr == null) {
            throw new IllegalArgumentException("'extensionData' cannot be null");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        short sH0 = i1.h0(byteArrayInputStream);
        if (sH0 < 1) {
            throw new TlsFatalAlert((short) 50);
        }
        short[] sArrJ0 = i1.j0(sH0, byteArrayInputStream);
        d1.c(byteArrayInputStream);
        if (org.bouncycastle.util.a.q(sArrJ0, (short) 0)) {
            return sArrJ0;
        }
        throw new TlsFatalAlert((short) 47);
    }

    public static byte[] y(short[] sArr, hj0.h hVar) throws IOException {
        boolean zP;
        short s11;
        hj0.d dVarI = hVar.i();
        if (hj0.b.i(dVarI)) {
            s11 = 1;
        } else {
            if (!hj0.b.g(dVarI)) {
                zP = false;
                return hVar.l(zP);
            }
            s11 = 2;
        }
        zP = p(sArr, s11);
        return hVar.l(zP);
    }

    public static vi0.t z(vi0.t tVar) throws IOException {
        return tVar;
    }
}
