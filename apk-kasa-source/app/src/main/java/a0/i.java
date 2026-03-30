package a0;

import android.util.Log;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements a0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<a, Object> f8a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f9b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f10c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, a0.a<?>> f11d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13f;

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f14a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f16c;

        a(b bVar) {
            this.f14a = bVar;
        }

        @Override // a0.l
        public void a() {
            this.f14a.c(this);
        }

        void b(int i11, Class<?> cls) {
            this.f15b = i11;
            this.f16c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f15b == aVar.f15b && this.f16c == aVar.f16c;
        }

        public int hashCode() {
            int i11 = this.f15b * 31;
            Class<?> cls = this.f16c;
            return i11 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f15b + "array=" + this.f16c + '}';
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class b extends c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // a0.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i11, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i11, cls);
            return aVarB;
        }
    }

    public i(int i11) {
        this.f12e = i11;
    }

    private void e(int i11, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapL = l(cls);
        Integer num = navigableMapL.get(Integer.valueOf(i11));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i11));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i11), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i11 + ", this: " + this);
    }

    private void f() {
        g(this.f12e);
    }

    private void g(int i11) {
        while (this.f13f > i11) {
            Object objF = this.f8a.f();
            r0.i.d(objF);
            a0.a aVarH = h(objF);
            this.f13f -= aVarH.a(objF) * aVarH.b();
            e(aVarH.a(objF), objF.getClass());
            if (Log.isLoggable(aVarH.getTag(), 2)) {
                Log.v(aVarH.getTag(), "evicted: " + aVarH.a(objF));
            }
        }
    }

    private <T> a0.a<T> h(T t11) {
        return i(t11.getClass());
    }

    private <T> a0.a<T> i(Class<T> cls) {
        a0.a<T> fVar = (a0.a) this.f11d.get(cls);
        if (fVar == null) {
            if (cls.equals(int[].class)) {
                fVar = new h();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                fVar = new f();
            }
            this.f11d.put(cls, fVar);
        }
        return fVar;
    }

    @Nullable
    private <T> T j(a aVar) {
        return (T) this.f8a.a(aVar);
    }

    private <T> T k(a aVar, Class<T> cls) {
        a0.a<T> aVarI = i(cls);
        T t11 = (T) j(aVar);
        if (t11 != null) {
            this.f13f -= aVarI.a(t11) * aVarI.b();
            e(aVarI.a(t11), cls);
        }
        if (t11 != null) {
            return t11;
        }
        if (Log.isLoggable(aVarI.getTag(), 2)) {
            Log.v(aVarI.getTag(), "Allocated " + aVar.f15b + " bytes");
        }
        return aVarI.newArray(aVar.f15b);
    }

    private NavigableMap<Integer, Integer> l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f10c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f10c.put(cls, treeMap);
        return treeMap;
    }

    private boolean m() {
        int i11 = this.f13f;
        return i11 == 0 || this.f12e / i11 >= 2;
    }

    private boolean n(int i11) {
        return i11 <= this.f12e / 2;
    }

    private boolean o(int i11, Integer num) {
        return num != null && (m() || num.intValue() <= i11 * 8);
    }

    @Override // a0.b
    public synchronized void a(int i11) {
        try {
            if (i11 >= 40) {
                b();
            } else if (i11 >= 20 || i11 == 15) {
                g(this.f12e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // a0.b
    public synchronized void b() {
        g(0);
    }

    @Override // a0.b
    public synchronized <T> T c(int i11, Class<T> cls) {
        Integer numCeilingKey;
        numCeilingKey = l(cls).ceilingKey(Integer.valueOf(i11));
        return (T) k(o(i11, numCeilingKey) ? this.f9b.e(numCeilingKey.intValue(), cls) : this.f9b.e(i11, cls), cls);
    }

    @Override // a0.b
    public synchronized <T> T d(int i11, Class<T> cls) {
        return (T) k(this.f9b.e(i11, cls), cls);
    }

    @Override // a0.b
    public synchronized <T> void put(T t11) {
        Class<?> cls = t11.getClass();
        a0.a<T> aVarI = i(cls);
        int iA = aVarI.a(t11);
        int iB = aVarI.b() * iA;
        if (n(iB)) {
            a aVarE = this.f9b.e(iA, cls);
            this.f8a.d(aVarE, t11);
            NavigableMap<Integer, Integer> navigableMapL = l(cls);
            Integer num = navigableMapL.get(Integer.valueOf(aVarE.f15b));
            Integer numValueOf = Integer.valueOf(aVarE.f15b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f13f += iB;
            f();
        }
    }
}
