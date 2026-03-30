package e0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.j;
import d0.m;
import d0.n;
import d0.o;
import d0.r;
import java.io.InputStream;

/* JADX INFO: compiled from: HttpGlideUrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements n<d0.g, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.d<Integer> f74872b = y.d.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final m<d0.g, d0.g> f74873a;

    /* JADX INFO: renamed from: e0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpGlideUrlLoader.java */
    public static class C0458a implements o<d0.g, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m<d0.g, d0.g> f74874a = new m<>(500);

        @Override // d0.o
        @NonNull
        public n<d0.g, InputStream> b(r rVar) {
            return new a(this.f74874a);
        }
    }

    public a(@Nullable m<d0.g, d0.g> mVar) {
        this.f74873a = mVar;
    }

    @Override // d0.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(@NonNull d0.g gVar, int i11, int i12, @NonNull y.e eVar) {
        m<d0.g, d0.g> mVar = this.f74873a;
        if (mVar != null) {
            d0.g gVarA = mVar.a(gVar, 0, 0);
            if (gVarA == null) {
                this.f74873a.b(gVar, 0, 0, gVar);
            } else {
                gVar = gVarA;
            }
        }
        return new n.a<>(gVar, new j(gVar, ((Integer) eVar.c(f74872b)).intValue()));
    }

    @Override // d0.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull d0.g gVar) {
        return true;
    }
}
