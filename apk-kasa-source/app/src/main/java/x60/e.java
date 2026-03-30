package x60;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d0.m;
import d0.n;
import d0.o;
import d0.r;
import java.io.InputStream;

/* JADX INFO: compiled from: ThumbnailImageLoader.java */
/* JADX INFO: loaded from: classes6.dex */
public class e implements n<d, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m<d, d> f92509a;

    /* JADX INFO: compiled from: ThumbnailImageLoader.java */
    public static class a implements o<d, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m<d, d> f92510a = new m<>(500);

        @Override // d0.o
        @NonNull
        public n<d, InputStream> b(@NonNull r multiFactory) {
            return new e(this.f92510a);
        }
    }

    public e(m<d, d> modelCache) {
        this.f92509a = modelCache;
    }

    @Override // d0.n
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(@NonNull d model, int width, int height, @NonNull y.e options) {
        m<d, d> mVar = this.f92509a;
        if (mVar != null) {
            d dVarA = mVar.a(model, 0, 0);
            if (dVarA == null) {
                this.f92509a.b(model, 0, 0, model);
            } else {
                model = dVarA;
            }
        }
        return new n.a<>(new q0.d(model), new b(model));
    }

    @Override // d0.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull d imageInfo) {
        return imageInfo.c() != null;
    }
}
