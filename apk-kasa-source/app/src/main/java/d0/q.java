package d0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.GlideException;
import d0.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MultiModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
class q<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n<Model, Data>> f74163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool<List<Throwable>> f74164b;

    /* JADX INFO: compiled from: MultiModelLoader.java */
    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<com.bumptech.glide.load.data.d<Data>> f74165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Pools.Pool<List<Throwable>> f74166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f74167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Priority f74168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.a<? super Data> f74169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        private List<Throwable> f74170f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f74171g;

        a(@NonNull List<com.bumptech.glide.load.data.d<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.f74166b = pool;
            r0.i.c(list);
            this.f74165a = list;
            this.f74167c = 0;
        }

        private void f() {
            if (this.f74171g) {
                return;
            }
            if (this.f74167c < this.f74165a.size() - 1) {
                this.f74167c++;
                e(this.f74168d, this.f74169e);
            } else {
                r0.i.d(this.f74170f);
                this.f74169e.c(new GlideException("Fetch failed", new ArrayList(this.f74170f)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void a() {
            List<Throwable> list = this.f74170f;
            if (list != null) {
                this.f74166b.release(list);
            }
            this.f74170f = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f74165a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void b(@Nullable Data data) {
            if (data != null) {
                this.f74169e.b(data);
            } else {
                f();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(@NonNull Exception exc) {
            ((List) r0.i.d(this.f74170f)).add(exc);
            f();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f74171g = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f74165a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource d() {
            return this.f74165a.get(0).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            this.f74168d = priority;
            this.f74169e = aVar;
            this.f74170f = this.f74166b.acquire();
            this.f74165a.get(this.f74167c).e(priority, this);
            if (this.f74171g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Data> getDataClass() {
            return this.f74165a.get(0).getDataClass();
        }
    }

    q(@NonNull List<n<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.f74163a = list;
        this.f74164b = pool;
    }

    @Override // d0.n
    public boolean a(@NonNull Model model) {
        Iterator<n<Model, Data>> it = this.f74163a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // d0.n
    public n.a<Data> b(@NonNull Model model, int i11, int i12, @NonNull y.e eVar) {
        n.a<Data> aVarB;
        int size = this.f74163a.size();
        ArrayList arrayList = new ArrayList(size);
        y.b bVar = null;
        for (int i13 = 0; i13 < size; i13++) {
            n<Model, Data> nVar = this.f74163a.get(i13);
            if (nVar.a(model) && (aVarB = nVar.b(model, i11, i12, eVar)) != null) {
                bVar = aVarB.f74156a;
                arrayList.add(aVarB.f74158c);
            }
        }
        if (arrayList.isEmpty() || bVar == null) {
            return null;
        }
        return new n.a<>(bVar, new a(arrayList, this.f74164b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f74163a.toArray()) + '}';
    }
}
