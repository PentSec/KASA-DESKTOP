package com.mchange.v2.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DoubleWeakHashMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Map {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ReferenceQueue f10229b = new ReferenceQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ReferenceQueue f10230c = new ReferenceQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f10231d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Set f10232e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Collection f10233f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap f10228a = new HashMap();

    /* JADX INFO: compiled from: DoubleWeakHashMap.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10234a;

        b() {
        }

        public void a() {
            this.f10234a = null;
        }

        public Object b() {
            return this.f10234a;
        }

        public b c(Object obj) {
            this.f10234a = obj;
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return b().equals(((b) obj).b());
            }
            if (obj instanceof g) {
                return b().equals(((g) obj).get());
            }
            return false;
        }

        public int hashCode() {
            return this.f10234a.hashCode();
        }
    }

    /* JADX INFO: compiled from: DoubleWeakHashMap.java */
    class c extends com.mchange.v1.util.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map.Entry f10235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f10236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f10237c;

        c(Map.Entry entry, Object obj, Object obj2) {
            this.f10235a = entry;
            this.f10236b = obj;
            this.f10237c = obj2;
        }

        @Override // com.mchange.v1.util.a, java.util.Map.Entry
        public final Object getKey() {
            return this.f10236b;
        }

        @Override // com.mchange.v1.util.a, java.util.Map.Entry
        public final Object getValue() {
            return this.f10237c;
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            return this.f10235a.setValue(new h((g) this.f10235a.getKey(), obj, a.this.f10230c));
        }
    }

    /* JADX INFO: compiled from: DoubleWeakHashMap.java */
    private final class d extends AbstractSet {

        /* JADX INFO: renamed from: com.mchange.v2.util.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DoubleWeakHashMap.java */
        class C0184a extends com.mchange.v1.util.f {
            C0184a(Iterator it, boolean z11) {
                super(it, z11);
            }

            @Override // com.mchange.v1.util.f
            protected Object b(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                T t11 = ((g) entry.getKey()).get();
                T t12 = ((h) entry.getValue()).get();
                return (t11 == 0 || t12 == 0) ? com.mchange.v1.util.f.f9802e : a.this.new c(entry, t11, t12);
            }
        }

        private d() {
        }

        private Set a() {
            a.this.a();
            return a.this.f10228a.entrySet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new C0184a(a().iterator(), true);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    /* JADX INFO: compiled from: DoubleWeakHashMap.java */
    static final class g extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10245a;

        g(Object obj, ReferenceQueue referenceQueue) {
            super(obj, referenceQueue);
            this.f10245a = obj.hashCode();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof g) {
                T t11 = get();
                Object obj2 = ((g) obj).get();
                if (t11 == 0 || obj2 == null) {
                    return false;
                }
                return t11.equals(obj2);
            }
            if (obj instanceof b) {
                T t12 = get();
                Object objB = ((b) obj).b();
                if (t12 != 0 && objB != null) {
                    return t12.equals(objB);
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f10245a;
        }
    }

    /* JADX INFO: compiled from: DoubleWeakHashMap.java */
    static final class h extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f10246a;

        h(g gVar, Object obj, ReferenceQueue referenceQueue) {
            super(obj, referenceQueue);
            this.f10246a = gVar;
        }

        public g a() {
            return this.f10246a;
        }
    }

    private h b(Object obj, Object obj2) {
        g gVar = new g(obj, this.f10229b);
        return (h) this.f10228a.put(gVar, new h(gVar, obj2, this.f10230c));
    }

    public void a() {
        while (true) {
            g gVar = (g) this.f10229b.poll();
            if (gVar == null) {
                break;
            } else {
                this.f10228a.remove(gVar);
            }
        }
        while (true) {
            h hVar = (h) this.f10230c.poll();
            if (hVar == null) {
                return;
            } else {
                this.f10228a.remove(hVar.a());
            }
        }
    }

    @Override // java.util.Map
    public void clear() {
        a();
        this.f10228a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        a();
        try {
            return this.f10228a.containsKey(this.f10231d.c(obj));
        } finally {
            this.f10231d.a();
        }
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Iterator it = this.f10228a.values().iterator();
        while (it.hasNext()) {
            if (obj.equals(((h) it.next()).get())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public Set entrySet() {
        a();
        return new d();
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        try {
            a();
            h hVar = (h) this.f10228a.get(this.f10231d.c(obj));
            return hVar == null ? null : hVar.get();
        } finally {
            this.f10231d.a();
        }
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        a();
        return this.f10228a.isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        a();
        if (this.f10232e == null) {
            this.f10232e = new e();
        }
        return this.f10232e;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        a();
        h hVarB = b(obj, obj2);
        if (hVarB != null) {
            return hVarB.get();
        }
        return null;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        a();
        for (Map.Entry entry : map.entrySet()) {
            b(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        try {
            a();
            h hVar = (h) this.f10228a.remove(this.f10231d.c(obj));
            return hVar == null ? null : hVar.get();
        } finally {
            this.f10231d.a();
        }
    }

    @Override // java.util.Map
    public int size() {
        a();
        return this.f10228a.size();
    }

    @Override // java.util.Map
    public Collection values() {
        if (this.f10233f == null) {
            this.f10233f = new f();
        }
        return this.f10233f;
    }

    /* JADX INFO: compiled from: DoubleWeakHashMap.java */
    class e implements Set {

        /* JADX INFO: renamed from: com.mchange.v2.util.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DoubleWeakHashMap.java */
        class C0185a extends com.mchange.v1.util.f {
            C0185a(Iterator it, boolean z11) {
                super(it, z11);
            }

            @Override // com.mchange.v1.util.f
            protected Object b(Object obj) {
                T t11 = ((g) obj).get();
                return t11 == 0 ? com.mchange.v1.util.f.f9802e : t11;
            }
        }

        e() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            a.this.a();
            throw new UnsupportedOperationException("You cannot add to a Map's key set.");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            a.this.a();
            throw new UnsupportedOperationException("You cannot add to a Map's key set.");
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            a.this.a();
            return new C0185a(a.this.f10228a.keySet().iterator(), true);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            return a.this.remove(obj) != null;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            Iterator it = collection.iterator();
            boolean zRemove = false;
            while (it.hasNext()) {
                zRemove |= remove(it.next());
            }
            return zRemove;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            Iterator it = iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                if (!collection.contains(it.next())) {
                    it.remove();
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            a.this.a();
            return new HashSet(this).toArray();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            a.this.a();
            return new HashSet(this).toArray(objArr);
        }
    }

    /* JADX INFO: compiled from: DoubleWeakHashMap.java */
    class f implements Collection {

        /* JADX INFO: renamed from: com.mchange.v2.util.a$f$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DoubleWeakHashMap.java */
        class C0186a extends com.mchange.v1.util.f {
            C0186a(Iterator it, boolean z11) {
                super(it, z11);
            }

            @Override // com.mchange.v1.util.f
            protected Object b(Object obj) {
                T t11 = ((h) obj).get();
                return t11 == 0 ? com.mchange.v1.util.f.f9802e : t11;
            }
        }

        f() {
        }

        private boolean a(Object obj) {
            Iterator it = a.this.f10228a.values().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                if (obj.equals(((h) it.next()).get())) {
                    it.remove();
                    z11 = true;
                }
            }
            return z11;
        }

        private boolean b(Collection collection) {
            Iterator it = a.this.f10228a.values().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                if (!collection.contains(((h) it.next()).get())) {
                    it.remove();
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            a.this.a();
            throw new UnsupportedOperationException("DoubleWeakHashMap does not support adding to its values Collection.");
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            a.this.a();
            throw new UnsupportedOperationException("DoubleWeakHashMap does not support adding to its values Collection.");
        }

        @Override // java.util.Collection
        public void clear() {
            a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return a.this.containsValue(obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0186a(a.this.f10228a.values().iterator(), true);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            a.this.a();
            return a(obj);
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            a.this.a();
            Iterator it = collection.iterator();
            boolean zA = false;
            while (it.hasNext()) {
                zA |= a(it.next());
            }
            return zA;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            a.this.a();
            return b(collection);
        }

        @Override // java.util.Collection
        public int size() {
            return a.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            a.this.a();
            return new ArrayList(this).toArray();
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            a.this.a();
            return new ArrayList(this).toArray(objArr);
        }
    }
}
