package e0;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import d0.n;
import d0.o;
import d0.r;
import java.io.InputStream;

/* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f74877a;

    /* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f74878a;

        public a(Context context) {
            this.f74878a = context;
        }

        @Override // d0.o
        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new c(this.f74878a);
        }
    }

    public c(Context context) {
        this.f74877a = context.getApplicationContext();
    }

    private boolean e(y.e eVar) {
        Long l11 = (Long) eVar.c(VideoDecoder.f2998d);
        return l11 != null && l11.longValue() == -1;
    }

    @Override // d0.n
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(@NonNull Uri uri, int i11, int i12, @NonNull y.e eVar) {
        if (z.b.d(i11, i12) && e(eVar)) {
            return new n.a<>(new q0.d(uri), z.c.f(this.f74877a, uri));
        }
        return null;
    }

    @Override // d0.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return z.b.c(uri);
    }
}
