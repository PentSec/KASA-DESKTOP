package org.apache.commons.collections4.bidimap;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.AbstractSet;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import zg0.n;
import zg0.p;
import zg0.t;
import zg0.u;
import zg0.w;

/* JADX INFO: loaded from: classes8.dex */
public class TreeBidiMap<K extends Comparable<K>, V extends Comparable<V>> implements t<K, V>, Serializable {
    private static final long serialVersionUID = 721969328361807L;
    private transient Set<Map.Entry<K, V>> entrySet;
    private transient TreeBidiMap<K, V>.c inverse;
    private transient Set<K> keySet;
    private transient int modifications;
    private transient int nodeCount;
    private transient h<K, V>[] rootNode;
    private transient Set<V> valuesSet;

    enum DataElement {
        KEY("key"),
        VALUE("value");

        private final String description;

        DataElement(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84318a;

        static {
            int[] iArr = new int[DataElement.values().length];
            f84318a = iArr;
            try {
                iArr[DataElement.KEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84318a[DataElement.VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    class b extends TreeBidiMap<K, V>.j<Map.Entry<K, V>> {
        b() {
            super(DataElement.KEY);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object value = entry.getValue();
            h hVarLookupKey = TreeBidiMap.this.lookupKey(entry.getKey());
            return hVarLookupKey != null && hVarLookupKey.getValue().equals(value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object value = entry.getValue();
            h hVarLookupKey = TreeBidiMap.this.lookupKey(entry.getKey());
            if (hVarLookupKey == null || !hVarLookupKey.getValue().equals(value)) {
                return false;
            }
            TreeBidiMap.this.doRedBlackDelete(hVarLookupKey);
            return true;
        }
    }

    class c implements t<V, K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Set<V> f84320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<K> f84321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<Map.Entry<V, K>> f84322c;

        c() {
        }

        @Override // zg0.v, java.util.SortedMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public V firstKey() {
            if (TreeBidiMap.this.nodeCount == 0) {
                throw new NoSuchElementException("Map is empty");
            }
            TreeBidiMap treeBidiMap = TreeBidiMap.this;
            h[] hVarArr = treeBidiMap.rootNode;
            DataElement dataElement = DataElement.VALUE;
            return (V) treeBidiMap.leastNode(hVarArr[dataElement.ordinal()], dataElement).getValue();
        }

        @Override // java.util.Map
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K get(Object obj) {
            return (K) TreeBidiMap.this.m152getKey(obj);
        }

        @Override // zg0.v, java.util.SortedMap
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public V lastKey() {
            if (TreeBidiMap.this.nodeCount == 0) {
                throw new NoSuchElementException("Map is empty");
            }
            TreeBidiMap treeBidiMap = TreeBidiMap.this;
            h[] hVarArr = treeBidiMap.rootNode;
            DataElement dataElement = DataElement.VALUE;
            return (V) treeBidiMap.greatestNode(hVarArr[dataElement.ordinal()], dataElement).getValue();
        }

        @Override // java.util.Map
        public void clear() {
            TreeBidiMap.this.clear();
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return TreeBidiMap.this.containsValue(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return TreeBidiMap.this.containsKey(obj);
        }

        @Override // zg0.v
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public V nextKey(V v11) {
            TreeBidiMap.checkKey(v11);
            TreeBidiMap treeBidiMap = TreeBidiMap.this;
            DataElement dataElement = DataElement.VALUE;
            h hVarNextGreater = treeBidiMap.nextGreater(treeBidiMap.lookup(v11, dataElement), dataElement);
            if (hVarNextGreater == null) {
                return null;
            }
            return (V) hVarNextGreater.getValue();
        }

        @Override // zg0.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public V previousKey(V v11) {
            TreeBidiMap.checkKey(v11);
            TreeBidiMap treeBidiMap = TreeBidiMap.this;
            DataElement dataElement = DataElement.VALUE;
            h hVarNextSmaller = treeBidiMap.nextSmaller(treeBidiMap.lookup(v11, dataElement), dataElement);
            if (hVarNextSmaller == null) {
                return null;
            }
            return (V) hVarNextSmaller.getValue();
        }

        @Override // java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            if (this.f84322c == null) {
                this.f84322c = new d();
            }
            return this.f84322c;
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return TreeBidiMap.this.doEquals(obj, DataElement.VALUE);
        }

        @Override // java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public K put(V v11, K k11) {
            K k12 = (K) get(v11);
            TreeBidiMap.this.doPut(k11, v11);
            return k12;
        }

        @Override // java.util.Map
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public K remove(Object obj) {
            return (K) TreeBidiMap.this.m154removeValue(obj);
        }

        @Override // java.util.Map
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Set<K> values() {
            if (this.f84321b == null) {
                this.f84321b = new g(DataElement.VALUE);
            }
            return this.f84321b;
        }

        @Override // java.util.Map
        public int hashCode() {
            return TreeBidiMap.this.doHashCode(DataElement.VALUE);
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return TreeBidiMap.this.isEmpty();
        }

        @Override // java.util.Map
        public Set<V> keySet() {
            if (this.f84320a == null) {
                this.f84320a = new i(DataElement.VALUE);
            }
            return this.f84320a;
        }

        @Override // java.util.Map
        public void putAll(Map<? extends V, ? extends K> map) {
            for (Map.Entry<? extends V, ? extends K> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }

        @Override // java.util.Map
        public int size() {
            return TreeBidiMap.this.size();
        }

        public String toString() {
            return TreeBidiMap.this.doToString(DataElement.VALUE);
        }

        @Override // zg0.j
        public w<V, K> mapIterator() {
            return isEmpty() ? ah0.j.a() : new f(DataElement.VALUE);
        }
    }

    class d extends TreeBidiMap<K, V>.j<Map.Entry<V, K>> {
        d() {
            super(DataElement.VALUE);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object value = entry.getValue();
            h hVarLookupValue = TreeBidiMap.this.lookupValue(entry.getKey());
            return hVarLookupValue != null && hVarLookupValue.getKey().equals(value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<V, K>> iterator() {
            return new e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object value = entry.getValue();
            h hVarLookupValue = TreeBidiMap.this.lookupValue(entry.getKey());
            if (hVarLookupValue == null || !hVarLookupValue.getKey().equals(value)) {
                return false;
            }
            TreeBidiMap.this.doRedBlackDelete(hVarLookupValue);
            return true;
        }
    }

    class e extends TreeBidiMap<K, V>.k implements u<Map.Entry<V, K>> {
        e() {
            super(DataElement.VALUE);
        }

        private Map.Entry<V, K> b(h<K, V> hVar) {
            return new org.apache.commons.collections4.keyvalue.e(hVar.getValue(), hVar.getKey());
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<V, K> next() {
            return b(a());
        }
    }

    class f extends TreeBidiMap<K, V>.k implements w<V, K> {
        public f(DataElement dataElement) {
            super(dataElement);
        }

        @Override // zg0.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K getValue() {
            h<K, V> hVar = this.f84340b;
            if (hVar != null) {
                return (K) hVar.getKey();
            }
            throw new IllegalStateException("Iterator getValue() can only be called after next() and before remove()");
        }

        @Override // zg0.p, java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public V next() {
            return (V) a().getValue();
        }
    }

    class g extends TreeBidiMap<K, V>.j<K> {
        public g(DataElement dataElement) {
            super(dataElement);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            TreeBidiMap.checkNonNullComparable(obj, DataElement.KEY);
            return TreeBidiMap.this.lookupKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new m(this.f84337a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return TreeBidiMap.this.doRemoveKey(obj) != null;
        }
    }

    static class h<K extends Comparable<K>, V extends Comparable<V>> implements Map.Entry<K, V>, n<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f84328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f84329b;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f84334g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h<K, V>[] f84330c = new h[2];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final h<K, V>[] f84331d = new h[2];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final h<K, V>[] f84332e = new h[2];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean[] f84333f = {true, true};

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f84335i = false;

        h(K k11, V v11) {
            this.f84328a = k11;
            this.f84329b = v11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A(DataElement dataElement) {
            this.f84333f[dataElement.ordinal()] = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B(h<K, V> hVar, DataElement dataElement) {
            this.f84330c[dataElement.ordinal()] = hVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C(h<K, V> hVar, DataElement dataElement) {
            this.f84332e[dataElement.ordinal()] = hVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void D(DataElement dataElement) {
            this.f84333f[dataElement.ordinal()] = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(h<K, V> hVar, DataElement dataElement) {
            this.f84331d[dataElement.ordinal()] = hVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(h<K, V> hVar, DataElement dataElement) {
            boolean[] zArr = this.f84333f;
            int iOrdinal = dataElement.ordinal();
            zArr[iOrdinal] = zArr[iOrdinal] ^ hVar.f84333f[dataElement.ordinal()];
            boolean[] zArr2 = hVar.f84333f;
            int iOrdinal2 = dataElement.ordinal();
            zArr2[iOrdinal2] = zArr2[iOrdinal2] ^ this.f84333f[dataElement.ordinal()];
            boolean[] zArr3 = this.f84333f;
            int iOrdinal3 = dataElement.ordinal();
            zArr3[iOrdinal3] = hVar.f84333f[dataElement.ordinal()] ^ zArr3[iOrdinal3];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(h<K, V> hVar, DataElement dataElement) {
            this.f84333f[dataElement.ordinal()] = hVar.f84333f[dataElement.ordinal()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object q(DataElement dataElement) {
            int i11 = a.f84318a[dataElement.ordinal()];
            if (i11 == 1) {
                return getKey();
            }
            if (i11 == 2) {
                return getValue();
            }
            throw new IllegalArgumentException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public h<K, V> s(DataElement dataElement) {
            return this.f84330c[dataElement.ordinal()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public h<K, V> t(DataElement dataElement) {
            return this.f84332e[dataElement.ordinal()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public h<K, V> u(DataElement dataElement) {
            return this.f84331d[dataElement.ordinal()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean w(DataElement dataElement) {
            return this.f84333f[dataElement.ordinal()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean x(DataElement dataElement) {
            return this.f84332e[dataElement.ordinal()] != null && this.f84332e[dataElement.ordinal()].f84330c[dataElement.ordinal()] == this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean y(DataElement dataElement) {
            return !this.f84333f[dataElement.ordinal()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean z(DataElement dataElement) {
            return this.f84332e[dataElement.ordinal()] != null && this.f84332e[dataElement.ordinal()].f84331d[dataElement.ordinal()] == this;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public V setValue(V v11) throws UnsupportedOperationException {
            throw new UnsupportedOperationException("Map.Entry.setValue is not supported");
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return getKey().equals(entry.getKey()) && getValue().equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f84335i) {
                this.f84334g = getKey().hashCode() ^ getValue().hashCode();
                this.f84335i = true;
            }
            return this.f84334g;
        }

        @Override // java.util.Map.Entry, zg0.n
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f84328a;
        }

        @Override // java.util.Map.Entry, zg0.n
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public V getValue() {
            return this.f84329b;
        }
    }

    class i extends TreeBidiMap<K, V>.j<V> {
        public i(DataElement dataElement) {
            super(dataElement);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            TreeBidiMap.checkNonNullComparable(obj, DataElement.VALUE);
            return TreeBidiMap.this.lookupValue(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new f(this.f84337a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return TreeBidiMap.this.doRemoveValue(obj) != null;
        }
    }

    abstract class j<E> extends AbstractSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataElement f84337a;

        j(DataElement dataElement) {
            this.f84337a = dataElement;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            TreeBidiMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return TreeBidiMap.this.size();
        }
    }

    abstract class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataElement f84339a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h<K, V> f84341c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f84343e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h<K, V> f84340b = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private h<K, V> f84342d = null;

        k(DataElement dataElement) {
            this.f84339a = dataElement;
            this.f84343e = TreeBidiMap.this.modifications;
            this.f84341c = TreeBidiMap.this.leastNode(TreeBidiMap.this.rootNode[dataElement.ordinal()], dataElement);
        }

        protected h<K, V> a() {
            if (this.f84341c == null) {
                throw new NoSuchElementException();
            }
            if (TreeBidiMap.this.modifications != this.f84343e) {
                throw new ConcurrentModificationException();
            }
            h<K, V> hVar = this.f84341c;
            this.f84340b = hVar;
            this.f84342d = hVar;
            this.f84341c = TreeBidiMap.this.nextGreater(hVar, this.f84339a);
            return this.f84340b;
        }

        public final boolean hasNext() {
            return this.f84341c != null;
        }

        public final void remove() {
            if (this.f84340b == null) {
                throw new IllegalStateException();
            }
            if (TreeBidiMap.this.modifications != this.f84343e) {
                throw new ConcurrentModificationException();
            }
            TreeBidiMap.this.doRedBlackDelete(this.f84340b);
            this.f84343e++;
            this.f84340b = null;
            h<K, V> hVar = this.f84341c;
            if (hVar != null) {
                this.f84342d = TreeBidiMap.this.nextSmaller(hVar, this.f84339a);
            } else {
                TreeBidiMap treeBidiMap = TreeBidiMap.this;
                this.f84342d = treeBidiMap.greatestNode(treeBidiMap.rootNode[this.f84339a.ordinal()], this.f84339a);
            }
        }
    }

    class l extends TreeBidiMap<K, V>.k implements u<Map.Entry<K, V>> {
        l() {
            super(DataElement.KEY);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return a();
        }
    }

    class m extends TreeBidiMap<K, V>.k implements w<K, V> {
        m(DataElement dataElement) {
            super(dataElement);
        }

        @Override // zg0.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V getValue() {
            h<K, V> hVar = this.f84340b;
            if (hVar != null) {
                return (V) hVar.getValue();
            }
            throw new IllegalStateException("Iterator getValue() can only be called after next() and before remove()");
        }

        @Override // zg0.p, java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K next() {
            return (K) a().getKey();
        }
    }

    public TreeBidiMap() {
        this.nodeCount = 0;
        this.modifications = 0;
        this.inverse = null;
        this.rootNode = new h[2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkKey(Object obj) {
        checkNonNullComparable(obj, DataElement.KEY);
    }

    private static void checkKeyAndValue(Object obj, Object obj2) {
        checkKey(obj);
        checkValue(obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkNonNullComparable(Object obj, DataElement dataElement) {
        if (obj == null) {
            throw new NullPointerException(dataElement + " cannot be null");
        }
        if (obj instanceof Comparable) {
            return;
        }
        throw new ClassCastException(dataElement + " must be Comparable");
    }

    private static void checkValue(Object obj) {
        checkNonNullComparable(obj, DataElement.VALUE);
    }

    private static <T extends Comparable<T>> int compare(T t11, T t12) {
        return t11.compareTo(t12);
    }

    private void copyColor(h<K, V> hVar, h<K, V> hVar2, DataElement dataElement) {
        if (hVar2 != null) {
            if (hVar == null) {
                hVar2.A(dataElement);
            } else {
                hVar2.p(hVar, dataElement);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doEquals(Object obj, DataElement dataElement) {
        p<?, ?> mapIterator;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != size()) {
            return false;
        }
        if (this.nodeCount > 0) {
            try {
                mapIterator = getMapIterator(dataElement);
            } catch (ClassCastException | NullPointerException unused) {
            }
            while (mapIterator.hasNext()) {
                if (!mapIterator.getValue().equals(map.get(mapIterator.next()))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int doHashCode(DataElement dataElement) {
        int iHashCode = 0;
        if (this.nodeCount > 0) {
            p<?, ?> mapIterator = getMapIterator(dataElement);
            while (mapIterator.hasNext()) {
                iHashCode += mapIterator.next().hashCode() ^ mapIterator.getValue().hashCode();
            }
        }
        return iHashCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doPut(K k11, V v11) {
        checkKeyAndValue(k11, v11);
        doRemoveKey(k11);
        doRemoveValue(v11);
        h<K, V>[] hVarArr = this.rootNode;
        DataElement dataElement = DataElement.KEY;
        h<K, V> hVarS = hVarArr[dataElement.ordinal()];
        if (hVarS == null) {
            h<K, V> hVar = new h<>(k11, v11);
            this.rootNode[dataElement.ordinal()] = hVar;
            this.rootNode[DataElement.VALUE.ordinal()] = hVar;
            grow();
            return;
        }
        while (true) {
            int iCompare = compare(k11, hVarS.getKey());
            if (iCompare == 0) {
                throw new IllegalArgumentException("Cannot store a duplicate key (\"" + k11 + "\") in this Map");
            }
            if (iCompare < 0) {
                DataElement dataElement2 = DataElement.KEY;
                if (hVarS.s(dataElement2) == null) {
                    h<K, V> hVar2 = new h<>(k11, v11);
                    insertValue(hVar2);
                    hVarS.B(hVar2, dataElement2);
                    hVar2.C(hVarS, dataElement2);
                    doRedBlackInsert(hVar2, dataElement2);
                    grow();
                    return;
                }
                hVarS = hVarS.s(dataElement2);
            } else {
                DataElement dataElement3 = DataElement.KEY;
                if (hVarS.u(dataElement3) == null) {
                    h<K, V> hVar3 = new h<>(k11, v11);
                    insertValue(hVar3);
                    hVarS.E(hVar3, dataElement3);
                    hVar3.C(hVarS, dataElement3);
                    doRedBlackInsert(hVar3, dataElement3);
                    grow();
                    return;
                }
                hVarS = hVarS.u(dataElement3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRedBlackDelete(h<K, V> hVar) {
        for (DataElement dataElement : DataElement.values()) {
            if (hVar.s(dataElement) != null && hVar.u(dataElement) != null) {
                swapPosition(nextGreater(hVar, dataElement), hVar, dataElement);
            }
            h<K, V> hVarS = hVar.s(dataElement) != null ? hVar.s(dataElement) : hVar.u(dataElement);
            if (hVarS != null) {
                hVarS.C(hVar.t(dataElement), dataElement);
                if (hVar.t(dataElement) == null) {
                    this.rootNode[dataElement.ordinal()] = hVarS;
                } else if (hVar == hVar.t(dataElement).s(dataElement)) {
                    hVar.t(dataElement).B(hVarS, dataElement);
                } else {
                    hVar.t(dataElement).E(hVarS, dataElement);
                }
                hVar.B(null, dataElement);
                hVar.E(null, dataElement);
                hVar.C(null, dataElement);
                if (isBlack(hVar, dataElement)) {
                    doRedBlackDeleteFixup(hVarS, dataElement);
                }
            } else if (hVar.t(dataElement) == null) {
                this.rootNode[dataElement.ordinal()] = null;
            } else {
                if (isBlack(hVar, dataElement)) {
                    doRedBlackDeleteFixup(hVar, dataElement);
                }
                if (hVar.t(dataElement) != null) {
                    if (hVar == hVar.t(dataElement).s(dataElement)) {
                        hVar.t(dataElement).B(null, dataElement);
                    } else {
                        hVar.t(dataElement).E(null, dataElement);
                    }
                    hVar.C(null, dataElement);
                }
            }
        }
        shrink();
    }

    private void doRedBlackDeleteFixup(h<K, V> hVar, DataElement dataElement) {
        while (hVar != this.rootNode[dataElement.ordinal()] && isBlack(hVar, dataElement)) {
            if (hVar.x(dataElement)) {
                h<K, V> rightChild = getRightChild(getParent(hVar, dataElement), dataElement);
                if (isRed(rightChild, dataElement)) {
                    makeBlack(rightChild, dataElement);
                    makeRed(getParent(hVar, dataElement), dataElement);
                    rotateLeft(getParent(hVar, dataElement), dataElement);
                    rightChild = getRightChild(getParent(hVar, dataElement), dataElement);
                }
                if (isBlack(getLeftChild(rightChild, dataElement), dataElement) && isBlack(getRightChild(rightChild, dataElement), dataElement)) {
                    makeRed(rightChild, dataElement);
                    hVar = getParent(hVar, dataElement);
                } else {
                    if (isBlack(getRightChild(rightChild, dataElement), dataElement)) {
                        makeBlack(getLeftChild(rightChild, dataElement), dataElement);
                        makeRed(rightChild, dataElement);
                        rotateRight(rightChild, dataElement);
                        rightChild = getRightChild(getParent(hVar, dataElement), dataElement);
                    }
                    copyColor(getParent(hVar, dataElement), rightChild, dataElement);
                    makeBlack(getParent(hVar, dataElement), dataElement);
                    makeBlack(getRightChild(rightChild, dataElement), dataElement);
                    rotateLeft(getParent(hVar, dataElement), dataElement);
                    hVar = this.rootNode[dataElement.ordinal()];
                }
            } else {
                h<K, V> leftChild = getLeftChild(getParent(hVar, dataElement), dataElement);
                if (isRed(leftChild, dataElement)) {
                    makeBlack(leftChild, dataElement);
                    makeRed(getParent(hVar, dataElement), dataElement);
                    rotateRight(getParent(hVar, dataElement), dataElement);
                    leftChild = getLeftChild(getParent(hVar, dataElement), dataElement);
                }
                if (isBlack(getRightChild(leftChild, dataElement), dataElement) && isBlack(getLeftChild(leftChild, dataElement), dataElement)) {
                    makeRed(leftChild, dataElement);
                    hVar = getParent(hVar, dataElement);
                } else {
                    if (isBlack(getLeftChild(leftChild, dataElement), dataElement)) {
                        makeBlack(getRightChild(leftChild, dataElement), dataElement);
                        makeRed(leftChild, dataElement);
                        rotateLeft(leftChild, dataElement);
                        leftChild = getLeftChild(getParent(hVar, dataElement), dataElement);
                    }
                    copyColor(getParent(hVar, dataElement), leftChild, dataElement);
                    makeBlack(getParent(hVar, dataElement), dataElement);
                    makeBlack(getLeftChild(leftChild, dataElement), dataElement);
                    rotateRight(getParent(hVar, dataElement), dataElement);
                    hVar = this.rootNode[dataElement.ordinal()];
                }
            }
        }
        makeBlack(hVar, dataElement);
    }

    private void doRedBlackInsert(h<K, V> hVar, DataElement dataElement) {
        makeRed(hVar, dataElement);
        while (hVar != null && hVar != this.rootNode[dataElement.ordinal()] && isRed(hVar.t(dataElement), dataElement)) {
            if (hVar.x(dataElement)) {
                h<K, V> rightChild = getRightChild(getGrandParent(hVar, dataElement), dataElement);
                if (isRed(rightChild, dataElement)) {
                    makeBlack(getParent(hVar, dataElement), dataElement);
                    makeBlack(rightChild, dataElement);
                    makeRed(getGrandParent(hVar, dataElement), dataElement);
                    hVar = getGrandParent(hVar, dataElement);
                } else {
                    if (hVar.z(dataElement)) {
                        hVar = getParent(hVar, dataElement);
                        rotateLeft(hVar, dataElement);
                    }
                    makeBlack(getParent(hVar, dataElement), dataElement);
                    makeRed(getGrandParent(hVar, dataElement), dataElement);
                    if (getGrandParent(hVar, dataElement) != null) {
                        rotateRight(getGrandParent(hVar, dataElement), dataElement);
                    }
                }
            } else {
                h<K, V> leftChild = getLeftChild(getGrandParent(hVar, dataElement), dataElement);
                if (isRed(leftChild, dataElement)) {
                    makeBlack(getParent(hVar, dataElement), dataElement);
                    makeBlack(leftChild, dataElement);
                    makeRed(getGrandParent(hVar, dataElement), dataElement);
                    hVar = getGrandParent(hVar, dataElement);
                } else {
                    if (hVar.x(dataElement)) {
                        hVar = getParent(hVar, dataElement);
                        rotateRight(hVar, dataElement);
                    }
                    makeBlack(getParent(hVar, dataElement), dataElement);
                    makeRed(getGrandParent(hVar, dataElement), dataElement);
                    if (getGrandParent(hVar, dataElement) != null) {
                        rotateLeft(getGrandParent(hVar, dataElement), dataElement);
                    }
                }
            }
        }
        makeBlack(this.rootNode[dataElement.ordinal()], dataElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V doRemoveKey(Object obj) {
        h<K, V> hVarLookupKey = lookupKey(obj);
        if (hVarLookupKey == null) {
            return null;
        }
        doRedBlackDelete(hVarLookupKey);
        return (V) hVarLookupKey.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K doRemoveValue(Object obj) {
        h<K, V> hVarLookupValue = lookupValue(obj);
        if (hVarLookupValue == null) {
            return null;
        }
        doRedBlackDelete(hVarLookupValue);
        return (K) hVarLookupValue.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String doToString(DataElement dataElement) {
        int i11 = this.nodeCount;
        if (i11 == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i11 * 32);
        sb2.append('{');
        p<?, ?> mapIterator = getMapIterator(dataElement);
        boolean zHasNext = mapIterator.hasNext();
        while (zHasNext) {
            Object next = mapIterator.next();
            Object value = mapIterator.getValue();
            if (next == this) {
                next = "(this Map)";
            }
            sb2.append(next);
            sb2.append('=');
            if (value == this) {
                value = "(this Map)";
            }
            sb2.append(value);
            zHasNext = mapIterator.hasNext();
            if (zHasNext) {
                sb2.append(", ");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    private h<K, V> getGrandParent(h<K, V> hVar, DataElement dataElement) {
        return getParent(getParent(hVar, dataElement), dataElement);
    }

    private h<K, V> getLeftChild(h<K, V> hVar, DataElement dataElement) {
        if (hVar == null) {
            return null;
        }
        return hVar.s(dataElement);
    }

    private p<?, ?> getMapIterator(DataElement dataElement) {
        int i11 = a.f84318a[dataElement.ordinal()];
        if (i11 == 1) {
            return new m(DataElement.KEY);
        }
        if (i11 == 2) {
            return new f(DataElement.VALUE);
        }
        throw new IllegalArgumentException();
    }

    private h<K, V> getParent(h<K, V> hVar, DataElement dataElement) {
        if (hVar == null) {
            return null;
        }
        return hVar.t(dataElement);
    }

    private h<K, V> getRightChild(h<K, V> hVar, DataElement dataElement) {
        if (hVar == null) {
            return null;
        }
        return hVar.u(dataElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h<K, V> greatestNode(h<K, V> hVar, DataElement dataElement) {
        if (hVar != null) {
            while (hVar.u(dataElement) != null) {
                hVar = hVar.u(dataElement);
            }
        }
        return hVar;
    }

    private void grow() {
        modify();
        this.nodeCount++;
    }

    private void insertValue(h<K, V> hVar) throws IllegalArgumentException {
        h<K, V> hVarS = this.rootNode[DataElement.VALUE.ordinal()];
        while (true) {
            int iCompare = compare(hVar.getValue(), hVarS.getValue());
            if (iCompare == 0) {
                throw new IllegalArgumentException("Cannot store a duplicate value (\"" + hVar.q(DataElement.VALUE) + "\") in this Map");
            }
            if (iCompare < 0) {
                DataElement dataElement = DataElement.VALUE;
                if (hVarS.s(dataElement) == null) {
                    hVarS.B(hVar, dataElement);
                    hVar.C(hVarS, dataElement);
                    doRedBlackInsert(hVar, dataElement);
                    return;
                }
                hVarS = hVarS.s(dataElement);
            } else {
                DataElement dataElement2 = DataElement.VALUE;
                if (hVarS.u(dataElement2) == null) {
                    hVarS.E(hVar, dataElement2);
                    hVar.C(hVarS, dataElement2);
                    doRedBlackInsert(hVar, dataElement2);
                    return;
                }
                hVarS = hVarS.u(dataElement2);
            }
        }
    }

    private static boolean isBlack(h<?, ?> hVar, DataElement dataElement) {
        return hVar == null || hVar.w(dataElement);
    }

    private static boolean isRed(h<?, ?> hVar, DataElement dataElement) {
        return hVar != null && hVar.y(dataElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h<K, V> leastNode(h<K, V> hVar, DataElement dataElement) {
        if (hVar != null) {
            while (hVar.s(dataElement) != null) {
                hVar = hVar.s(dataElement);
            }
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends Comparable<T>> h<K, V> lookup(Object obj, DataElement dataElement) {
        h<K, V> hVarS = this.rootNode[dataElement.ordinal()];
        while (hVarS != null) {
            int iCompare = compare((Comparable) obj, (Comparable) hVarS.q(dataElement));
            if (iCompare == 0) {
                return hVarS;
            }
            hVarS = iCompare < 0 ? hVarS.s(dataElement) : hVarS.u(dataElement);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h<K, V> lookupKey(Object obj) {
        return lookup(obj, DataElement.KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h<K, V> lookupValue(Object obj) {
        return lookup(obj, DataElement.VALUE);
    }

    private static void makeBlack(h<?, ?> hVar, DataElement dataElement) {
        if (hVar != null) {
            hVar.A(dataElement);
        }
    }

    private static void makeRed(h<?, ?> hVar, DataElement dataElement) {
        if (hVar != null) {
            hVar.D(dataElement);
        }
    }

    private void modify() {
        this.modifications++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h<K, V> nextGreater(h<K, V> hVar, DataElement dataElement) {
        if (hVar == null) {
            return null;
        }
        if (hVar.u(dataElement) != null) {
            return leastNode(hVar.u(dataElement), dataElement);
        }
        h<K, V> hVarT = hVar.t(dataElement);
        while (true) {
            h<K, V> hVar2 = hVarT;
            h<K, V> hVar3 = hVar;
            hVar = hVar2;
            if (hVar == null || hVar3 != hVar.u(dataElement)) {
                return hVar;
            }
            hVarT = hVar.t(dataElement);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h<K, V> nextSmaller(h<K, V> hVar, DataElement dataElement) {
        if (hVar == null) {
            return null;
        }
        if (hVar.s(dataElement) != null) {
            return greatestNode(hVar.s(dataElement), dataElement);
        }
        h<K, V> hVarT = hVar.t(dataElement);
        while (true) {
            h<K, V> hVar2 = hVarT;
            h<K, V> hVar3 = hVar;
            hVar = hVar2;
            if (hVar == null || hVar3 != hVar.s(dataElement)) {
                return hVar;
            }
            hVarT = hVar.t(dataElement);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.rootNode = new h[2];
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            put((Comparable) objectInputStream.readObject(), (Comparable) objectInputStream.readObject());
        }
    }

    private void rotateLeft(h<K, V> hVar, DataElement dataElement) {
        h<K, V> hVarU = hVar.u(dataElement);
        hVar.E(hVarU.s(dataElement), dataElement);
        if (hVarU.s(dataElement) != null) {
            hVarU.s(dataElement).C(hVar, dataElement);
        }
        hVarU.C(hVar.t(dataElement), dataElement);
        if (hVar.t(dataElement) == null) {
            this.rootNode[dataElement.ordinal()] = hVarU;
        } else if (hVar.t(dataElement).s(dataElement) == hVar) {
            hVar.t(dataElement).B(hVarU, dataElement);
        } else {
            hVar.t(dataElement).E(hVarU, dataElement);
        }
        hVarU.B(hVar, dataElement);
        hVar.C(hVarU, dataElement);
    }

    private void rotateRight(h<K, V> hVar, DataElement dataElement) {
        h<K, V> hVarS = hVar.s(dataElement);
        hVar.B(hVarS.u(dataElement), dataElement);
        if (hVarS.u(dataElement) != null) {
            hVarS.u(dataElement).C(hVar, dataElement);
        }
        hVarS.C(hVar.t(dataElement), dataElement);
        if (hVar.t(dataElement) == null) {
            this.rootNode[dataElement.ordinal()] = hVarS;
        } else if (hVar.t(dataElement).u(dataElement) == hVar) {
            hVar.t(dataElement).E(hVarS, dataElement);
        } else {
            hVar.t(dataElement).B(hVarS, dataElement);
        }
        hVarS.E(hVar, dataElement);
        hVar.C(hVarS, dataElement);
    }

    private void shrink() {
        modify();
        this.nodeCount--;
    }

    private void swapPosition(h<K, V> hVar, h<K, V> hVar2, DataElement dataElement) {
        h<K, V> hVarT = hVar.t(dataElement);
        h hVarS = hVar.s(dataElement);
        h hVarU = hVar.u(dataElement);
        h<K, V> hVarT2 = hVar2.t(dataElement);
        h hVarS2 = hVar2.s(dataElement);
        h hVarU2 = hVar2.u(dataElement);
        boolean z11 = hVar.t(dataElement) != null && hVar == hVar.t(dataElement).s(dataElement);
        boolean z12 = hVar2.t(dataElement) != null && hVar2 == hVar2.t(dataElement).s(dataElement);
        if (hVar == hVarT2) {
            hVar.C(hVar2, dataElement);
            if (z12) {
                hVar2.B(hVar, dataElement);
                hVar2.E(hVarU, dataElement);
            } else {
                hVar2.E(hVar, dataElement);
                hVar2.B(hVarS, dataElement);
            }
        } else {
            hVar.C(hVarT2, dataElement);
            if (hVarT2 != null) {
                if (z12) {
                    hVarT2.B(hVar, dataElement);
                } else {
                    hVarT2.E(hVar, dataElement);
                }
            }
            hVar2.B(hVarS, dataElement);
            hVar2.E(hVarU, dataElement);
        }
        if (hVar2 == hVarT) {
            hVar2.C(hVar, dataElement);
            if (z11) {
                hVar.B(hVar2, dataElement);
                hVar.E(hVarU2, dataElement);
            } else {
                hVar.E(hVar2, dataElement);
                hVar.B(hVarS2, dataElement);
            }
        } else {
            hVar2.C(hVarT, dataElement);
            if (hVarT != null) {
                if (z11) {
                    hVarT.B(hVar2, dataElement);
                } else {
                    hVarT.E(hVar2, dataElement);
                }
            }
            hVar.B(hVarS2, dataElement);
            hVar.E(hVarU2, dataElement);
        }
        if (hVar.s(dataElement) != null) {
            hVar.s(dataElement).C(hVar, dataElement);
        }
        if (hVar.u(dataElement) != null) {
            hVar.u(dataElement).C(hVar, dataElement);
        }
        if (hVar2.s(dataElement) != null) {
            hVar2.s(dataElement).C(hVar2, dataElement);
        }
        if (hVar2.u(dataElement) != null) {
            hVar2.u(dataElement).C(hVar2, dataElement);
        }
        hVar.G(hVar2, dataElement);
        if (this.rootNode[dataElement.ordinal()] == hVar) {
            this.rootNode[dataElement.ordinal()] = hVar2;
        } else if (this.rootNode[dataElement.ordinal()] == hVar2) {
            this.rootNode[dataElement.ordinal()] = hVar;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // java.util.Map
    public void clear() {
        modify();
        this.nodeCount = 0;
        this.rootNode[DataElement.KEY.ordinal()] = null;
        this.rootNode[DataElement.VALUE.ordinal()] = null;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        checkKey(obj);
        return lookupKey(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        checkValue(obj);
        return lookupValue(obj) != null;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new b();
        }
        return this.entrySet;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return doEquals(obj, DataElement.KEY);
    }

    @Override // java.util.Map
    public int hashCode() {
        return doHashCode(DataElement.KEY);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.nodeCount == 0;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        if (this.keySet == null) {
            this.keySet = new g(DataElement.KEY);
        }
        return this.keySet;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put((Comparable) entry.getKey(), (Comparable) entry.getValue());
        }
    }

    @Override // java.util.Map
    public int size() {
        return this.nodeCount;
    }

    public String toString() {
        return doToString(DataElement.KEY);
    }

    @Override // zg0.v, java.util.SortedMap
    public K firstKey() {
        if (this.nodeCount == 0) {
            throw new NoSuchElementException("Map is empty");
        }
        h<K, V>[] hVarArr = this.rootNode;
        DataElement dataElement = DataElement.KEY;
        return (K) leastNode(hVarArr[dataElement.ordinal()], dataElement).getKey();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        checkKey(obj);
        h<K, V> hVarLookupKey = lookupKey(obj);
        if (hVarLookupKey == null) {
            return null;
        }
        return (V) hVarLookupKey.getValue();
    }

    /* JADX INFO: renamed from: getKey, reason: merged with bridge method [inline-methods] */
    public K m152getKey(Object obj) {
        checkValue(obj);
        h<K, V> hVarLookupValue = lookupValue(obj);
        if (hVarLookupValue == null) {
            return null;
        }
        return (K) hVarLookupValue.getKey();
    }

    public t<V, K> inverseBidiMap() {
        if (this.inverse == null) {
            this.inverse = new c();
        }
        return this.inverse;
    }

    @Override // zg0.v, java.util.SortedMap
    public K lastKey() {
        if (this.nodeCount == 0) {
            throw new NoSuchElementException("Map is empty");
        }
        h<K, V>[] hVarArr = this.rootNode;
        DataElement dataElement = DataElement.KEY;
        return (K) greatestNode(hVarArr[dataElement.ordinal()], dataElement).getKey();
    }

    @Override // zg0.j
    public w<K, V> mapIterator() {
        return isEmpty() ? ah0.j.a() : new m(DataElement.KEY);
    }

    @Override // zg0.v
    public K nextKey(K k11) {
        checkKey(k11);
        h<K, V> hVarNextGreater = nextGreater(lookupKey(k11), DataElement.KEY);
        if (hVarNextGreater == null) {
            return null;
        }
        return (K) hVarNextGreater.getKey();
    }

    @Override // zg0.v
    public K previousKey(K k11) {
        checkKey(k11);
        h<K, V> hVarNextSmaller = nextSmaller(lookupKey(k11), DataElement.KEY);
        if (hVarNextSmaller == null) {
            return null;
        }
        return (K) hVarNextSmaller.getKey();
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        V v12 = (V) get((Object) k11);
        doPut(k11, v11);
        return v12;
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return (V) doRemoveKey(obj);
    }

    /* JADX INFO: renamed from: removeValue, reason: merged with bridge method [inline-methods] */
    public K m154removeValue(Object obj) {
        return (K) doRemoveValue(obj);
    }

    @Override // java.util.Map
    public Set<V> values() {
        if (this.valuesSet == null) {
            this.valuesSet = new i(DataElement.KEY);
        }
        return this.valuesSet;
    }

    public TreeBidiMap(Map<? extends K, ? extends V> map) {
        this();
        putAll(map);
    }
}
