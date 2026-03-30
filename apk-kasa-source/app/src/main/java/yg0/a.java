package yg0;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import yg0.b;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes8.dex */
public class a extends b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final byte[] f93348l = {13, 10};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f93349m = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f93350n = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f93351o = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, HttpConstants.COLON, HttpConstants.SEMICOLON, 60, HttpConstants.EQUALS, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, BinaryMemcacheOpcodes.PREPEND, 16, 17, BinaryMemcacheOpcodes.ADDQ, BinaryMemcacheOpcodes.REPLACEQ, BinaryMemcacheOpcodes.DELETEQ, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, -1, -1, -1, -1, 63, -1, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, 32, BinaryMemcacheOpcodes.SASL_AUTH, 34, BinaryMemcacheOpcodes.GATK, BinaryMemcacheOpcodes.GATKQ, 37, 38, 39, 40, 41, 42, 43, HttpConstants.COMMA, 45, 46, 47, 48, 49, 50, 51};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f93352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f93353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f93354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f93355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f93356k;

    public a() {
        this(0);
    }

    public static byte[] n(byte[] bArr) {
        return new a().d(bArr);
    }

    public static byte[] o(byte[] bArr) {
        return p(bArr, false);
    }

    public static byte[] p(byte[] bArr, boolean z11) {
        return q(bArr, z11, false);
    }

    public static byte[] q(byte[] bArr, boolean z11, boolean z12) {
        return r(bArr, z11, z12, Integer.MAX_VALUE);
    }

    public static byte[] r(byte[] bArr, boolean z11, boolean z12, int i11) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = z11 ? new a(z12) : new a(0, f93348l, z12);
        long j11 = aVar.j(bArr);
        if (j11 <= i11) {
            return aVar.f(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + j11 + ") than the specified maximum size of " + i11);
    }

    @Override // yg0.b
    void c(byte[] bArr, int i11, int i12, b.a aVar) {
        byte b11;
        if (aVar.f93368f) {
            return;
        }
        if (i12 < 0) {
            aVar.f93368f = true;
        }
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                break;
            }
            byte[] bArrH = h(this.f93355j, aVar);
            int i14 = i11 + 1;
            byte b12 = bArr[i11];
            if (b12 == this.f93358b) {
                aVar.f93368f = true;
                break;
            }
            if (b12 >= 0) {
                byte[] bArr2 = f93351o;
                if (b12 < bArr2.length && (b11 = bArr2[b12]) >= 0) {
                    int i15 = (aVar.f93370h + 1) % 4;
                    aVar.f93370h = i15;
                    int i16 = (aVar.f93363a << 6) + b11;
                    aVar.f93363a = i16;
                    if (i15 == 0) {
                        int i17 = aVar.f93366d;
                        int i18 = i17 + 1;
                        bArrH[i17] = (byte) ((i16 >> 16) & 255);
                        int i19 = i18 + 1;
                        bArrH[i18] = (byte) ((i16 >> 8) & 255);
                        aVar.f93366d = i19 + 1;
                        bArrH[i19] = (byte) (i16 & 255);
                    }
                }
            }
            i13++;
            i11 = i14;
        }
        if (!aVar.f93368f || aVar.f93370h == 0) {
            return;
        }
        byte[] bArrH2 = h(this.f93355j, aVar);
        int i21 = aVar.f93370h;
        if (i21 != 1) {
            if (i21 == 2) {
                int i22 = aVar.f93363a >> 4;
                aVar.f93363a = i22;
                int i23 = aVar.f93366d;
                aVar.f93366d = i23 + 1;
                bArrH2[i23] = (byte) (i22 & 255);
                return;
            }
            if (i21 != 3) {
                throw new IllegalStateException("Impossible modulus " + aVar.f93370h);
            }
            int i24 = aVar.f93363a >> 2;
            aVar.f93363a = i24;
            int i25 = aVar.f93366d;
            int i26 = i25 + 1;
            bArrH2[i25] = (byte) ((i24 >> 8) & 255);
            aVar.f93366d = i26 + 1;
            bArrH2[i26] = (byte) (i24 & 255);
        }
    }

    @Override // yg0.b
    void e(byte[] bArr, int i11, int i12, b.a aVar) {
        if (aVar.f93368f) {
            return;
        }
        if (i12 >= 0) {
            int i13 = 0;
            while (i13 < i12) {
                byte[] bArrH = h(this.f93356k, aVar);
                int i14 = (aVar.f93370h + 1) % 3;
                aVar.f93370h = i14;
                int i15 = i11 + 1;
                int i16 = bArr[i11];
                if (i16 < 0) {
                    i16 += 256;
                }
                int i17 = (aVar.f93363a << 8) + i16;
                aVar.f93363a = i17;
                if (i14 == 0) {
                    int i18 = aVar.f93366d;
                    int i19 = i18 + 1;
                    byte[] bArr2 = this.f93352g;
                    bArrH[i18] = bArr2[(i17 >> 18) & 63];
                    int i21 = i19 + 1;
                    bArrH[i19] = bArr2[(i17 >> 12) & 63];
                    int i22 = i21 + 1;
                    bArrH[i21] = bArr2[(i17 >> 6) & 63];
                    int i23 = i22 + 1;
                    aVar.f93366d = i23;
                    bArrH[i22] = bArr2[i17 & 63];
                    int i24 = aVar.f93369g + 4;
                    aVar.f93369g = i24;
                    int i25 = this.f93361e;
                    if (i25 > 0 && i25 <= i24) {
                        byte[] bArr3 = this.f93354i;
                        System.arraycopy(bArr3, 0, bArrH, i23, bArr3.length);
                        aVar.f93366d += this.f93354i.length;
                        aVar.f93369g = 0;
                    }
                }
                i13++;
                i11 = i15;
            }
            return;
        }
        aVar.f93368f = true;
        if (aVar.f93370h == 0 && this.f93361e == 0) {
            return;
        }
        byte[] bArrH2 = h(this.f93356k, aVar);
        int i26 = aVar.f93366d;
        int i27 = aVar.f93370h;
        if (i27 != 0) {
            if (i27 == 1) {
                int i28 = i26 + 1;
                byte[] bArr4 = this.f93352g;
                int i29 = aVar.f93363a;
                bArrH2[i26] = bArr4[(i29 >> 2) & 63];
                int i31 = i28 + 1;
                aVar.f93366d = i31;
                bArrH2[i28] = bArr4[(i29 << 4) & 63];
                if (bArr4 == f93349m) {
                    int i32 = i31 + 1;
                    byte b11 = this.f93358b;
                    bArrH2[i31] = b11;
                    aVar.f93366d = i32 + 1;
                    bArrH2[i32] = b11;
                }
            } else {
                if (i27 != 2) {
                    throw new IllegalStateException("Impossible modulus " + aVar.f93370h);
                }
                int i33 = i26 + 1;
                byte[] bArr5 = this.f93352g;
                int i34 = aVar.f93363a;
                bArrH2[i26] = bArr5[(i34 >> 10) & 63];
                int i35 = i33 + 1;
                bArrH2[i33] = bArr5[(i34 >> 4) & 63];
                int i36 = i35 + 1;
                aVar.f93366d = i36;
                bArrH2[i35] = bArr5[(i34 << 2) & 63];
                if (bArr5 == f93349m) {
                    aVar.f93366d = i36 + 1;
                    bArrH2[i36] = this.f93358b;
                }
            }
        }
        int i37 = aVar.f93369g;
        int i38 = aVar.f93366d;
        int i39 = i37 + (i38 - i26);
        aVar.f93369g = i39;
        if (this.f93361e <= 0 || i39 <= 0) {
            return;
        }
        byte[] bArr6 = this.f93354i;
        System.arraycopy(bArr6, 0, bArrH2, i38, bArr6.length);
        aVar.f93366d += this.f93354i.length;
    }

    @Override // yg0.b
    protected boolean k(byte b11) {
        if (b11 >= 0) {
            byte[] bArr = this.f93353h;
            if (b11 < bArr.length && bArr[b11] != -1) {
                return true;
            }
        }
        return false;
    }

    public a(boolean z11) {
        this(76, f93348l, z11);
    }

    public a(int i11) {
        this(i11, f93348l);
    }

    public a(int i11, byte[] bArr) {
        this(i11, bArr, false);
    }

    public a(int i11, byte[] bArr, boolean z11) {
        super(3, 4, i11, bArr == null ? 0 : bArr.length);
        this.f93353h = f93351o;
        if (bArr != null) {
            if (b(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + c.b(bArr) + "]");
            }
            if (i11 > 0) {
                this.f93356k = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.f93354i = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.f93356k = 4;
                this.f93354i = null;
            }
        } else {
            this.f93356k = 4;
            this.f93354i = null;
        }
        this.f93355j = this.f93356k - 1;
        this.f93352g = z11 ? f93350n : f93349m;
    }
}
