package e0;

import androidx.annotation.NonNull;
import d0.n;
import d0.o;
import d0.r;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: compiled from: UrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements n<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<d0.g, InputStream> f74896a;

    /* JADX INFO: compiled from: UrlLoader.java */
    public static class a implements o<URL, InputStream> {
        @Override // d0.o
        @NonNull
        public n<URL, InputStream> b(r rVar) {
            return new g(rVar.d(d0.g.class, InputStream.class));
        }
    }

    public g(n<d0.g, InputStream> nVar) {
        this.f74896a = nVar;
    }

    @Override // d0.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(@NonNull URL url, int i11, int i12, @NonNull y.e eVar) {
        return this.f74896a.b(new d0.g(url), i11, i12, eVar);
    }

    @Override // d0.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull URL url) {
        return true;
    }
}
