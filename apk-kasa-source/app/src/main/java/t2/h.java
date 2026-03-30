package t2;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.IOException;
import k2.w;
import t2.i0;

/* JADX INFO: compiled from: AdtsExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements k2.h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k2.m f89572m = new k2.m() { // from class: t2.g
        @Override // k2.m
        public final k2.h[] c() {
            return h.i();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f89574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c0 f89577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k2.j f89578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f89579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f89580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f89581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f89582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f89583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f89584l;

    public h() {
        this(0);
    }

    private void e(k2.i input) throws IOException {
        int iH;
        if (this.f89582j) {
            return;
        }
        this.f89581i = -1;
        input.i();
        long j11 = 0;
        if (input.getPosition() == 0) {
            k(input);
        }
        int i11 = 0;
        int i12 = 0;
        do {
            try {
                if (!input.h(this.f89576d.d(), 0, 2, true)) {
                    break;
                }
                this.f89576d.P(0);
                if (!i.m(this.f89576d.J())) {
                    break;
                }
                if (!input.h(this.f89576d.d(), 0, 4, true)) {
                    break;
                }
                this.f89577e.p(14);
                iH = this.f89577e.h(13);
                if (iH <= 6) {
                    this.f89582j = true;
                    throw ParserException.createForMalformedContainer("Malformed ADTS stream", null);
                }
                j11 += (long) iH;
                i12++;
                if (i12 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (input.m(iH - 6, true));
        i11 = i12;
        input.i();
        if (i11 > 0) {
            this.f89581i = (int) (j11 / ((long) i11));
        } else {
            this.f89581i = -1;
        }
        this.f89582j = true;
    }

    private static int g(int frameSize, long durationUsPerFrame) {
        return (int) ((((long) (frameSize * 8)) * 1000000) / durationUsPerFrame);
    }

    private k2.w h(long inputLength) {
        return new k2.d(inputLength, this.f89580h, g(this.f89581i, this.f89574b.k()), this.f89581i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] i() {
        return new k2.h[]{new h()};
    }

    private void j(long inputLength, boolean canUseConstantBitrateSeeking, boolean readEndOfStream) {
        if (this.f89584l) {
            return;
        }
        boolean z11 = canUseConstantBitrateSeeking && this.f89581i > 0;
        if (z11 && this.f89574b.k() == -9223372036854775807L && !readEndOfStream) {
            return;
        }
        if (!z11 || this.f89574b.k() == -9223372036854775807L) {
            this.f89578f.g(new w.b(-9223372036854775807L));
        } else {
            this.f89578f.g(h(inputLength));
        }
        this.f89584l = true;
    }

    private int k(k2.i input) throws IOException {
        int i11 = 0;
        while (true) {
            input.g(this.f89576d.d(), 0, 10);
            this.f89576d.P(0);
            if (this.f89576d.G() != 4801587) {
                break;
            }
            this.f89576d.Q(3);
            int iC = this.f89576d.C();
            i11 += iC + 10;
            input.k(iC);
        }
        input.i();
        input.k(i11);
        if (this.f89580h == -1) {
            this.f89580h = i11;
        }
        return i11;
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        this.f89583k = false;
        this.f89574b.a();
        this.f89579g = timeUs;
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.f89578f = output;
        this.f89574b.e(output, new i0.d(0, 1));
        output.l();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        r9.i();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002c, code lost:
    
        if ((r3 - r0) < 8192) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        return false;
     */
    @Override // k2.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(k2.i r9) throws java.io.IOException {
        /*
            r8 = this;
            int r0 = r8.k(r9)
            r1 = 0
            r3 = r0
        L6:
            r2 = r1
            r4 = r2
        L8:
            com.google.android.exoplayer2.util.d0 r5 = r8.f89576d
            byte[] r5 = r5.d()
            r6 = 2
            r9.g(r5, r1, r6)
            com.google.android.exoplayer2.util.d0 r5 = r8.f89576d
            r5.P(r1)
            com.google.android.exoplayer2.util.d0 r5 = r8.f89576d
            int r5 = r5.J()
            boolean r5 = t2.i.m(r5)
            if (r5 != 0) goto L33
            r9.i()
            int r3 = r3 + 1
            int r2 = r3 - r0
            r4 = 8192(0x2000, float:1.148E-41)
            if (r2 < r4) goto L2f
            return r1
        L2f:
            r9.k(r3)
            goto L6
        L33:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L3d
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L3d
            return r5
        L3d:
            com.google.android.exoplayer2.util.d0 r5 = r8.f89576d
            byte[] r5 = r5.d()
            r9.g(r5, r1, r6)
            com.google.android.exoplayer2.util.c0 r5 = r8.f89577e
            r6 = 14
            r5.p(r6)
            com.google.android.exoplayer2.util.c0 r5 = r8.f89577e
            r6 = 13
            int r5 = r5.h(r6)
            r6 = 6
            if (r5 > r6) goto L59
            return r1
        L59:
            int r6 = r5 + (-6)
            r9.k(r6)
            int r4 = r4 + r5
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.h.c(k2.i):boolean");
    }

    @Override // k2.h
    public int f(k2.i input, k2.v seekPosition) throws IOException {
        com.google.android.exoplayer2.util.a.i(this.f89578f);
        long length = input.getLength();
        boolean z11 = ((this.f89573a & 1) == 0 || length == -1) ? false : true;
        if (z11) {
            e(input);
        }
        int i11 = input.read(this.f89575c.d(), 0, 2048);
        boolean z12 = i11 == -1;
        j(length, z11, z12);
        if (z12) {
            return -1;
        }
        this.f89575c.P(0);
        this.f89575c.O(i11);
        if (!this.f89583k) {
            this.f89574b.f(this.f89579g, 4);
            this.f89583k = true;
        }
        this.f89574b.c(this.f89575c);
        return 0;
    }

    public h(int flags) {
        this.f89573a = flags;
        this.f89574b = new i(true);
        this.f89575c = new com.google.android.exoplayer2.util.d0(2048);
        this.f89581i = -1;
        this.f89580h = -1L;
        com.google.android.exoplayer2.util.d0 d0Var = new com.google.android.exoplayer2.util.d0(10);
        this.f89576d = d0Var;
        this.f89577e = new com.google.android.exoplayer2.util.c0(d0Var.d());
    }

    @Override // k2.h
    public void release() {
    }
}
