package zg0;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CollectionUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collection f93840a = Collections.emptyList();

    /* JADX INFO: compiled from: CollectionUtils.java */
    private static class a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<O, Integer> f93841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<O, Integer> f93842b;

        public a(Iterable<? extends O> iterable, Iterable<? extends O> iterable2) {
            this.f93841a = e.f(iterable);
            this.f93842b = e.f(iterable2);
        }

        private int c(Object obj, Map<?, Integer> map) {
            Integer num = map.get(obj);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public int a(Object obj) {
            return c(obj, this.f93841a);
        }

        public int b(Object obj) {
            return c(obj, this.f93842b);
        }

        public final int e(Object obj) {
            return Math.min(a(obj), b(obj));
        }
    }

    /* JADX INFO: compiled from: CollectionUtils.java */
    private static class b<O> extends a<O> implements Iterable<O> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<O> f93843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<O> f93844d;

        public b(Iterable<? extends O> iterable, Iterable<? extends O> iterable2) {
            super(iterable, iterable2);
            HashSet hashSet = new HashSet();
            this.f93843c = hashSet;
            e.a(hashSet, iterable);
            e.a(hashSet, iterable2);
            this.f93844d = new ArrayList(hashSet.size());
        }

        public Collection<O> f() {
            return this.f93844d;
        }

        public void g(O o11, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                this.f93844d.add(o11);
            }
        }

        @Override // java.lang.Iterable
        public Iterator<O> iterator() {
            return this.f93843c.iterator();
        }
    }

    public static <C> boolean a(Collection<C> collection, Iterable<? extends C> iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : b(collection, iterable.iterator());
    }

    public static <C> boolean b(Collection<C> collection, Iterator<? extends C> it) {
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static <T> Collection<T> c() {
        return f93840a;
    }

    public static <T> Collection<T> d(Collection<T> collection) {
        return collection == null ? c() : collection;
    }

    public static <T> boolean e(Iterable<T> iterable, x<? super T> xVar) {
        boolean z11 = false;
        if (iterable != null && xVar != null) {
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                if (!xVar.evaluate(it.next())) {
                    it.remove();
                    z11 = true;
                }
            }
        }
        return z11;
    }

    public static <O> Map<O, Integer> f(Iterable<? extends O> iterable) {
        HashMap map = new HashMap();
        for (O o11 : iterable) {
            Integer num = (Integer) map.get(o11);
            if (num == null) {
                map.put(o11, 1);
            } else {
                map.put(o11, Integer.valueOf(num.intValue() + 1));
            }
        }
        return map;
    }

    public static <O> Collection<O> g(Iterable<? extends O> iterable, Iterable<? extends O> iterable2) {
        b bVar = new b(iterable, iterable2);
        for (O o11 : bVar) {
            bVar.g(o11, bVar.e(o11));
        }
        return bVar.f();
    }

    public static boolean h(Collection<?> collection, Collection<?> collection2) {
        a aVar = new a(collection, collection2);
        for (Object obj : collection) {
            if (aVar.a(obj) > aVar.b(obj)) {
                return false;
            }
        }
        return true;
    }

    public static int i(Object obj) {
        int i11 = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Map) {
            return ((Map) obj).size();
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).size();
        }
        if (obj instanceof Iterable) {
            return l.c((Iterable) obj);
        }
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length;
        }
        if (obj instanceof Iterator) {
            return m.b((Iterator) obj);
        }
        if (obj instanceof Enumeration) {
            Enumeration enumeration = (Enumeration) obj;
            while (enumeration.hasMoreElements()) {
                i11++;
                enumeration.nextElement();
            }
            return i11;
        }
        try {
            return Array.getLength(obj);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Unsupported object type: " + obj.getClass().getName());
        }
    }
}
