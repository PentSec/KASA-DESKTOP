package com.google.android.exoplayer2.source;

import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.drm.r;
import com.google.android.exoplayer2.source.v;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import k2.y;

/* JADX INFO: compiled from: SampleQueue.java */
/* JADX INFO: loaded from: classes.dex */
public class v implements k2.y {
    private boolean A;

    @Nullable
    private Format B;

    @Nullable
    private Format C;
    private int D;
    private boolean E;
    private boolean F;
    private long G;
    private boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f5770a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.drm.r f5773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final q.a f5774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final Looper f5775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private d f5776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private Format f5777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private DrmSession f5778i;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f5786q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5787r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5788s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5789t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f5793x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f5771b = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5779j = 1000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f5780k = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long[] f5781l = new long[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long[] f5784o = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f5783n = new int[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f5782m = new int[1000];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private y.a[] f5785p = new y.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0<c> f5772c = new a0<>(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.source.u
        @Override // com.google.android.exoplayer2.util.g
        public final void accept(Object obj) {
            v.G((v.c) obj);
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f5790u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f5791v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f5792w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f5795z = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f5794y = true;

    /* JADX INFO: compiled from: SampleQueue.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f5797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public y.a f5798c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SampleQueue.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f5799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r.b f5800b;

        private c(Format format, r.b drmSessionReference) {
            this.f5799a = format;
            this.f5800b = drmSessionReference;
        }
    }

    /* JADX INFO: compiled from: SampleQueue.java */
    public interface d {
        void b(Format format);
    }

    protected v(s3.b allocator, @Nullable Looper playbackLooper, @Nullable com.google.android.exoplayer2.drm.r drmSessionManager, @Nullable q.a drmEventDispatcher) {
        this.f5775f = playbackLooper;
        this.f5773d = drmSessionManager;
        this.f5774e = drmEventDispatcher;
        this.f5770a = new t(allocator);
    }

    private boolean C() {
        return this.f5789t != this.f5786q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G(c cVar) {
        cVar.f5800b.release();
    }

    private boolean H(int relativeReadIndex) {
        DrmSession drmSession = this.f5778i;
        return drmSession == null || drmSession.getState() == 4 || ((this.f5783n[relativeReadIndex] & 1073741824) == 0 && this.f5778i.c());
    }

    private void J(Format newFormat, u0 outputFormatHolder) {
        Format format = this.f5777h;
        boolean z11 = format == null;
        DrmInitData drmInitData = z11 ? null : format.f4041v;
        this.f5777h = newFormat;
        DrmInitData drmInitData2 = newFormat.f4041v;
        com.google.android.exoplayer2.drm.r rVar = this.f5773d;
        outputFormatHolder.f5972b = rVar != null ? newFormat.b(rVar.c(newFormat)) : newFormat;
        outputFormatHolder.f5971a = this.f5778i;
        if (this.f5773d == null) {
            return;
        }
        if (z11 || !s0.c(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f5778i;
            DrmSession drmSessionA = this.f5773d.a((Looper) com.google.android.exoplayer2.util.a.e(this.f5775f), this.f5774e, newFormat);
            this.f5778i = drmSessionA;
            outputFormatHolder.f5971a = drmSessionA;
            if (drmSession != null) {
                drmSession.b(this.f5774e);
            }
        }
    }

    private synchronized int K(u0 formatHolder, DecoderInputBuffer buffer, boolean formatRequired, boolean loadingFinished, b extrasHolder) {
        buffer.f4384c = false;
        if (!C()) {
            if (!loadingFinished && !this.f5793x) {
                Format format = this.C;
                if (format == null || (!formatRequired && format == this.f5777h)) {
                    return -3;
                }
                J((Format) com.google.android.exoplayer2.util.a.e(format), formatHolder);
                return -5;
            }
            buffer.setFlags(4);
            return -4;
        }
        Format format2 = this.f5772c.e(x()).f5799a;
        if (!formatRequired && format2 == this.f5777h) {
            int iY = y(this.f5789t);
            if (!H(iY)) {
                buffer.f4384c = true;
                return -3;
            }
            buffer.setFlags(this.f5783n[iY]);
            long j11 = this.f5784o[iY];
            buffer.f4385d = j11;
            if (j11 < this.f5790u) {
                buffer.addFlag(Integer.MIN_VALUE);
            }
            extrasHolder.f5796a = this.f5782m[iY];
            extrasHolder.f5797b = this.f5781l[iY];
            extrasHolder.f5798c = this.f5785p[iY];
            return -4;
        }
        J(format2, formatHolder);
        return -5;
    }

    private void P() {
        DrmSession drmSession = this.f5778i;
        if (drmSession != null) {
            drmSession.b(this.f5774e);
            this.f5778i = null;
            this.f5777h = null;
        }
    }

    private synchronized void S() {
        this.f5789t = 0;
        this.f5770a.o();
    }

    private synchronized boolean W(Format format) {
        this.f5795z = false;
        if (s0.c(format, this.C)) {
            return false;
        }
        if (this.f5772c.g() || !this.f5772c.f().f5799a.equals(format)) {
            this.C = format;
        } else {
            this.C = this.f5772c.f().f5799a;
        }
        Format format2 = this.C;
        this.E = com.google.android.exoplayer2.util.w.a(format2.f4038q, format2.f4034k);
        this.F = false;
        return true;
    }

    private synchronized boolean h(long timeUs) {
        if (this.f5786q == 0) {
            return timeUs > this.f5791v;
        }
        if (v() >= timeUs) {
            return false;
        }
        q(this.f5787r + j(timeUs));
        return true;
    }

    private synchronized void i(long timeUs, int sampleFlags, long offset, int size, @Nullable y.a cryptoData) {
        int i11 = this.f5786q;
        if (i11 > 0) {
            int iY = y(i11 - 1);
            com.google.android.exoplayer2.util.a.a(this.f5781l[iY] + ((long) this.f5782m[iY]) <= offset);
        }
        this.f5793x = (536870912 & sampleFlags) != 0;
        this.f5792w = Math.max(this.f5792w, timeUs);
        int iY2 = y(this.f5786q);
        this.f5784o[iY2] = timeUs;
        this.f5781l[iY2] = offset;
        this.f5782m[iY2] = size;
        this.f5783n[iY2] = sampleFlags;
        this.f5785p[iY2] = cryptoData;
        this.f5780k[iY2] = this.D;
        if (this.f5772c.g() || !this.f5772c.f().f5799a.equals(this.C)) {
            com.google.android.exoplayer2.drm.r rVar = this.f5773d;
            this.f5772c.a(B(), new c((Format) com.google.android.exoplayer2.util.a.e(this.C), rVar != null ? rVar.b((Looper) com.google.android.exoplayer2.util.a.e(this.f5775f), this.f5774e, this.C) : r.b.f4555a));
        }
        int i12 = this.f5786q + 1;
        this.f5786q = i12;
        int i13 = this.f5779j;
        if (i12 == i13) {
            int i14 = i13 + 1000;
            int[] iArr = new int[i14];
            long[] jArr = new long[i14];
            long[] jArr2 = new long[i14];
            int[] iArr2 = new int[i14];
            int[] iArr3 = new int[i14];
            y.a[] aVarArr = new y.a[i14];
            int i15 = this.f5788s;
            int i16 = i13 - i15;
            System.arraycopy(this.f5781l, i15, jArr, 0, i16);
            System.arraycopy(this.f5784o, this.f5788s, jArr2, 0, i16);
            System.arraycopy(this.f5783n, this.f5788s, iArr2, 0, i16);
            System.arraycopy(this.f5782m, this.f5788s, iArr3, 0, i16);
            System.arraycopy(this.f5785p, this.f5788s, aVarArr, 0, i16);
            System.arraycopy(this.f5780k, this.f5788s, iArr, 0, i16);
            int i17 = this.f5788s;
            System.arraycopy(this.f5781l, 0, jArr, i16, i17);
            System.arraycopy(this.f5784o, 0, jArr2, i16, i17);
            System.arraycopy(this.f5783n, 0, iArr2, i16, i17);
            System.arraycopy(this.f5782m, 0, iArr3, i16, i17);
            System.arraycopy(this.f5785p, 0, aVarArr, i16, i17);
            System.arraycopy(this.f5780k, 0, iArr, i16, i17);
            this.f5781l = jArr;
            this.f5784o = jArr2;
            this.f5783n = iArr2;
            this.f5782m = iArr3;
            this.f5785p = aVarArr;
            this.f5780k = iArr;
            this.f5788s = 0;
            this.f5779j = i14;
        }
    }

    private int j(long timeUs) {
        int i11 = this.f5786q;
        int iY = y(i11 - 1);
        while (i11 > this.f5789t && this.f5784o[iY] >= timeUs) {
            i11--;
            iY--;
            if (iY == -1) {
                iY = this.f5779j - 1;
            }
        }
        return i11;
    }

    public static v k(s3.b allocator, Looper playbackLooper, com.google.android.exoplayer2.drm.r drmSessionManager, q.a drmEventDispatcher) {
        return new v(allocator, (Looper) com.google.android.exoplayer2.util.a.e(playbackLooper), (com.google.android.exoplayer2.drm.r) com.google.android.exoplayer2.util.a.e(drmSessionManager), (q.a) com.google.android.exoplayer2.util.a.e(drmEventDispatcher));
    }

    private synchronized long l(long timeUs, boolean toKeyframe, boolean stopAtReadPosition) {
        int i11;
        int i12 = this.f5786q;
        if (i12 != 0) {
            long[] jArr = this.f5784o;
            int i13 = this.f5788s;
            if (timeUs >= jArr[i13]) {
                if (stopAtReadPosition && (i11 = this.f5789t) != i12) {
                    i12 = i11 + 1;
                }
                int iS = s(i13, i12, timeUs, toKeyframe);
                if (iS == -1) {
                    return -1L;
                }
                return n(iS);
            }
        }
        return -1L;
    }

    private synchronized long m() {
        int i11 = this.f5786q;
        if (i11 == 0) {
            return -1L;
        }
        return n(i11);
    }

    @GuardedBy("this")
    private long n(int discardCount) {
        this.f5791v = Math.max(this.f5791v, w(discardCount));
        this.f5786q -= discardCount;
        int i11 = this.f5787r + discardCount;
        this.f5787r = i11;
        int i12 = this.f5788s + discardCount;
        this.f5788s = i12;
        int i13 = this.f5779j;
        if (i12 >= i13) {
            this.f5788s = i12 - i13;
        }
        int i14 = this.f5789t - discardCount;
        this.f5789t = i14;
        if (i14 < 0) {
            this.f5789t = 0;
        }
        this.f5772c.d(i11);
        if (this.f5786q != 0) {
            return this.f5781l[this.f5788s];
        }
        int i15 = this.f5788s;
        if (i15 == 0) {
            i15 = this.f5779j;
        }
        int i16 = i15 - 1;
        return this.f5781l[i16] + ((long) this.f5782m[i16]);
    }

    private long q(int discardFromIndex) {
        int iB = B() - discardFromIndex;
        boolean z11 = false;
        com.google.android.exoplayer2.util.a.a(iB >= 0 && iB <= this.f5786q - this.f5789t);
        int i11 = this.f5786q - iB;
        this.f5786q = i11;
        this.f5792w = Math.max(this.f5791v, w(i11));
        if (iB == 0 && this.f5793x) {
            z11 = true;
        }
        this.f5793x = z11;
        this.f5772c.c(discardFromIndex);
        int i12 = this.f5786q;
        if (i12 == 0) {
            return 0L;
        }
        int iY = y(i12 - 1);
        return this.f5781l[iY] + ((long) this.f5782m[iY]);
    }

    private int s(int relativeStartIndex, int length, long timeUs, boolean keyframe) {
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            long j11 = this.f5784o[relativeStartIndex];
            if (j11 > timeUs) {
                return i11;
            }
            if (!keyframe || (this.f5783n[relativeStartIndex] & 1) != 0) {
                if (j11 == timeUs) {
                    return i12;
                }
                i11 = i12;
            }
            relativeStartIndex++;
            if (relativeStartIndex == this.f5779j) {
                relativeStartIndex = 0;
            }
        }
        return i11;
    }

    private long w(int length) {
        long jMax = Long.MIN_VALUE;
        if (length == 0) {
            return Long.MIN_VALUE;
        }
        int iY = y(length - 1);
        for (int i11 = 0; i11 < length; i11++) {
            jMax = Math.max(jMax, this.f5784o[iY]);
            if ((this.f5783n[iY] & 1) != 0) {
                break;
            }
            iY--;
            if (iY == -1) {
                iY = this.f5779j - 1;
            }
        }
        return jMax;
    }

    private int y(int offset) {
        int i11 = this.f5788s + offset;
        int i12 = this.f5779j;
        return i11 < i12 ? i11 : i11 - i12;
    }

    @Nullable
    public final synchronized Format A() {
        return this.f5795z ? null : this.C;
    }

    public final int B() {
        return this.f5787r + this.f5786q;
    }

    protected final void D() {
        this.A = true;
    }

    public final synchronized boolean E() {
        return this.f5793x;
    }

    @CallSuper
    public synchronized boolean F(boolean loadingFinished) {
        Format format;
        boolean z11 = true;
        if (C()) {
            if (this.f5772c.e(x()).f5799a != this.f5777h) {
                return true;
            }
            return H(y(this.f5789t));
        }
        if (!loadingFinished && !this.f5793x && ((format = this.C) == null || format == this.f5777h)) {
            z11 = false;
        }
        return z11;
    }

    @CallSuper
    public void I() throws IOException {
        DrmSession drmSession = this.f5778i;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) com.google.android.exoplayer2.util.a.e(this.f5778i.a()));
        }
    }

    public final synchronized int L() {
        return C() ? this.f5780k[y(this.f5789t)] : this.D;
    }

    @CallSuper
    public void M() {
        p();
        P();
    }

    @CallSuper
    public int N(u0 formatHolder, DecoderInputBuffer buffer, int readFlags, boolean loadingFinished) {
        int iK = K(formatHolder, buffer, (readFlags & 2) != 0, loadingFinished, this.f5771b);
        if (iK == -4 && !buffer.isEndOfStream()) {
            boolean z11 = (readFlags & 1) != 0;
            if ((readFlags & 4) == 0) {
                if (z11) {
                    this.f5770a.f(buffer, this.f5771b);
                } else {
                    this.f5770a.m(buffer, this.f5771b);
                }
            }
            if (!z11) {
                this.f5789t++;
            }
        }
        return iK;
    }

    @CallSuper
    public void O() {
        R(true);
        P();
    }

    public final void Q() {
        R(false);
    }

    @CallSuper
    public void R(boolean resetUpstreamFormat) {
        this.f5770a.n();
        this.f5786q = 0;
        this.f5787r = 0;
        this.f5788s = 0;
        this.f5789t = 0;
        this.f5794y = true;
        this.f5790u = Long.MIN_VALUE;
        this.f5791v = Long.MIN_VALUE;
        this.f5792w = Long.MIN_VALUE;
        this.f5793x = false;
        this.f5772c.b();
        if (resetUpstreamFormat) {
            this.B = null;
            this.C = null;
            this.f5795z = true;
        }
    }

    public final synchronized boolean T(long timeUs, boolean allowTimeBeyondBuffer) {
        S();
        int iY = y(this.f5789t);
        if (C() && timeUs >= this.f5784o[iY] && (timeUs <= this.f5792w || allowTimeBeyondBuffer)) {
            int iS = s(iY, this.f5786q - this.f5789t, timeUs, true);
            if (iS == -1) {
                return false;
            }
            this.f5790u = timeUs;
            this.f5789t += iS;
            return true;
        }
        return false;
    }

    public final void U(long sampleOffsetUs) {
        if (this.G != sampleOffsetUs) {
            this.G = sampleOffsetUs;
            D();
        }
    }

    public final void V(long startTimeUs) {
        this.f5790u = startTimeUs;
    }

    public final void X(@Nullable d listener) {
        this.f5776g = listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void Y(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto Le
            int r0 = r2.f5789t     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.f5786q     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            com.google.android.exoplayer2.util.a.a(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.f5789t     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.f5789t = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.v.Y(int):void");
    }

    public final void Z(int sourceId) {
        this.D = sourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    @Override // k2.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r12, int r14, int r15, int r16, @androidx.annotation.Nullable k2.y.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.A
            if (r0 == 0) goto L10
            com.google.android.exoplayer2.Format r0 = r8.B
            java.lang.Object r0 = com.google.android.exoplayer2.util.a.i(r0)
            com.google.android.exoplayer2.Format r0 = (com.google.android.exoplayer2.Format) r0
            r11.d(r0)
        L10:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            r3 = r2
            goto L19
        L18:
            r3 = r1
        L19:
            boolean r4 = r8.f5794y
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.f5794y = r1
        L22:
            long r4 = r8.G
            long r4 = r4 + r12
            boolean r6 = r8.E
            if (r6 == 0) goto L5e
            long r6 = r8.f5790u
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L5e
            boolean r0 = r8.F
            if (r0 != 0) goto L5a
            com.google.android.exoplayer2.Format r0 = r8.C
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r6 = r0.length()
            int r6 = r6 + 50
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r6)
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r7.append(r6)
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            java.lang.String r6 = "SampleQueue"
            com.google.android.exoplayer2.util.s.h(r6, r0)
            r8.F = r2
        L5a:
            r0 = r14 | 1
            r6 = r0
            goto L5f
        L5e:
            r6 = r14
        L5f:
            boolean r0 = r8.H
            if (r0 == 0) goto L70
            if (r3 == 0) goto L6f
            boolean r0 = r11.h(r4)
            if (r0 != 0) goto L6c
            goto L6f
        L6c:
            r8.H = r1
            goto L70
        L6f:
            return
        L70:
            com.google.android.exoplayer2.source.t r0 = r8.f5770a
            long r0 = r0.e()
            r7 = r15
            long r2 = (long) r7
            long r0 = r0 - r2
            r2 = r16
            long r2 = (long) r2
            long r9 = r0 - r2
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.i(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.v.a(long, int, int, int, k2.y$a):void");
    }

    public final void a0() {
        this.H = true;
    }

    @Override // k2.y
    public final int c(s3.f input, int length, boolean allowEndOfInput, int sampleDataPart) throws IOException {
        return this.f5770a.p(input, length, allowEndOfInput);
    }

    @Override // k2.y
    public final void d(Format unadjustedUpstreamFormat) {
        Format formatT = t(unadjustedUpstreamFormat);
        this.A = false;
        this.B = unadjustedUpstreamFormat;
        boolean zW = W(formatT);
        d dVar = this.f5776g;
        if (dVar == null || !zW) {
            return;
        }
        dVar.b(formatT);
    }

    @Override // k2.y
    public final void f(d0 data, int length, int sampleDataPart) {
        this.f5770a.q(data, length);
    }

    public final void o(long timeUs, boolean toKeyframe, boolean stopAtReadPosition) {
        this.f5770a.b(l(timeUs, toKeyframe, stopAtReadPosition));
    }

    public final void p() {
        this.f5770a.b(m());
    }

    public final void r(int discardFromIndex) {
        this.f5770a.c(q(discardFromIndex));
    }

    @CallSuper
    protected Format t(Format format) {
        return (this.G == 0 || format.f4042w == LocationRequestCompat.PASSIVE_INTERVAL) ? format : format.a().i0(format.f4042w + this.G).E();
    }

    public final synchronized long u() {
        return this.f5792w;
    }

    public final synchronized long v() {
        return Math.max(this.f5791v, w(this.f5789t));
    }

    public final int x() {
        return this.f5787r + this.f5789t;
    }

    public final synchronized int z(long timeUs, boolean allowEndOfQueue) {
        int iY = y(this.f5789t);
        if (C() && timeUs >= this.f5784o[iY]) {
            if (timeUs > this.f5792w && allowEndOfQueue) {
                return this.f5786q - this.f5789t;
            }
            int iS = s(iY, this.f5786q - this.f5789t, timeUs, true);
            if (iS == -1) {
                return 0;
            }
            return iS;
        }
        return 0;
    }
}
