package sk0;

/* JADX INFO: loaded from: classes8.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f89213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f89214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f89215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f89217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f89218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f89219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    l f89220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    p f89221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    i f89222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    p f89223k;

    private void b(int i11, int i12) {
        if (this.f89217e == null) {
            this.f89217e = new int[6];
        }
        int i13 = this.f89216d;
        int[] iArr = this.f89217e;
        if (i13 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f89217e = iArr2;
        }
        int[] iArr3 = this.f89217e;
        int i14 = this.f89216d;
        int i15 = i14 + 1;
        iArr3[i14] = i11;
        this.f89216d = i15 + 1;
        iArr3[i15] = i12;
    }

    p a() {
        l lVar = this.f89220h;
        return lVar == null ? this : lVar.f89186a;
    }

    void c(long j11, int i11) {
        int i12 = this.f89213a;
        if ((i12 & 1024) == 0) {
            this.f89213a = i12 | 1024;
            this.f89217e = new int[(i11 / 32) + 1];
        }
        int[] iArr = this.f89217e;
        int i13 = (int) (j11 >>> 32);
        iArr[i13] = ((int) j11) | iArr[i13];
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r4 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void d(sk0.r r1, sk0.d r2, int r3, boolean r4) {
        /*
            r0 = this;
            int r1 = r0.f89213a
            r1 = r1 & 2
            if (r1 != 0) goto L17
            r1 = -1
            if (r4 == 0) goto L11
            int r3 = (-1) - r3
            int r4 = r2.f89117b
            r0.b(r3, r4)
            goto L1c
        L11:
            int r4 = r2.f89117b
            r0.b(r3, r4)
            goto L20
        L17:
            int r1 = r0.f89215c
            int r1 = r1 - r3
            if (r4 == 0) goto L20
        L1c:
            r2.g(r1)
            goto L23
        L20:
            r2.i(r1)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.p.d(sk0.r, sk0.d, int, boolean):void");
    }

    boolean e(long j11) {
        if ((this.f89213a & 1024) != 0) {
            return (((int) j11) & this.f89217e[(int) (j11 >>> 32)]) != 0;
        }
        return false;
    }

    boolean f(p pVar) {
        if ((this.f89213a & 1024) != 0 && (pVar.f89213a & 1024) != 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f89217e;
                if (i11 >= iArr.length) {
                    break;
                }
                if ((iArr[i11] & pVar.f89217e[i11]) != 0) {
                    return true;
                }
                i11++;
            }
        }
        return false;
    }

    boolean g(r rVar, int i11, byte[] bArr) {
        this.f89213a |= 2;
        this.f89215c = i11;
        int i12 = 0;
        boolean z11 = false;
        while (i12 < this.f89216d) {
            int[] iArr = this.f89217e;
            int i13 = i12 + 1;
            int i14 = iArr[i12];
            int i15 = i13 + 1;
            int i16 = iArr[i13];
            if (i14 >= 0) {
                int i17 = i11 - i14;
                if (i17 < -32768 || i17 > 32767) {
                    int i18 = i16 - 1;
                    int i19 = bArr[i18] & 255;
                    if (i19 <= 168) {
                        bArr[i18] = (byte) (i19 + 49);
                    } else {
                        bArr[i18] = (byte) (i19 + 20);
                    }
                    z11 = true;
                }
                bArr[i16] = (byte) (i17 >>> 8);
                bArr[i16 + 1] = (byte) i17;
            } else {
                int i21 = i14 + i11 + 1;
                int i22 = i16 + 1;
                bArr[i16] = (byte) (i21 >>> 24);
                int i23 = i22 + 1;
                bArr[i22] = (byte) (i21 >>> 16);
                bArr[i23] = (byte) (i21 >>> 8);
                bArr[i23 + 1] = (byte) i21;
            }
            i12 = i15;
        }
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void h(sk0.p r6, long r7, int r9) {
        /*
            r5 = this;
            r0 = r5
        L1:
            if (r0 == 0) goto L5c
            sk0.p r1 = r0.f89223k
            r2 = 0
            r0.f89223k = r2
            if (r6 == 0) goto L35
            int r2 = r0.f89213a
            r3 = r2 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L11
            goto L3b
        L11:
            r2 = r2 | 2048(0x800, float:2.87E-42)
            r0.f89213a = r2
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L40
            boolean r2 = r0.f(r6)
            if (r2 != 0) goto L40
            sk0.i r2 = new sk0.i
            r2.<init>()
            int r3 = r0.f89218f
            r2.f89169a = r3
            sk0.i r3 = r6.f89222j
            sk0.p r3 = r3.f89170b
            r2.f89170b = r3
            sk0.i r3 = r0.f89222j
            r2.f89171c = r3
            r0.f89222j = r2
            goto L40
        L35:
            boolean r2 = r0.e(r7)
            if (r2 == 0) goto L3d
        L3b:
            r0 = r1
            goto L1
        L3d:
            r0.c(r7, r9)
        L40:
            sk0.i r2 = r0.f89222j
        L42:
            if (r2 == 0) goto L3b
            int r3 = r0.f89213a
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L50
            sk0.i r3 = r0.f89222j
            sk0.i r3 = r3.f89171c
            if (r2 == r3) goto L59
        L50:
            sk0.p r3 = r2.f89170b
            sk0.p r4 = r3.f89223k
            if (r4 != 0) goto L59
            r3.f89223k = r1
            r1 = r3
        L59:
            sk0.i r2 = r2.f89171c
            goto L42
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.p.h(sk0.p, long, int):void");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("L");
        stringBuffer.append(System.identityHashCode(this));
        return stringBuffer.toString();
    }
}
