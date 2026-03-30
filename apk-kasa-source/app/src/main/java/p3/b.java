package p3;

import h3.e;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Tx3gSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f86224b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h3.a> f86225a;

    public b(h3.a cue) {
        this.f86225a = Collections.singletonList(cue);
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
        return timeUs >= 0 ? this.f86225a : Collections.emptyList();
    }

    private b() {
        this.f86225a = Collections.emptyList();
    }
}
