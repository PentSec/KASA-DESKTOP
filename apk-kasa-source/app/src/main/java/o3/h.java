package o3;

import com.google.android.exoplayer2.util.s0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TtmlSubtitle.java */
/* JADX INFO: loaded from: classes.dex */
final class h implements h3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f83917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f83918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, g> f83919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, e> f83920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, String> f83921e;

    public h(d root, Map<String, g> globalStyles, Map<String, e> regionMap, Map<String, String> imageMap) {
        this.f83917a = root;
        this.f83920d = regionMap;
        this.f83921e = imageMap;
        this.f83919c = globalStyles != null ? Collections.unmodifiableMap(globalStyles) : Collections.emptyMap();
        this.f83918b = root.j();
    }

    @Override // h3.e
    public long a(int index) {
        return this.f83918b[index];
    }

    @Override // h3.e
    public int b() {
        return this.f83918b.length;
    }

    @Override // h3.e
    public int c(long timeUs) {
        int iE = s0.e(this.f83918b, timeUs, false, false);
        if (iE < this.f83918b.length) {
            return iE;
        }
        return -1;
    }

    @Override // h3.e
    public List<h3.a> d(long timeUs) {
        return this.f83917a.h(timeUs, this.f83919c, this.f83920d, this.f83921e);
    }
}
