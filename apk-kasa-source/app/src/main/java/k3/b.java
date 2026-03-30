package k3;

import h3.e;
import java.util.List;

/* JADX INFO: compiled from: PgsSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h3.a> f80590a;

    public b(List<h3.a> cues) {
        this.f80590a = cues;
    }

    @Override // h3.e
    public long a(int index) {
        return 0L;
    }

    @Override // h3.e
    public int b() {
        return 1;
    }

    @Override // h3.e
    public int c(long timeUs) {
        return -1;
    }

    @Override // h3.e
    public List<h3.a> d(long timeUs) {
        return this.f80590a;
    }
}
