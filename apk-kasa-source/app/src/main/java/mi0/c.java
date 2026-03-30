package mi0;

import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c implements org.bouncycastle.crypto.h, org.bouncycastle.util.e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final long[] f82928o = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f82929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f82931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f82932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected long f82933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected long f82934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long f82935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected long f82936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f82937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected long f82938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected long f82939k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected long f82940l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long[] f82941m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f82942n;

    protected c() {
        this.f82929a = new byte[8];
        this.f82941m = new long[80];
        this.f82930b = 0;
        reset();
    }

    private long l(long j11, long j12, long j13) {
        return ((~j11) & j13) ^ (j12 & j11);
    }

    private long m(long j11, long j12, long j13) {
        return ((j11 & j13) ^ (j11 & j12)) ^ (j12 & j13);
    }

    private long n(long j11) {
        return (j11 >>> 7) ^ (((j11 << 63) | (j11 >>> 1)) ^ ((j11 << 56) | (j11 >>> 8)));
    }

    private long o(long j11) {
        return (j11 >>> 6) ^ (((j11 << 45) | (j11 >>> 19)) ^ ((j11 << 3) | (j11 >>> 61)));
    }

    private long p(long j11) {
        return ((j11 >>> 39) | (j11 << 25)) ^ (((j11 << 36) | (j11 >>> 28)) ^ ((j11 << 30) | (j11 >>> 34)));
    }

    private long q(long j11) {
        return ((j11 >>> 41) | (j11 << 23)) ^ (((j11 << 50) | (j11 >>> 14)) ^ ((j11 << 46) | (j11 >>> 18)));
    }

    private void r() {
        long j11 = this.f82931c;
        if (j11 > 2305843009213693951L) {
            this.f82932d += j11 >>> 61;
            this.f82931c = j11 & 2305843009213693951L;
        }
    }

    @Override // org.bouncycastle.crypto.g
    public void c(byte b11) {
        byte[] bArr = this.f82929a;
        int i11 = this.f82930b;
        int i12 = i11 + 1;
        this.f82930b = i12;
        bArr[i11] = b11;
        if (i12 == bArr.length) {
            w(bArr, 0);
            this.f82930b = 0;
        }
        this.f82931c++;
    }

    @Override // org.bouncycastle.crypto.h
    public int i() {
        return 128;
    }

    @Override // org.bouncycastle.crypto.g
    public void reset() {
        this.f82931c = 0L;
        this.f82932d = 0L;
        int i11 = 0;
        this.f82930b = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f82929a;
            if (i12 >= bArr.length) {
                break;
            }
            bArr[i12] = 0;
            i12++;
        }
        this.f82942n = 0;
        while (true) {
            long[] jArr = this.f82941m;
            if (i11 == jArr.length) {
                return;
            }
            jArr[i11] = 0;
            i11++;
        }
    }

    protected void s(c cVar) {
        byte[] bArr = cVar.f82929a;
        System.arraycopy(bArr, 0, this.f82929a, 0, bArr.length);
        this.f82930b = cVar.f82930b;
        this.f82931c = cVar.f82931c;
        this.f82932d = cVar.f82932d;
        this.f82933e = cVar.f82933e;
        this.f82934f = cVar.f82934f;
        this.f82935g = cVar.f82935g;
        this.f82936h = cVar.f82936h;
        this.f82937i = cVar.f82937i;
        this.f82938j = cVar.f82938j;
        this.f82939k = cVar.f82939k;
        this.f82940l = cVar.f82940l;
        long[] jArr = cVar.f82941m;
        System.arraycopy(jArr, 0, this.f82941m, 0, jArr.length);
        this.f82942n = cVar.f82942n;
    }

    public void t() {
        r();
        long j11 = this.f82931c << 3;
        long j12 = this.f82932d;
        byte b11 = DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE;
        while (true) {
            c(b11);
            if (this.f82930b == 0) {
                v(j11, j12);
                u();
                return;
            }
            b11 = 0;
        }
    }

    protected void u() {
        r();
        for (int i11 = 16; i11 <= 79; i11++) {
            long[] jArr = this.f82941m;
            long jO = o(jArr[i11 - 2]);
            long[] jArr2 = this.f82941m;
            jArr[i11] = jO + jArr2[i11 - 7] + n(jArr2[i11 - 15]) + this.f82941m[i11 - 16];
        }
        long j11 = this.f82933e;
        long j12 = this.f82934f;
        long j13 = this.f82935g;
        long j14 = this.f82936h;
        long j15 = this.f82937i;
        long j16 = this.f82938j;
        long j17 = this.f82939k;
        long j18 = j16;
        long j19 = j14;
        int i12 = 0;
        long jP = j12;
        long j21 = j13;
        long j22 = j15;
        int i13 = 0;
        long j23 = this.f82940l;
        long j24 = j11;
        long j25 = j17;
        while (i13 < 10) {
            long j26 = j22;
            long jQ = q(j22) + l(j22, j18, j25);
            long[] jArr3 = f82928o;
            int i14 = i12 + 1;
            long j27 = j23 + jQ + jArr3[i12] + this.f82941m[i12];
            long j28 = j19 + j27;
            long jP2 = j27 + p(j24) + m(j24, jP, j21);
            int i15 = i14 + 1;
            long jQ2 = j25 + q(j28) + l(j28, j26, j18) + jArr3[i14] + this.f82941m[i14];
            long j29 = j21 + jQ2;
            long jP3 = jQ2 + p(jP2) + m(jP2, j24, jP);
            int i16 = i15 + 1;
            long jQ3 = j18 + q(j29) + l(j29, j28, j26) + jArr3[i15] + this.f82941m[i15];
            long j31 = jP + jQ3;
            long jP4 = jQ3 + p(jP3) + m(jP3, jP2, j24);
            int i17 = i16 + 1;
            long jQ4 = j26 + q(j31) + l(j31, j29, j28) + jArr3[i16] + this.f82941m[i16];
            long j32 = j24 + jQ4;
            long jP5 = jQ4 + p(jP4) + m(jP4, jP3, jP2);
            int i18 = i17 + 1;
            long jQ5 = j28 + q(j32) + l(j32, j31, j29) + jArr3[i17] + this.f82941m[i17];
            long j33 = jP2 + jQ5;
            long jP6 = jQ5 + p(jP5) + m(jP5, jP4, jP3);
            int i19 = i18 + 1;
            long jQ6 = j29 + q(j33) + l(j33, j32, j31) + jArr3[i18] + this.f82941m[i18];
            long j34 = jP3 + jQ6;
            long jP7 = jQ6 + p(jP6) + m(jP6, jP5, jP4);
            j25 = j34;
            int i21 = i19 + 1;
            long jQ7 = j31 + q(j34) + l(j34, j33, j32) + jArr3[i19] + this.f82941m[i19];
            long j35 = jP4 + jQ7;
            j18 = j35;
            jP = jQ7 + p(jP7) + m(jP7, jP6, jP5);
            long jQ8 = j32 + q(j35) + l(j35, j25, j33) + jArr3[i21] + this.f82941m[i21];
            long jP8 = jQ8 + p(jP) + m(jP, jP7, jP6);
            i13++;
            j22 = jP5 + jQ8;
            j21 = jP7;
            j23 = j33;
            j19 = jP6;
            i12 = i21 + 1;
            j24 = jP8;
        }
        this.f82933e += j24;
        this.f82934f += jP;
        this.f82935g += j21;
        this.f82936h += j19;
        this.f82937i += j22;
        this.f82938j += j18;
        this.f82939k += j25;
        this.f82940l += j23;
        this.f82942n = 0;
        for (int i22 = 0; i22 < 16; i22++) {
            this.f82941m[i22] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.g
    public void update(byte[] bArr, int i11, int i12) {
        while (this.f82930b != 0 && i12 > 0) {
            c(bArr[i11]);
            i11++;
            i12--;
        }
        while (i12 > this.f82929a.length) {
            w(bArr, i11);
            byte[] bArr2 = this.f82929a;
            i11 += bArr2.length;
            i12 -= bArr2.length;
            this.f82931c += (long) bArr2.length;
        }
        while (i12 > 0) {
            c(bArr[i11]);
            i11++;
            i12--;
        }
    }

    protected void v(long j11, long j12) {
        if (this.f82942n > 14) {
            u();
        }
        long[] jArr = this.f82941m;
        jArr[14] = j12;
        jArr[15] = j11;
    }

    protected void w(byte[] bArr, int i11) {
        this.f82941m[this.f82942n] = org.bouncycastle.util.f.b(bArr, i11);
        int i12 = this.f82942n + 1;
        this.f82942n = i12;
        if (i12 == 16) {
            u();
        }
    }

    protected c(c cVar) {
        this.f82929a = new byte[8];
        this.f82941m = new long[80];
        s(cVar);
    }
}
