package k2;

import com.google.android.exoplayer2.util.s0;
import k2.q;
import k2.w;

/* JADX INFO: compiled from: FlacSeekTableSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f80528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f80529b;

    public p(q flacStreamMetadata, long firstFrameOffset) {
        this.f80528a = flacStreamMetadata;
        this.f80529b = firstFrameOffset;
    }

    private x a(long sampleNumber, long offsetFromFirstFrame) {
        return new x((sampleNumber * 1000000) / ((long) this.f80528a.f80534e), this.f80529b + offsetFromFirstFrame);
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        com.google.android.exoplayer2.util.a.i(this.f80528a.f80540k);
        q qVar = this.f80528a;
        q.a aVar = qVar.f80540k;
        long[] jArr = aVar.f80542a;
        long[] jArr2 = aVar.f80543b;
        int i11 = s0.i(jArr, qVar.j(timeUs), true, false);
        x xVarA = a(i11 == -1 ? 0L : jArr[i11], i11 != -1 ? jArr2[i11] : 0L);
        if (xVarA.f80559a == timeUs || i11 == jArr.length - 1) {
            return new w.a(xVarA);
        }
        int i12 = i11 + 1;
        return new w.a(xVarA, a(jArr[i12], jArr2[i12]));
    }

    @Override // k2.w
    public boolean e() {
        return true;
    }

    @Override // k2.w
    public long i() {
        return this.f80528a.g();
    }
}
