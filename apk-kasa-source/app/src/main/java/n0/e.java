package n0;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ResourceDecoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f83059a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f83060b = new HashMap();

    /* JADX INFO: compiled from: ResourceDecoderRegistry.java */
    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f83061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f83062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final y.f<T, R> f83063c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, y.f<T, R> fVar) {
            this.f83061a = cls;
            this.f83062b = cls2;
            this.f83063c = fVar;
        }

        public boolean a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f83061a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f83062b);
        }
    }

    @NonNull
    private synchronized List<a<?, ?>> c(@NonNull String str) {
        List<a<?, ?>> arrayList;
        if (!this.f83059a.contains(str)) {
            this.f83059a.add(str);
        }
        arrayList = this.f83060b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f83060b.put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized <T, R> void a(@NonNull String str, @NonNull y.f<T, R> fVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, fVar));
    }

    @NonNull
    public synchronized <T, R> List<y.f<T, R>> b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f83059a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f83060b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f83063c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public synchronized <T, R> List<Class<R>> d(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f83059a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f83060b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f83062b)) {
                        arrayList.add(aVar.f83062b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(@NonNull List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f83059a);
        this.f83059a.clear();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f83059a.add(it.next());
        }
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f83059a.add(str);
            }
        }
    }
}
