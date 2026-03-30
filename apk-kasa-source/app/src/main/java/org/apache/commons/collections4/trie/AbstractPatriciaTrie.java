package org.apache.commons.collections4.trie;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import org.apache.commons.collections4.trie.AbstractBitwiseTrie;
import org.slf4j.Logger;
import zg0.w;

/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractPatriciaTrie<K, V> extends AbstractBitwiseTrie<K, V> {
    private static final long serialVersionUID = 5155253417231339498L;
    private volatile transient Set<Map.Entry<K, V>> entrySet;
    private volatile transient Set<K> keySet;
    protected transient int modCount;
    private transient TrieEntry<K, V> root;
    private transient int size;
    private volatile transient Collection<V> values;

    protected static class TrieEntry<K, V> extends AbstractBitwiseTrie.BasicEntry<K, V> {
        private static final long serialVersionUID = 4596023148184140013L;
        protected int bitIndex;
        protected TrieEntry<K, V> left;
        protected TrieEntry<K, V> parent;
        protected TrieEntry<K, V> predecessor;
        protected TrieEntry<K, V> right;

        public TrieEntry(K k11, V v11, int i11) {
            super(k11, v11);
            this.bitIndex = i11;
            this.parent = null;
            this.left = this;
            this.right = null;
            this.predecessor = this;
        }

        public boolean isEmpty() {
            return this.key == null;
        }

        public boolean isExternalNode() {
            return !isInternalNode();
        }

        public boolean isInternalNode() {
            return (this.left == this || this.right == this) ? false : true;
        }

        @Override // org.apache.commons.collections4.trie.AbstractBitwiseTrie.BasicEntry
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.bitIndex == -1) {
                sb2.append("RootEntry(");
            } else {
                sb2.append("Entry(");
            }
            sb2.append("key=");
            sb2.append(getKey());
            sb2.append(" [");
            sb2.append(this.bitIndex);
            sb2.append("], ");
            sb2.append("value=");
            sb2.append(getValue());
            sb2.append(", ");
            TrieEntry<K, V> trieEntry = this.parent;
            if (trieEntry == null) {
                sb2.append("parent=");
                sb2.append("null");
            } else if (trieEntry.bitIndex == -1) {
                sb2.append("parent=");
                sb2.append(Logger.ROOT_LOGGER_NAME);
            } else {
                sb2.append("parent=");
                sb2.append(this.parent.getKey());
                sb2.append(" [");
                sb2.append(this.parent.bitIndex);
                sb2.append("]");
            }
            sb2.append(", ");
            TrieEntry<K, V> trieEntry2 = this.left;
            if (trieEntry2 == null) {
                sb2.append("left=");
                sb2.append("null");
            } else if (trieEntry2.bitIndex == -1) {
                sb2.append("left=");
                sb2.append(Logger.ROOT_LOGGER_NAME);
            } else {
                sb2.append("left=");
                sb2.append(this.left.getKey());
                sb2.append(" [");
                sb2.append(this.left.bitIndex);
                sb2.append("]");
            }
            sb2.append(", ");
            TrieEntry<K, V> trieEntry3 = this.right;
            if (trieEntry3 == null) {
                sb2.append("right=");
                sb2.append("null");
            } else if (trieEntry3.bitIndex == -1) {
                sb2.append("right=");
                sb2.append(Logger.ROOT_LOGGER_NAME);
            } else {
                sb2.append("right=");
                sb2.append(this.right.getKey());
                sb2.append(" [");
                sb2.append(this.right.bitIndex);
                sb2.append("]");
            }
            sb2.append(", ");
            TrieEntry<K, V> trieEntry4 = this.predecessor;
            if (trieEntry4 != null) {
                if (trieEntry4.bitIndex == -1) {
                    sb2.append("predecessor=");
                    sb2.append(Logger.ROOT_LOGGER_NAME);
                } else {
                    sb2.append("predecessor=");
                    sb2.append(this.predecessor.getKey());
                    sb2.append(" [");
                    sb2.append(this.predecessor.bitIndex);
                    sb2.append("]");
                }
            }
            sb2.append(")");
            return sb2.toString();
        }
    }

    private class b extends AbstractSet<Map.Entry<K, V>> {

        private class a extends AbstractPatriciaTrie<K, V>.j<Map.Entry<K, V>> {
            private a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return b();
            }
        }

        private b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractPatriciaTrie.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            TrieEntry<K, V> entry;
            return (obj instanceof Map.Entry) && (entry = AbstractPatriciaTrie.this.getEntry(((Map.Entry) obj).getKey())) != null && entry.equals(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry) || !contains(obj)) {
                return false;
            }
            AbstractPatriciaTrie.this.remove(((Map.Entry) obj).getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractPatriciaTrie.this.size();
        }
    }

    private class c extends AbstractSet<K> {

        private class a extends AbstractPatriciaTrie<K, V>.j<K> {
            private a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return b().getKey();
            }
        }

        private c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractPatriciaTrie.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return AbstractPatriciaTrie.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size = size();
            AbstractPatriciaTrie.this.remove(obj);
            return size != size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractPatriciaTrie.this.size();
        }
    }

    private final class d extends AbstractPatriciaTrie<K, V>.g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AbstractPatriciaTrie<K, V>.e f84523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private TrieEntry<K, V> f84524f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f84525g;

        private final class a extends AbstractPatriciaTrie<K, V>.j<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final K f84527e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final int f84528f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final int f84529g;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f84530i;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private TrieEntry<K, V> f84531k;

            a(TrieEntry<K, V> trieEntry, K k11, int i11, int i12) {
                super();
                this.f84531k = trieEntry;
                this.f84559b = AbstractPatriciaTrie.this.followLeft(trieEntry);
                this.f84527e = k11;
                this.f84528f = i11;
                this.f84529g = i12;
            }

            @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.j
            protected TrieEntry<K, V> a(TrieEntry<K, V> trieEntry) {
                return AbstractPatriciaTrie.this.nextEntryInSubtree(trieEntry, this.f84531k);
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                TrieEntry<K, V> trieEntryB = b();
                if (this.f84530i) {
                    this.f84559b = null;
                }
                return trieEntryB;
            }

            @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.j, java.util.Iterator
            public void remove() {
                TrieEntry<K, V> trieEntry = this.f84531k;
                int i11 = trieEntry.bitIndex;
                boolean z11 = this.f84560c == trieEntry;
                super.remove();
                if (i11 != this.f84531k.bitIndex || z11) {
                    this.f84531k = AbstractPatriciaTrie.this.subtree(this.f84527e, this.f84528f, this.f84529g);
                }
                if (this.f84529g >= this.f84531k.bitIndex) {
                    this.f84530i = true;
                }
            }
        }

        private final class b implements Iterator<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TrieEntry<K, V> f84533a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f84534b = 0;

            public b(TrieEntry<K, V> trieEntry) {
                this.f84533a = trieEntry;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                int i11 = this.f84534b;
                if (i11 != 0) {
                    throw new NoSuchElementException();
                }
                this.f84534b = i11 + 1;
                return this.f84533a;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f84534b == 0;
            }

            @Override // java.util.Iterator
            public void remove() {
                int i11 = this.f84534b;
                if (i11 != 1) {
                    throw new IllegalStateException();
                }
                this.f84534b = i11 + 1;
                AbstractPatriciaTrie.this.removeEntry(this.f84533a);
            }
        }

        public d(AbstractPatriciaTrie<K, V>.e eVar) {
            super(eVar);
            this.f84525g = 0;
            this.f84523e = eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            AbstractPatriciaTrie abstractPatriciaTrie = AbstractPatriciaTrie.this;
            if (abstractPatriciaTrie.modCount != this.f84525g) {
                this.f84524f = abstractPatriciaTrie.subtree(((e) this.f84523e).f84536c, ((e) this.f84523e).f84537d, ((e) this.f84523e).f84538e);
                this.f84525g = AbstractPatriciaTrie.this.modCount;
            }
            if (this.f84524f == null) {
                return Collections.emptySet().iterator();
            }
            int i11 = ((e) this.f84523e).f84538e;
            TrieEntry<K, V> trieEntry = this.f84524f;
            return i11 > trieEntry.bitIndex ? new b(trieEntry) : new a(trieEntry, ((e) this.f84523e).f84536c, ((e) this.f84523e).f84537d, ((e) this.f84523e).f84538e);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.g, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f84523e.o();
        }
    }

    private class e extends AbstractPatriciaTrie<K, V>.h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final K f84536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f84537d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f84538e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private K f84539f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private K f84540g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private transient int f84541i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f84542k;

        /* JADX INFO: Access modifiers changed from: private */
        public int o() {
            Map.Entry<K, V> next;
            if (this.f84542k == -1 || AbstractPatriciaTrie.this.modCount != this.f84541i) {
                Iterator<Map.Entry<K, V>> it = super.entrySet().iterator();
                this.f84542k = 0;
                if (it.hasNext()) {
                    next = it.next();
                    this.f84542k = 1;
                } else {
                    next = null;
                }
                K key = next == null ? null : next.getKey();
                this.f84539f = key;
                if (key != null) {
                    TrieEntry<K, V> trieEntryPreviousEntry = AbstractPatriciaTrie.this.previousEntry((TrieEntry) next);
                    this.f84539f = trieEntryPreviousEntry == null ? null : trieEntryPreviousEntry.getKey();
                }
                this.f84540g = this.f84539f;
                while (it.hasNext()) {
                    this.f84542k++;
                    next = it.next();
                }
                K key2 = next == null ? null : next.getKey();
                this.f84540g = key2;
                if (key2 != null) {
                    TrieEntry<K, V> trieEntryNextEntry = AbstractPatriciaTrie.this.nextEntry((TrieEntry) next);
                    this.f84540g = trieEntryNextEntry != null ? trieEntryNextEntry.getKey() : null;
                }
                this.f84541i = AbstractPatriciaTrie.this.modCount;
            }
            return this.f84542k;
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        protected Set<Map.Entry<K, V>> a() {
            return new d(this);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        protected SortedMap<K, V> b(K k11, boolean z11, K k12, boolean z12) {
            return new f(k11, z11, k12, z12);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        public K c() {
            return this.f84539f;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Iterator<Map.Entry<K, V>> it = AbstractPatriciaTrie.this.entrySet().iterator();
            Set<K> setKeySet = keySet();
            while (it.hasNext()) {
                if (setKeySet.contains(it.next().getKey())) {
                    it.remove();
                }
            }
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        public K d() {
            return this.f84540g;
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        protected boolean e(K k11, boolean z11) {
            return AbstractPatriciaTrie.this.getKeyAnalyzer().isPrefix(this.f84536c, this.f84537d, this.f84538e, k11);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        protected boolean f(K k11) {
            return AbstractPatriciaTrie.this.getKeyAnalyzer().isPrefix(this.f84536c, this.f84537d, this.f84538e, k11);
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            o();
            K k11 = this.f84539f;
            TrieEntry<K, V> trieEntryFirstEntry = k11 == null ? AbstractPatriciaTrie.this.firstEntry() : AbstractPatriciaTrie.this.higherEntry(k11);
            K key = trieEntryFirstEntry != null ? trieEntryFirstEntry.getKey() : null;
            if (trieEntryFirstEntry == null || !AbstractPatriciaTrie.this.getKeyAnalyzer().isPrefix(this.f84536c, this.f84537d, this.f84538e, key)) {
                throw new NoSuchElementException();
            }
            return key;
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        protected boolean g(K k11) {
            return f(k11);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        protected boolean h(K k11, boolean z11) {
            return AbstractPatriciaTrie.this.getKeyAnalyzer().isPrefix(this.f84536c, this.f84537d, this.f84538e, k11);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        public boolean i() {
            return false;
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        public boolean j() {
            return false;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            o();
            K k11 = this.f84540g;
            TrieEntry<K, V> trieEntryLastEntry = k11 == null ? AbstractPatriciaTrie.this.lastEntry() : AbstractPatriciaTrie.this.lowerEntry(k11);
            K key = trieEntryLastEntry != null ? trieEntryLastEntry.getKey() : null;
            if (trieEntryLastEntry == null || !AbstractPatriciaTrie.this.getKeyAnalyzer().isPrefix(this.f84536c, this.f84537d, this.f84538e, key)) {
                throw new NoSuchElementException();
            }
            return key;
        }

        private e(K k11, int i11, int i12) {
            super();
            this.f84539f = null;
            this.f84540g = null;
            this.f84541i = 0;
            this.f84542k = -1;
            this.f84536c = k11;
            this.f84537d = i11;
            this.f84538e = i12;
        }
    }

    private class f extends AbstractPatriciaTrie<K, V>.h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final K f84544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final K f84545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f84546e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f84547f;

        protected f(AbstractPatriciaTrie abstractPatriciaTrie, K k11, K k12) {
            this(k11, true, k12, false);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        protected Set<Map.Entry<K, V>> a() {
            return new g(this);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        protected SortedMap<K, V> b(K k11, boolean z11, K k12, boolean z12) {
            return new f(k11, z11, k12, z12);
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        public K c() {
            return this.f84544c;
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        public K d() {
            return this.f84545d;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            K k11 = this.f84544c;
            TrieEntry<K, V> trieEntryFirstEntry = k11 == null ? AbstractPatriciaTrie.this.firstEntry() : this.f84546e ? AbstractPatriciaTrie.this.ceilingEntry(k11) : AbstractPatriciaTrie.this.higherEntry(k11);
            K key = trieEntryFirstEntry != null ? trieEntryFirstEntry.getKey() : null;
            if (trieEntryFirstEntry == null || !(this.f84545d == null || h(key, false))) {
                throw new NoSuchElementException();
            }
            return key;
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        public boolean i() {
            return this.f84546e;
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.h
        public boolean j() {
            return this.f84547f;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            K k11 = this.f84545d;
            TrieEntry<K, V> trieEntryLastEntry = k11 == null ? AbstractPatriciaTrie.this.lastEntry() : this.f84547f ? AbstractPatriciaTrie.this.floorEntry(k11) : AbstractPatriciaTrie.this.lowerEntry(k11);
            K key = trieEntryLastEntry != null ? trieEntryLastEntry.getKey() : null;
            if (trieEntryLastEntry == null || !(this.f84544c == null || e(key, false))) {
                throw new NoSuchElementException();
            }
            return key;
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected f(K k11, boolean z11, K k12, boolean z12) {
            super();
            if (k11 == 0 && k12 == 0) {
                throw new IllegalArgumentException("must have a from or to!");
            }
            if (k11 != 0 && k12 != 0 && AbstractPatriciaTrie.this.getKeyAnalyzer().compare(k11, k12) > 0) {
                throw new IllegalArgumentException("fromKey > toKey");
            }
            this.f84544c = k11;
            this.f84546e = z11;
            this.f84545d = k12;
            this.f84547f = z12;
        }
    }

    private class g extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractPatriciaTrie<K, V>.h f84549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient int f84550b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient int f84551c;

        private final class a extends AbstractPatriciaTrie<K, V>.j<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final K f84553e;

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                TrieEntry<K, V> trieEntry = this.f84559b;
                if (trieEntry == null || AbstractBitwiseTrie.compare(trieEntry.key, this.f84553e)) {
                    throw new NoSuchElementException();
                }
                return b();
            }

            @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.j, java.util.Iterator
            public boolean hasNext() {
                TrieEntry<K, V> trieEntry = this.f84559b;
                return (trieEntry == null || AbstractBitwiseTrie.compare(trieEntry.key, this.f84553e)) ? false : true;
            }

            private a(TrieEntry<K, V> trieEntry, TrieEntry<K, V> trieEntry2) {
                super(trieEntry);
                this.f84553e = trieEntry2 != null ? trieEntry2.getKey() : null;
            }
        }

        public g(AbstractPatriciaTrie<K, V>.h hVar) {
            if (hVar == null) {
                throw new NullPointerException("delegate");
            }
            this.f84549a = hVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            TrieEntry<K, V> entry;
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry2 = (Map.Entry) obj;
            Object key = entry2.getKey();
            return this.f84549a.f((K) key) && (entry = AbstractPatriciaTrie.this.getEntry(key)) != null && AbstractBitwiseTrie.compare(entry.getValue(), entry2.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return !iterator().hasNext();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            K kC = this.f84549a.c();
            K kD = this.f84549a.d();
            return new a(kC == null ? AbstractPatriciaTrie.this.firstEntry() : AbstractPatriciaTrie.this.ceilingEntry(kC), kD != null ? AbstractPatriciaTrie.this.ceilingEntry(kD) : null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            TrieEntry<K, V> entry;
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry2 = (Map.Entry) obj;
            Object key = entry2.getKey();
            if (!this.f84549a.f((K) key) || (entry = AbstractPatriciaTrie.this.getEntry(key)) == null || !AbstractBitwiseTrie.compare(entry.getValue(), entry2.getValue())) {
                return false;
            }
            AbstractPatriciaTrie.this.removeEntry(entry);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            if (this.f84550b == -1 || this.f84551c != AbstractPatriciaTrie.this.modCount) {
                this.f84550b = 0;
                Iterator<Map.Entry<K, V>> it = iterator();
                while (it.hasNext()) {
                    this.f84550b++;
                    it.next();
                }
                this.f84551c = AbstractPatriciaTrie.this.modCount;
            }
            return this.f84550b;
        }
    }

    private abstract class h extends AbstractMap<K, V> implements SortedMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile transient Set<Map.Entry<K, V>> f84555a;

        private h() {
        }

        protected abstract Set<Map.Entry<K, V>> a();

        protected abstract SortedMap<K, V> b(K k11, boolean z11, K k12, boolean z12);

        protected abstract K c();

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return AbstractPatriciaTrie.this.comparator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            if (f(AbstractPatriciaTrie.this.castKey(obj))) {
                return AbstractPatriciaTrie.this.containsKey(obj);
            }
            return false;
        }

        protected abstract K d();

        protected boolean e(K k11, boolean z11) {
            Object objC = c();
            boolean zI = i();
            int iCompare = AbstractPatriciaTrie.this.getKeyAnalyzer().compare(k11, objC);
            return (zI || z11) ? iCompare >= 0 : iCompare > 0;
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<Map.Entry<K, V>> entrySet() {
            if (this.f84555a == null) {
                this.f84555a = a();
            }
            return this.f84555a;
        }

        protected boolean f(K k11) {
            Object objC = c();
            Object objD = d();
            if (objC == null || e(k11, false)) {
                return objD == null || h(k11, false);
            }
            return false;
        }

        protected boolean g(K k11) {
            Object objC = c();
            Object objD = d();
            if (objC == null || e(k11, false)) {
                return objD == null || h(k11, true);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            if (f(AbstractPatriciaTrie.this.castKey(obj))) {
                return (V) AbstractPatriciaTrie.this.get(obj);
            }
            return null;
        }

        protected boolean h(K k11, boolean z11) {
            Object objD = d();
            boolean zJ = j();
            int iCompare = AbstractPatriciaTrie.this.getKeyAnalyzer().compare(k11, objD);
            return (zJ || z11) ? iCompare <= 0 : iCompare < 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.SortedMap
        public SortedMap<K, V> headMap(K k11) {
            if (g(k11)) {
                return b(c(), i(), k11, j());
            }
            throw new IllegalArgumentException("ToKey is out of range: " + k11);
        }

        protected abstract boolean i();

        protected abstract boolean j();

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k11, V v11) {
            if (f(k11)) {
                return (V) AbstractPatriciaTrie.this.put(k11, v11);
            }
            throw new IllegalArgumentException("Key is out of range: " + k11);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            if (f(AbstractPatriciaTrie.this.castKey(obj))) {
                return (V) AbstractPatriciaTrie.this.remove(obj);
            }
            return null;
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> subMap(K k11, K k12) {
            if (!g(k11)) {
                throw new IllegalArgumentException("FromKey is out of range: " + k11);
            }
            if (g(k12)) {
                return b(k11, i(), k12, j());
            }
            throw new IllegalArgumentException("ToKey is out of range: " + k12);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.SortedMap
        public SortedMap<K, V> tailMap(K k11) {
            if (g(k11)) {
                return b(k11, i(), d(), j());
            }
            throw new IllegalArgumentException("FromKey is out of range: " + k11);
        }
    }

    private static class i<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private E f84557a;

        private i() {
        }

        public E a() {
            return this.f84557a;
        }

        public void b(E e11) {
            this.f84557a = e11;
        }
    }

    private class k extends AbstractPatriciaTrie<K, V>.j<K> implements w<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected TrieEntry<K, V> f84562e;

        private k() {
            super();
        }

        @Override // org.apache.commons.collections4.trie.AbstractPatriciaTrie.j
        protected TrieEntry<K, V> b() {
            TrieEntry<K, V> trieEntryB = super.b();
            this.f84562e = trieEntryB;
            return trieEntryB;
        }

        @Override // zg0.p
        public V getValue() {
            TrieEntry<K, V> trieEntry = this.f84560c;
            if (trieEntry != null) {
                return trieEntry.getValue();
            }
            throw new IllegalStateException();
        }

        @Override // java.util.Iterator, zg0.p
        public K next() {
            return b().getKey();
        }
    }

    private class l extends AbstractCollection<V> {

        private class a extends AbstractPatriciaTrie<K, V>.j<V> {
            private a() {
                super();
            }

            @Override // java.util.Iterator
            public V next() {
                return b().getValue();
            }
        }

        private l() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractPatriciaTrie.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractPatriciaTrie.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            Iterator<V> it = iterator();
            while (it.hasNext()) {
                if (AbstractBitwiseTrie.compare(it.next(), obj)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractPatriciaTrie.this.size();
        }
    }

    protected AbstractPatriciaTrie(KeyAnalyzer<? super K> keyAnalyzer) {
        super(keyAnalyzer);
        this.root = new TrieEntry<>(null, null, -1);
        this.size = 0;
        this.modCount = 0;
    }

    private SortedMap<K, V> getPrefixMapByBits(K k11, int i11, int i12) {
        int i13 = i11 + i12;
        if (i13 <= lengthInBits(k11)) {
            return i13 == 0 ? this : new e(k11, i11, i12);
        }
        throw new IllegalArgumentException(i11 + " + " + i12 + " > " + lengthInBits(k11));
    }

    private void incrementModCount() {
        this.modCount++;
    }

    static boolean isValidUplink(TrieEntry<?, ?> trieEntry, TrieEntry<?, ?> trieEntry2) {
        return (trieEntry == null || trieEntry.bitIndex > trieEntry2.bitIndex || trieEntry.isEmpty()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.root = new TrieEntry<>(null, null, -1);
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void removeExternalEntry(TrieEntry<K, V> trieEntry) {
        if (trieEntry == this.root) {
            throw new IllegalArgumentException("Cannot delete root Entry!");
        }
        if (!trieEntry.isExternalNode()) {
            throw new IllegalArgumentException(trieEntry + " is not an external Entry!");
        }
        TrieEntry<K, V> trieEntry2 = trieEntry.parent;
        TrieEntry<K, V> trieEntry3 = trieEntry.left;
        if (trieEntry3 == trieEntry) {
            trieEntry3 = trieEntry.right;
        }
        if (trieEntry2.left == trieEntry) {
            trieEntry2.left = trieEntry3;
        } else {
            trieEntry2.right = trieEntry3;
        }
        if (trieEntry3.bitIndex > trieEntry2.bitIndex) {
            trieEntry3.parent = trieEntry2;
        } else {
            trieEntry3.predecessor = trieEntry2;
        }
    }

    private void removeInternalEntry(TrieEntry<K, V> trieEntry) {
        if (trieEntry == this.root) {
            throw new IllegalArgumentException("Cannot delete root Entry!");
        }
        if (!trieEntry.isInternalNode()) {
            throw new IllegalArgumentException(trieEntry + " is not an internal Entry!");
        }
        TrieEntry<K, V> trieEntry2 = trieEntry.predecessor;
        trieEntry2.bitIndex = trieEntry.bitIndex;
        TrieEntry<K, V> trieEntry3 = trieEntry2.parent;
        TrieEntry<K, V> trieEntry4 = trieEntry2.left;
        if (trieEntry4 == trieEntry) {
            trieEntry4 = trieEntry2.right;
        }
        if (trieEntry2.predecessor == trieEntry2 && trieEntry3 != trieEntry) {
            trieEntry2.predecessor = trieEntry3;
        }
        if (trieEntry3.left == trieEntry2) {
            trieEntry3.left = trieEntry4;
        } else {
            trieEntry3.right = trieEntry4;
        }
        if (trieEntry4.bitIndex > trieEntry3.bitIndex) {
            trieEntry4.parent = trieEntry3;
        }
        TrieEntry<K, V> trieEntry5 = trieEntry.left;
        if (trieEntry5.parent == trieEntry) {
            trieEntry5.parent = trieEntry2;
        }
        TrieEntry<K, V> trieEntry6 = trieEntry.right;
        if (trieEntry6.parent == trieEntry) {
            trieEntry6.parent = trieEntry2;
        }
        TrieEntry<K, V> trieEntry7 = trieEntry.parent;
        if (trieEntry7.left == trieEntry) {
            trieEntry7.left = trieEntry2;
        } else {
            trieEntry7.right = trieEntry2;
        }
        trieEntry2.parent = trieEntry7;
        TrieEntry<K, V> trieEntry8 = trieEntry.left;
        trieEntry2.left = trieEntry8;
        trieEntry2.right = trieEntry.right;
        if (isValidUplink(trieEntry8, trieEntry2)) {
            trieEntry2.left.predecessor = trieEntry2;
        }
        if (isValidUplink(trieEntry2.right, trieEntry2)) {
            trieEntry2.right.predecessor = trieEntry2;
        }
    }

    private boolean selectR(TrieEntry<K, V> trieEntry, int i11, K k11, int i12, i<Map.Entry<K, V>> iVar) {
        int i13 = trieEntry.bitIndex;
        if (i13 <= i11) {
            if (trieEntry.isEmpty()) {
                return true;
            }
            iVar.b(trieEntry);
            return false;
        }
        if (isBitSet(k11, i13, i12)) {
            if (selectR(trieEntry.right, trieEntry.bitIndex, k11, i12, iVar)) {
                return selectR(trieEntry.left, trieEntry.bitIndex, k11, i12, iVar);
            }
        } else if (selectR(trieEntry.left, trieEntry.bitIndex, k11, i12, iVar)) {
            return selectR(trieEntry.right, trieEntry.bitIndex, k11, i12, iVar);
        }
        return false;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    TrieEntry<K, V> addEntry(TrieEntry<K, V> trieEntry, int i11) {
        TrieEntry<K, V> trieEntry2;
        int i12;
        TrieEntry<K, V> trieEntry3 = this.root;
        TrieEntry<K, V> trieEntry4 = trieEntry3.left;
        while (true) {
            TrieEntry<K, V> trieEntry5 = trieEntry4;
            trieEntry2 = trieEntry3;
            trieEntry3 = trieEntry5;
            int i13 = trieEntry3.bitIndex;
            i12 = trieEntry.bitIndex;
            if (i13 >= i12 || i13 <= trieEntry2.bitIndex) {
                break;
            }
            trieEntry4 = !isBitSet(trieEntry.key, i13, i11) ? trieEntry3.left : trieEntry3.right;
        }
        trieEntry.predecessor = trieEntry;
        if (isBitSet(trieEntry.key, i12, i11)) {
            trieEntry.left = trieEntry3;
            trieEntry.right = trieEntry;
        } else {
            trieEntry.left = trieEntry;
            trieEntry.right = trieEntry3;
        }
        trieEntry.parent = trieEntry2;
        int i14 = trieEntry3.bitIndex;
        if (i14 >= trieEntry.bitIndex) {
            trieEntry3.parent = trieEntry;
        }
        int i15 = trieEntry2.bitIndex;
        if (i14 <= i15) {
            trieEntry3.predecessor = trieEntry;
        }
        if (trieEntry2 == this.root || !isBitSet(trieEntry.key, i15, i11)) {
            trieEntry2.left = trieEntry;
        } else {
            trieEntry2.right = trieEntry;
        }
        return trieEntry;
    }

    TrieEntry<K, V> ceilingEntry(K k11) {
        int iLengthInBits = lengthInBits(k11);
        if (iLengthInBits == 0) {
            return !this.root.isEmpty() ? this.root : firstEntry();
        }
        TrieEntry<K, V> nearestEntryForKey = getNearestEntryForKey(k11, iLengthInBits);
        if (compareKeys(k11, nearestEntryForKey.key)) {
            return nearestEntryForKey;
        }
        int iBitIndex = bitIndex(k11, nearestEntryForKey.key);
        if (KeyAnalyzer.isValidBitIndex(iBitIndex)) {
            TrieEntry<K, V> trieEntry = new TrieEntry<>(k11, null, iBitIndex);
            addEntry(trieEntry, iLengthInBits);
            incrementSize();
            TrieEntry<K, V> trieEntryNextEntry = nextEntry(trieEntry);
            removeEntry(trieEntry);
            this.modCount -= 2;
            return trieEntryNextEntry;
        }
        if (KeyAnalyzer.isNullBitKey(iBitIndex)) {
            return !this.root.isEmpty() ? this.root : firstEntry();
        }
        if (KeyAnalyzer.isEqualBitKey(iBitIndex)) {
            return nearestEntryForKey;
        }
        throw new IllegalStateException("invalid lookup: " + k11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        TrieEntry<K, V> trieEntry = this.root;
        trieEntry.key = null;
        trieEntry.bitIndex = -1;
        trieEntry.value = null;
        trieEntry.parent = null;
        trieEntry.left = trieEntry;
        trieEntry.right = null;
        trieEntry.predecessor = trieEntry;
        this.size = 0;
        incrementModCount();
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return getKeyAnalyzer();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        K kCastKey = castKey(obj);
        TrieEntry<K, V> nearestEntryForKey = getNearestEntryForKey(kCastKey, lengthInBits(kCastKey));
        return !nearestEntryForKey.isEmpty() && compareKeys(kCastKey, nearestEntryForKey.key);
    }

    void decrementSize() {
        this.size--;
        incrementModCount();
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new b();
        }
        return this.entrySet;
    }

    TrieEntry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return followLeft(this.root);
    }

    @Override // java.util.SortedMap, zg0.v
    public K firstKey() {
        if (size() != 0) {
            return firstEntry().getKey();
        }
        throw new NoSuchElementException();
    }

    TrieEntry<K, V> floorEntry(K k11) {
        int iLengthInBits = lengthInBits(k11);
        if (iLengthInBits == 0) {
            if (this.root.isEmpty()) {
                return null;
            }
            return this.root;
        }
        TrieEntry<K, V> nearestEntryForKey = getNearestEntryForKey(k11, iLengthInBits);
        if (compareKeys(k11, nearestEntryForKey.key)) {
            return nearestEntryForKey;
        }
        int iBitIndex = bitIndex(k11, nearestEntryForKey.key);
        if (KeyAnalyzer.isValidBitIndex(iBitIndex)) {
            TrieEntry<K, V> trieEntry = new TrieEntry<>(k11, null, iBitIndex);
            addEntry(trieEntry, iLengthInBits);
            incrementSize();
            TrieEntry<K, V> trieEntryPreviousEntry = previousEntry(trieEntry);
            removeEntry(trieEntry);
            this.modCount -= 2;
            return trieEntryPreviousEntry;
        }
        if (KeyAnalyzer.isNullBitKey(iBitIndex)) {
            if (this.root.isEmpty()) {
                return null;
            }
            return this.root;
        }
        if (KeyAnalyzer.isEqualBitKey(iBitIndex)) {
            return nearestEntryForKey;
        }
        throw new IllegalStateException("invalid lookup: " + k11);
    }

    TrieEntry<K, V> followLeft(TrieEntry<K, V> trieEntry) {
        while (true) {
            TrieEntry<K, V> trieEntry2 = trieEntry.left;
            if (trieEntry2.isEmpty()) {
                trieEntry2 = trieEntry.right;
            }
            if (trieEntry2.bitIndex <= trieEntry.bitIndex) {
                return trieEntry2;
            }
            trieEntry = trieEntry2;
        }
    }

    TrieEntry<K, V> followRight(TrieEntry<K, V> trieEntry) {
        if (trieEntry.right == null) {
            return null;
        }
        while (true) {
            TrieEntry<K, V> trieEntry2 = trieEntry.right;
            if (trieEntry2.bitIndex <= trieEntry.bitIndex) {
                return trieEntry2;
            }
            trieEntry = trieEntry2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        TrieEntry<K, V> entry = getEntry(obj);
        if (entry != null) {
            return entry.getValue();
        }
        return null;
    }

    TrieEntry<K, V> getEntry(Object obj) {
        K kCastKey = castKey(obj);
        if (kCastKey == null) {
            return null;
        }
        TrieEntry<K, V> nearestEntryForKey = getNearestEntryForKey(kCastKey, lengthInBits(kCastKey));
        if (nearestEntryForKey.isEmpty() || !compareKeys(kCastKey, nearestEntryForKey.key)) {
            return null;
        }
        return nearestEntryForKey;
    }

    TrieEntry<K, V> getNearestEntryForKey(K k11, int i11) {
        TrieEntry<K, V> trieEntry = this.root;
        TrieEntry<K, V> trieEntry2 = trieEntry.left;
        while (true) {
            TrieEntry<K, V> trieEntry3 = trieEntry2;
            TrieEntry<K, V> trieEntry4 = trieEntry;
            trieEntry = trieEntry3;
            int i12 = trieEntry.bitIndex;
            if (i12 <= trieEntry4.bitIndex) {
                return trieEntry;
            }
            trieEntry2 = !isBitSet(k11, i12, i11) ? trieEntry.left : trieEntry.right;
        }
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> headMap(K k11) {
        return new f(this, null, k11);
    }

    TrieEntry<K, V> higherEntry(K k11) {
        int iLengthInBits = lengthInBits(k11);
        if (iLengthInBits == 0) {
            if (this.root.isEmpty()) {
                return firstEntry();
            }
            if (size() > 1) {
                return nextEntry(this.root);
            }
            return null;
        }
        TrieEntry<K, V> nearestEntryForKey = getNearestEntryForKey(k11, iLengthInBits);
        if (compareKeys(k11, nearestEntryForKey.key)) {
            return nextEntry(nearestEntryForKey);
        }
        int iBitIndex = bitIndex(k11, nearestEntryForKey.key);
        if (KeyAnalyzer.isValidBitIndex(iBitIndex)) {
            TrieEntry<K, V> trieEntry = new TrieEntry<>(k11, null, iBitIndex);
            addEntry(trieEntry, iLengthInBits);
            incrementSize();
            TrieEntry<K, V> trieEntryNextEntry = nextEntry(trieEntry);
            removeEntry(trieEntry);
            this.modCount -= 2;
            return trieEntryNextEntry;
        }
        if (KeyAnalyzer.isNullBitKey(iBitIndex)) {
            if (!this.root.isEmpty()) {
                return firstEntry();
            }
            if (size() > 1) {
                return nextEntry(firstEntry());
            }
            return null;
        }
        if (KeyAnalyzer.isEqualBitKey(iBitIndex)) {
            return nextEntry(nearestEntryForKey);
        }
        throw new IllegalStateException("invalid lookup: " + k11);
    }

    void incrementSize() {
        this.size++;
        incrementModCount();
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set<K> keySet() {
        if (this.keySet == null) {
            this.keySet = new c();
        }
        return this.keySet;
    }

    TrieEntry<K, V> lastEntry() {
        return followRight(this.root.left);
    }

    @Override // java.util.SortedMap, zg0.v
    public K lastKey() {
        TrieEntry<K, V> trieEntryLastEntry = lastEntry();
        if (trieEntryLastEntry != null) {
            return trieEntryLastEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    TrieEntry<K, V> lowerEntry(K k11) {
        int iLengthInBits = lengthInBits(k11);
        if (iLengthInBits == 0) {
            return null;
        }
        TrieEntry<K, V> nearestEntryForKey = getNearestEntryForKey(k11, iLengthInBits);
        if (compareKeys(k11, nearestEntryForKey.key)) {
            return previousEntry(nearestEntryForKey);
        }
        int iBitIndex = bitIndex(k11, nearestEntryForKey.key);
        if (KeyAnalyzer.isValidBitIndex(iBitIndex)) {
            TrieEntry<K, V> trieEntry = new TrieEntry<>(k11, null, iBitIndex);
            addEntry(trieEntry, iLengthInBits);
            incrementSize();
            TrieEntry<K, V> trieEntryPreviousEntry = previousEntry(trieEntry);
            removeEntry(trieEntry);
            this.modCount -= 2;
            return trieEntryPreviousEntry;
        }
        if (KeyAnalyzer.isNullBitKey(iBitIndex)) {
            return null;
        }
        if (KeyAnalyzer.isEqualBitKey(iBitIndex)) {
            return previousEntry(nearestEntryForKey);
        }
        throw new IllegalStateException("invalid lookup: " + k11);
    }

    TrieEntry<K, V> nextEntry(TrieEntry<K, V> trieEntry) {
        return trieEntry == null ? firstEntry() : nextEntryImpl(trieEntry.predecessor, trieEntry, null);
    }

    TrieEntry<K, V> nextEntryImpl(TrieEntry<K, V> trieEntry, TrieEntry<K, V> trieEntry2, TrieEntry<K, V> trieEntry3) {
        TrieEntry<K, V> trieEntry4;
        TrieEntry<K, V> trieEntry5;
        if (trieEntry2 == null || trieEntry != trieEntry2.predecessor) {
            while (!trieEntry.left.isEmpty() && trieEntry2 != (trieEntry4 = trieEntry.left)) {
                if (isValidUplink(trieEntry4, trieEntry)) {
                    return trieEntry.left;
                }
                trieEntry = trieEntry.left;
            }
        }
        if (trieEntry.isEmpty() || (trieEntry5 = trieEntry.right) == null) {
            return null;
        }
        if (trieEntry2 != trieEntry5) {
            return isValidUplink(trieEntry5, trieEntry) ? trieEntry.right : nextEntryImpl(trieEntry.right, trieEntry2, trieEntry3);
        }
        while (true) {
            TrieEntry<K, V> trieEntry6 = trieEntry.parent;
            TrieEntry<K, V> trieEntry7 = trieEntry6.right;
            if (trieEntry != trieEntry7) {
                if (trieEntry == trieEntry3 || trieEntry7 == null) {
                    return null;
                }
                if (trieEntry2 != trieEntry7 && isValidUplink(trieEntry7, trieEntry6)) {
                    return trieEntry.parent.right;
                }
                TrieEntry<K, V> trieEntry8 = trieEntry.parent;
                TrieEntry<K, V> trieEntry9 = trieEntry8.right;
                if (trieEntry9 == trieEntry8) {
                    return null;
                }
                return nextEntryImpl(trieEntry9, trieEntry2, trieEntry3);
            }
            if (trieEntry == trieEntry3) {
                return null;
            }
            trieEntry = trieEntry6;
        }
    }

    TrieEntry<K, V> nextEntryInSubtree(TrieEntry<K, V> trieEntry, TrieEntry<K, V> trieEntry2) {
        return trieEntry == null ? firstEntry() : nextEntryImpl(trieEntry.predecessor, trieEntry, trieEntry2);
    }

    @Override // org.apache.commons.collections4.trie.AbstractBitwiseTrie, zg0.v
    public K nextKey(K k11) {
        TrieEntry<K, V> trieEntryNextEntry;
        k11.getClass();
        TrieEntry<K, V> entry = getEntry(k11);
        if (entry == null || (trieEntryNextEntry = nextEntry(entry)) == null) {
            return null;
        }
        return trieEntryNextEntry.getKey();
    }

    @Override // org.apache.commons.collections4.trie.AbstractBitwiseTrie, zg0.f0
    public SortedMap<K, V> prefixMap(K k11) {
        return getPrefixMapByBits(k11, 0, lengthInBits(k11));
    }

    TrieEntry<K, V> previousEntry(TrieEntry<K, V> trieEntry) {
        TrieEntry<K, V> trieEntry2;
        TrieEntry<K, V> trieEntry3 = trieEntry.predecessor;
        if (trieEntry3 == null) {
            throw new IllegalArgumentException("must have come from somewhere!");
        }
        if (trieEntry3.right == trieEntry) {
            return isValidUplink(trieEntry3.left, trieEntry3) ? trieEntry.predecessor.left : followRight(trieEntry.predecessor.left);
        }
        while (true) {
            trieEntry2 = trieEntry3.parent;
            if (trieEntry2 == null || trieEntry3 != trieEntry2.left) {
                break;
            }
            trieEntry3 = trieEntry2;
        }
        if (trieEntry2 == null) {
            return null;
        }
        if (!isValidUplink(trieEntry2.left, trieEntry2)) {
            return followRight(trieEntry3.parent.left);
        }
        TrieEntry<K, V> trieEntry4 = trieEntry3.parent.left;
        TrieEntry<K, V> trieEntry5 = this.root;
        if (trieEntry4 != trieEntry5) {
            return trieEntry4;
        }
        if (trieEntry5.isEmpty()) {
            return null;
        }
        return this.root;
    }

    @Override // org.apache.commons.collections4.trie.AbstractBitwiseTrie, zg0.v
    public K previousKey(K k11) {
        TrieEntry<K, V> trieEntryPreviousEntry;
        k11.getClass();
        TrieEntry<K, V> entry = getEntry(k11);
        if (entry == null || (trieEntryPreviousEntry = previousEntry(entry)) == null) {
            return null;
        }
        return trieEntryPreviousEntry.getKey();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        if (k11 == null) {
            throw new NullPointerException("Key cannot be null");
        }
        int iLengthInBits = lengthInBits(k11);
        if (iLengthInBits == 0) {
            if (this.root.isEmpty()) {
                incrementSize();
            } else {
                incrementModCount();
            }
            return this.root.setKeyValue(k11, v11);
        }
        TrieEntry<K, V> nearestEntryForKey = getNearestEntryForKey(k11, iLengthInBits);
        if (compareKeys(k11, nearestEntryForKey.key)) {
            if (nearestEntryForKey.isEmpty()) {
                incrementSize();
            } else {
                incrementModCount();
            }
            return nearestEntryForKey.setKeyValue(k11, v11);
        }
        int iBitIndex = bitIndex(k11, nearestEntryForKey.key);
        if (!KeyAnalyzer.isOutOfBoundsIndex(iBitIndex)) {
            if (KeyAnalyzer.isValidBitIndex(iBitIndex)) {
                addEntry(new TrieEntry<>(k11, v11, iBitIndex), iLengthInBits);
                incrementSize();
                return null;
            }
            if (KeyAnalyzer.isNullBitKey(iBitIndex)) {
                if (this.root.isEmpty()) {
                    incrementSize();
                } else {
                    incrementModCount();
                }
                return this.root.setKeyValue(k11, v11);
            }
            if (KeyAnalyzer.isEqualBitKey(iBitIndex) && nearestEntryForKey != this.root) {
                incrementModCount();
                return nearestEntryForKey.setKeyValue(k11, v11);
            }
        }
        throw new IllegalArgumentException("Failed to put: " + k11 + " -> " + v11 + ", " + iBitIndex);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        K kCastKey = castKey(obj);
        int iLengthInBits = lengthInBits(kCastKey);
        TrieEntry<K, V> trieEntry = this.root;
        TrieEntry<K, V> trieEntry2 = trieEntry.left;
        while (true) {
            TrieEntry<K, V> trieEntry3 = trieEntry2;
            TrieEntry<K, V> trieEntry4 = trieEntry;
            trieEntry = trieEntry3;
            int i11 = trieEntry.bitIndex;
            if (i11 <= trieEntry4.bitIndex) {
                break;
            }
            trieEntry2 = !isBitSet(kCastKey, i11, iLengthInBits) ? trieEntry.left : trieEntry.right;
        }
        if (trieEntry.isEmpty() || !compareKeys(kCastKey, trieEntry.key)) {
            return null;
        }
        return removeEntry(trieEntry);
    }

    V removeEntry(TrieEntry<K, V> trieEntry) {
        if (trieEntry != this.root) {
            if (trieEntry.isInternalNode()) {
                removeInternalEntry(trieEntry);
            } else {
                removeExternalEntry(trieEntry);
            }
        }
        decrementSize();
        return trieEntry.setKeyValue(null, null);
    }

    public Map.Entry<K, V> select(K k11) {
        int iLengthInBits = lengthInBits(k11);
        i<Map.Entry<K, V>> iVar = new i<>();
        if (selectR(this.root.left, -1, k11, iLengthInBits, iVar)) {
            return null;
        }
        return iVar.a();
    }

    public K selectKey(K k11) {
        Map.Entry<K, V> entrySelect = select(k11);
        if (entrySelect == null) {
            return null;
        }
        return entrySelect.getKey();
    }

    public V selectValue(K k11) {
        Map.Entry<K, V> entrySelect = select(k11);
        if (entrySelect == null) {
            return null;
        }
        return entrySelect.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> subMap(K k11, K k12) {
        return new f(this, k11, k12);
    }

    TrieEntry<K, V> subtree(K k11, int i11, int i12) {
        TrieEntry<K, V> trieEntry;
        TrieEntry<K, V> trieEntry2 = this.root;
        TrieEntry<K, V> trieEntry3 = trieEntry2.left;
        while (true) {
            TrieEntry<K, V> trieEntry4 = trieEntry3;
            trieEntry = trieEntry2;
            trieEntry2 = trieEntry4;
            int i13 = trieEntry2.bitIndex;
            if (i13 <= trieEntry.bitIndex || i12 <= i13) {
                break;
            }
            trieEntry3 = !isBitSet(k11, i13 + i11, i11 + i12) ? trieEntry2.left : trieEntry2.right;
        }
        if (trieEntry2.isEmpty()) {
            trieEntry2 = trieEntry;
        }
        if (trieEntry2.isEmpty()) {
            return null;
        }
        int i14 = i11 + i12;
        if (trieEntry2 == this.root && lengthInBits(trieEntry2.getKey()) < i14) {
            return null;
        }
        boolean zIsBitSet = isBitSet(k11, i14 - 1, i14);
        K k12 = trieEntry2.key;
        if (zIsBitSet != isBitSet(k12, i12 - 1, lengthInBits(k12))) {
            return null;
        }
        int iBitIndex = getKeyAnalyzer().bitIndex(k11, i11, i12, trieEntry2.key, 0, lengthInBits(trieEntry2.getKey()));
        if (iBitIndex < 0 || iBitIndex >= i12) {
            return trieEntry2;
        }
        return null;
    }

    @Override // java.util.SortedMap
    public SortedMap<K, V> tailMap(K k11) {
        return new f(this, k11, null);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Collection<V> values() {
        if (this.values == null) {
            this.values = new l();
        }
        return this.values;
    }

    @Override // org.apache.commons.collections4.trie.AbstractBitwiseTrie, zg0.v, zg0.j
    public w<K, V> mapIterator() {
        return new k();
    }

    abstract class j<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f84558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected TrieEntry<K, V> f84559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected TrieEntry<K, V> f84560c;

        protected j() {
            this.f84558a = AbstractPatriciaTrie.this.modCount;
            this.f84559b = AbstractPatriciaTrie.this.nextEntry(null);
        }

        protected TrieEntry<K, V> a(TrieEntry<K, V> trieEntry) {
            return AbstractPatriciaTrie.this.nextEntry(trieEntry);
        }

        protected TrieEntry<K, V> b() {
            if (this.f84558a != AbstractPatriciaTrie.this.modCount) {
                throw new ConcurrentModificationException();
            }
            TrieEntry<K, V> trieEntry = this.f84559b;
            if (trieEntry == null) {
                throw new NoSuchElementException();
            }
            this.f84559b = a(trieEntry);
            this.f84560c = trieEntry;
            return trieEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84559b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            TrieEntry<K, V> trieEntry = this.f84560c;
            if (trieEntry == null) {
                throw new IllegalStateException();
            }
            int i11 = this.f84558a;
            AbstractPatriciaTrie abstractPatriciaTrie = AbstractPatriciaTrie.this;
            if (i11 != abstractPatriciaTrie.modCount) {
                throw new ConcurrentModificationException();
            }
            this.f84560c = null;
            abstractPatriciaTrie.removeEntry(trieEntry);
            this.f84558a = AbstractPatriciaTrie.this.modCount;
        }

        protected j(TrieEntry<K, V> trieEntry) {
            this.f84558a = AbstractPatriciaTrie.this.modCount;
            this.f84559b = trieEntry;
        }
    }

    protected AbstractPatriciaTrie(KeyAnalyzer<? super K> keyAnalyzer, Map<? extends K, ? extends V> map) {
        super(keyAnalyzer);
        this.root = new TrieEntry<>(null, null, -1);
        this.size = 0;
        this.modCount = 0;
        putAll(map);
    }
}
