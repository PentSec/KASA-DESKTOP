package n3;

import com.google.android.exoplayer2.util.s0;
import h3.e;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SubripSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h3.a[] f83174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f83175b;

    public b(h3.a[] cues, long[] cueTimesUs) {
        this.f83174a = cues;
        this.f83175b = cueTimesUs;
    }

    @Override // h3.e
    public long a(int index) {
        com.google.android.exoplayer2.util.a.a(index >= 0);
        com.google.android.exoplayer2.util.a.a(index < this.f83175b.length);
        return this.f83175b[index];
    }

    @Override // h3.e
    public int b() {
        return this.f83175b.length;
    }

    @Override // h3.e
    public int c(long timeUs) {
        int iE = s0.e(this.f83175b, timeUs, false, false);
        if (iE < this.f83175b.length) {
            return iE;
        }
        return -1;
    }

    @Override // h3.e
    public List<h3.a> d(long timeUs) {
        h3.a aVar;
        int i11 = s0.i(this.f83175b, timeUs, true, false);
        return (i11 == -1 || (aVar = this.f83174a[i11]) == h3.a.f76980r) ? Collections.emptyList() : Collections.singletonList(aVar);
    }
}
