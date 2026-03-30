package e0;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import d0.n;
import d0.o;
import d0.r;
import java.io.InputStream;

/* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f74875a;

    /* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f74876a;

        public a(Context context) {
            this.f74876a = context;
        }

        @Override // d0.o
        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new b(this.f74876a);
        }
    }

    public b(Context context) {
        this.f74875a = context.getApplicationContext();
    }

    @Override // d0.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(@NonNull Uri uri, int i11, int i12, @NonNull y.e eVar) {
        if (z.b.d(i11, i12)) {
            return new n.a<>(new q0.d(uri), z.c.c(this.f74875a, uri));
        }
        return null;
    }

    @Override // d0.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return z.b.a(uri);
    }
}
