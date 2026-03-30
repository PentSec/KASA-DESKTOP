package a0;

import a0.l;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GroupedLinkedMap.java */
/* JADX INFO: loaded from: classes.dex */
class g<K extends l, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f2a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f3b = new HashMap();

    /* JADX INFO: compiled from: GroupedLinkedMap.java */
    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f4a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f5b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f6c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<K, V> f7d;

        a() {
            this(null);
        }

        public void a(V v11) {
            if (this.f5b == null) {
                this.f5b = new ArrayList();
            }
            this.f5b.add(v11);
        }

        @Nullable
        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f5b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f5b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k11) {
            this.f7d = this;
            this.f6c = this;
            this.f4a = k11;
        }
    }

    g() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f2a;
        aVar.f7d = aVar2;
        aVar.f6c = aVar2.f6c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f2a;
        aVar.f7d = aVar2.f7d;
        aVar.f6c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f7d;
        aVar2.f6c = aVar.f6c;
        aVar.f6c.f7d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f6c.f7d = aVar;
        aVar.f7d.f6c = aVar;
    }

    @Nullable
    public V a(K k11) {
        a<K, V> aVar = this.f3b.get(k11);
        if (aVar == null) {
            aVar = new a<>(k11);
            this.f3b.put(k11, aVar);
        } else {
            k11.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k11, V v11) {
        a<K, V> aVar = this.f3b.get(k11);
        if (aVar == null) {
            aVar = new a<>(k11);
            c(aVar);
            this.f3b.put(k11, aVar);
        } else {
            k11.a();
        }
        aVar.a(v11);
    }

    @Nullable
    public V f() {
        for (a aVar = this.f2a.f7d; !aVar.equals(this.f2a); aVar = aVar.f7d) {
            V v11 = (V) aVar.b();
            if (v11 != null) {
                return v11;
            }
            e(aVar);
            this.f3b.remove(aVar.f4a);
            ((l) aVar.f4a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f2a.f6c;
        boolean z11 = false;
        while (!aVar.equals(this.f2a)) {
            sb2.append('{');
            sb2.append(aVar.f4a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f6c;
            z11 = true;
        }
        if (z11) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
