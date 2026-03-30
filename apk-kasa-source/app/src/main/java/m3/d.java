package m3;

import com.google.android.exoplayer2.util.s0;
import h3.e;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SsaSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<List<h3.a>> f82495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Long> f82496b;

    public d(List<List<h3.a>> cues, List<Long> cueTimesUs) {
        this.f82495a = cues;
        this.f82496b = cueTimesUs;
    }

    @Override // h3.e
    public long a(int index) {
        com.google.android.exoplayer2.util.a.a(index >= 0);
        com.google.android.exoplayer2.util.a.a(index < this.f82496b.size());
        return this.f82496b.get(index).longValue();
    }

    @Override // h3.e
    public int b() {
        return this.f82496b.size();
    }

    @Override // h3.e
    public int c(long timeUs) {
        int iD = s0.d(this.f82496b, Long.valueOf(timeUs), false, false);
        if (iD < this.f82496b.size()) {
            return iD;
        }
        return -1;
    }

    @Override // h3.e
    public List<h3.a> d(long timeUs) {
        int iG = s0.g(this.f82496b, Long.valueOf(timeUs), true, false);
        return iG == -1 ? Collections.emptyList() : this.f82495a.get(iG);
    }
}
