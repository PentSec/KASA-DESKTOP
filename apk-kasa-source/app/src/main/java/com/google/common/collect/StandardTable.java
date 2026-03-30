package com.google.common.collect;

import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.collect.b1;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class StandardTable<R, C, V> extends com.google.common.collect.i<R, C, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> backingMap;
    private transient Set<C> columnKeySet;
    private transient StandardTable<R, C, V>.f columnMap;
    final com.google.common.base.q<? extends Map<C, V>> factory;
    private transient Map<R, Map<C, V>> rowMap;

    private class b implements Iterator<b1.a<R, C, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<Map.Entry<R, Map<C, V>>> f7701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map.Entry<R, Map<C, V>> f7702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Iterator<Map.Entry<C, V>> f7703c;

        private b() {
            this.f7701a = StandardTable.this.backingMap.entrySet().iterator();
            this.f7703c = Iterators.j();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b1.a<R, C, V> next() {
            if (!this.f7703c.hasNext()) {
                Map.Entry<R, Map<C, V>> next = this.f7701a.next();
                this.f7702b = next;
                this.f7703c = next.getValue().entrySet().iterator();
            }
            Objects.requireNonNull(this.f7702b);
            Map.Entry<C, V> next2 = this.f7703c.next();
            return Tables.b(this.f7702b.getKey(), next2.getKey(), next2.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7701a.hasNext() || this.f7703c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f7703c.remove();
            Map.Entry<R, Map<C, V>> entry = this.f7702b;
            Objects.requireNonNull(entry);
            if (entry.getValue().isEmpty()) {
                this.f7701a.remove();
                this.f7702b = null;
            }
        }
    }

    private class c extends Maps.q<R, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final C f7705d;

        private class a extends Sets.b<Map.Entry<R, V>> {
            private a() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                c.this.d(Predicates.a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o11) {
                if (!(o11 instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o11;
                return StandardTable.this.containsMapping(entry.getKey(), c.this.f7705d, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                c cVar = c.this;
                return !StandardTable.this.containsColumn(cVar.f7705d);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, V>> iterator() {
                return new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.removeMapping(entry.getKey(), c.this.f7705d, entry.getValue());
            }

            @Override // com.google.common.collect.Sets.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c11) {
                return c.this.d(Predicates.f(Predicates.d(c11)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    if (it.next().containsKey(c.this.f7705d)) {
                        i11++;
                    }
                }
                return i11;
            }
        }

        private class b extends AbstractIterator<Map.Entry<R, V>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<Map.Entry<R, Map<C, V>>> f7708c;

            class a extends com.google.common.collect.b<R, V> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f7710a;

                a(final Map.Entry val$entry) {
                    this.f7710a = val$entry;
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public R getKey() {
                    return (R) this.f7710a.getKey();
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public V getValue() {
                    return (V) ((Map) this.f7710a.getValue()).get(c.this.f7705d);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.collect.b, java.util.Map.Entry
                public V setValue(V v11) {
                    return (V) k0.a(((Map) this.f7710a.getValue()).put(c.this.f7705d, com.google.common.base.l.r(v11)));
                }
            }

            private b() {
                this.f7708c = StandardTable.this.backingMap.entrySet().iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<R, V> a() {
                while (this.f7708c.hasNext()) {
                    Map.Entry<R, Map<C, V>> next = this.f7708c.next();
                    if (next.getValue().containsKey(c.this.f7705d)) {
                        return new a(next);
                    }
                }
                return b();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.StandardTable$c$c, reason: collision with other inner class name */
        private class C0154c extends Maps.l<R, V> {
            C0154c() {
                super(c.this);
            }

            @Override // com.google.common.collect.Maps.l, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                c cVar = c.this;
                return StandardTable.this.contains(obj, cVar.f7705d);
            }

            @Override // com.google.common.collect.Maps.l, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                c cVar = c.this;
                return StandardTable.this.remove(obj, cVar.f7705d) != null;
            }

            @Override // com.google.common.collect.Sets.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(final Collection<?> c11) {
                return c.this.d(Maps.n(Predicates.f(Predicates.d(c11))));
            }
        }

        private class d extends Maps.p<R, V> {
            d() {
                super(c.this);
            }

            @Override // com.google.common.collect.Maps.p, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                return obj != null && c.this.d(Maps.F(Predicates.c(obj)));
            }

            @Override // com.google.common.collect.Maps.p, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(final Collection<?> c11) {
                return c.this.d(Maps.F(Predicates.d(c11)));
            }

            @Override // com.google.common.collect.Maps.p, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(final Collection<?> c11) {
                return c.this.d(Maps.F(Predicates.f(Predicates.d(c11))));
            }
        }

        c(C c11) {
            this.f7705d = (C) com.google.common.base.l.r(c11);
        }

        @Override // com.google.common.collect.Maps.q
        Set<Map.Entry<R, V>> a() {
            return new a();
        }

        @Override // com.google.common.collect.Maps.q
        /* JADX INFO: renamed from: b */
        Set<R> g() {
            return new C0154c();
        }

        @Override // com.google.common.collect.Maps.q
        Collection<V> c() {
            return new d();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return StandardTable.this.contains(key, this.f7705d);
        }

        boolean d(com.google.common.base.m<? super Map.Entry<R, V>> predicate) {
            Iterator<Map.Entry<R, Map<C, V>>> it = StandardTable.this.backingMap.entrySet().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                Map.Entry<R, Map<C, V>> next = it.next();
                Map<C, V> value = next.getValue();
                V v11 = value.get(this.f7705d);
                if (v11 != null && predicate.apply(Maps.i(next.getKey(), v11))) {
                    value.remove(this.f7705d);
                    if (value.isEmpty()) {
                        it.remove();
                    }
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            return (V) StandardTable.this.get(obj, this.f7705d);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(R r11, V v11) {
            return (V) StandardTable.this.put(r11, this.f7705d, v11);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            return (V) StandardTable.this.remove(obj, this.f7705d);
        }
    }

    private class d extends AbstractIterator<C> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map<C, V> f7714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Iterator<Map<C, V>> f7715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Iterator<Map.Entry<C, V>> f7716e;

        private d() {
            this.f7714c = StandardTable.this.factory.get();
            this.f7715d = StandardTable.this.backingMap.values().iterator();
            this.f7716e = Iterators.h();
        }

        @Override // com.google.common.collect.AbstractIterator
        protected C a() {
            while (true) {
                if (this.f7716e.hasNext()) {
                    Map.Entry<C, V> next = this.f7716e.next();
                    if (!this.f7714c.containsKey(next.getKey())) {
                        this.f7714c.put(next.getKey(), next.getValue());
                        return next.getKey();
                    }
                } else {
                    if (!this.f7715d.hasNext()) {
                        return b();
                    }
                    this.f7716e = this.f7715d.next().entrySet().iterator();
                }
            }
        }
    }

    private class e extends StandardTable<R, C, V>.i<C> {
        private e() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return StandardTable.this.containsColumn(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<C> iterator() {
            return StandardTable.this.createColumnKeyIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean z11 = false;
            if (obj == null) {
                return false;
            }
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().remove(obj)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // com.google.common.collect.Sets.b, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c11) {
            com.google.common.base.l.r(c11);
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (Iterators.s(next.keySet().iterator(), c11)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // com.google.common.collect.Sets.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c11) {
            com.google.common.base.l.r(c11);
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().retainAll(c11)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Iterators.v(iterator());
        }
    }

    private class f extends Maps.q<C, Map<R, V>> {

        class a extends StandardTable<R, C, V>.i<Map.Entry<C, Map<R, V>>> {

            /* JADX INFO: renamed from: com.google.common.collect.StandardTable$f$a$a, reason: collision with other inner class name */
            class C0155a implements com.google.common.base.e<C, Map<R, V>> {
                C0155a() {
                }

                @Override // com.google.common.base.e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map<R, V> apply(C columnKey) {
                    return StandardTable.this.column(columnKey);
                }
            }

            a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!StandardTable.this.containsColumn(entry.getKey())) {
                    return false;
                }
                Map<R, V> map = f.this.get(entry.getKey());
                Objects.requireNonNull(map);
                return map.equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<C, Map<R, V>>> iterator() {
                return Maps.c(StandardTable.this.columnKeySet(), new C0155a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                StandardTable.this.removeColumn(((Map.Entry) obj).getKey());
                return true;
            }

            @Override // com.google.common.collect.Sets.b, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c11) {
                com.google.common.base.l.r(c11);
                return Sets.i(this, c11.iterator());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Sets.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c11) {
                com.google.common.base.l.r(c11);
                boolean z11 = false;
                for (Object obj : Lists.k(StandardTable.this.columnKeySet().iterator())) {
                    if (!c11.contains(Maps.i(obj, StandardTable.this.column(obj)))) {
                        StandardTable.this.removeColumn(obj);
                        z11 = true;
                    }
                }
                return z11;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.columnKeySet().size();
            }
        }

        private class b extends Maps.p<C, Map<R, V>> {
            b() {
                super(f.this);
            }

            @Override // com.google.common.collect.Maps.p, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                for (Map.Entry<C, Map<R, V>> entry : f.this.entrySet()) {
                    if (entry.getValue().equals(obj)) {
                        StandardTable.this.removeColumn(entry.getKey());
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.p, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> c11) {
                com.google.common.base.l.r(c11);
                boolean z11 = false;
                for (Object obj : Lists.k(StandardTable.this.columnKeySet().iterator())) {
                    if (c11.contains(StandardTable.this.column(obj))) {
                        StandardTable.this.removeColumn(obj);
                        z11 = true;
                    }
                }
                return z11;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.p, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> c11) {
                com.google.common.base.l.r(c11);
                boolean z11 = false;
                for (Object obj : Lists.k(StandardTable.this.columnKeySet().iterator())) {
                    if (!c11.contains(StandardTable.this.column(obj))) {
                        StandardTable.this.removeColumn(obj);
                        z11 = true;
                    }
                }
                return z11;
            }
        }

        private f() {
        }

        @Override // com.google.common.collect.Maps.q
        public Set<Map.Entry<C, Map<R, V>>> a() {
            return new a();
        }

        @Override // com.google.common.collect.Maps.q
        Collection<Map<R, V>> c() {
            return new b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return StandardTable.this.containsColumn(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map<R, V> get(Object key) {
            if (!StandardTable.this.containsColumn(key)) {
                return null;
            }
            StandardTable standardTable = StandardTable.this;
            Objects.requireNonNull(key);
            return standardTable.column(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map<R, V> remove(Object key) {
            if (StandardTable.this.containsColumn(key)) {
                return StandardTable.this.removeColumn(key);
            }
            return null;
        }

        @Override // com.google.common.collect.Maps.q, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set<C> h() {
            return StandardTable.this.columnKeySet();
        }
    }

    class g extends Maps.k<C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final R f7723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<C, V> f7724b;

        class a implements Iterator<Map.Entry<C, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f7726a;

            a(final Iterator val$iterator) {
                this.f7726a = val$iterator;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<C, V> next() {
                return g.this.e((Map.Entry) this.f7726a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7726a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f7726a.remove();
                g.this.c();
            }
        }

        class b extends v<C, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Map.Entry f7728a;

            b(final g this$1, final Map.Entry val$entry) {
                this.f7728a = val$entry;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.x
            /* JADX INFO: renamed from: a */
            public Map.Entry<C, V> delegate() {
                return this.f7728a;
            }

            @Override // com.google.common.collect.v, java.util.Map.Entry
            public boolean equals(Object object) {
                return standardEquals(object);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.v, java.util.Map.Entry
            public V setValue(V v11) {
                return (V) super.setValue(com.google.common.base.l.r(v11));
            }
        }

        g(R r11) {
            this.f7723a = (R) com.google.common.base.l.r(r11);
        }

        @Override // com.google.common.collect.Maps.k
        Iterator<Map.Entry<C, V>> a() {
            d();
            Map<C, V> map = this.f7724b;
            return map == null ? Iterators.j() : new a(map.entrySet().iterator());
        }

        Map<C, V> b() {
            return StandardTable.this.backingMap.get(this.f7723a);
        }

        void c() {
            d();
            Map<C, V> map = this.f7724b;
            if (map == null || !map.isEmpty()) {
                return;
            }
            StandardTable.this.backingMap.remove(this.f7723a);
            this.f7724b = null;
        }

        @Override // com.google.common.collect.Maps.k, java.util.AbstractMap, java.util.Map
        public void clear() {
            d();
            Map<C, V> map = this.f7724b;
            if (map != null) {
                map.clear();
            }
            c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            Map<C, V> map;
            d();
            return (key == null || (map = this.f7724b) == null || !Maps.u(map, key)) ? false : true;
        }

        final void d() {
            Map<C, V> map = this.f7724b;
            if (map == null || (map.isEmpty() && StandardTable.this.backingMap.containsKey(this.f7723a))) {
                this.f7724b = b();
            }
        }

        Map.Entry<C, V> e(final Map.Entry<C, V> entry) {
            return new b(this, entry);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            Map<C, V> map;
            d();
            if (obj == null || (map = this.f7724b) == null) {
                return null;
            }
            return (V) Maps.v(map, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(C c11, V v11) {
            com.google.common.base.l.r(c11);
            com.google.common.base.l.r(v11);
            Map<C, V> map = this.f7724b;
            return (map == null || map.isEmpty()) ? (V) StandardTable.this.put(this.f7723a, c11, v11) : this.f7724b.put(c11, v11);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            d();
            Map<C, V> map = this.f7724b;
            if (map == null) {
                return null;
            }
            V v11 = (V) Maps.w(map, obj);
            c();
            return v11;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            d();
            Map<C, V> map = this.f7724b;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    class h extends Maps.q<R, Map<C, V>> {

        class a extends StandardTable<R, C, V>.i<Map.Entry<R, Map<C, V>>> {

            /* JADX INFO: renamed from: com.google.common.collect.StandardTable$h$a$a, reason: collision with other inner class name */
            class C0156a implements com.google.common.base.e<R, Map<C, V>> {
                C0156a() {
                }

                @Override // com.google.common.base.e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map<C, V> apply(R rowKey) {
                    return StandardTable.this.row(rowKey);
                }
            }

            a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && m.c(StandardTable.this.backingMap.entrySet(), entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
                return Maps.c(StandardTable.this.backingMap.keySet(), new C0156a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && StandardTable.this.backingMap.entrySet().remove(entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.backingMap.size();
            }
        }

        h() {
        }

        @Override // com.google.common.collect.Maps.q
        protected Set<Map.Entry<R, Map<C, V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return StandardTable.this.containsRow(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map<C, V> get(Object key) {
            if (!StandardTable.this.containsRow(key)) {
                return null;
            }
            StandardTable standardTable = StandardTable.this;
            Objects.requireNonNull(key);
            return standardTable.row(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map<C, V> remove(Object key) {
            if (key == null) {
                return null;
            }
            return StandardTable.this.backingMap.remove(key);
        }
    }

    private abstract class i<T> extends Sets.b<T> {
        private i() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            StandardTable.this.backingMap.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return StandardTable.this.backingMap.isEmpty();
        }
    }

    StandardTable(Map<R, Map<C, V>> backingMap, com.google.common.base.q<? extends Map<C, V>> factory) {
        this.backingMap = backingMap;
        this.factory = factory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean containsMapping(Object rowKey, Object columnKey, Object value) {
        return value != null && value.equals(get(rowKey, columnKey));
    }

    private Map<C, V> getOrCreate(R rowKey) {
        Map<C, V> map = this.backingMap.get(rowKey);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = this.factory.get();
        this.backingMap.put(rowKey, map2);
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<R, V> removeColumn(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = this.backingMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V vRemove = next.getValue().remove(obj);
            if (vRemove != null) {
                linkedHashMap.put(next.getKey(), vRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeMapping(Object rowKey, Object columnKey, Object value) {
        if (!containsMapping(rowKey, columnKey, value)) {
            return false;
        }
        remove(rowKey, columnKey);
        return true;
    }

    @Override // com.google.common.collect.i
    Iterator<b1.a<R, C, V>> cellIterator() {
        return new b();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public Set<b1.a<R, C, V>> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.i
    public void clear() {
        this.backingMap.clear();
    }

    public Map<R, V> column(C columnKey) {
        return new c(columnKey);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public Set<C> columnKeySet() {
        Set<C> set = this.columnKeySet;
        if (set != null) {
            return set;
        }
        e eVar = new e();
        this.columnKeySet = eVar;
        return eVar;
    }

    @Override // com.google.common.collect.b1
    public Map<C, Map<R, V>> columnMap() {
        StandardTable<R, C, V>.f fVar = this.columnMap;
        if (fVar != null) {
            return fVar;
        }
        StandardTable<R, C, V>.f fVar2 = new f();
        this.columnMap = fVar2;
        return fVar2;
    }

    @Override // com.google.common.collect.i
    public boolean contains(Object rowKey, Object columnKey) {
        return (rowKey == null || columnKey == null || !super.contains(rowKey, columnKey)) ? false : true;
    }

    @Override // com.google.common.collect.i
    public boolean containsColumn(Object columnKey) {
        if (columnKey == null) {
            return false;
        }
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        while (it.hasNext()) {
            if (Maps.u(it.next(), columnKey)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.i
    public boolean containsRow(Object rowKey) {
        return rowKey != null && Maps.u(this.backingMap, rowKey);
    }

    @Override // com.google.common.collect.i
    public boolean containsValue(Object value) {
        return value != null && super.containsValue(value);
    }

    Iterator<C> createColumnKeyIterator() {
        return new d();
    }

    Map<R, Map<C, V>> createRowMap() {
        return new h();
    }

    @Override // com.google.common.collect.i
    public V get(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return (V) super.get(obj, obj2);
    }

    @Override // com.google.common.collect.i
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override // com.google.common.collect.i
    public V put(R rowKey, C columnKey, V value) {
        com.google.common.base.l.r(rowKey);
        com.google.common.base.l.r(columnKey);
        com.google.common.base.l.r(value);
        return getOrCreate(rowKey).put(columnKey, value);
    }

    @Override // com.google.common.collect.i
    public V remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) Maps.v(this.backingMap, obj)) == null) {
            return null;
        }
        V v11 = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return v11;
    }

    @Override // com.google.common.collect.b1
    public Map<C, V> row(R rowKey) {
        return new g(rowKey);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.b1
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.b1
    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> map = this.rowMap;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapCreateRowMap = createRowMap();
        this.rowMap = mapCreateRowMap;
        return mapCreateRowMap;
    }

    @Override // com.google.common.collect.b1
    public int size() {
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // com.google.common.collect.i
    public Collection<V> values() {
        return super.values();
    }
}
