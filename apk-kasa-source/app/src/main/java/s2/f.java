package s2;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import k2.k;

/* JADX INFO: compiled from: OggPageHeader.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f88560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f88561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f88562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f88563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f88564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f88565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f88566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f88567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f88568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f88569j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d0 f88570k = new d0(255);

    f() {
    }

    public boolean a(k2.i input, boolean quiet) throws IOException {
        b();
        this.f88570k.L(27);
        if (!k.b(input, this.f88570k.d(), 0, 27, quiet) || this.f88570k.F() != 1332176723) {
            return false;
        }
        int iD = this.f88570k.D();
        this.f88560a = iD;
        if (iD != 0) {
            if (quiet) {
                return false;
            }
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.f88561b = this.f88570k.D();
        this.f88562c = this.f88570k.r();
        this.f88563d = this.f88570k.t();
        this.f88564e = this.f88570k.t();
        this.f88565f = this.f88570k.t();
        int iD2 = this.f88570k.D();
        this.f88566g = iD2;
        this.f88567h = iD2 + 27;
        this.f88570k.L(iD2);
        if (!k.b(input, this.f88570k.d(), 0, this.f88566g, quiet)) {
            return false;
        }
        for (int i11 = 0; i11 < this.f88566g; i11++) {
            this.f88569j[i11] = this.f88570k.D();
            this.f88568i += this.f88569j[i11];
        }
        return true;
    }

    public void b() {
        this.f88560a = 0;
        this.f88561b = 0;
        this.f88562c = 0L;
        this.f88563d = 0L;
        this.f88564e = 0L;
        this.f88565f = 0L;
        this.f88566g = 0;
        this.f88567h = 0;
        this.f88568i = 0;
    }

    public boolean c(k2.i input) throws IOException {
        return d(input, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r10 == (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r9.getPosition() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r9.d(1) == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(k2.i r9, long r10) throws java.io.IOException {
        /*
            r8 = this;
            long r0 = r9.getPosition()
            long r2 = r9.j()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            com.google.android.exoplayer2.util.a.a(r0)
            com.google.android.exoplayer2.util.d0 r0 = r8.f88570k
            r3 = 4
            r0.L(r3)
        L1a:
            r4 = -1
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L2b
            long r4 = r9.getPosition()
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L51
        L2b:
            com.google.android.exoplayer2.util.d0 r4 = r8.f88570k
            byte[] r4 = r4.d()
            boolean r4 = k2.k.b(r9, r4, r1, r3, r2)
            if (r4 == 0) goto L51
            com.google.android.exoplayer2.util.d0 r0 = r8.f88570k
            r0.P(r1)
            com.google.android.exoplayer2.util.d0 r0 = r8.f88570k
            long r4 = r0.F()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L4d
            r9.i()
            return r2
        L4d:
            r9.l(r2)
            goto L1a
        L51:
            if (r0 == 0) goto L5b
            long r3 = r9.getPosition()
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L63
        L5b:
            int r3 = r9.d(r2)
            r4 = -1
            if (r3 == r4) goto L63
            goto L51
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.f.d(k2.i, long):boolean");
    }
}
