package org.bouncycastle.crypto.tls;

import androidx.core.view.MotionEventCompat;
import androidx.databinding.library.baseAdapters.BR;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Primitive;

/* JADX INFO: loaded from: classes8.dex */
public class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f85145a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final short[] f85146b = new short[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f85147c = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f85148d = new long[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Integer f85149e = org.bouncycastle.util.d.b(13);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final byte[] f85150f = {67, 76, 78, 84};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final byte[] f85151g = {83, 82, 86, 82};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final byte[][] f85152h = u();

    /* JADX WARN: Removed duplicated region for block: B:40:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int A(int r3) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 768
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.tls.i1.A(int):int");
    }

    public static void A0(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) (i11 >>> 16);
        bArr[i12 + 1] = (byte) (i11 >>> 8);
        bArr[i12 + 2] = (byte) i11;
    }

    public static byte[] B(Hashtable hashtable, Integer num) {
        if (hashtable == null) {
            return null;
        }
        return (byte[]) hashtable.get(num);
    }

    public static void B0(long j11, byte[] bArr, int i11) {
        bArr[i11] = (byte) (j11 >>> 56);
        bArr[i11 + 1] = (byte) (j11 >>> 48);
        bArr[i11 + 2] = (byte) (j11 >>> 40);
        bArr[i11 + 3] = (byte) (j11 >>> 32);
        bArr[i11 + 4] = (byte) (j11 >>> 24);
        bArr[i11 + 5] = (byte) (j11 >>> 16);
        bArr[i11 + 6] = (byte) (j11 >>> 8);
        bArr[i11 + 7] = (byte) j11;
    }

    public static short C(int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("legacy PRF not a valid algorithm");
        }
        if (i11 == 1) {
            return (short) 4;
        }
        if (i11 == 2) {
            return (short) 5;
        }
        throw new IllegalArgumentException("unknown PRFAlgorithm");
    }

    public static void C0(int i11, OutputStream outputStream) throws IOException {
        outputStream.write(i11);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0053 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int D(int r2) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.tls.i1.D(int):int");
    }

    public static void D0(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int E(int r4) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.tls.i1.E(int):int");
    }

    public static void E0(short s11, OutputStream outputStream) throws IOException {
        outputStream.write(s11);
    }

    public static w F(int i11) {
        switch (i11) {
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
                break;
            default:
                switch (i11) {
                    case 103:
                    case 104:
                    case 105:
                    case 106:
                    case 107:
                    case 108:
                    case 109:
                        break;
                    default:
                        switch (i11) {
                            case BR.openQuestion2 /* 156 */:
                            case BR.openQuestion3 /* 157 */:
                            case BR.playProperly /* 158 */:
                            case BR.playVM /* 159 */:
                            case BR.playbackViewModel /* 160 */:
                            case BR.position /* 161 */:
                            case BR.positionName /* 162 */:
                            case BR.presenter /* 163 */:
                            case BR.previewCoverEvent /* 164 */:
                            case BR.previewCoverVisibility /* 165 */:
                            case BR.privacyOnHintText /* 166 */:
                            case BR.privacyPolicyChecked /* 167 */:
                            case BR.rearranging /* 168 */:
                            case BR.recommendVisible /* 169 */:
                            case BR.recordDuration /* 170 */:
                            case BR.relayEventSubject /* 171 */:
                            case BR.resolutionEventSubject /* 172 */:
                            case BR.resolutionVisible /* 173 */:
                                break;
                            default:
                                switch (i11) {
                                    case BR.sirenDuration /* 186 */:
                                    case BR.smartInfo /* 187 */:
                                    case BR.sortMode /* 188 */:
                                    case BR.sortable /* 189 */:
                                    case BR.specialFunctionVisiable /* 190 */:
                                    case BR.speedTagLiveData /* 191 */:
                                    case BR.speedTagValue /* 192 */:
                                    case BR.speedTagVisible /* 193 */:
                                    case BR.ssid /* 194 */:
                                    case BR.step /* 195 */:
                                    case BR.stopTrackingListener /* 196 */:
                                    case BR.streamBitrateEventSubject /* 197 */:
                                        break;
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
                                                break;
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
                                                    case 49274:
                                                    case 49275:
                                                    case 49276:
                                                    case 49277:
                                                    case 49278:
                                                    case 49279:
                                                    case 49280:
                                                    case 49281:
                                                    case 49282:
                                                    case 49283:
                                                    case 49284:
                                                    case 49285:
                                                    case 49286:
                                                    case 49287:
                                                    case 49288:
                                                    case 49289:
                                                    case 49290:
                                                    case 49291:
                                                    case 49292:
                                                    case 49293:
                                                    case 49294:
                                                    case 49295:
                                                    case 49296:
                                                    case 49297:
                                                    case 49298:
                                                    case 49299:
                                                        break;
                                                    default:
                                                        switch (i11) {
                                                            case 49308:
                                                            case 49309:
                                                            case 49310:
                                                            case 49311:
                                                            case 49312:
                                                            case 49313:
                                                            case 49314:
                                                            case 49315:
                                                            case 49316:
                                                            case 49317:
                                                            case 49318:
                                                            case 49319:
                                                            case 49320:
                                                            case 49321:
                                                            case 49322:
                                                            case 49323:
                                                            case 49324:
                                                            case 49325:
                                                            case 49326:
                                                            case 49327:
                                                                break;
                                                            default:
                                                                switch (i11) {
                                                                    case 52392:
                                                                    case 52393:
                                                                    case 52394:
                                                                    case 52395:
                                                                    case 52396:
                                                                    case 52397:
                                                                    case 52398:
                                                                        break;
                                                                    default:
                                                                        switch (i11) {
                                                                            case MotionEventCompat.ACTION_POINTER_INDEX_MASK /* 65280 */:
                                                                            case 65281:
                                                                            case 65282:
                                                                            case 65283:
                                                                            case 65284:
                                                                            case 65285:
                                                                                break;
                                                                            default:
                                                                                switch (i11) {
                                                                                    case 65296:
                                                                                    case 65297:
                                                                                    case 65298:
                                                                                    case 65299:
                                                                                    case 65300:
                                                                                    case 65301:
                                                                                        break;
                                                                                    default:
                                                                                        return w.f85201c;
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
        return w.f85204f;
    }

    public static void F0(short s11, byte[] bArr, int i11) {
        bArr[i11] = (byte) s11;
    }

    public static boolean G(Hashtable hashtable, Integer num, short s11) throws IOException {
        byte[] bArrB = B(hashtable, num);
        if (bArrB == null) {
            return false;
        }
        if (bArrB.length == 0) {
            return true;
        }
        throw new TlsFatalAlert(s11);
    }

    public static void G0(short[] sArr, OutputStream outputStream) throws IOException {
        for (short s11 : sArr) {
            E0(s11, outputStream);
        }
    }

    static void H(org.bouncycastle.crypto.g gVar, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        ri0.b bVar = new ri0.b(gVar);
        bVar.d(new vi0.g0(bArr));
        int iG = gVar.g();
        int length = ((bArr3.length + iG) - 1) / iG;
        int iA = bVar.a();
        byte[] bArr4 = new byte[iA];
        byte[] bArr5 = new byte[bVar.a()];
        byte[] bArr6 = bArr2;
        int i11 = 0;
        while (i11 < length) {
            bVar.update(bArr6, 0, bArr6.length);
            bVar.doFinal(bArr4, 0);
            bVar.update(bArr4, 0, iA);
            bVar.update(bArr2, 0, bArr2.length);
            bVar.doFinal(bArr5, 0);
            int i12 = iG * i11;
            System.arraycopy(bArr5, 0, bArr3, i12, Math.min(iG, bArr3.length - i12));
            i11++;
            bArr6 = bArr4;
        }
    }

    public static void H0(short[] sArr, byte[] bArr, int i11) throws IOException {
        for (short s11 : sArr) {
            F0(s11, bArr, i11);
            i11++;
        }
    }

    public static boolean I(int i11) throws IOException {
        return 1 == v(i11);
    }

    public static void I0(short[] sArr, OutputStream outputStream) throws IOException {
        k(sArr.length);
        C0(sArr.length, outputStream);
        G0(sArr, outputStream);
    }

    public static boolean J(n0 n0Var) {
        return n0Var.b().i();
    }

    public static void J0(short[] sArr, byte[] bArr, int i11) throws IOException {
        k(sArr.length);
        D0(sArr.length, bArr, i11);
        H0(sArr, bArr, i11 + 1);
    }

    public static boolean K(w wVar) {
        return w.f85204f.h(wVar.c());
    }

    public static void K0(w wVar, OutputStream outputStream) throws IOException {
        outputStream.write(wVar.d());
        outputStream.write(wVar.e());
    }

    public static boolean L(w wVar) {
        return w.f85203e.h(wVar.c());
    }

    public static void L0(w wVar, byte[] bArr, int i11) {
        bArr[i11] = (byte) wVar.d();
        bArr[i11 + 1] = (byte) wVar.e();
    }

    public static boolean M(n0 n0Var) {
        return L(n0Var.b());
    }

    public static boolean N(w wVar) {
        return w.f85204f.h(wVar.c());
    }

    public static boolean O(n0 n0Var) {
        return N(n0Var.b());
    }

    public static boolean P(int i11, w wVar) {
        return F(i11).h(wVar.c());
    }

    public static boolean Q(int i11) {
        return (65535 & i11) == i11;
    }

    public static boolean R(int i11) {
        return (16777215 & i11) == i11;
    }

    public static boolean S(int i11) {
        return (i11 & 255) == i11;
    }

    public static boolean T(short s11) {
        return (s11 & 255) == s11;
    }

    public static ASN1Primitive U(byte[] bArr) throws IOException {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(bArr);
        ASN1Primitive aSN1PrimitiveL = iVar.l();
        if (aSN1PrimitiveL == null) {
            throw new TlsFatalAlert((short) 50);
        }
        if (iVar.l() == null) {
            return aSN1PrimitiveL;
        }
        throw new TlsFatalAlert((short) 50);
    }

    public static byte[] V(int i11, InputStream inputStream) throws IOException {
        if (i11 < 1) {
            return f85145a;
        }
        byte[] bArr = new byte[i11];
        int iC = hk0.b.c(inputStream, bArr);
        if (iC == 0) {
            return null;
        }
        if (iC == i11) {
            return bArr;
        }
        throw new EOFException();
    }

    public static ASN1Primitive W(byte[] bArr) throws IOException {
        ASN1Primitive aSN1PrimitiveU = U(bArr);
        if (org.bouncycastle.util.a.c(aSN1PrimitiveU.f("DER"), bArr)) {
            return aSN1PrimitiveU;
        }
        throw new TlsFatalAlert((short) 50);
    }

    public static byte[] X(int i11, InputStream inputStream) throws IOException {
        if (i11 < 1) {
            return f85145a;
        }
        byte[] bArr = new byte[i11];
        if (i11 == hk0.b.c(inputStream, bArr)) {
            return bArr;
        }
        throw new EOFException();
    }

    public static byte[] Y(InputStream inputStream) throws IOException {
        return X(b0(inputStream), inputStream);
    }

    public static byte[] Z(InputStream inputStream) throws IOException {
        return X(e0(inputStream), inputStream);
    }

    public static byte[] a(n0 n0Var, byte[] bArr, String str, byte[] bArr2, int i11) {
        if (n0Var.b().i()) {
            throw new IllegalStateException("No PRF available for SSLv3 session");
        }
        byte[] bArrE = org.bouncycastle.util.i.e(str);
        byte[] bArrM = m(bArrE, bArr2);
        int iG = n0Var.e().g();
        if (iG == 0) {
            return b(bArr, bArrE, bArrM, i11);
        }
        byte[] bArr3 = new byte[i11];
        H(o(iG), bArr, bArrM, bArr3);
        return bArr3;
    }

    public static byte[] a0(InputStream inputStream) throws IOException {
        return X(h0(inputStream), inputStream);
    }

    static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11) {
        int length = (bArr.length + 1) / 2;
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[length];
        System.arraycopy(bArr, 0, bArr4, 0, length);
        System.arraycopy(bArr, bArr.length - length, bArr5, 0, length);
        byte[] bArr6 = new byte[i11];
        byte[] bArr7 = new byte[i11];
        H(n((short) 1), bArr4, bArr3, bArr6);
        H(n((short) 2), bArr5, bArr3, bArr7);
        for (int i12 = 0; i12 < i11; i12++) {
            bArr6[i12] = (byte) (bArr6[i12] ^ bArr7[i12]);
        }
        return bArr6;
    }

    public static int b0(InputStream inputStream) throws IOException {
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        if (i12 >= 0) {
            return i12 | (i11 << 8);
        }
        throw new EOFException();
    }

    public static void c(Hashtable hashtable, Vector vector) throws IOException {
        hashtable.put(f85149e, p(vector));
    }

    public static int c0(byte[] bArr, int i11) {
        return (bArr[i11 + 1] & 255) | ((bArr[i11] & 255) << 8);
    }

    static byte[] d(n0 n0Var, int i11) {
        z zVarE = n0Var.e();
        byte[] bArrE = zVarE.e();
        byte[] bArrM = m(zVarE.i(), zVarE.c());
        return J(n0Var) ? e(bArrE, bArrM, i11) : a(n0Var, bArrE, "key expansion", bArrM, i11);
    }

    public static int[] d0(int i11, InputStream inputStream) throws IOException {
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = b0(inputStream);
        }
        return iArr;
    }

    static byte[] e(byte[] bArr, byte[] bArr2, int i11) {
        org.bouncycastle.crypto.g gVarN = n((short) 1);
        org.bouncycastle.crypto.g gVarN2 = n((short) 2);
        int iG = gVarN.g();
        int iG2 = gVarN2.g();
        byte[] bArr3 = new byte[iG2];
        byte[] bArr4 = new byte[i11 + iG];
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            byte[] bArr5 = f85152h[i13];
            gVarN2.update(bArr5, 0, bArr5.length);
            gVarN2.update(bArr, 0, bArr.length);
            gVarN2.update(bArr2, 0, bArr2.length);
            gVarN2.doFinal(bArr3, 0);
            gVarN.update(bArr, 0, bArr.length);
            gVarN.update(bArr3, 0, iG2);
            gVarN.doFinal(bArr4, i12);
            i12 += iG;
            i13++;
        }
        return org.bouncycastle.util.a.s(bArr4, 0, i11);
    }

    public static int e0(InputStream inputStream) throws IOException {
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        int i13 = inputStream.read();
        if (i13 >= 0) {
            return i13 | (i11 << 16) | (i12 << 8);
        }
        throw new EOFException();
    }

    static byte[] f(n0 n0Var, byte[] bArr) {
        z zVarE = n0Var.e();
        byte[] bArrJ = zVarE.l() ? zVarE.j() : m(zVarE.c(), zVarE.i());
        if (J(n0Var)) {
            return g(bArr, bArrJ);
        }
        return a(n0Var, bArr, zVarE.l() ? "extended master secret" : "master secret", bArrJ, 48);
    }

    public static int f0(byte[] bArr, int i11) {
        int i12 = (bArr[i11] & 255) << 16;
        int i13 = i11 + 1;
        return (bArr[i13 + 1] & 255) | i12 | ((bArr[i13] & 255) << 8);
    }

    static byte[] g(byte[] bArr, byte[] bArr2) {
        org.bouncycastle.crypto.g gVarN = n((short) 1);
        org.bouncycastle.crypto.g gVarN2 = n((short) 2);
        int iG = gVarN.g();
        int iG2 = gVarN2.g();
        byte[] bArr3 = new byte[iG2];
        byte[] bArr4 = new byte[iG * 3];
        int i11 = 0;
        for (int i12 = 0; i12 < 3; i12++) {
            byte[] bArr5 = f85152h[i12];
            gVarN2.update(bArr5, 0, bArr5.length);
            gVarN2.update(bArr, 0, bArr.length);
            gVarN2.update(bArr2, 0, bArr2.length);
            gVarN2.doFinal(bArr3, 0);
            gVarN.update(bArr, 0, bArr.length);
            gVarN.update(bArr3, 0, iG2);
            gVarN.doFinal(bArr4, i11);
            i11 += iG;
        }
        return bArr4;
    }

    public static long g0(InputStream inputStream) throws IOException {
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        int i13 = inputStream.read();
        int i14 = inputStream.read();
        if (i14 >= 0) {
            return ((long) (i14 | (i11 << 24) | (i12 << 16) | (i13 << 8))) & 4294967295L;
        }
        throw new EOFException();
    }

    static byte[] h(n0 n0Var, String str, byte[] bArr) {
        if (J(n0Var)) {
            return bArr;
        }
        z zVarE = n0Var.e();
        return a(n0Var, zVarE.e(), str, bArr, zVarE.k());
    }

    public static short h0(InputStream inputStream) throws IOException {
        int i11 = inputStream.read();
        if (i11 >= 0) {
            return (short) i11;
        }
        throw new EOFException();
    }

    public static void i(int i11) throws IOException {
        if (!Q(i11)) {
            throw new TlsFatalAlert((short) 80);
        }
    }

    public static short i0(byte[] bArr, int i11) {
        return (short) (bArr[i11] & 255);
    }

    public static void j(int i11) throws IOException {
        if (!R(i11)) {
            throw new TlsFatalAlert((short) 80);
        }
    }

    public static short[] j0(int i11, InputStream inputStream) throws IOException {
        short[] sArr = new short[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            sArr[i12] = h0(inputStream);
        }
        return sArr;
    }

    public static void k(int i11) throws IOException {
        if (!S(i11)) {
            throw new TlsFatalAlert((short) 80);
        }
    }

    public static w k0(InputStream inputStream) throws IOException {
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        if (i12 >= 0) {
            return w.b(i11, i12);
        }
        throw new EOFException();
    }

    public static org.bouncycastle.crypto.g l(short s11, org.bouncycastle.crypto.g gVar) {
        switch (s11) {
            case 1:
                return new mi0.d((mi0.d) gVar);
            case 2:
                return new mi0.e((mi0.e) gVar);
            case 3:
                return new mi0.f((mi0.f) gVar);
            case 4:
                return new mi0.g((mi0.g) gVar);
            case 5:
                return new mi0.h((mi0.h) gVar);
            case 6:
                return new mi0.i((mi0.i) gVar);
            default:
                throw new IllegalArgumentException("unknown HashAlgorithm");
        }
    }

    public static w l0(byte[] bArr, int i11) throws IOException {
        return w.b(bArr[i11] & 255, bArr[i11 + 1] & 255);
    }

    static byte[] m(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static int m0(byte[] bArr, int i11) throws IOException {
        return bArr[i11 + 1] | (bArr[i11] << 8);
    }

    public static org.bouncycastle.crypto.g n(short s11) {
        switch (s11) {
            case 1:
                return new mi0.d();
            case 2:
                return new mi0.e();
            case 3:
                return new mi0.f();
            case 4:
                return new mi0.g();
            case 5:
                return new mi0.h();
            case 6:
                return new mi0.i();
            default:
                throw new IllegalArgumentException("unknown HashAlgorithm");
        }
    }

    static void n0(ii0.h hVar, int i11) throws IOException {
        ii0.t tVarG;
        ii0.m mVarH = hVar.p().h();
        if (mVarH != null && (tVarG = ii0.t.g(mVarH)) != null && (tVarG.h()[0] & 255 & i11) != i11) {
            throw new TlsFatalAlert((short) 46);
        }
    }

    public static org.bouncycastle.crypto.g o(int i11) {
        return i11 != 0 ? n(C(i11)) : new m();
    }

    private static Vector o0(Object obj) {
        Vector vector = new Vector(1);
        vector.addElement(obj);
        return vector;
    }

    public static byte[] p(Vector vector) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        r(vector, false, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static void p0(byte[] bArr, int i11) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        bArr[i11] = (byte) (iCurrentTimeMillis >>> 24);
        bArr[i11 + 1] = (byte) (iCurrentTimeMillis >>> 16);
        bArr[i11 + 2] = (byte) (iCurrentTimeMillis >>> 8);
        bArr[i11 + 3] = (byte) iCurrentTimeMillis;
    }

    public static byte[] q(byte[] bArr) throws IOException {
        k(bArr.length);
        return org.bouncycastle.util.a.E(bArr, (byte) bArr.length);
    }

    public static void q0(byte[] bArr, OutputStream outputStream) throws IOException {
        i(bArr.length);
        t0(bArr.length, outputStream);
        outputStream.write(bArr);
    }

    public static void r(Vector vector, boolean z11, OutputStream outputStream) throws IOException {
        if (vector == null || vector.size() < 1 || vector.size() >= 32768) {
            throw new IllegalArgumentException("'supportedSignatureAlgorithms' must have length from 1 to (2^15 - 1)");
        }
        int size = vector.size() * 2;
        i(size);
        t0(size, outputStream);
        for (int i11 = 0; i11 < vector.size(); i11++) {
            b0 b0Var = (b0) vector.elementAt(i11);
            if (!z11 && b0Var.c() == 0) {
                throw new IllegalArgumentException("SignatureAlgorithm.anonymous MUST NOT appear in the signature_algorithms extension");
            }
            b0Var.a(outputStream);
        }
    }

    public static void r0(byte[] bArr, OutputStream outputStream) throws IOException {
        j(bArr.length);
        z0(bArr.length, outputStream);
        outputStream.write(bArr);
    }

    public static byte[] s(int[] iArr) throws IOException {
        byte[] bArr = new byte[(iArr.length * 2) + 2];
        y0(iArr, bArr, 0);
        return bArr;
    }

    public static void s0(byte[] bArr, OutputStream outputStream) throws IOException {
        k(bArr.length);
        C0(bArr.length, outputStream);
        outputStream.write(bArr);
    }

    public static byte[] t(short[] sArr) throws IOException {
        byte[] bArr = new byte[sArr.length + 1];
        J0(sArr, bArr, 0);
        return bArr;
    }

    public static void t0(int i11, OutputStream outputStream) throws IOException {
        outputStream.write(i11 >>> 8);
        outputStream.write(i11);
    }

    private static byte[][] u() {
        byte[][] bArr = new byte[10][];
        int i11 = 0;
        while (i11 < 10) {
            int i12 = i11 + 1;
            byte[] bArr2 = new byte[i12];
            org.bouncycastle.util.a.u(bArr2, (byte) (i11 + 65));
            bArr[i11] = bArr2;
            i11 = i12;
        }
        return bArr;
    }

    public static void u0(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) (i11 >>> 8);
        bArr[i12 + 1] = (byte) i11;
    }

    public static int v(int i11) throws IOException {
        int iA = A(i11);
        if (iA == 103 || iA == 104) {
            return 2;
        }
        switch (iA) {
            case 0:
            case 1:
            case 2:
                return 0;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 12:
            case 13:
            case 14:
                return 1;
            case 10:
            case 11:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return 2;
            default:
                throw new TlsFatalAlert((short) 80);
        }
    }

    public static void v0(int[] iArr, OutputStream outputStream) throws IOException {
        for (int i11 : iArr) {
            t0(i11, outputStream);
        }
    }

    public static Vector w() {
        return o0(new b0((short) 2, (short) 2));
    }

    public static void w0(int[] iArr, byte[] bArr, int i11) throws IOException {
        for (int i12 : iArr) {
            u0(i12, bArr, i11);
            i11 += 2;
        }
    }

    public static Vector x() {
        return o0(new b0((short) 2, (short) 3));
    }

    public static void x0(int[] iArr, OutputStream outputStream) throws IOException {
        int length = iArr.length * 2;
        i(length);
        t0(length, outputStream);
        v0(iArr, outputStream);
    }

    public static Vector y() {
        return o0(new b0((short) 2, (short) 1));
    }

    public static void y0(int[] iArr, byte[] bArr, int i11) throws IOException {
        int length = iArr.length * 2;
        i(length);
        u0(length, bArr, i11);
        w0(iArr, bArr, i11 + 2);
    }

    public static Vector z() {
        short[] sArr = {2, 3, 4, 5, 6};
        short[] sArr2 = {1, 2, 3};
        Vector vector = new Vector();
        for (int i11 = 0; i11 < 3; i11++) {
            for (int i12 = 0; i12 < 5; i12++) {
                vector.addElement(new b0(sArr[i12], sArr2[i11]));
            }
        }
        return vector;
    }

    public static void z0(int i11, OutputStream outputStream) throws IOException {
        outputStream.write((byte) (i11 >>> 16));
        outputStream.write((byte) (i11 >>> 8));
        outputStream.write((byte) i11);
    }
}
