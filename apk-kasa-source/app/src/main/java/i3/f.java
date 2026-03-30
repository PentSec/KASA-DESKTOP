package i3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CeaSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements h3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h3.a> f77763a;

    public f(List<h3.a> cues) {
        this.f77763a = cues;
    }

    @Override // h3.e
    public long a(int index) {
        com.google.android.exoplayer2.util.a.a(index == 0);
        return 0L;
    }

    @Override // h3.e
    public int b() {
        return 1;
    }

    @Override // h3.e
    public int c(long timeUs) {
        return timeUs < 0 ? 0 : -1;
    }

    @Override // h3.e
    public List<h3.a> d(long timeUs) {
        return timeUs >= 0 ? this.f77763a : Collections.emptyList();
    }
}
