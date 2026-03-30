package w5;

import java.lang.ref.ReferenceQueue;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import w5.c;
import w5.h;

/* JADX INFO: compiled from: IdWeakHashMap.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ReferenceQueue f92005c;

    /* JADX INFO: compiled from: IdWeakHashMap.java */
    private final class b extends AbstractSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Set f92006a;

        /* JADX INFO: compiled from: IdWeakHashMap.java */
        class a extends com.mchange.v1.util.f {

            /* JADX INFO: renamed from: w5.d$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: IdWeakHashMap.java */
            class C0781a extends c.b {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f92009b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Object f92010c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0781a(Map.Entry entry, Object obj) {
                    super(entry);
                    this.f92010c = obj;
                    this.f92009b = obj;
                }
            }

            a(Iterator it, boolean z11) {
                super(it, z11);
            }

            @Override // com.mchange.v1.util.f
            protected Object b(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                Object objA = ((w5.a) entry.getKey()).a();
                return objA == null ? com.mchange.v1.util.f.f9802e : new C0781a(entry, objA);
            }
        }

        private b() {
            this.f92006a = d.this.d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            try {
                d.this.f91999a.clear();
            } finally {
                d.this.g();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            try {
                if (!(obj instanceof Map.Entry)) {
                    d.this.g();
                    return false;
                }
                return this.f92006a.contains(d.this.b((Map.Entry) obj));
            } finally {
                d.this.g();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            try {
                return new a(this.f92006a.iterator(), true);
            } finally {
                d.this.g();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            try {
                if (!(obj instanceof Map.Entry)) {
                    d.this.g();
                    return false;
                }
                return this.f92006a.remove(d.this.b((Map.Entry) obj));
            } finally {
                d.this.g();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            d.this.g();
            return this.f92006a.size();
        }
    }

    public d(e eVar) {
        super(new HashMap(), eVar);
        this.f92005c = new ReferenceQueue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        while (true) {
            h.a aVar = (h.a) this.f92005c.poll();
            if (aVar == null) {
                return;
            } else {
                e(aVar.a());
            }
        }
    }

    @Override // w5.c
    protected w5.a c(Object obj) {
        return new h(obj, this.f92000b, this.f92005c);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        try {
            super.clear();
        } finally {
            g();
        }
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        try {
            return super.containsKey(obj);
        } finally {
            g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        try {
            return super.containsValue(obj);
        } finally {
            g();
        }
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        try {
            return new b();
        } finally {
            g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        try {
            return super.equals(obj);
        } finally {
            g();
        }
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        try {
            return super.get(obj);
        } finally {
            g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        try {
            return super.hashCode();
        } finally {
            g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        try {
            return super.isEmpty();
        } finally {
            g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        try {
            return super.keySet();
        } finally {
            g();
        }
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        try {
            return super.put(obj, obj2);
        } finally {
            g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        try {
            super.putAll(map);
        } finally {
            g();
        }
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        try {
            return super.remove(obj);
        } finally {
            g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        g();
        return super.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        try {
            return super.values();
        } finally {
            g();
        }
    }
}
