package hj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f77434a = {13, 41, 121, 337, 897, 2305};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f77435b = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f77436c = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h[] f77437d = new h[0];

    static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f77438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f77439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f77440c;

        a(v vVar, i iVar, boolean z11) {
            this.f77438a = vVar;
            this.f77439b = iVar;
            this.f77440c = z11;
        }

        @Override // hj0.o
        public p a(p pVar) {
            v vVar = new v();
            h hVarC = this.f77438a.c();
            if (hVarC != null) {
                vVar.f(this.f77439b.a(hVarC));
            }
            h[] hVarArrA = this.f77438a.a();
            int length = hVarArrA.length;
            h[] hVarArr = new h[length];
            for (int i11 = 0; i11 < hVarArrA.length; i11++) {
                hVarArr[i11] = this.f77439b.a(hVarArrA[i11]);
            }
            vVar.d(hVarArr);
            if (this.f77440c) {
                h[] hVarArr2 = new h[length];
                for (int i12 = 0; i12 < length; i12++) {
                    hVarArr2[i12] = hVarArr[i12].z();
                }
                vVar.e(hVarArr2);
            }
            return vVar;
        }
    }

    static class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f77441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f77442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f77443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f77444d;

        b(int i11, boolean z11, h hVar, d dVar) {
            this.f77441a = i11;
            this.f77442b = z11;
            this.f77443c = hVar;
            this.f77444d = dVar;
        }

        private boolean b(v vVar, int i11, boolean z11) {
            return vVar != null && c(vVar.a(), i11) && (!z11 || c(vVar.b(), i11));
        }

        private boolean c(h[] hVarArr, int i11) {
            return hVarArr != null && hVarArr.length >= i11;
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x00c2 A[PHI: r12
  0x00c2: PHI (r12v6 hj0.h) = (r12v4 hj0.h), (r12v9 hj0.h), (r12v9 hj0.h), (r12v9 hj0.h), (r12v9 hj0.h) binds: [B:25:0x0064, B:27:0x0070, B:29:0x0078, B:31:0x0082, B:37:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00ea A[LOOP:1: B:54:0x00e8->B:55:0x00ea, LOOP_END] */
        @Override // hj0.o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public hj0.p a(hj0.p r12) {
            /*
                Method dump skipped, instruction units count: 260
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: hj0.w.b.a(hj0.p):hj0.p");
        }
    }

    public static int[] c(BigInteger bigInteger) {
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        if (bigInteger.signum() == 0) {
            return f77436c;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength();
        int i11 = iBitLength >> 1;
        int[] iArr = new int[i11];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i12 = iBitLength - 1;
        int i13 = 0;
        int i14 = 1;
        int i15 = 0;
        while (i14 < i12) {
            if (bigIntegerXor.testBit(i14)) {
                iArr[i13] = i15 | ((bigInteger.testBit(i14) ? -1 : 1) << 16);
                i14++;
                i15 = 1;
                i13++;
            } else {
                i15++;
            }
            i14++;
        }
        int i16 = i13 + 1;
        iArr[i13] = 65536 | i15;
        return i11 > i16 ? p(iArr, i16) : iArr;
    }

    public static int[] d(int i11, BigInteger bigInteger) {
        if (i11 == 2) {
            return c(bigInteger);
        }
        if (i11 < 2 || i11 > 16) {
            throw new IllegalArgumentException("'width' must be in the range [2, 16]");
        }
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        if (bigInteger.signum() == 0) {
            return f77436c;
        }
        int iBitLength = (bigInteger.bitLength() / i11) + 1;
        int[] iArr = new int[iBitLength];
        int i12 = 1 << i11;
        int i13 = i12 - 1;
        int i14 = i12 >>> 1;
        int i15 = 0;
        int i16 = 0;
        boolean z11 = false;
        while (i15 <= bigInteger.bitLength()) {
            if (bigInteger.testBit(i15) == z11) {
                i15++;
            } else {
                bigInteger = bigInteger.shiftRight(i15);
                int iIntValue = bigInteger.intValue() & i13;
                if (z11) {
                    iIntValue++;
                }
                z11 = (iIntValue & i14) != 0;
                if (z11) {
                    iIntValue -= i12;
                }
                if (i16 > 0) {
                    i15--;
                }
                iArr[i16] = i15 | (iIntValue << 16);
                i15 = i11;
                i16++;
            }
        }
        return iBitLength > i16 ? p(iArr, i16) : iArr;
    }

    public static byte[] e(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return f77435b;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength() - 1;
        byte[] bArr = new byte[iBitLength];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i11 = 1;
        while (i11 < iBitLength) {
            if (bigIntegerXor.testBit(i11)) {
                bArr[i11 - 1] = (byte) (bigInteger.testBit(i11) ? -1 : 1);
                i11++;
            }
            i11++;
        }
        bArr[iBitLength - 1] = 1;
        return bArr;
    }

    public static byte[] f(int i11, BigInteger bigInteger) {
        if (i11 == 2) {
            return e(bigInteger);
        }
        if (i11 < 2 || i11 > 8) {
            throw new IllegalArgumentException("'width' must be in the range [2, 8]");
        }
        if (bigInteger.signum() == 0) {
            return f77435b;
        }
        int iBitLength = bigInteger.bitLength() + 1;
        byte[] bArr = new byte[iBitLength];
        int i12 = 1 << i11;
        int i13 = i12 - 1;
        int i14 = i12 >>> 1;
        int i15 = 0;
        int i16 = 0;
        boolean z11 = false;
        while (i15 <= bigInteger.bitLength()) {
            if (bigInteger.testBit(i15) == z11) {
                i15++;
            } else {
                bigInteger = bigInteger.shiftRight(i15);
                int iIntValue = bigInteger.intValue() & i13;
                if (z11) {
                    iIntValue++;
                }
                z11 = (iIntValue & i14) != 0;
                if (z11) {
                    iIntValue -= i12;
                }
                if (i16 > 0) {
                    i15--;
                }
                int i17 = i16 + i15;
                bArr[i17] = (byte) iIntValue;
                i16 = i17 + 1;
                i15 = i11;
            }
        }
        return iBitLength > i16 ? o(bArr, i16) : bArr;
    }

    public static int g(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return 0;
        }
        return bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    public static v h(h hVar) {
        return i(hVar.i().x(hVar, "bc_wnaf"));
    }

    public static v i(p pVar) {
        if (pVar instanceof v) {
            return (v) pVar;
        }
        return null;
    }

    public static int j(int i11) {
        return k(i11, f77434a);
    }

    public static int k(int i11, int[] iArr) {
        int i12 = 0;
        while (i12 < iArr.length && i11 >= iArr[i12]) {
            i12++;
        }
        return i12 + 2;
    }

    public static h l(h hVar, int i11, boolean z11, i iVar) {
        d dVarI = hVar.i();
        v vVarM = m(hVar, i11, z11);
        h hVarA = iVar.a(hVar);
        dVarI.B(hVarA, "bc_wnaf", new a(vVarM, iVar, z11));
        return hVarA;
    }

    public static v m(h hVar, int i11, boolean z11) {
        d dVarI = hVar.i();
        return (v) dVarI.B(hVar, "bc_wnaf", new b(i11, z11, hVar, dVarI));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h[] n(h[] hVarArr, int i11) {
        h[] hVarArr2 = new h[i11];
        System.arraycopy(hVarArr, 0, hVarArr2, 0, hVarArr.length);
        return hVarArr2;
    }

    private static byte[] o(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return bArr2;
    }

    private static int[] p(int[] iArr, int i11) {
        int[] iArr2 = new int[i11];
        System.arraycopy(iArr, 0, iArr2, 0, i11);
        return iArr2;
    }
}
