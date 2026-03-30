package b0;

import b0.a;
import java.io.File;

/* JADX INFO: compiled from: DiskLruCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements a.InterfaceC0023a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f916b;

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    public interface a {
        File a();
    }

    public d(a aVar, long j11) {
        this.f915a = j11;
        this.f916b = aVar;
    }

    @Override // b0.a.InterfaceC0023a
    public b0.a build() {
        File fileA = this.f916b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f915a);
        }
        return null;
    }
}
