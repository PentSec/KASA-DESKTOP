package j3;

import h3.e;
import java.util.List;

/* JADX INFO: compiled from: DvbSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h3.a> f79792a;

    public c(List<h3.a> cues) {
        this.f79792a = cues;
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
        return this.f79792a;
    }
}
