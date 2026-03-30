package d0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
public interface n<Model, Data> {

    /* JADX INFO: compiled from: ModelLoader.java */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y.b f74156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<y.b> f74157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f74158c;

        public a(@NonNull y.b bVar, @NonNull com.bumptech.glide.load.data.d<Data> dVar) {
            this(bVar, Collections.emptyList(), dVar);
        }

        public a(@NonNull y.b bVar, @NonNull List<y.b> list, @NonNull com.bumptech.glide.load.data.d<Data> dVar) {
            this.f74156a = (y.b) r0.i.d(bVar);
            this.f74157b = (List) r0.i.d(list);
            this.f74158c = (com.bumptech.glide.load.data.d) r0.i.d(dVar);
        }
    }

    boolean a(@NonNull Model model);

    @Nullable
    a<Data> b(@NonNull Model model, int i11, int i12, @NonNull y.e eVar);
}
