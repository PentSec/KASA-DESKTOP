package k2;

import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import k2.w;

/* JADX INFO: compiled from: ChunkIndex.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f80492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f80493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f80494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f80495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f80496f;

    public c(int[] sizes, long[] offsets, long[] durationsUs, long[] timesUs) {
        this.f80492b = sizes;
        this.f80493c = offsets;
        this.f80494d = durationsUs;
        this.f80495e = timesUs;
        int length = sizes.length;
        this.f80491a = length;
        if (length > 0) {
            this.f80496f = durationsUs[length - 1] + timesUs[length - 1];
        } else {
            this.f80496f = 0L;
        }
    }

    public int a(long timeUs) {
        return s0.i(this.f80495e, timeUs, true, true);
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        int iA = a(timeUs);
        x xVar = new x(this.f80495e[iA], this.f80493c[iA]);
        if (xVar.f80559a >= timeUs || iA == this.f80491a - 1) {
            return new w.a(xVar);
        }
        int i11 = iA + 1;
        return new w.a(xVar, new x(this.f80495e[i11], this.f80493c[i11]));
    }

    @Override // k2.w
    public boolean e() {
        return true;
    }

    @Override // k2.w
    public long i() {
        return this.f80496f;
    }

    public String toString() {
        int i11 = this.f80491a;
        String string = Arrays.toString(this.f80492b);
        String string2 = Arrays.toString(this.f80493c);
        String string3 = Arrays.toString(this.f80495e);
        String string4 = Arrays.toString(this.f80494d);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 71 + String.valueOf(string2).length() + String.valueOf(string3).length() + String.valueOf(string4).length());
        sb2.append("ChunkIndex(length=");
        sb2.append(i11);
        sb2.append(", sizes=");
        sb2.append(string);
        sb2.append(", offsets=");
        sb2.append(string2);
        sb2.append(", timeUs=");
        sb2.append(string3);
        sb2.append(", durationsUs=");
        sb2.append(string4);
        sb2.append(")");
        return sb2.toString();
    }
}
