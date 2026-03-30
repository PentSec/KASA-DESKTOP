package q2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.k0;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import k2.w;
import k2.x;

/* JADX INFO: compiled from: VbriSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f86910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f86911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f86912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f86913d;

    private h(long[] timesUs, long[] positions, long durationUs, long dataEndPosition) {
        this.f86910a = timesUs;
        this.f86911b = positions;
        this.f86912c = durationUs;
        this.f86913d = dataEndPosition;
    }

    @Nullable
    public static h a(long inputLength, long position, k0.a mpegAudioHeader, d0 frame) {
        int iD;
        frame.Q(10);
        int iN = frame.n();
        if (iN <= 0) {
            return null;
        }
        int i11 = mpegAudioHeader.f4216d;
        long jE0 = s0.E0(iN, ((long) (i11 >= 32000 ? 1152 : 576)) * 1000000, i11);
        int iJ = frame.J();
        int iJ2 = frame.J();
        int iJ3 = frame.J();
        frame.Q(2);
        long j11 = position + ((long) mpegAudioHeader.f4215c);
        long[] jArr = new long[iJ];
        long[] jArr2 = new long[iJ];
        int i12 = 0;
        long j12 = position;
        while (i12 < iJ) {
            int i13 = iJ2;
            long j13 = j11;
            jArr[i12] = (((long) i12) * jE0) / ((long) iJ);
            jArr2[i12] = Math.max(j12, j13);
            if (iJ3 == 1) {
                iD = frame.D();
            } else if (iJ3 == 2) {
                iD = frame.J();
            } else if (iJ3 == 3) {
                iD = frame.G();
            } else {
                if (iJ3 != 4) {
                    return null;
                }
                iD = frame.H();
            }
            j12 += (long) (iD * i13);
            i12++;
            j11 = j13;
            iJ2 = i13;
        }
        if (inputLength != -1 && inputLength != j12) {
            StringBuilder sb2 = new StringBuilder(67);
            sb2.append("VBRI data size mismatch: ");
            sb2.append(inputLength);
            sb2.append(", ");
            sb2.append(j12);
            s.h("VbriSeeker", sb2.toString());
        }
        return new h(jArr, jArr2, jE0, j12);
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        int i11 = s0.i(this.f86910a, timeUs, true, true);
        x xVar = new x(this.f86910a[i11], this.f86911b[i11]);
        if (xVar.f80559a >= timeUs || i11 == this.f86910a.length - 1) {
            return new w.a(xVar);
        }
        int i12 = i11 + 1;
        return new w.a(xVar, new x(this.f86910a[i12], this.f86911b[i12]));
    }

    @Override // k2.w
    public boolean e() {
        return true;
    }

    @Override // q2.g
    public long g() {
        return this.f86913d;
    }

    @Override // q2.g
    public long h(long position) {
        return this.f86910a[s0.i(this.f86911b, position, true, true)];
    }

    @Override // k2.w
    public long i() {
        return this.f86912c;
    }
}
