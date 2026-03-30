package q3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Mp4WebvttSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements h3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h3.a> f86921a;

    public b(List<h3.a> cueList) {
        this.f86921a = Collections.unmodifiableList(cueList);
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
        return timeUs >= 0 ? this.f86921a : Collections.emptyList();
    }
}
