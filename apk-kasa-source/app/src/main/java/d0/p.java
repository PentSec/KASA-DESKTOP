package d0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ModelLoaderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f74159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f74160b;

    /* JADX INFO: compiled from: ModelLoaderRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0438a<?>> f74161a = new HashMap();

        /* JADX INFO: renamed from: d0.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModelLoaderRegistry.java */
        private static class C0438a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List<n<Model, ?>> f74162a;

            public C0438a(List<n<Model, ?>> list) {
                this.f74162a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f74161a.clear();
        }

        @Nullable
        public <Model> List<n<Model, ?>> b(Class<Model> cls) {
            C0438a<?> c0438a = this.f74161a.get(cls);
            if (c0438a == null) {
                return null;
            }
            return (List<n<Model, ?>>) c0438a.f74162a;
        }

        public <Model> void c(Class<Model> cls, List<n<Model, ?>> list) {
            if (this.f74161a.put(cls, new C0438a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public p(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(new r(pool));
    }

    @NonNull
    private static <A> Class<A> b(@NonNull A a11) {
        return (Class<A>) a11.getClass();
    }

    @NonNull
    private synchronized <A> List<n<A, ?>> e(@NonNull Class<A> cls) {
        List<n<A, ?>> listB;
        listB = this.f74160b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f74159a.e(cls));
            this.f74160b.c(cls, listB);
        }
        return listB;
    }

    public synchronized <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        this.f74159a.b(cls, cls2, oVar);
        this.f74160b.a();
    }

    @NonNull
    public synchronized List<Class<?>> c(@NonNull Class<?> cls) {
        return this.f74159a.g(cls);
    }

    @NonNull
    public <A> List<n<A, ?>> d(@NonNull A a11) {
        List<n<A, ?>> listE = e(b(a11));
        if (listE.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a11);
        }
        int size = listE.size();
        List<n<A, ?>> listEmptyList = Collections.emptyList();
        boolean z11 = true;
        for (int i11 = 0; i11 < size; i11++) {
            n<A, ?> nVar = listE.get(i11);
            if (nVar.a(a11)) {
                if (z11) {
                    listEmptyList = new ArrayList<>(size - i11);
                    z11 = false;
                }
                listEmptyList.add(nVar);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a11, listE);
        }
        return listEmptyList;
    }

    private p(@NonNull r rVar) {
        this.f74160b = new a();
        this.f74159a = rVar;
    }
}
