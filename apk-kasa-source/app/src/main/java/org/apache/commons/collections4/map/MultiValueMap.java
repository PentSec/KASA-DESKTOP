package org.apache.commons.collections4.map;

import ah0.l;
import ah0.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections4.FunctorException;
import zg0.d0;
import zg0.h;
import zg0.q;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class MultiValueMap<K, V> extends d<K, Object> implements q<K, V>, Serializable {
    private static final long serialVersionUID = -2214159910087182007L;
    private final h<? extends Collection<V>> collectionFactory;
    private transient Collection<V> valuesView;

    private static class ReflectionFactory<T extends Collection<?>> implements h<T>, Serializable {
        private static final long serialVersionUID = 2986114157496788874L;
        private final Class<T> clazz;

        public ReflectionFactory(Class<T> cls) {
            this.clazz = cls;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Class<T> cls = this.clazz;
            if (cls != null && !Collection.class.isAssignableFrom(cls)) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // zg0.h
        public T create() {
            try {
                return this.clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Exception e11) {
                throw new FunctorException("Cannot instantiate class: " + this.clazz, e11);
            }
        }
    }

    class a extends n<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Iterator f84422e;

        /* JADX INFO: renamed from: org.apache.commons.collections4.map.MultiValueMap$a$a, reason: collision with other inner class name */
        class C0644a implements d0<V, Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f84424a;

            /* JADX INFO: renamed from: org.apache.commons.collections4.map.MultiValueMap$a$a$a, reason: collision with other inner class name */
            class C0645a implements Map.Entry<K, V> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f84426a;

                C0645a(Object obj) {
                    this.f84426a = obj;
                }

                @Override // java.util.Map.Entry
                public K getKey() {
                    return (K) C0644a.this.f84424a;
                }

                @Override // java.util.Map.Entry
                public V getValue() {
                    return (V) this.f84426a;
                }

                @Override // java.util.Map.Entry
                public V setValue(V v11) {
                    throw new UnsupportedOperationException();
                }
            }

            C0644a(Object obj) {
                this.f84424a = obj;
            }

            @Override // zg0.d0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> transform(V v11) {
                return new C0645a(v11);
            }
        }

        a(Iterator it) {
            this.f84422e = it;
        }

        @Override // ah0.n
        protected Iterator<? extends Map.Entry<K, V>> a(int i11) {
            if (!this.f84422e.hasNext()) {
                return null;
            }
            Object next = this.f84422e.next();
            return new ah0.q(new c(next), new C0644a(next));
        }
    }

    private class b extends AbstractCollection<V> {
        private b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            MultiValueMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            l lVar = new l();
            Iterator<K> it = MultiValueMap.this.keySet().iterator();
            while (it.hasNext()) {
                lVar.a(new c(it.next()));
            }
            return lVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return MultiValueMap.this.totalSize();
        }

        /* synthetic */ b(MultiValueMap multiValueMap, a aVar) {
            this();
        }
    }

    private class c implements Iterator<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f84429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Collection<V> f84430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Iterator<V> f84431c;

        public c(Object obj) {
            this.f84429a = obj;
            Collection<V> collection = MultiValueMap.this.getCollection(obj);
            this.f84430b = collection;
            this.f84431c = collection.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84431c.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return this.f84431c.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f84431c.remove();
            if (this.f84430b.isEmpty()) {
                MultiValueMap.this.remove(this.f84429a);
            }
        }
    }

    public MultiValueMap() {
        this(new HashMap(), new ReflectionFactory(ArrayList.class));
    }

    public static <K, V> MultiValueMap<K, V> multiValueMap(Map<K, ? super Collection<V>> map) {
        return multiValueMap(map, ArrayList.class);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.map = (Map) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.map);
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public void clear() {
        decorated().clear();
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public boolean containsValue(Object obj) {
        Set<Map.Entry<K, V>> setEntrySet = decorated().entrySet();
        if (setEntrySet == null) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (((Collection) it.next().getValue()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    protected Collection<V> createCollection(int i11) {
        return this.collectionFactory.create();
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public Set<Map.Entry<K, Object>> entrySet() {
        return super.entrySet();
    }

    public Collection<V> getCollection(Object obj) {
        return (Collection) decorated().get(obj);
    }

    public Iterator<V> iterator(Object obj) {
        return !containsKey(obj) ? ah0.f.a() : new c(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public Object put(K k11, Object obj) {
        boolean zAdd;
        Collection<V> collection = getCollection(k11);
        if (collection == null) {
            zAdd = true;
            Collection<V> collectionCreateCollection = createCollection(1);
            collectionCreateCollection.add(obj);
            if (collectionCreateCollection.size() > 0) {
                decorated().put(k11, collectionCreateCollection);
            } else {
                zAdd = false;
            }
        } else {
            zAdd = collection.add(obj);
        }
        if (zAdd) {
            return obj;
        }
        return null;
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public void putAll(Map<? extends K, ?> map) {
        if (map instanceof q) {
            for (Map.Entry<K, Object> entry : ((q) map).entrySet()) {
                putAll(entry.getKey(), (Collection) entry.getValue());
            }
            return;
        }
        for (Map.Entry<? extends K, ?> entry2 : map.entrySet()) {
            put(entry2.getKey(), entry2.getValue());
        }
    }

    public boolean removeMapping(Object obj, Object obj2) {
        Collection<V> collection = getCollection(obj);
        if (collection == null || !collection.remove(obj2)) {
            return false;
        }
        if (!collection.isEmpty()) {
            return true;
        }
        remove(obj);
        return true;
    }

    public int size(Object obj) {
        Collection<V> collection = getCollection(obj);
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    public int totalSize() {
        Iterator<V> it = decorated().values().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            i11 += zg0.e.i(it.next());
        }
        return i11;
    }

    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public Collection<Object> values() {
        Collection<V> collection = this.valuesView;
        if (collection != null) {
            return collection;
        }
        b bVar = new b(this, null);
        this.valuesView = bVar;
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <C extends Collection<V>> MultiValueMap(Map<K, ? super C> map, h<C> hVar) {
        super(map);
        if (hVar == 0) {
            throw new IllegalArgumentException("The factory must not be null");
        }
        this.collectionFactory = hVar;
    }

    public static <K, V, C extends Collection<V>> MultiValueMap<K, V> multiValueMap(Map<K, ? super C> map, Class<C> cls) {
        return new MultiValueMap<>(map, new ReflectionFactory(cls));
    }

    public static <K, V, C extends Collection<V>> MultiValueMap<K, V> multiValueMap(Map<K, ? super C> map, h<C> hVar) {
        return new MultiValueMap<>(map, hVar);
    }

    public boolean containsValue(Object obj, Object obj2) {
        Collection<V> collection = getCollection(obj);
        if (collection == null) {
            return false;
        }
        return collection.contains(obj2);
    }

    public Iterator<Map.Entry<K, V>> iterator() {
        return new a(new ArrayList(keySet()).iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean putAll(K k11, Collection<V> collection) {
        if (collection == 0 || collection.size() == 0) {
            return false;
        }
        Collection<V> collection2 = getCollection(k11);
        if (collection2 == null) {
            Collection<V> collectionCreateCollection = createCollection(collection.size());
            collectionCreateCollection.addAll(collection);
            if (collectionCreateCollection.size() <= 0) {
                return false;
            }
            decorated().put(k11, collectionCreateCollection);
            return true;
        }
        return collection2.addAll(collection);
    }
}
