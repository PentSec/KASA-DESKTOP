package com.google.common.collect;

import com.google.common.collect.Multimaps;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class LinkedListMultimap<K, V> extends com.google.common.collect.c<K, V> implements g0<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    private transient g<K, V> head;
    private transient Map<K, f<K, V>> keyToKeyList;
    private transient int modCount;
    private transient int size;
    private transient g<K, V> tail;

    class a extends AbstractSequentialList<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f7544a;

        a(final Object val$key) {
            this.f7544a = val$key;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int index) {
            return new i(this.f7544a, index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            f fVar = (f) LinkedListMultimap.this.keyToKeyList.get(this.f7544a);
            if (fVar == null) {
                return 0;
            }
            return fVar.f7557c;
        }
    }

    class b extends AbstractSequentialList<Map.Entry<K, V>> {
        b() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<Map.Entry<K, V>> listIterator(int index) {
            return new h(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    class c extends Sets.b<K> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object key) {
            return LinkedListMultimap.this.containsKey(key);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new e(LinkedListMultimap.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            return !LinkedListMultimap.this.removeAll(o11).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedListMultimap.this.keyToKeyList.size();
        }
    }

    class d extends AbstractSequentialList<V> {

        class a extends e1<Map.Entry<K, V>, V> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f7549b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(final d this$1, ListIterator backingIterator, final h val$nodeItr) {
                super(backingIterator);
                this.f7549b = val$nodeItr;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.d1
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public V a(Map.Entry<K, V> entry) {
                return entry.getValue();
            }

            @Override // com.google.common.collect.e1, java.util.ListIterator
            public void set(V value) {
                this.f7549b.f(value);
            }
        }

        d() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int index) {
            h hVar = new h(index);
            return new a(this, hVar, hVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    private static class f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f7555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f7556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7557c;

        f(g<K, V> firstNode) {
            this.f7555a = firstNode;
            this.f7556b = firstNode;
            firstNode.f7563f = null;
            firstNode.f7562e = null;
            this.f7557c = 1;
        }
    }

    private static final class g<K, V> extends com.google.common.collect.b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f7558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        V f7559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g<K, V> f7560c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        g<K, V> f7561d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g<K, V> f7562e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        g<K, V> f7563f;

        g(K key, V value) {
            this.f7558a = key;
            this.f7559b = value;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return this.f7558a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            return this.f7559b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V setValue(V newValue) {
            V v11 = this.f7559b;
            this.f7559b = newValue;
            return v11;
        }
    }

    private class h implements ListIterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f7565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g<K, V> f7566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        g<K, V> f7567d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7568e;

        h(int index) {
            this.f7568e = LinkedListMultimap.this.modCount;
            int size = LinkedListMultimap.this.size();
            com.google.common.base.l.t(index, size);
            if (index < size / 2) {
                this.f7565b = LinkedListMultimap.this.head;
                while (true) {
                    int i11 = index - 1;
                    if (index <= 0) {
                        break;
                    }
                    next();
                    index = i11;
                }
            } else {
                this.f7567d = LinkedListMultimap.this.tail;
                this.f7564a = size;
                while (true) {
                    int i12 = index + 1;
                    if (index >= size) {
                        break;
                    }
                    previous();
                    index = i12;
                }
            }
            this.f7566c = null;
        }

        private void b() {
            if (LinkedListMultimap.this.modCount != this.f7568e) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(Map.Entry<K, V> e11) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public g<K, V> next() {
            b();
            g<K, V> gVar = this.f7565b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f7566c = gVar;
            this.f7567d = gVar;
            this.f7565b = gVar.f7560c;
            this.f7564a++;
            return gVar;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public g<K, V> previous() {
            b();
            g<K, V> gVar = this.f7567d;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f7566c = gVar;
            this.f7565b = gVar;
            this.f7567d = gVar.f7561d;
            this.f7564a--;
            return gVar;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(Map.Entry<K, V> e11) {
            throw new UnsupportedOperationException();
        }

        void f(V value) {
            com.google.common.base.l.w(this.f7566c != null);
            this.f7566c.f7559b = value;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            b();
            return this.f7565b != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            b();
            return this.f7567d != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f7564a;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f7564a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            com.google.common.base.l.x(this.f7566c != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.f7566c;
            if (gVar != this.f7565b) {
                this.f7567d = gVar.f7561d;
                this.f7564a--;
            } else {
                this.f7565b = gVar.f7560c;
            }
            LinkedListMultimap.this.removeNode(gVar);
            this.f7566c = null;
            this.f7568e = LinkedListMultimap.this.modCount;
        }
    }

    LinkedListMultimap() {
        this(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g<K, V> addNode(K key, V value, g<K, V> nextSibling) {
        g<K, V> gVar = new g<>(key, value);
        if (this.head == null) {
            this.tail = gVar;
            this.head = gVar;
            this.keyToKeyList.put(key, new f<>(gVar));
            this.modCount++;
        } else if (nextSibling == null) {
            g<K, V> gVar2 = this.tail;
            Objects.requireNonNull(gVar2);
            gVar2.f7560c = gVar;
            gVar.f7561d = this.tail;
            this.tail = gVar;
            f<K, V> fVar = this.keyToKeyList.get(key);
            if (fVar == null) {
                this.keyToKeyList.put(key, new f<>(gVar));
                this.modCount++;
            } else {
                fVar.f7557c++;
                g<K, V> gVar3 = fVar.f7556b;
                gVar3.f7562e = gVar;
                gVar.f7563f = gVar3;
                fVar.f7556b = gVar;
            }
        } else {
            f<K, V> fVar2 = this.keyToKeyList.get(key);
            Objects.requireNonNull(fVar2);
            fVar2.f7557c++;
            gVar.f7561d = nextSibling.f7561d;
            gVar.f7563f = nextSibling.f7563f;
            gVar.f7560c = nextSibling;
            gVar.f7562e = nextSibling;
            g<K, V> gVar4 = nextSibling.f7563f;
            if (gVar4 == null) {
                fVar2.f7555a = gVar;
            } else {
                gVar4.f7562e = gVar;
            }
            g<K, V> gVar5 = nextSibling.f7561d;
            if (gVar5 == null) {
                this.head = gVar;
            } else {
                gVar5.f7560c = gVar;
            }
            nextSibling.f7561d = gVar;
            nextSibling.f7563f = gVar;
        }
        this.size++;
        return gVar;
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    private List<V> getCopy(K key) {
        return Collections.unmodifiableList(Lists.k(new i(key)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int i11 = stream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            put(stream.readObject(), stream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllNodes(K key) {
        Iterators.d(new i(key));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNode(g<K, V> node) {
        g<K, V> gVar = node.f7561d;
        if (gVar != null) {
            gVar.f7560c = node.f7560c;
        } else {
            this.head = node.f7560c;
        }
        g<K, V> gVar2 = node.f7560c;
        if (gVar2 != null) {
            gVar2.f7561d = gVar;
        } else {
            this.tail = gVar;
        }
        if (node.f7563f == null && node.f7562e == null) {
            f<K, V> fVarRemove = this.keyToKeyList.remove(node.f7558a);
            Objects.requireNonNull(fVarRemove);
            fVarRemove.f7557c = 0;
            this.modCount++;
        } else {
            f<K, V> fVar = this.keyToKeyList.get(node.f7558a);
            Objects.requireNonNull(fVar);
            fVar.f7557c--;
            g<K, V> gVar3 = node.f7563f;
            if (gVar3 == null) {
                g<K, V> gVar4 = node.f7562e;
                Objects.requireNonNull(gVar4);
                fVar.f7555a = gVar4;
            } else {
                gVar3.f7562e = node.f7562e;
            }
            g<K, V> gVar5 = node.f7562e;
            if (gVar5 == null) {
                g<K, V> gVar6 = node.f7563f;
                Objects.requireNonNull(gVar6);
                fVar.f7556b = gVar6;
            } else {
                gVar5.f7563f = node.f7563f;
            }
        }
        this.size--;
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.h0
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public /* bridge */ /* synthetic */ boolean containsEntry(Object key, Object value) {
        return super.containsEntry(key, value);
    }

    @Override // com.google.common.collect.h0
    public boolean containsKey(Object key) {
        return this.keyToKeyList.containsKey(key);
    }

    @Override // com.google.common.collect.c
    public boolean containsValue(Object value) {
        return values().contains(value);
    }

    @Override // com.google.common.collect.c
    Map<K, Collection<V>> createAsMap() {
        return new Multimaps.a(this);
    }

    @Override // com.google.common.collect.c
    Set<K> createKeySet() {
        return new c();
    }

    @Override // com.google.common.collect.c
    j0<K> createKeys() {
        return new Multimaps.c(this);
    }

    @Override // com.google.common.collect.c
    Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ boolean equals(Object object) {
        return super.equals(object);
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public boolean isEmpty() {
        return this.head == null;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ j0 keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public boolean put(K key, V value) {
        addNode(key, value, null);
        return true;
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ boolean putAll(h0 multimap) {
        return super.putAll(multimap);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public /* bridge */ /* synthetic */ boolean remove(Object key, Object value) {
        return super.remove(key, value);
    }

    @Override // com.google.common.collect.h0
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private LinkedListMultimap(int expectedKeys) {
        this.keyToKeyList = p0.d(expectedKeys);
    }

    public static <K, V> LinkedListMultimap<K, V> create(int expectedKeys) {
        return new LinkedListMultimap<>(expectedKeys);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    public List<Map.Entry<K, V>> createEntries() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    public List<V> createValues() {
        return new d();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.google.common.collect.h0
    public List<V> get(final K key) {
        return new a(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ boolean putAll(Object key, Iterable values) {
        return super.putAll(key, values);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.h0
    public List<V> removeAll(Object key) {
        List<V> copy = getCopy(key);
        removeAllNodes(key);
        return copy;
    }

    @Override // com.google.common.collect.c
    public List<V> replaceValues(K key, Iterable<? extends V> values) {
        List<V> copy = getCopy(key);
        i iVar = new i(key);
        Iterator<? extends V> it = values.iterator();
        while (iVar.hasNext() && it.hasNext()) {
            iVar.next();
            iVar.set(it.next());
        }
        while (iVar.hasNext()) {
            iVar.next();
            iVar.remove();
        }
        while (it.hasNext()) {
            iVar.add(it.next());
        }
        return copy;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.h0
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(h0<? extends K, ? extends V> multimap) {
        return new LinkedListMultimap<>(multimap);
    }

    private class e implements Iterator<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<K> f7550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f7551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g<K, V> f7552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7553d;

        private e() {
            this.f7550a = Sets.e(LinkedListMultimap.this.keySet().size());
            this.f7551b = LinkedListMultimap.this.head;
            this.f7553d = LinkedListMultimap.this.modCount;
        }

        private void a() {
            if (LinkedListMultimap.this.modCount != this.f7553d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f7551b != null;
        }

        @Override // java.util.Iterator
        public K next() {
            g<K, V> gVar;
            a();
            g<K, V> gVar2 = this.f7551b;
            if (gVar2 == null) {
                throw new NoSuchElementException();
            }
            this.f7552c = gVar2;
            this.f7550a.add(gVar2.f7558a);
            do {
                gVar = this.f7551b.f7560c;
                this.f7551b = gVar;
                if (gVar == null) {
                    break;
                }
            } while (!this.f7550a.add(gVar.f7558a));
            return this.f7552c.f7558a;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            com.google.common.base.l.x(this.f7552c != null, "no calls to next() since the last call to remove()");
            LinkedListMultimap.this.removeAllNodes(this.f7552c.f7558a);
            this.f7552c = null;
            this.f7553d = LinkedListMultimap.this.modCount;
        }

        /* synthetic */ e(LinkedListMultimap linkedListMultimap, a aVar) {
            this();
        }
    }

    private class i implements ListIterator<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f7570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g<K, V> f7572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        g<K, V> f7573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g<K, V> f7574e;

        i(K key) {
            this.f7570a = key;
            f fVar = (f) LinkedListMultimap.this.keyToKeyList.get(key);
            this.f7572c = fVar == null ? null : fVar.f7555a;
        }

        @Override // java.util.ListIterator
        public void add(V value) {
            this.f7574e = LinkedListMultimap.this.addNode(this.f7570a, value, this.f7572c);
            this.f7571b++;
            this.f7573d = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f7572c != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f7574e != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public V next() {
            g<K, V> gVar = this.f7572c;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f7573d = gVar;
            this.f7574e = gVar;
            this.f7572c = gVar.f7562e;
            this.f7571b++;
            return gVar.f7559b;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f7571b;
        }

        @Override // java.util.ListIterator
        public V previous() {
            g<K, V> gVar = this.f7574e;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f7573d = gVar;
            this.f7572c = gVar;
            this.f7574e = gVar.f7563f;
            this.f7571b--;
            return gVar.f7559b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f7571b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            com.google.common.base.l.x(this.f7573d != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.f7573d;
            if (gVar != this.f7572c) {
                this.f7574e = gVar.f7563f;
                this.f7571b--;
            } else {
                this.f7572c = gVar.f7562e;
            }
            LinkedListMultimap.this.removeNode(gVar);
            this.f7573d = null;
        }

        @Override // java.util.ListIterator
        public void set(V value) {
            com.google.common.base.l.w(this.f7573d != null);
            this.f7573d.f7559b = value;
        }

        public i(K key, int index) {
            f fVar = (f) LinkedListMultimap.this.keyToKeyList.get(key);
            int i11 = fVar == null ? 0 : fVar.f7557c;
            com.google.common.base.l.t(index, i11);
            if (index >= i11 / 2) {
                this.f7574e = fVar == null ? null : fVar.f7556b;
                this.f7571b = i11;
                while (true) {
                    int i12 = index + 1;
                    if (index >= i11) {
                        break;
                    }
                    previous();
                    index = i12;
                }
            } else {
                this.f7572c = fVar == null ? null : fVar.f7555a;
                while (true) {
                    int i13 = index - 1;
                    if (index <= 0) {
                        break;
                    }
                    next();
                    index = i13;
                }
            }
            this.f7570a = key;
            this.f7573d = null;
        }
    }

    private LinkedListMultimap(h0<? extends K, ? extends V> multimap) {
        this(multimap.keySet().size());
        putAll(multimap);
    }
}
