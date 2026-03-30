package d3;

import androidx.annotation.Nullable;
import java.io.IOException;
import k2.v;

/* JADX INFO: compiled from: BundledExtractorsAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.google.android.exoplayer2.source.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k2.m f74308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private k2.h f74309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private k2.i f74310c;

    public a(k2.m extractorsFactory) {
        this.f74308a = extractorsFactory;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void a(long position, long seekTimeUs) {
        ((k2.h) com.google.android.exoplayer2.util.a.e(this.f74309b)).a(position, seekTimeUs);
    }

    @Override // com.google.android.exoplayer2.source.n
    public long b() {
        k2.i iVar = this.f74310c;
        if (iVar != null) {
            return iVar.getPosition();
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.n
    public int c(v positionHolder) throws IOException {
        return ((k2.h) com.google.android.exoplayer2.util.a.e(this.f74309b)).f((k2.i) com.google.android.exoplayer2.util.a.e(this.f74310c), positionHolder);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    @Override // com.google.android.exoplayer2.source.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(s3.f r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, k2.j r15) throws java.io.IOException {
        /*
            r7 = this;
            k2.e r6 = new k2.e
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.f74310c = r6
            k2.h r8 = r7.f74309b
            if (r8 == 0) goto L10
            return
        L10:
            k2.m r8 = r7.f74308a
            k2.h[] r8 = r8.b(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L20
            r8 = r8[r13]
            r7.f74309b = r8
            goto L74
        L20:
            int r10 = r8.length
            r0 = r13
        L22:
            if (r0 >= r10) goto L70
            r1 = r8[r0]
            boolean r2 = r1.c(r6)     // Catch: java.lang.Throwable -> L42 java.io.EOFException -> L57
            if (r2 == 0) goto L35
            r7.f74309b = r1     // Catch: java.lang.Throwable -> L42 java.io.EOFException -> L57
            com.google.android.exoplayer2.util.a.g(r14)
            r6.i()
            goto L70
        L35:
            k2.h r1 = r7.f74309b
            if (r1 != 0) goto L66
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L64
            goto L66
        L42:
            r8 = move-exception
            k2.h r9 = r7.f74309b
            if (r9 != 0) goto L4f
            long r9 = r6.getPosition()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L50
        L4f:
            r13 = r14
        L50:
            com.google.android.exoplayer2.util.a.g(r13)
            r6.i()
            throw r8
        L57:
            k2.h r1 = r7.f74309b
            if (r1 != 0) goto L66
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L64
            goto L66
        L64:
            r1 = r13
            goto L67
        L66:
            r1 = r14
        L67:
            com.google.android.exoplayer2.util.a.g(r1)
            r6.i()
            int r0 = r0 + 1
            goto L22
        L70:
            k2.h r10 = r7.f74309b
            if (r10 == 0) goto L7a
        L74:
            k2.h r8 = r7.f74309b
            r8.b(r15)
            return
        L7a:
            com.google.android.exoplayer2.source.UnrecognizedInputFormatException r10 = new com.google.android.exoplayer2.source.UnrecognizedInputFormatException
            java.lang.String r8 = com.google.android.exoplayer2.util.s0.I(r8)
            java.lang.String r11 = java.lang.String.valueOf(r8)
            int r11 = r11.length()
            int r11 = r11 + 58
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r11)
            java.lang.String r11 = "None of the available extractors ("
            r12.append(r11)
            r12.append(r8)
            java.lang.String r8 = ") could read the stream."
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            java.lang.Object r9 = com.google.android.exoplayer2.util.a.e(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            r10.<init>(r8, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.a.d(s3.f, android.net.Uri, java.util.Map, long, long, k2.j):void");
    }

    @Override // com.google.android.exoplayer2.source.n
    public void e() {
        k2.h hVar = this.f74309b;
        if (hVar instanceof q2.f) {
            ((q2.f) hVar).j();
        }
    }

    @Override // com.google.android.exoplayer2.source.n
    public void release() {
        k2.h hVar = this.f74309b;
        if (hVar != null) {
            hVar.release();
            this.f74309b = null;
        }
        this.f74310c = null;
    }
}
