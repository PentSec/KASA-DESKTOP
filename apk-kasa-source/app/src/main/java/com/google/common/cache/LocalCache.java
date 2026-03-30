package com.google.common.cache;

import androidx.core.location.LocationRequestCompat;
import com.google.common.base.Equivalence;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    static final Logger I = Logger.getLogger(LocalCache.class.getName());
    static final s<Object, Object> L = new a();
    static final Queue<?> M = new b();
    Set<K> A;
    Collection<V> B;
    Set<Map.Entry<K, V>> H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f7191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f7192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Segment<K, V>[] f7193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f7194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Equivalence<Object> f7195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Equivalence<Object> f7196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Strength f7197g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Strength f7198i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final long f7199k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final com.google.common.cache.m<K, V> f7200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final long f7201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final long f7202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final long f7203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final Queue<RemovalNotification<K, V>> f7204s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final com.google.common.cache.l<K, V> f7205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final com.google.common.base.s f7206w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final EntryFactory f7207x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final com.google.common.cache.b f7208y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final CacheLoader<? super K, V> f7209z;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
  (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x0058: FILLED_NEW_ARRAY 
  (r0v0 com.google.common.cache.LocalCache$EntryFactory)
  (r1v1 com.google.common.cache.LocalCache$EntryFactory)
  (r3v1 com.google.common.cache.LocalCache$EntryFactory)
  (r5v1 com.google.common.cache.LocalCache$EntryFactory)
  (r7v1 com.google.common.cache.LocalCache$EntryFactory)
  (r9v1 com.google.common.cache.LocalCache$EntryFactory)
  (r11v1 com.google.common.cache.LocalCache$EntryFactory)
  (r13v1 com.google.common.cache.LocalCache$EntryFactory)
 A[WRAPPED] (LINE:89) elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new o(key, hash, next);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyAccessEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new m(key, hash, next);
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyWriteEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new q(key, hash, next);
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyAccessEntry(original, kVarCopyEntry);
                copyWriteEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new n(key, hash, next);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new w(segment.keyReferenceQueue, key, hash, next);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyAccessEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new u(segment.keyReferenceQueue, key, hash, next);
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyWriteEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new y(segment.keyReferenceQueue, key, hash, next);
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyAccessEntry(original, kVarCopyEntry);
                copyWriteEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new v(segment.keyReferenceQueue, key, hash, next);
            }
        };

        static final int ACCESS_MASK = 1;
        static final int WEAK_MASK = 4;
        static final int WRITE_MASK = 2;
        static final EntryFactory[] factories = {new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new o(key, hash, next);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyAccessEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new m(key, hash, next);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyWriteEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new q(key, hash, next);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyAccessEntry(original, kVarCopyEntry);
                copyWriteEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new n(key, hash, next);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new w(segment.keyReferenceQueue, key, hash, next);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyAccessEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new u(segment.keyReferenceQueue, key, hash, next);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyWriteEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new y(segment.keyReferenceQueue, key, hash, next);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
                com.google.common.cache.k<K, V> kVarCopyEntry = super.copyEntry(segment, original, newNext, key);
                copyAccessEntry(original, kVarCopyEntry);
                copyWriteEntry(original, kVarCopyEntry);
                return kVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next) {
                return new v(segment.keyReferenceQueue, key, hash, next);
            }
        }};

        static {
        }

        private EntryFactory() {
        }

        static EntryFactory getFactory(Strength strength, boolean z11, boolean z12) {
            return factories[(strength == Strength.WEAK ? 4 : 0) | (z11 ? 1 : 0) | (z12 ? 2 : 0)];
        }

        public static EntryFactory valueOf(String name) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, name);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) f7210a.clone();
        }

        <K, V> void copyAccessEntry(com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newEntry) {
            newEntry.setAccessTime(original.getAccessTime());
            LocalCache.c(original.getPreviousInAccessQueue(), newEntry);
            LocalCache.c(newEntry, original.getNextInAccessQueue());
            LocalCache.x(original);
        }

        <K, V> com.google.common.cache.k<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext, K key) {
            return newEntry(segment, key, original.getHash(), newNext);
        }

        <K, V> void copyWriteEntry(com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newEntry) {
            newEntry.setWriteTime(original.getWriteTime());
            LocalCache.d(original.getPreviousInWriteQueue(), newEntry);
            LocalCache.d(newEntry, original.getNextInWriteQueue());
            LocalCache.y(original);
        }

        abstract <K, V> com.google.common.cache.k<K, V> newEntry(Segment<K, V> segment, K key, int hash, com.google.common.cache.k<K, V> next);

        /* synthetic */ EntryFactory(a aVar) {
            this(str, i);
        }
    }

    static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements com.google.common.cache.g<K, V> {
        private static final long serialVersionUID = 1;
        transient com.google.common.cache.g<K, V> autoDelegate;

        LoadingSerializationProxy(LocalCache<K, V> cache) {
            super(cache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.autoDelegate = (com.google.common.cache.g<K, V>) recreateCacheBuilder().c(this.loader);
        }

        private Object readResolve() {
            return this.autoDelegate;
        }

        @Override // com.google.common.cache.g, com.google.common.base.e
        public V apply(K key) {
            return this.autoDelegate.apply(key);
        }

        @Override // com.google.common.cache.g
        public V get(K key) throws ExecutionException {
            return this.autoDelegate.get(key);
        }

        @Override // com.google.common.cache.g
        public ImmutableMap<K, V> getAll(Iterable<? extends K> keys) throws ExecutionException {
            return this.autoDelegate.getAll(keys);
        }

        @Override // com.google.common.cache.g
        public V getUnchecked(K key) {
            return this.autoDelegate.getUnchecked(key);
        }

        @Override // com.google.common.cache.g
        public void refresh(K key) {
            this.autoDelegate.refresh(key);
        }
    }

    static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements com.google.common.cache.g<K, V> {
        private static final long serialVersionUID = 1;

        LocalLoadingCache(CacheBuilder<? super K, ? super V> builder, CacheLoader<? super K, V> loader) {
            super(new LocalCache(builder, (CacheLoader) com.google.common.base.l.r(loader)), null);
        }

        private void readObject(ObjectInputStream in2) throws InvalidObjectException {
            throw new InvalidObjectException("Use LoadingSerializationProxy");
        }

        @Override // com.google.common.cache.g, com.google.common.base.e
        public final V apply(K key) {
            return getUnchecked(key);
        }

        @Override // com.google.common.cache.g
        public V get(K key) throws ExecutionException {
            return this.localCache.p(key);
        }

        @Override // com.google.common.cache.g
        public ImmutableMap<K, V> getAll(Iterable<? extends K> keys) throws ExecutionException {
            return this.localCache.l(keys);
        }

        @Override // com.google.common.cache.g
        public V getUnchecked(K key) {
            try {
                return get(key);
            } catch (ExecutionException e11) {
                throw new UncheckedExecutionException(e11.getCause());
            }
        }

        @Override // com.google.common.cache.g
        public void refresh(K key) {
            this.localCache.F(key);
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        Object writeReplace() {
            return new LoadingSerializationProxy(this.localCache);
        }
    }

    static class LocalManualCache<K, V> implements com.google.common.cache.c<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        final LocalCache<K, V> localCache;

        class a extends CacheLoader<Object, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Callable f7211a;

            a(final LocalManualCache this$0, final Callable val$valueLoader) {
                this.f7211a = val$valueLoader;
            }

            @Override // com.google.common.cache.CacheLoader
            public V a(Object obj) throws Exception {
                return (V) this.f7211a.call();
            }
        }

        /* synthetic */ LocalManualCache(LocalCache localCache, a aVar) {
            this(localCache);
        }

        private void readObject(ObjectInputStream in2) throws InvalidObjectException {
            throw new InvalidObjectException("Use ManualSerializationProxy");
        }

        @Override // com.google.common.cache.c
        public ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // com.google.common.cache.c
        public void cleanUp() {
            this.localCache.b();
        }

        @Override // com.google.common.cache.c
        public V get(K key, final Callable<? extends V> valueLoader) throws ExecutionException {
            com.google.common.base.l.r(valueLoader);
            return this.localCache.k(key, new a(this, valueLoader));
        }

        @Override // com.google.common.cache.c
        public ImmutableMap<K, V> getAllPresent(Iterable<?> keys) {
            return this.localCache.m(keys);
        }

        @Override // com.google.common.cache.c
        public V getIfPresent(Object key) {
            return this.localCache.n(key);
        }

        @Override // com.google.common.cache.c
        public void invalidate(Object key) {
            com.google.common.base.l.r(key);
            this.localCache.remove(key);
        }

        @Override // com.google.common.cache.c
        public void invalidateAll(Iterable<?> keys) {
            this.localCache.r(keys);
        }

        @Override // com.google.common.cache.c
        public void put(K key, V value) {
            this.localCache.put(key, value);
        }

        @Override // com.google.common.cache.c
        public void putAll(Map<? extends K, ? extends V> m11) {
            this.localCache.putAll(m11);
        }

        @Override // com.google.common.cache.c
        public long size() {
            return this.localCache.u();
        }

        @Override // com.google.common.cache.c
        public com.google.common.cache.e stats() {
            com.google.common.cache.a aVar = new com.google.common.cache.a();
            aVar.a(this.localCache.f7208y);
            for (Segment<K, V> segment : this.localCache.f7193c) {
                aVar.a(segment.statsCounter);
            }
            return aVar.d();
        }

        Object writeReplace() {
            return new ManualSerializationProxy(this.localCache);
        }

        LocalManualCache(CacheBuilder<? super K, ? super V> builder) {
            this(new LocalCache(builder, null));
        }

        @Override // com.google.common.cache.c
        public void invalidateAll() {
            this.localCache.clear();
        }

        private LocalManualCache(LocalCache<K, V> localCache) {
            this.localCache = localCache;
        }
    }

    static class ManualSerializationProxy<K, V> extends com.google.common.cache.f<K, V> implements Serializable {
        private static final long serialVersionUID = 1;
        final int concurrencyLevel;
        transient com.google.common.cache.c<K, V> delegate;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final Equivalence<Object> keyEquivalence;
        final Strength keyStrength;
        final CacheLoader<? super K, V> loader;
        final long maxWeight;
        final com.google.common.cache.l<? super K, ? super V> removalListener;
        final com.google.common.base.s ticker;
        final Equivalence<Object> valueEquivalence;
        final Strength valueStrength;
        final com.google.common.cache.m<K, V> weigher;

        ManualSerializationProxy(LocalCache<K, V> cache) {
            this(cache.f7197g, cache.f7198i, cache.f7195e, cache.f7196f, cache.f7202q, cache.f7201p, cache.f7199k, cache.f7200o, cache.f7194d, cache.f7205v, cache.f7206w, cache.f7209z);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = (com.google.common.cache.c<K, V>) recreateCacheBuilder().b();
        }

        private Object readResolve() {
            return this.delegate;
        }

        CacheBuilder<K, V> recreateCacheBuilder() {
            CacheBuilder<K, V> cacheBuilder = (CacheBuilder<K, V>) CacheBuilder.A().C(this.keyStrength).D(this.valueStrength).w(this.keyEquivalence).F(this.valueEquivalence).f(this.concurrencyLevel).B(this.removalListener);
            cacheBuilder.f7173a = false;
            long j11 = this.expireAfterWriteNanos;
            if (j11 > 0) {
                cacheBuilder.h(j11, TimeUnit.NANOSECONDS);
            }
            long j12 = this.expireAfterAccessNanos;
            if (j12 > 0) {
                cacheBuilder.g(j12, TimeUnit.NANOSECONDS);
            }
            com.google.common.cache.m mVar = this.weigher;
            if (mVar != CacheBuilder.OneWeigher.INSTANCE) {
                cacheBuilder.H(mVar);
                long j13 = this.maxWeight;
                if (j13 != -1) {
                    cacheBuilder.z(j13);
                }
            } else {
                long j14 = this.maxWeight;
                if (j14 != -1) {
                    cacheBuilder.y(j14);
                }
            }
            com.google.common.base.s sVar = this.ticker;
            if (sVar != null) {
                cacheBuilder.E(sVar);
            }
            return cacheBuilder;
        }

        private ManualSerializationProxy(Strength keyStrength, Strength valueStrength, Equivalence<Object> keyEquivalence, Equivalence<Object> valueEquivalence, long expireAfterWriteNanos, long expireAfterAccessNanos, long maxWeight, com.google.common.cache.m<K, V> weigher, int concurrencyLevel, com.google.common.cache.l<? super K, ? super V> removalListener, com.google.common.base.s ticker, CacheLoader<? super K, V> loader) {
            this.keyStrength = keyStrength;
            this.valueStrength = valueStrength;
            this.keyEquivalence = keyEquivalence;
            this.valueEquivalence = valueEquivalence;
            this.expireAfterWriteNanos = expireAfterWriteNanos;
            this.expireAfterAccessNanos = expireAfterAccessNanos;
            this.maxWeight = maxWeight;
            this.weigher = weigher;
            this.concurrencyLevel = concurrencyLevel;
            this.removalListener = removalListener;
            this.ticker = (ticker == com.google.common.base.s.b() || ticker == CacheBuilder.f7171t) ? null : ticker;
            this.loader = loader;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.cache.f, com.google.common.collect.x
        public com.google.common.cache.c<K, V> delegate() {
            return this.delegate;
        }
    }

    enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence<Object> defaultEquivalence() {
                return Equivalence.equals();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.k<K, V> entry, V value, int weight) {
                return weight == 1 ? new p(value) : new a0(value, weight);
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.k<K, V> entry, V value, int weight) {
                return weight == 1 ? new l(segment.valueReferenceQueue, value, entry) : new z(segment.valueReferenceQueue, value, entry, weight);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.k<K, V> entry, V value, int weight) {
                return weight == 1 ? new x(segment.valueReferenceQueue, value, entry) : new b0(segment.valueReferenceQueue, value, entry, weight);
            }
        };

        abstract Equivalence<Object> defaultEquivalence();

        abstract <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.k<K, V> entry, V value, int weight);

        /* synthetic */ Strength(a aVar) {
            this();
        }
    }

    static final class a0<K, V> extends p<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7214b;

        a0(V referent, int weight) {
            super(referent);
            this.f7214b = weight;
        }

        @Override // com.google.common.cache.LocalCache.p, com.google.common.cache.LocalCache.s
        public int c() {
            return this.f7214b;
        }
    }

    class b extends AbstractQueue<Object> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return ImmutableSet.of().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object o11) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    static final class b0<K, V> extends x<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7215b;

        b0(ReferenceQueue<V> queue, V referent, com.google.common.cache.k<K, V> entry, int weight) {
            super(queue, referent, entry);
            this.f7215b = weight;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public int c() {
            return this.f7215b;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> queue, V value, com.google.common.cache.k<K, V> entry) {
            return new b0(queue, value, entry, this.f7215b);
        }
    }

    abstract class c<T> extends AbstractSet<T> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return LocalCache.J(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.J(this).toArray(eArr);
        }
    }

    static abstract class d<K, V> implements com.google.common.cache.k<K, V> {
        d() {
        }

        @Override // com.google.common.cache.k
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public s<K, V> getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setAccessTime(long time) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k<K, V> next) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k<K, V> next) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setValueReference(s<K, V> valueReference) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setWriteTime(long time) {
            throw new UnsupportedOperationException();
        }
    }

    final class d0 implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f7221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        V f7222b;

        d0(K key, V value) {
            this.f7221a = key;
            this.f7222b = value;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.f7221a.equals(entry.getKey()) && this.f7222b.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f7221a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f7222b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f7221a.hashCode() ^ this.f7222b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v11) {
            V v12 = (V) LocalCache.this.put(this.f7221a, v11);
            this.f7222b = v11;
            return v12;
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    final class f extends LocalCache<K, V>.h<Map.Entry<K, V>> {
        f(final LocalCache this$0) {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    final class g extends LocalCache<K, V>.c<Map.Entry<K, V>> {
        g() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            Map.Entry entry;
            Object key;
            Object obj;
            return (o11 instanceof Map.Entry) && (key = (entry = (Map.Entry) o11).getKey()) != null && (obj = LocalCache.this.get(key)) != null && LocalCache.this.f7196f.equivalent(entry.getValue(), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            Map.Entry entry;
            Object key;
            return (o11 instanceof Map.Entry) && (key = (entry = (Map.Entry) o11).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    abstract class h<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7230b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Segment<K, V> f7231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AtomicReferenceArray<com.google.common.cache.k<K, V>> f7232d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7233e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        LocalCache<K, V>.d0 f7234f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        LocalCache<K, V>.d0 f7235g;

        h() {
            this.f7229a = LocalCache.this.f7193c.length - 1;
            a();
        }

        final void a() {
            this.f7234f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i11 = this.f7229a;
                if (i11 < 0) {
                    return;
                }
                Segment<K, V>[] segmentArr = LocalCache.this.f7193c;
                this.f7229a = i11 - 1;
                Segment<K, V> segment = segmentArr[i11];
                this.f7231c = segment;
                if (segment.count != 0) {
                    this.f7232d = this.f7231c.table;
                    this.f7230b = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(com.google.common.cache.k<K, V> entry) {
            try {
                long jA = LocalCache.this.f7206w.a();
                K key = entry.getKey();
                Object objO = LocalCache.this.o(entry, jA);
                if (objO == null) {
                    this.f7231c.postReadCleanup();
                    return false;
                }
                this.f7234f = new d0(key, objO);
                this.f7231c.postReadCleanup();
                return true;
            } catch (Throwable th2) {
                this.f7231c.postReadCleanup();
                throw th2;
            }
        }

        LocalCache<K, V>.d0 c() {
            LocalCache<K, V>.d0 d0Var = this.f7234f;
            if (d0Var == null) {
                throw new NoSuchElementException();
            }
            this.f7235g = d0Var;
            a();
            return this.f7235g;
        }

        boolean d() {
            com.google.common.cache.k<K, V> kVar = this.f7233e;
            if (kVar == null) {
                return false;
            }
            while (true) {
                this.f7233e = kVar.getNext();
                com.google.common.cache.k<K, V> kVar2 = this.f7233e;
                if (kVar2 == null) {
                    return false;
                }
                if (b(kVar2)) {
                    return true;
                }
                kVar = this.f7233e;
            }
        }

        boolean e() {
            while (true) {
                int i11 = this.f7230b;
                if (i11 < 0) {
                    return false;
                }
                AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.f7232d;
                this.f7230b = i11 - 1;
                com.google.common.cache.k<K, V> kVar = atomicReferenceArray.get(i11);
                this.f7233e = kVar;
                if (kVar != null && (b(kVar) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7234f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.l.w(this.f7235g != null);
            LocalCache.this.remove(this.f7235g.getKey());
            this.f7235g = null;
        }
    }

    final class i extends LocalCache<K, V>.h<K> {
        i(final LocalCache this$0) {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    final class j extends LocalCache<K, V>.c<K> {
        j() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o11) {
            return LocalCache.this.containsKey(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new i(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o11) {
            return LocalCache.this.remove(o11) != null;
        }
    }

    static class k<K, V> implements s<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile s<K, V> f7238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.util.concurrent.s<V> f7239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.base.o f7240c;

        public k() {
            this(LocalCache.K());
        }

        private com.google.common.util.concurrent.l<V> h(Throwable t11) {
            return com.google.common.util.concurrent.h.c(t11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Object j(Object obj) {
            l(obj);
            return obj;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void b(V newValue) {
            if (newValue != null) {
                l(newValue);
            } else {
                this.f7238a = LocalCache.K();
            }
        }

        @Override // com.google.common.cache.LocalCache.s
        public int c() {
            return this.f7238a.c();
        }

        @Override // com.google.common.cache.LocalCache.s
        public V d() throws ExecutionException {
            return (V) com.google.common.util.concurrent.t.a(this.f7239b);
        }

        public long g() {
            return this.f7240c.e(TimeUnit.NANOSECONDS);
        }

        @Override // com.google.common.cache.LocalCache.s
        public V get() {
            return this.f7238a.get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k<K, V> getEntry() {
            return null;
        }

        public s<K, V> i() {
            return this.f7238a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return this.f7238a.isActive();
        }

        public com.google.common.util.concurrent.l<V> k(K key, CacheLoader<? super K, V> loader) {
            try {
                this.f7240c.g();
                V v11 = this.f7238a.get();
                if (v11 == null) {
                    V vA = loader.a(key);
                    return l(vA) ? this.f7239b : com.google.common.util.concurrent.h.d(vA);
                }
                com.google.common.util.concurrent.l<V> lVarC = loader.c(key, v11);
                return lVarC == null ? com.google.common.util.concurrent.h.d(null) : com.google.common.util.concurrent.h.e(lVarC, new com.google.common.base.e() { // from class: com.google.common.cache.h
                    @Override // com.google.common.base.e
                    public final Object apply(Object obj) {
                        return this.f7296a.j(obj);
                    }
                }, com.google.common.util.concurrent.o.a());
            } catch (Throwable th2) {
                com.google.common.util.concurrent.l<V> lVarH = m(th2) ? this.f7239b : h(th2);
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return lVarH;
            }
        }

        public boolean l(V newValue) {
            return this.f7239b.D(newValue);
        }

        public boolean m(Throwable t11) {
            return this.f7239b.E(t11);
        }

        public k(s<K, V> oldValue) {
            this.f7239b = com.google.common.util.concurrent.s.H();
            this.f7240c = com.google.common.base.o.d();
            this.f7238a = oldValue;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> queue, V value, com.google.common.cache.k<K, V> entry) {
            return this;
        }
    }

    static final class m<K, V> extends o<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f7242e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7243f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7244g;

        m(K key, int hash, com.google.common.cache.k<K, V> next) {
            super(key, hash, next);
            this.f7242e = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f7243f = LocalCache.w();
            this.f7244g = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public long getAccessTime() {
            return this.f7242e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInAccessQueue() {
            return this.f7243f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInAccessQueue() {
            return this.f7244g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setAccessTime(long time) {
            this.f7242e = time;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k<K, V> next) {
            this.f7243f = next;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k<K, V> previous) {
            this.f7244g = previous;
        }
    }

    static final class n<K, V> extends o<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f7245e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7246f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7247g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile long f7248i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7249k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7250o;

        n(K key, int hash, com.google.common.cache.k<K, V> next) {
            super(key, hash, next);
            this.f7245e = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f7246f = LocalCache.w();
            this.f7247g = LocalCache.w();
            this.f7248i = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f7249k = LocalCache.w();
            this.f7250o = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public long getAccessTime() {
            return this.f7245e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInAccessQueue() {
            return this.f7246f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInWriteQueue() {
            return this.f7249k;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInAccessQueue() {
            return this.f7247g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInWriteQueue() {
            return this.f7250o;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public long getWriteTime() {
            return this.f7248i;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setAccessTime(long time) {
            this.f7245e = time;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k<K, V> next) {
            this.f7246f = next;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k<K, V> next) {
            this.f7249k = next;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k<K, V> previous) {
            this.f7247g = previous;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k<K, V> previous) {
            this.f7250o = previous;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setWriteTime(long time) {
            this.f7248i = time;
        }
    }

    static class o<K, V> extends d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f7251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.cache.k<K, V> f7253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile s<K, V> f7254d = LocalCache.K();

        o(K key, int hash, com.google.common.cache.k<K, V> next) {
            this.f7251a = key;
            this.f7252b = hash;
            this.f7253c = next;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public int getHash() {
            return this.f7252b;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public K getKey() {
            return this.f7251a;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNext() {
            return this.f7253c;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public s<K, V> getValueReference() {
            return this.f7254d;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setValueReference(s<K, V> valueReference) {
            this.f7254d = valueReference;
        }
    }

    static final class q<K, V> extends o<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f7256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7257f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7258g;

        q(K key, int hash, com.google.common.cache.k<K, V> next) {
            super(key, hash, next);
            this.f7256e = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f7257f = LocalCache.w();
            this.f7258g = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInWriteQueue() {
            return this.f7257f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInWriteQueue() {
            return this.f7258g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public long getWriteTime() {
            return this.f7256e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k<K, V> next) {
            this.f7257f = next;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k<K, V> previous) {
            this.f7258g = previous;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setWriteTime(long time) {
            this.f7256e = time;
        }
    }

    final class r extends LocalCache<K, V>.h<V> {
        r(final LocalCache this$0) {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    interface s<K, V> {
        boolean a();

        void b(V newValue);

        int c();

        V d() throws ExecutionException;

        s<K, V> e(ReferenceQueue<V> queue, V value, com.google.common.cache.k<K, V> entry);

        V get();

        com.google.common.cache.k<K, V> getEntry();

        boolean isActive();
    }

    final class t extends AbstractCollection<V> {
        t() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o11) {
            return LocalCache.this.containsValue(o11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new r(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LocalCache.J(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.J(this).toArray(eArr);
        }
    }

    static final class u<K, V> extends w<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile long f7260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7261e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7262f;

        u(ReferenceQueue<K> queue, K key, int hash, com.google.common.cache.k<K, V> next) {
            super(queue, key, hash, next);
            this.f7260d = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f7261e = LocalCache.w();
            this.f7262f = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public long getAccessTime() {
            return this.f7260d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInAccessQueue() {
            return this.f7261e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInAccessQueue() {
            return this.f7262f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setAccessTime(long time) {
            this.f7260d = time;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k<K, V> next) {
            this.f7261e = next;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k<K, V> previous) {
            this.f7262f = previous;
        }
    }

    static final class v<K, V> extends w<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile long f7263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7265f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile long f7266g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7267i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7268k;

        v(ReferenceQueue<K> queue, K key, int hash, com.google.common.cache.k<K, V> next) {
            super(queue, key, hash, next);
            this.f7263d = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f7264e = LocalCache.w();
            this.f7265f = LocalCache.w();
            this.f7266g = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f7267i = LocalCache.w();
            this.f7268k = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public long getAccessTime() {
            return this.f7263d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInAccessQueue() {
            return this.f7264e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInWriteQueue() {
            return this.f7267i;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInAccessQueue() {
            return this.f7265f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInWriteQueue() {
            return this.f7268k;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public long getWriteTime() {
            return this.f7266g;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setAccessTime(long time) {
            this.f7263d = time;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k<K, V> next) {
            this.f7264e = next;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k<K, V> next) {
            this.f7267i = next;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k<K, V> previous) {
            this.f7265f = previous;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k<K, V> previous) {
            this.f7268k = previous;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setWriteTime(long time) {
            this.f7266g = time;
        }
    }

    static class w<K, V> extends WeakReference<K> implements com.google.common.cache.k<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.cache.k<K, V> f7270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile s<K, V> f7271c;

        w(ReferenceQueue<K> queue, K key, int hash, com.google.common.cache.k<K, V> next) {
            super(key, queue);
            this.f7271c = LocalCache.K();
            this.f7269a = hash;
            this.f7270b = next;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public int getHash() {
            return this.f7269a;
        }

        @Override // com.google.common.cache.k
        public K getKey() {
            return get();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNext() {
            return this.f7270b;
        }

        public com.google.common.cache.k<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.k<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.k<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.k<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public s<K, V> getValueReference() {
            return this.f7271c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long time) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.k<K, V> next) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.k<K, V> next) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.k<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.k<K, V> previous) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setValueReference(s<K, V> valueReference) {
            this.f7271c = valueReference;
        }

        public void setWriteTime(long time) {
            throw new UnsupportedOperationException();
        }
    }

    static final class y<K, V> extends w<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile long f7273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7274e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k<K, V> f7275f;

        y(ReferenceQueue<K> queue, K key, int hash, com.google.common.cache.k<K, V> next) {
            super(queue, key, hash, next);
            this.f7273d = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f7274e = LocalCache.w();
            this.f7275f = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getNextInWriteQueue() {
            return this.f7274e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k<K, V> getPreviousInWriteQueue() {
            return this.f7275f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public long getWriteTime() {
            return this.f7273d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k<K, V> next) {
            this.f7274e = next;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k<K, V> previous) {
            this.f7275f = previous;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setWriteTime(long time) {
            this.f7273d = time;
        }
    }

    static final class z<K, V> extends l<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7276b;

        z(ReferenceQueue<V> queue, V referent, com.google.common.cache.k<K, V> entry, int weight) {
            super(queue, referent, entry);
            this.f7276b = weight;
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public int c() {
            return this.f7276b;
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> queue, V value, com.google.common.cache.k<K, V> entry) {
            return new z(queue, value, entry, this.f7276b);
        }
    }

    LocalCache(CacheBuilder<? super K, ? super V> cacheBuilder, CacheLoader<? super K, V> cacheLoader) {
        this.f7194d = Math.min(cacheBuilder.i(), 65536);
        Strength strengthN = cacheBuilder.n();
        this.f7197g = strengthN;
        this.f7198i = cacheBuilder.u();
        this.f7195e = cacheBuilder.m();
        this.f7196f = cacheBuilder.t();
        long jO = cacheBuilder.o();
        this.f7199k = jO;
        this.f7200o = (com.google.common.cache.m<K, V>) cacheBuilder.v();
        this.f7201p = cacheBuilder.j();
        this.f7202q = cacheBuilder.k();
        this.f7203r = cacheBuilder.p();
        CacheBuilder.NullListener nullListener = (com.google.common.cache.l<K, V>) cacheBuilder.q();
        this.f7205v = nullListener;
        this.f7204s = nullListener == CacheBuilder.NullListener.INSTANCE ? g() : new ConcurrentLinkedQueue<>();
        this.f7206w = cacheBuilder.s(D());
        this.f7207x = EntryFactory.getFactory(strengthN, L(), P());
        this.f7208y = cacheBuilder.r().get();
        this.f7209z = cacheLoader;
        int iMin = Math.min(cacheBuilder.l(), 1073741824);
        if (h() && !f()) {
            iMin = (int) Math.min(iMin, jO);
        }
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        int i14 = 1;
        while (i14 < this.f7194d && (!h() || i14 * 20 <= this.f7199k)) {
            i13++;
            i14 <<= 1;
        }
        this.f7192b = 32 - i13;
        this.f7191a = i14 - 1;
        this.f7193c = v(i14);
        int i15 = iMin / i14;
        while (i12 < (i15 * i14 < iMin ? i15 + 1 : i15)) {
            i12 <<= 1;
        }
        if (h()) {
            long j11 = this.f7199k;
            long j12 = i14;
            long j13 = (j11 / j12) + 1;
            long j14 = j11 % j12;
            while (true) {
                Segment<K, V>[] segmentArr = this.f7193c;
                if (i11 >= segmentArr.length) {
                    return;
                }
                if (i11 == j14) {
                    j13--;
                }
                segmentArr[i11] = e(i12, j13, cacheBuilder.r().get());
                i11++;
            }
        } else {
            while (true) {
                Segment<K, V>[] segmentArr2 = this.f7193c;
                if (i11 >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i11] = e(i12, -1L, cacheBuilder.r().get());
                i11++;
            }
        }
    }

    static int H(int h11) {
        int i11 = h11 + ((h11 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = i14 + (i14 << 2) + (i14 << 14);
        return i15 ^ (i15 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ArrayList<E> J(Collection<E> c11) {
        ArrayList<E> arrayList = new ArrayList<>(c11.size());
        Iterators.a(arrayList, c11.iterator());
        return arrayList;
    }

    static <K, V> s<K, V> K() {
        return (s<K, V>) L;
    }

    static <K, V> void c(com.google.common.cache.k<K, V> previous, com.google.common.cache.k<K, V> next) {
        previous.setNextInAccessQueue(next);
        next.setPreviousInAccessQueue(previous);
    }

    static <K, V> void d(com.google.common.cache.k<K, V> previous, com.google.common.cache.k<K, V> next) {
        previous.setNextInWriteQueue(next);
        next.setPreviousInWriteQueue(previous);
    }

    static <E> Queue<E> g() {
        return (Queue<E>) M;
    }

    static <K, V> com.google.common.cache.k<K, V> w() {
        return NullEntry.INSTANCE;
    }

    static <K, V> void x(com.google.common.cache.k<K, V> nulled) {
        com.google.common.cache.k<K, V> kVarW = w();
        nulled.setNextInAccessQueue(kVarW);
        nulled.setPreviousInAccessQueue(kVarW);
    }

    static <K, V> void y(com.google.common.cache.k<K, V> nulled) {
        com.google.common.cache.k<K, V> kVarW = w();
        nulled.setNextInWriteQueue(kVarW);
        nulled.setPreviousInWriteQueue(kVarW);
    }

    void A(com.google.common.cache.k<K, V> entry) {
        int hash = entry.getHash();
        I(hash).reclaimKey(entry, hash);
    }

    void B(s<K, V> valueReference) {
        com.google.common.cache.k<K, V> entry = valueReference.getEntry();
        int hash = entry.getHash();
        I(hash).reclaimValue(entry.getKey(), hash, valueReference);
    }

    boolean C() {
        return i();
    }

    boolean D() {
        return E() || C();
    }

    boolean E() {
        return j() || G();
    }

    void F(K key) {
        int iQ = q(com.google.common.base.l.r(key));
        I(iQ).refresh(key, iQ, this.f7209z, false);
    }

    boolean G() {
        return this.f7203r > 0;
    }

    Segment<K, V> I(int hash) {
        return this.f7193c[(hash >>> this.f7192b) & this.f7191a];
    }

    boolean L() {
        return M() || C();
    }

    boolean M() {
        return i() || h();
    }

    boolean N() {
        return this.f7197g != Strength.STRONG;
    }

    boolean O() {
        return this.f7198i != Strength.STRONG;
    }

    boolean P() {
        return Q() || E();
    }

    boolean Q() {
        return j();
    }

    public void b() {
        for (Segment<K, V> segment : this.f7193c) {
            segment.cleanUp();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V> segment : this.f7193c) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        if (key == null) {
            return false;
        }
        int iQ = q(key);
        return I(iQ).containsKey(key, iQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z11 = false;
        if (obj == null) {
            return false;
        }
        long jA = this.f7206w.a();
        Segment<K, V>[] segmentArr = this.f7193c;
        long j11 = -1;
        int i11 = 0;
        while (i11 < 3) {
            int length = segmentArr.length;
            long j12 = 0;
            for (?? r12 = z11; r12 < length; r12++) {
                Segment<K, V> segment = segmentArr[r12];
                int i12 = segment.count;
                AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = segment.table;
                for (?? r15 = z11; r15 < atomicReferenceArray.length(); r15++) {
                    com.google.common.cache.k<K, V> next = atomicReferenceArray.get(r15);
                    while (next != null) {
                        Segment<K, V>[] segmentArr2 = segmentArr;
                        V liveValue = segment.getLiveValue(next, jA);
                        long j13 = jA;
                        if (liveValue != null && this.f7196f.equivalent(obj, liveValue)) {
                            return true;
                        }
                        next = next.getNext();
                        segmentArr = segmentArr2;
                        jA = j13;
                    }
                }
                j12 += (long) segment.modCount;
                jA = jA;
                z11 = false;
            }
            long j14 = jA;
            Segment<K, V>[] segmentArr3 = segmentArr;
            if (j12 == j11) {
                return false;
            }
            i11++;
            j11 = j12;
            segmentArr = segmentArr3;
            jA = j14;
            z11 = false;
        }
        return z11;
    }

    Segment<K, V> e(int initialCapacity, long maxSegmentWeight, com.google.common.cache.b statsCounter) {
        return new Segment<>(this, initialCapacity, maxSegmentWeight, statsCounter);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.H;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.H = gVar;
        return gVar;
    }

    boolean f() {
        return this.f7200o != CacheBuilder.OneWeigher.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        if (key == null) {
            return null;
        }
        int iQ = q(key);
        return I(iQ).get(key, iQ);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V getOrDefault(Object key, V defaultValue) {
        V v11 = get(key);
        return v11 != null ? v11 : defaultValue;
    }

    boolean h() {
        return this.f7199k >= 0;
    }

    boolean i() {
        return this.f7201p > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V>[] segmentArr = this.f7193c;
        long j11 = 0;
        for (Segment<K, V> segment : segmentArr) {
            if (segment.count != 0) {
                return false;
            }
            j11 += (long) segment.modCount;
        }
        if (j11 == 0) {
            return true;
        }
        for (Segment<K, V> segment2 : segmentArr) {
            if (segment2.count != 0) {
                return false;
            }
            j11 -= (long) segment2.modCount;
        }
        return j11 == 0;
    }

    boolean j() {
        return this.f7202q > 0;
    }

    V k(K key, CacheLoader<? super K, V> loader) throws ExecutionException {
        int iQ = q(com.google.common.base.l.r(key));
        return I(iQ).get(key, iQ, loader);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.A;
        if (set != null) {
            return set;
        }
        j jVar = new j();
        this.A = jVar;
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    ImmutableMap<K, V> l(Iterable<? extends K> keys) throws ExecutionException {
        LinkedHashMap linkedHashMapR = Maps.r();
        LinkedHashSet linkedHashSetG = Sets.g();
        int i11 = 0;
        int i12 = 0;
        for (K k11 : keys) {
            Object obj = get(k11);
            if (!linkedHashMapR.containsKey(k11)) {
                linkedHashMapR.put(k11, obj);
                if (obj == null) {
                    i12++;
                    linkedHashSetG.add(k11);
                } else {
                    i11++;
                }
            }
        }
        try {
            if (!linkedHashSetG.isEmpty()) {
                try {
                    Map mapT = t(Collections.unmodifiableSet(linkedHashSetG), this.f7209z);
                    for (Object obj2 : linkedHashSetG) {
                        Object obj3 = mapT.get(obj2);
                        if (obj3 == null) {
                            throw new CacheLoader.InvalidCacheLoadException("loadAll failed to return a value for " + obj2);
                        }
                        linkedHashMapR.put(obj2, obj3);
                    }
                } catch (CacheLoader.UnsupportedLoadingOperationException unused) {
                    for (Object obj4 : linkedHashSetG) {
                        i12--;
                        linkedHashMapR.put(obj4, k(obj4, this.f7209z));
                    }
                }
            }
            return ImmutableMap.copyOf((Map) linkedHashMapR);
        } finally {
            this.f7208y.e(i11);
            this.f7208y.h(i12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    ImmutableMap<K, V> m(Iterable<?> keys) {
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        int i11 = 0;
        int i12 = 0;
        for (Object obj : keys) {
            V v11 = get(obj);
            if (v11 == null) {
                i12++;
            } else {
                bVarBuilder.g(obj, v11);
                i11++;
            }
        }
        this.f7208y.e(i11);
        this.f7208y.h(i12);
        return bVarBuilder.c();
    }

    public V n(Object key) {
        int iQ = q(com.google.common.base.l.r(key));
        V v11 = I(iQ).get(key, iQ);
        if (v11 == null) {
            this.f7208y.h(1);
        } else {
            this.f7208y.e(1);
        }
        return v11;
    }

    V o(com.google.common.cache.k<K, V> entry, long now) {
        V v11;
        if (entry.getKey() == null || (v11 = entry.getValueReference().get()) == null || s(entry, now)) {
            return null;
        }
        return v11;
    }

    V p(K key) throws ExecutionException {
        return k(key, this.f7209z);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        com.google.common.base.l.r(key);
        com.google.common.base.l.r(value);
        int iQ = q(key);
        return I(iQ).put(key, iQ, value, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m11) {
        for (Map.Entry<? extends K, ? extends V> entry : m11.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K key, V value) {
        com.google.common.base.l.r(key);
        com.google.common.base.l.r(value);
        int iQ = q(key);
        return I(iQ).put(key, iQ, value, true);
    }

    int q(Object key) {
        return H(this.f7195e.hash(key));
    }

    void r(Iterable<?> keys) {
        Iterator<?> it = keys.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        if (key == null) {
            return null;
        }
        int iQ = q(key);
        return I(iQ).remove(key, iQ);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K key, V oldValue, V newValue) {
        com.google.common.base.l.r(key);
        com.google.common.base.l.r(newValue);
        if (oldValue == null) {
            return false;
        }
        int iQ = q(key);
        return I(iQ).replace(key, iQ, oldValue, newValue);
    }

    boolean s(com.google.common.cache.k<K, V> entry, long now) {
        com.google.common.base.l.r(entry);
        if (!i() || now - entry.getAccessTime() < this.f7201p) {
            return j() && now - entry.getWriteTime() >= this.f7202q;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.k(u());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.util.Map<K, V> t(java.util.Set<? extends K> r7, com.google.common.cache.CacheLoader<? super K, V> r8) throws java.lang.Throwable {
        /*
            r6 = this;
            com.google.common.base.l.r(r8)
            com.google.common.base.l.r(r7)
            com.google.common.base.o r0 = com.google.common.base.o.c()
            r1 = 1
            r2 = 0
            java.util.Map r7 = r8.b(r7)     // Catch: java.lang.Throwable -> L8e java.lang.Error -> L91 java.lang.Exception -> L98 java.lang.RuntimeException -> L9f java.lang.InterruptedException -> La6 com.google.common.cache.CacheLoader.UnsupportedLoadingOperationException -> Lb4
            if (r7 == 0) goto L6c
            r0.h()
            java.util.Set r3 = r7.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L1d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            if (r5 == 0) goto L3a
            if (r4 != 0) goto L36
            goto L3a
        L36:
            r6.put(r5, r4)
            goto L1d
        L3a:
            r2 = r1
            goto L1d
        L3c:
            if (r2 != 0) goto L4a
            com.google.common.cache.b r8 = r6.f7208y
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.e(r1)
            r8.g(r0)
            return r7
        L4a:
            com.google.common.cache.b r7 = r6.f7208y
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.e(r1)
            r7.i(r0)
            com.google.common.cache.CacheLoader$InvalidCacheLoadException r7 = new com.google.common.cache.CacheLoader$InvalidCacheLoadException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r8 = " returned null keys or values from loadAll"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L6c:
            com.google.common.cache.b r7 = r6.f7208y
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.e(r1)
            r7.i(r0)
            com.google.common.cache.CacheLoader$InvalidCacheLoadException r7 = new com.google.common.cache.CacheLoader$InvalidCacheLoadException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r8 = " returned null map from loadAll"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L8e:
            r7 = move-exception
            r1 = r2
            goto Lb7
        L91:
            r7 = move-exception
            com.google.common.util.concurrent.ExecutionError r8 = new com.google.common.util.concurrent.ExecutionError     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            throw r8     // Catch: java.lang.Throwable -> L8e
        L98:
            r7 = move-exception
            java.util.concurrent.ExecutionException r8 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            throw r8     // Catch: java.lang.Throwable -> L8e
        L9f:
            r7 = move-exception
            com.google.common.util.concurrent.UncheckedExecutionException r8 = new com.google.common.util.concurrent.UncheckedExecutionException     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            throw r8     // Catch: java.lang.Throwable -> L8e
        La6:
            r7 = move-exception
            java.lang.Thread r8 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L8e
            r8.interrupt()     // Catch: java.lang.Throwable -> L8e
            java.util.concurrent.ExecutionException r8 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            throw r8     // Catch: java.lang.Throwable -> L8e
        Lb4:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> Lb6
        Lb6:
            r7 = move-exception
        Lb7:
            if (r1 != 0) goto Lc4
            com.google.common.cache.b r8 = r6.f7208y
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.e(r1)
            r8.i(r0)
        Lc4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.t(java.util.Set, com.google.common.cache.CacheLoader):java.util.Map");
    }

    long u() {
        long jMax = 0;
        for (Segment<K, V> segment : this.f7193c) {
            jMax += (long) Math.max(0, segment.count);
        }
        return jMax;
    }

    final Segment<K, V>[] v(int ssize) {
        return new Segment[ssize];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.B;
        if (collection != null) {
            return collection;
        }
        t tVar = new t();
        this.B = tVar;
        return tVar;
    }

    void z() {
        while (true) {
            RemovalNotification<K, V> removalNotificationPoll = this.f7204s.poll();
            if (removalNotificationPoll == null) {
                return;
            }
            try {
                this.f7205v.onRemoval(removalNotificationPoll);
            } catch (Throwable th2) {
                I.log(Level.WARNING, "Exception thrown by removal listener", th2);
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object key, Object value) {
        if (key == null || value == null) {
            return false;
        }
        int iQ = q(key);
        return I(iQ).remove(key, iQ, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K key, V value) {
        com.google.common.base.l.r(key);
        com.google.common.base.l.r(value);
        int iQ = q(key);
        return I(iQ).replace(key, iQ, value);
    }

    private enum NullEntry implements com.google.common.cache.k<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.k
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.k
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.k
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<Object, Object> getNext() {
            return null;
        }

        @Override // com.google.common.cache.k
        public s<Object, Object> getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.k
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.k
        public void setAccessTime(long time) {
        }

        @Override // com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k<Object, Object> next) {
        }

        @Override // com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k<Object, Object> next) {
        }

        @Override // com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k<Object, Object> previous) {
        }

        @Override // com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k<Object, Object> previous) {
        }

        @Override // com.google.common.cache.k
        public void setValueReference(s<Object, Object> valueReference) {
        }

        @Override // com.google.common.cache.k
        public void setWriteTime(long time) {
        }
    }

    static final class c0<K, V> extends AbstractQueue<com.google.common.cache.k<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.k<K, V> f7217a = new a(this);

        class b extends com.google.common.collect.g<com.google.common.cache.k<K, V>> {
            b(com.google.common.cache.k firstOrNull) {
                super(firstOrNull);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.k<K, V> a(com.google.common.cache.k<K, V> previous) {
                com.google.common.cache.k<K, V> nextInWriteQueue = previous.getNextInWriteQueue();
                if (nextInWriteQueue == c0.this.f7217a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        }

        c0() {
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(com.google.common.cache.k<K, V> entry) {
            LocalCache.d(entry.getPreviousInWriteQueue(), entry.getNextInWriteQueue());
            LocalCache.d(this.f7217a.getPreviousInWriteQueue(), entry);
            LocalCache.d(entry, this.f7217a);
            return true;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.k<K, V> peek() {
            com.google.common.cache.k<K, V> nextInWriteQueue = this.f7217a.getNextInWriteQueue();
            if (nextInWriteQueue == this.f7217a) {
                return null;
            }
            return nextInWriteQueue;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.k<K, V> poll() {
            com.google.common.cache.k<K, V> nextInWriteQueue = this.f7217a.getNextInWriteQueue();
            if (nextInWriteQueue == this.f7217a) {
                return null;
            }
            remove(nextInWriteQueue);
            return nextInWriteQueue;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.k<K, V> nextInWriteQueue = this.f7217a.getNextInWriteQueue();
            while (true) {
                com.google.common.cache.k<K, V> kVar = this.f7217a;
                if (nextInWriteQueue == kVar) {
                    kVar.setNextInWriteQueue(kVar);
                    com.google.common.cache.k<K, V> kVar2 = this.f7217a;
                    kVar2.setPreviousInWriteQueue(kVar2);
                    return;
                } else {
                    com.google.common.cache.k<K, V> nextInWriteQueue2 = nextInWriteQueue.getNextInWriteQueue();
                    LocalCache.y(nextInWriteQueue);
                    nextInWriteQueue = nextInWriteQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o11) {
            return ((com.google.common.cache.k) o11).getNextInWriteQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f7217a.getNextInWriteQueue() == this.f7217a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.k<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object o11) {
            com.google.common.cache.k kVar = (com.google.common.cache.k) o11;
            com.google.common.cache.k<K, V> previousInWriteQueue = kVar.getPreviousInWriteQueue();
            com.google.common.cache.k<K, V> nextInWriteQueue = kVar.getNextInWriteQueue();
            LocalCache.d(previousInWriteQueue, nextInWriteQueue);
            LocalCache.y(kVar);
            return nextInWriteQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i11 = 0;
            for (com.google.common.cache.k<K, V> nextInWriteQueue = this.f7217a.getNextInWriteQueue(); nextInWriteQueue != this.f7217a; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                i11++;
            }
            return i11;
        }

        class a extends d<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            com.google.common.cache.k<K, V> f7218a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            com.google.common.cache.k<K, V> f7219b = this;

            a(final c0 this$0) {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public com.google.common.cache.k<K, V> getNextInWriteQueue() {
                return this.f7218a;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public com.google.common.cache.k<K, V> getPreviousInWriteQueue() {
                return this.f7219b;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public long getWriteTime() {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setNextInWriteQueue(com.google.common.cache.k<K, V> next) {
                this.f7218a = next;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setPreviousInWriteQueue(com.google.common.cache.k<K, V> previous) {
                this.f7219b = previous;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setWriteTime(long time) {
            }
        }
    }

    static final class e<K, V> extends AbstractQueue<com.google.common.cache.k<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.k<K, V> f7224a = new a(this);

        class b extends com.google.common.collect.g<com.google.common.cache.k<K, V>> {
            b(com.google.common.cache.k firstOrNull) {
                super(firstOrNull);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.k<K, V> a(com.google.common.cache.k<K, V> previous) {
                com.google.common.cache.k<K, V> nextInAccessQueue = previous.getNextInAccessQueue();
                if (nextInAccessQueue == e.this.f7224a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        }

        e() {
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(com.google.common.cache.k<K, V> entry) {
            LocalCache.c(entry.getPreviousInAccessQueue(), entry.getNextInAccessQueue());
            LocalCache.c(this.f7224a.getPreviousInAccessQueue(), entry);
            LocalCache.c(entry, this.f7224a);
            return true;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.k<K, V> peek() {
            com.google.common.cache.k<K, V> nextInAccessQueue = this.f7224a.getNextInAccessQueue();
            if (nextInAccessQueue == this.f7224a) {
                return null;
            }
            return nextInAccessQueue;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.k<K, V> poll() {
            com.google.common.cache.k<K, V> nextInAccessQueue = this.f7224a.getNextInAccessQueue();
            if (nextInAccessQueue == this.f7224a) {
                return null;
            }
            remove(nextInAccessQueue);
            return nextInAccessQueue;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.k<K, V> nextInAccessQueue = this.f7224a.getNextInAccessQueue();
            while (true) {
                com.google.common.cache.k<K, V> kVar = this.f7224a;
                if (nextInAccessQueue == kVar) {
                    kVar.setNextInAccessQueue(kVar);
                    com.google.common.cache.k<K, V> kVar2 = this.f7224a;
                    kVar2.setPreviousInAccessQueue(kVar2);
                    return;
                } else {
                    com.google.common.cache.k<K, V> nextInAccessQueue2 = nextInAccessQueue.getNextInAccessQueue();
                    LocalCache.x(nextInAccessQueue);
                    nextInAccessQueue = nextInAccessQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object o11) {
            return ((com.google.common.cache.k) o11).getNextInAccessQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f7224a.getNextInAccessQueue() == this.f7224a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.k<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object o11) {
            com.google.common.cache.k kVar = (com.google.common.cache.k) o11;
            com.google.common.cache.k<K, V> previousInAccessQueue = kVar.getPreviousInAccessQueue();
            com.google.common.cache.k<K, V> nextInAccessQueue = kVar.getNextInAccessQueue();
            LocalCache.c(previousInAccessQueue, nextInAccessQueue);
            LocalCache.x(kVar);
            return nextInAccessQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i11 = 0;
            for (com.google.common.cache.k<K, V> nextInAccessQueue = this.f7224a.getNextInAccessQueue(); nextInAccessQueue != this.f7224a; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                i11++;
            }
            return i11;
        }

        class a extends d<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            com.google.common.cache.k<K, V> f7225a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            com.google.common.cache.k<K, V> f7226b = this;

            a(final e this$0) {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public long getAccessTime() {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public com.google.common.cache.k<K, V> getNextInAccessQueue() {
                return this.f7225a;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public com.google.common.cache.k<K, V> getPreviousInAccessQueue() {
                return this.f7226b;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setNextInAccessQueue(com.google.common.cache.k<K, V> next) {
                this.f7225a = next;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setPreviousInAccessQueue(com.google.common.cache.k<K, V> previous) {
                this.f7226b = previous;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setAccessTime(long time) {
            }
        }
    }

    class a implements s<Object, Object> {
        a() {
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int c() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object d() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k<Object, Object> getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void b(Object newValue) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<Object, Object> e(ReferenceQueue<Object> queue, Object value, com.google.common.cache.k<Object, Object> entry) {
            return this;
        }
    }

    static class l<K, V> extends SoftReference<V> implements s<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.k<K, V> f7241a;

        l(ReferenceQueue<V> queue, V referent, com.google.common.cache.k<K, V> entry) {
            super(referent, queue);
            this.f7241a = entry;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int c() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V d() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> queue, V value, com.google.common.cache.k<K, V> entry) {
            return new l(queue, value, entry);
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k<K, V> getEntry() {
            return this.f7241a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void b(V newValue) {
        }
    }

    static class p<K, V> implements s<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final V f7255a;

        p(V referent) {
            this.f7255a = referent;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int c() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V d() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public V get() {
            return this.f7255a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k<K, V> getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void b(V newValue) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> queue, V value, com.google.common.cache.k<K, V> entry) {
            return this;
        }
    }

    static class x<K, V> extends WeakReference<V> implements s<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.k<K, V> f7272a;

        x(ReferenceQueue<V> queue, V referent, com.google.common.cache.k<K, V> entry) {
            super(referent, queue);
            this.f7272a = entry;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return false;
        }

        public int c() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V d() {
            return get();
        }

        public s<K, V> e(ReferenceQueue<V> queue, V value, com.google.common.cache.k<K, V> entry) {
            return new x(queue, value, entry);
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k<K, V> getEntry() {
            return this.f7272a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void b(V newValue) {
        }
    }

    static class Segment<K, V> extends ReentrantLock {
        final Queue<com.google.common.cache.k<K, V>> accessQueue;
        volatile int count;
        final ReferenceQueue<K> keyReferenceQueue;
        final LocalCache<K, V> map;
        final long maxSegmentWeight;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        final Queue<com.google.common.cache.k<K, V>> recencyQueue;
        final com.google.common.cache.b statsCounter;
        volatile AtomicReferenceArray<com.google.common.cache.k<K, V>> table;
        int threshold;
        long totalWeight;
        final ReferenceQueue<V> valueReferenceQueue;
        final Queue<com.google.common.cache.k<K, V>> writeQueue;

        Segment(LocalCache<K, V> map, int initialCapacity, long maxSegmentWeight, com.google.common.cache.b statsCounter) {
            this.map = map;
            this.maxSegmentWeight = maxSegmentWeight;
            this.statsCounter = (com.google.common.cache.b) com.google.common.base.l.r(statsCounter);
            initTable(newEntryArray(initialCapacity));
            this.keyReferenceQueue = map.N() ? new ReferenceQueue<>() : null;
            this.valueReferenceQueue = map.O() ? new ReferenceQueue<>() : null;
            this.recencyQueue = map.M() ? new ConcurrentLinkedQueue<>() : LocalCache.g();
            this.writeQueue = map.Q() ? new c0<>() : LocalCache.g();
            this.accessQueue = map.M() ? new e<>() : LocalCache.g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ void b(Object obj, int i11, k kVar, com.google.common.util.concurrent.l lVar) {
            try {
                getAndRecordStats(obj, i11, kVar, lVar);
            } catch (Throwable th2) {
                LocalCache.I.log(Level.WARNING, "Exception thrown during refresh", th2);
                kVar.m(th2);
            }
        }

        void cleanUp() {
            runLockedCleanup(this.map.f7206w.a());
            runUnlockedCleanup();
        }

        void clear() {
            if (this.count != 0) {
                lock();
                try {
                    preWriteCleanup(this.map.f7206w.a());
                    AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
                    for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                        for (com.google.common.cache.k<K, V> next = atomicReferenceArray.get(i11); next != null; next = next.getNext()) {
                            if (next.getValueReference().isActive()) {
                                K key = next.getKey();
                                V v11 = next.getValueReference().get();
                                enqueueNotification(key, next.getHash(), v11, next.getValueReference().c(), (key == null || v11 == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                            }
                        }
                    }
                    for (int i12 = 0; i12 < atomicReferenceArray.length(); i12++) {
                        atomicReferenceArray.set(i12, null);
                    }
                    clearReferenceQueues();
                    this.writeQueue.clear();
                    this.accessQueue.clear();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                    postWriteCleanup();
                }
            }
        }

        void clearKeyReferenceQueue() {
            while (this.keyReferenceQueue.poll() != null) {
            }
        }

        void clearReferenceQueues() {
            if (this.map.N()) {
                clearKeyReferenceQueue();
            }
            if (this.map.O()) {
                clearValueReferenceQueue();
            }
        }

        void clearValueReferenceQueue() {
            while (this.valueReferenceQueue.poll() != null) {
            }
        }

        boolean containsKey(Object key, int hash) {
            try {
                if (this.count == 0) {
                    return false;
                }
                com.google.common.cache.k<K, V> liveEntry = getLiveEntry(key, hash, this.map.f7206w.a());
                if (liveEntry == null) {
                    return false;
                }
                return liveEntry.getValueReference().get() != null;
            } finally {
                postReadCleanup();
            }
        }

        boolean containsValue(Object value) {
            try {
                if (this.count != 0) {
                    long jA = this.map.f7206w.a();
                    AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        for (com.google.common.cache.k<K, V> next = atomicReferenceArray.get(i11); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next, jA);
                            if (liveValue != null && this.map.f7196f.equivalent(value, liveValue)) {
                                postReadCleanup();
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        com.google.common.cache.k<K, V> copyEntry(com.google.common.cache.k<K, V> original, com.google.common.cache.k<K, V> newNext) {
            K key = original.getKey();
            if (key == null) {
                return null;
            }
            s<K, V> valueReference = original.getValueReference();
            V v11 = valueReference.get();
            if (v11 == null && valueReference.isActive()) {
                return null;
            }
            com.google.common.cache.k<K, V> kVarCopyEntry = this.map.f7207x.copyEntry(this, original, newNext, key);
            kVarCopyEntry.setValueReference(valueReference.e(this.valueReferenceQueue, v11, kVarCopyEntry));
            return kVarCopyEntry;
        }

        void drainKeyReferenceQueue() {
            int i11 = 0;
            do {
                Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.A((com.google.common.cache.k) referencePoll);
                i11++;
            } while (i11 != 16);
        }

        void drainRecencyQueue() {
            while (true) {
                com.google.common.cache.k<K, V> kVarPoll = this.recencyQueue.poll();
                if (kVarPoll == null) {
                    return;
                }
                if (this.accessQueue.contains(kVarPoll)) {
                    this.accessQueue.add(kVarPoll);
                }
            }
        }

        void drainReferenceQueues() {
            if (this.map.N()) {
                drainKeyReferenceQueue();
            }
            if (this.map.O()) {
                drainValueReferenceQueue();
            }
        }

        void drainValueReferenceQueue() {
            int i11 = 0;
            do {
                Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.B((s) referencePoll);
                i11++;
            } while (i11 != 16);
        }

        void enqueueNotification(K key, int hash, V value, int weight, RemovalCause cause) {
            this.totalWeight -= (long) weight;
            if (cause.wasEvicted()) {
                this.statsCounter.f();
            }
            if (this.map.f7204s != LocalCache.M) {
                this.map.f7204s.offer(RemovalNotification.create(key, value, cause));
            }
        }

        void evictEntries(com.google.common.cache.k<K, V> newest) {
            if (this.map.h()) {
                drainRecencyQueue();
                if (newest.getValueReference().c() > this.maxSegmentWeight && !removeEntry(newest, newest.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
                while (this.totalWeight > this.maxSegmentWeight) {
                    com.google.common.cache.k<K, V> nextEvictable = getNextEvictable();
                    if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        void expand() {
            AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i11 = this.count;
            AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i12 = 0; i12 < length; i12++) {
                com.google.common.cache.k<K, V> next = atomicReferenceArray.get(i12);
                if (next != null) {
                    com.google.common.cache.k<K, V> next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        com.google.common.cache.k<K, V> kVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                kVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayNewEntryArray.set(hash, kVar);
                        while (next != kVar) {
                            int hash3 = next.getHash() & length2;
                            com.google.common.cache.k<K, V> kVarCopyEntry = copyEntry(next, atomicReferenceArrayNewEntryArray.get(hash3));
                            if (kVarCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, kVarCopyEntry);
                            } else {
                                removeCollectedEntry(next);
                                i11--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i11;
        }

        void expireEntries(long now) {
            com.google.common.cache.k<K, V> kVarPeek;
            com.google.common.cache.k<K, V> kVarPeek2;
            drainRecencyQueue();
            do {
                kVarPeek = this.writeQueue.peek();
                if (kVarPeek == null || !this.map.s(kVarPeek, now)) {
                    do {
                        kVarPeek2 = this.accessQueue.peek();
                        if (kVarPeek2 == null || !this.map.s(kVarPeek2, now)) {
                            return;
                        }
                    } while (removeEntry(kVarPeek2, kVarPeek2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (removeEntry(kVarPeek, kVarPeek.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        V get(K key, int hash, CacheLoader<? super K, V> loader) throws ExecutionException {
            com.google.common.cache.k<K, V> entry;
            com.google.common.base.l.r(key);
            com.google.common.base.l.r(loader);
            try {
                try {
                    if (this.count != 0 && (entry = getEntry(key, hash)) != null) {
                        long jA = this.map.f7206w.a();
                        V liveValue = getLiveValue(entry, jA);
                        if (liveValue != null) {
                            recordRead(entry, jA);
                            this.statsCounter.e(1);
                            return scheduleRefresh(entry, key, hash, liveValue, jA, loader);
                        }
                        s<K, V> valueReference = entry.getValueReference();
                        if (valueReference.a()) {
                            return waitForLoadingValue(entry, key, valueReference);
                        }
                    }
                    return lockedGetOrLoad(key, hash, loader);
                } catch (ExecutionException e11) {
                    Throwable cause = e11.getCause();
                    if (cause instanceof Error) {
                        throw new ExecutionError((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new UncheckedExecutionException(cause);
                    }
                    throw e11;
                }
            } finally {
                postReadCleanup();
            }
        }

        V getAndRecordStats(K k11, int i11, k<K, V> kVar, com.google.common.util.concurrent.l<V> lVar) throws Throwable {
            V v11;
            try {
                v11 = (V) com.google.common.util.concurrent.t.a(lVar);
                try {
                    if (v11 != null) {
                        this.statsCounter.g(kVar.g());
                        storeLoadedValue(k11, i11, kVar, v11);
                        return v11;
                    }
                    throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + k11 + ".");
                } catch (Throwable th2) {
                    th = th2;
                    if (v11 == null) {
                        this.statsCounter.i(kVar.g());
                        removeLoadingValue(k11, i11, kVar);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                v11 = null;
            }
        }

        com.google.common.cache.k<K, V> getEntry(Object key, int hash) {
            for (com.google.common.cache.k<K, V> first = getFirst(hash); first != null; first = first.getNext()) {
                if (first.getHash() == hash) {
                    K key2 = first.getKey();
                    if (key2 == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.f7195e.equivalent(key, key2)) {
                        return first;
                    }
                }
            }
            return null;
        }

        com.google.common.cache.k<K, V> getFirst(int hash) {
            return this.table.get(hash & (r0.length() - 1));
        }

        com.google.common.cache.k<K, V> getLiveEntry(Object key, int hash, long now) {
            com.google.common.cache.k<K, V> entry = getEntry(key, hash);
            if (entry == null) {
                return null;
            }
            if (!this.map.s(entry, now)) {
                return entry;
            }
            tryExpireEntries(now);
            return null;
        }

        V getLiveValue(com.google.common.cache.k<K, V> entry, long now) {
            if (entry.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v11 = entry.getValueReference().get();
            if (v11 == null) {
                tryDrainReferenceQueues();
                return null;
            }
            if (!this.map.s(entry, now)) {
                return v11;
            }
            tryExpireEntries(now);
            return null;
        }

        com.google.common.cache.k<K, V> getNextEvictable() {
            for (com.google.common.cache.k<K, V> kVar : this.accessQueue) {
                if (kVar.getValueReference().c() > 0) {
                    return kVar;
                }
            }
            throw new AssertionError();
        }

        void initTable(AtomicReferenceArray<com.google.common.cache.k<K, V>> newTable) {
            this.threshold = (newTable.length() * 3) / 4;
            if (!this.map.f()) {
                int i11 = this.threshold;
                if (i11 == this.maxSegmentWeight) {
                    this.threshold = i11 + 1;
                }
            }
            this.table = newTable;
        }

        k<K, V> insertLoadingValueReference(K k11, int i11, boolean z11) {
            lock();
            try {
                long jA = this.map.f7206w.a();
                preWriteCleanup(jA);
                AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                com.google.common.cache.k<K, V> kVar = (com.google.common.cache.k) atomicReferenceArray.get(length);
                for (com.google.common.cache.k next = kVar; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.f7195e.equivalent(k11, key)) {
                        s<K, V> valueReference = next.getValueReference();
                        if (!valueReference.a() && (!z11 || jA - next.getWriteTime() >= this.map.f7203r)) {
                            this.modCount++;
                            k<K, V> kVar2 = new k<>(valueReference);
                            next.setValueReference(kVar2);
                            return kVar2;
                        }
                        unlock();
                        postWriteCleanup();
                        return null;
                    }
                }
                this.modCount++;
                k<K, V> kVar3 = new k<>();
                com.google.common.cache.k<K, V> kVarNewEntry = newEntry(k11, i11, kVar);
                kVarNewEntry.setValueReference(kVar3);
                atomicReferenceArray.set(length, kVarNewEntry);
                return kVar3;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        com.google.common.util.concurrent.l<V> loadAsync(final K key, final int hash, final k<K, V> loadingValueReference, CacheLoader<? super K, V> loader) {
            final com.google.common.util.concurrent.l<V> lVarK = loadingValueReference.k(key, loader);
            lVarK.addListener(new Runnable() { // from class: com.google.common.cache.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7297a.b(key, hash, loadingValueReference, lVarK);
                }
            }, com.google.common.util.concurrent.o.a());
            return lVarK;
        }

        V loadSync(K key, int hash, k<K, V> loadingValueReference, CacheLoader<? super K, V> loader) throws ExecutionException {
            return getAndRecordStats(key, hash, loadingValueReference, loadingValueReference.k(key, loader));
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
        
            if (r1 == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a2, code lost:
        
            r15 = new com.google.common.cache.LocalCache.k<>();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
        
            if (r14 != null) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
        
            r14 = newEntry(r18, r19, r13);
            r14.setValueReference(r15);
            r11.set(r12, r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b4, code lost:
        
            r14.setValueReference(r15);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00bd, code lost:
        
            if (r1 == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
        
            monitor-enter(r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
        
            r0 = loadSync(r18, r19, r15, r20);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
        
            monitor-exit(r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00d0, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
        
            r17.statsCounter.h(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d6, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00db, code lost:
        
            return waitForLoadingValue(r14, r18, r2);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        V lockedGetOrLoad(K r18, int r19, com.google.common.cache.CacheLoader<? super K, V> r20) throws java.util.concurrent.ExecutionException {
            /*
                Method dump skipped, instruction units count: 228
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.lockedGetOrLoad(java.lang.Object, int, com.google.common.cache.CacheLoader):java.lang.Object");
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
        com.google.common.cache.k<K, V> newEntry(K key, int hash, com.google.common.cache.k<K, V> next) {
            return this.map.f7207x.newEntry(this, com.google.common.base.l.r(key), hash, next);
        }

        AtomicReferenceArray<com.google.common.cache.k<K, V>> newEntryArray(int size) {
            return new AtomicReferenceArray<>(size);
        }

        void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                cleanUp();
            }
        }

        void postWriteCleanup() {
            runUnlockedCleanup();
        }

        void preWriteCleanup(long now) {
            runLockedCleanup(now);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x008f, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        V put(K r15, int r16, V r17, boolean r18) {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.put(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
        }

        boolean reclaimKey(com.google.common.cache.k<K, V> entry, int hash) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & hash;
                com.google.common.cache.k<K, V> kVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.k<K, V> next = kVar; next != null; next = next.getNext()) {
                    if (next == entry) {
                        this.modCount++;
                        com.google.common.cache.k<K, V> kVarRemoveValueFromChain = removeValueFromChain(kVar, next, next.getKey(), hash, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, kVarRemoveValueFromChain);
                        this.count = i11;
                        return true;
                    }
                }
                unlock();
                postWriteCleanup();
                return false;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        boolean reclaimValue(K key, int hash, s<K, V> valueReference) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & hash;
                com.google.common.cache.k<K, V> kVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.k<K, V> next = kVar; next != null; next = next.getNext()) {
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null && this.map.f7195e.equivalent(key, key2)) {
                        if (next.getValueReference() != valueReference) {
                            unlock();
                            if (!isHeldByCurrentThread()) {
                                postWriteCleanup();
                            }
                            return false;
                        }
                        this.modCount++;
                        com.google.common.cache.k<K, V> kVarRemoveValueFromChain = removeValueFromChain(kVar, next, key2, hash, valueReference.get(), valueReference, RemovalCause.COLLECTED);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, kVarRemoveValueFromChain);
                        this.count = i11;
                        return true;
                    }
                }
                unlock();
                if (!isHeldByCurrentThread()) {
                    postWriteCleanup();
                }
                return false;
            } finally {
                unlock();
                if (!isHeldByCurrentThread()) {
                    postWriteCleanup();
                }
            }
        }

        void recordLockedRead(com.google.common.cache.k<K, V> entry, long now) {
            if (this.map.C()) {
                entry.setAccessTime(now);
            }
            this.accessQueue.add(entry);
        }

        void recordRead(com.google.common.cache.k<K, V> entry, long now) {
            if (this.map.C()) {
                entry.setAccessTime(now);
            }
            this.recencyQueue.add(entry);
        }

        void recordWrite(com.google.common.cache.k<K, V> entry, int weight, long now) {
            drainRecencyQueue();
            this.totalWeight += (long) weight;
            if (this.map.C()) {
                entry.setAccessTime(now);
            }
            if (this.map.E()) {
                entry.setWriteTime(now);
            }
            this.accessQueue.add(entry);
            this.writeQueue.add(entry);
        }

        V refresh(K k11, int i11, CacheLoader<? super K, V> cacheLoader, boolean z11) {
            k<K, V> kVarInsertLoadingValueReference = insertLoadingValueReference(k11, i11, z11);
            if (kVarInsertLoadingValueReference == null) {
                return null;
            }
            com.google.common.util.concurrent.l<V> lVarLoadAsync = loadAsync(k11, i11, kVarInsertLoadingValueReference, cacheLoader);
            if (lVarLoadAsync.isDone()) {
                try {
                    return (V) com.google.common.util.concurrent.t.a(lVarLoadAsync);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r9 = r5.getValueReference();
            r12 = r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r12 == null) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r2 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            r10 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            if (r9.isActive() == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
        
            r2 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        
            r11.modCount++;
            r13 = removeValueFromChain(r4, r5, r6, r13, r12, r9, r10);
            r2 = r11.count - 1;
            r0.set(r1, r13);
            r11.count = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
        
            return r12;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        V remove(java.lang.Object r12, int r13) {
            /*
                r11 = this;
                r11.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r11.map     // Catch: java.lang.Throwable -> L78
                com.google.common.base.s r0 = r0.f7206w     // Catch: java.lang.Throwable -> L78
                long r0 = r0.a()     // Catch: java.lang.Throwable -> L78
                r11.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L78
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.k<K, V>> r0 = r11.table     // Catch: java.lang.Throwable -> L78
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L78
                int r1 = r1 + (-1)
                r1 = r1 & r13
                java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L78
                r4 = r2
                com.google.common.cache.k r4 = (com.google.common.cache.k) r4     // Catch: java.lang.Throwable -> L78
                r5 = r4
            L1f:
                r2 = 0
                if (r5 == 0) goto L6c
                java.lang.Object r6 = r5.getKey()     // Catch: java.lang.Throwable -> L78
                int r3 = r5.getHash()     // Catch: java.lang.Throwable -> L78
                if (r3 != r13) goto L73
                if (r6 == 0) goto L73
                com.google.common.cache.LocalCache<K, V> r3 = r11.map     // Catch: java.lang.Throwable -> L78
                com.google.common.base.Equivalence<java.lang.Object> r3 = r3.f7195e     // Catch: java.lang.Throwable -> L78
                boolean r3 = r3.equivalent(r12, r6)     // Catch: java.lang.Throwable -> L78
                if (r3 == 0) goto L73
                com.google.common.cache.LocalCache$s r9 = r5.getValueReference()     // Catch: java.lang.Throwable -> L78
                java.lang.Object r12 = r9.get()     // Catch: java.lang.Throwable -> L78
                if (r12 == 0) goto L46
                com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L78
            L44:
                r10 = r2
                goto L4f
            L46:
                boolean r3 = r9.isActive()     // Catch: java.lang.Throwable -> L78
                if (r3 == 0) goto L6c
                com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L78
                goto L44
            L4f:
                int r2 = r11.modCount     // Catch: java.lang.Throwable -> L78
                int r2 = r2 + 1
                r11.modCount = r2     // Catch: java.lang.Throwable -> L78
                r3 = r11
                r7 = r13
                r8 = r12
                com.google.common.cache.k r13 = r3.removeValueFromChain(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L78
                int r2 = r11.count     // Catch: java.lang.Throwable -> L78
                int r2 = r2 + (-1)
                r0.set(r1, r13)     // Catch: java.lang.Throwable -> L78
                r11.count = r2     // Catch: java.lang.Throwable -> L78
                r11.unlock()
                r11.postWriteCleanup()
                return r12
            L6c:
                r11.unlock()
                r11.postWriteCleanup()
                return r2
            L73:
                com.google.common.cache.k r5 = r5.getNext()     // Catch: java.lang.Throwable -> L78
                goto L1f
            L78:
                r12 = move-exception
                r11.unlock()
                r11.postWriteCleanup()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int):java.lang.Object");
        }

        void removeCollectedEntry(com.google.common.cache.k<K, V> entry) {
            enqueueNotification(entry.getKey(), entry.getHash(), entry.getValueReference().get(), entry.getValueReference().c(), RemovalCause.COLLECTED);
            this.writeQueue.remove(entry);
            this.accessQueue.remove(entry);
        }

        boolean removeEntry(com.google.common.cache.k<K, V> entry, int hash, RemovalCause cause) {
            AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & hash;
            com.google.common.cache.k<K, V> kVar = atomicReferenceArray.get(length);
            for (com.google.common.cache.k<K, V> next = kVar; next != null; next = next.getNext()) {
                if (next == entry) {
                    this.modCount++;
                    com.google.common.cache.k<K, V> kVarRemoveValueFromChain = removeValueFromChain(kVar, next, next.getKey(), hash, next.getValueReference().get(), next.getValueReference(), cause);
                    int i11 = this.count - 1;
                    atomicReferenceArray.set(length, kVarRemoveValueFromChain);
                    this.count = i11;
                    return true;
                }
            }
            return false;
        }

        com.google.common.cache.k<K, V> removeEntryFromChain(com.google.common.cache.k<K, V> first, com.google.common.cache.k<K, V> entry) {
            int i11 = this.count;
            com.google.common.cache.k<K, V> next = entry.getNext();
            while (first != entry) {
                com.google.common.cache.k<K, V> kVarCopyEntry = copyEntry(first, next);
                if (kVarCopyEntry != null) {
                    next = kVarCopyEntry;
                } else {
                    removeCollectedEntry(first);
                    i11--;
                }
                first = first.getNext();
            }
            this.count = i11;
            return next;
        }

        boolean removeLoadingValue(K key, int hash, k<K, V> valueReference) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & hash;
                com.google.common.cache.k<K, V> kVar = atomicReferenceArray.get(length);
                com.google.common.cache.k<K, V> next = kVar;
                while (true) {
                    if (next == null) {
                        break;
                    }
                    K key2 = next.getKey();
                    if (next.getHash() != hash || key2 == null || !this.map.f7195e.equivalent(key, key2)) {
                        next = next.getNext();
                    } else if (next.getValueReference() == valueReference) {
                        if (valueReference.isActive()) {
                            next.setValueReference(valueReference.i());
                        } else {
                            atomicReferenceArray.set(length, removeEntryFromChain(kVar, next));
                        }
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        com.google.common.cache.k<K, V> removeValueFromChain(com.google.common.cache.k<K, V> first, com.google.common.cache.k<K, V> entry, K key, int hash, V value, s<K, V> valueReference, RemovalCause cause) {
            enqueueNotification(key, hash, value, valueReference.c(), cause);
            this.writeQueue.remove(entry);
            this.accessQueue.remove(entry);
            if (!valueReference.a()) {
                return removeEntryFromChain(first, entry);
            }
            valueReference.b(null);
            return first;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean replace(K r18, int r19, V r20, V r21) {
            /*
                r17 = this;
                r9 = r17
                r0 = r19
                r17.lock()
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> Lb5
                com.google.common.base.s r1 = r1.f7206w     // Catch: java.lang.Throwable -> Lb5
                long r7 = r1.a()     // Catch: java.lang.Throwable -> Lb5
                r9.preWriteCleanup(r7)     // Catch: java.lang.Throwable -> Lb5
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.k<K, V>> r10 = r9.table     // Catch: java.lang.Throwable -> Lb5
                int r1 = r10.length()     // Catch: java.lang.Throwable -> Lb5
                r11 = 1
                int r1 = r1 - r11
                r12 = r0 & r1
                java.lang.Object r1 = r10.get(r12)     // Catch: java.lang.Throwable -> Lb5
                r2 = r1
                com.google.common.cache.k r2 = (com.google.common.cache.k) r2     // Catch: java.lang.Throwable -> Lb5
                r13 = r2
            L24:
                r14 = 0
                if (r13 == 0) goto L69
                java.lang.Object r4 = r13.getKey()     // Catch: java.lang.Throwable -> Lb5
                int r1 = r13.getHash()     // Catch: java.lang.Throwable -> Lb5
                if (r1 != r0) goto Lab
                if (r4 == 0) goto Lab
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> Lb5
                com.google.common.base.Equivalence<java.lang.Object> r1 = r1.f7195e     // Catch: java.lang.Throwable -> Lb5
                r15 = r18
                boolean r1 = r1.equivalent(r15, r4)     // Catch: java.lang.Throwable -> Lb5
                if (r1 == 0) goto Lad
                com.google.common.cache.LocalCache$s r16 = r13.getValueReference()     // Catch: java.lang.Throwable -> Lb5
                java.lang.Object r6 = r16.get()     // Catch: java.lang.Throwable -> Lb5
                if (r6 != 0) goto L70
                boolean r1 = r16.isActive()     // Catch: java.lang.Throwable -> Lb5
                if (r1 == 0) goto L69
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> Lb5
                int r1 = r1 + r11
                r9.modCount = r1     // Catch: java.lang.Throwable -> Lb5
                com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> Lb5
                r1 = r17
                r3 = r13
                r5 = r19
                r7 = r16
                com.google.common.cache.k r0 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lb5
                int r1 = r9.count     // Catch: java.lang.Throwable -> Lb5
                int r1 = r1 - r11
                r10.set(r12, r0)     // Catch: java.lang.Throwable -> Lb5
                r9.count = r1     // Catch: java.lang.Throwable -> Lb5
            L69:
                r17.unlock()
                r17.postWriteCleanup()
                return r14
            L70:
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> Lb5
                com.google.common.base.Equivalence<java.lang.Object> r1 = r1.f7196f     // Catch: java.lang.Throwable -> Lb5
                r3 = r20
                boolean r1 = r1.equivalent(r3, r6)     // Catch: java.lang.Throwable -> Lb5
                if (r1 == 0) goto La7
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> Lb5
                int r1 = r1 + r11
                r9.modCount = r1     // Catch: java.lang.Throwable -> Lb5
                int r5 = r16.c()     // Catch: java.lang.Throwable -> Lb5
                com.google.common.cache.RemovalCause r10 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> Lb5
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r6
                r6 = r10
                r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lb5
                r1 = r17
                r2 = r13
                r3 = r18
                r4 = r21
                r5 = r7
                r1.setValue(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lb5
                r9.evictEntries(r13)     // Catch: java.lang.Throwable -> Lb5
                r17.unlock()
                r17.postWriteCleanup()
                return r11
            La7:
                r9.recordLockedRead(r13, r7)     // Catch: java.lang.Throwable -> Lb5
                goto L69
            Lab:
                r15 = r18
            Lad:
                r3 = r20
                com.google.common.cache.k r13 = r13.getNext()     // Catch: java.lang.Throwable -> Lb5
                goto L24
            Lb5:
                r0 = move-exception
                r17.unlock()
                r17.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
        }

        void runLockedCleanup(long now) {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                    expireEntries(now);
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        void runUnlockedCleanup() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.map.z();
        }

        V scheduleRefresh(com.google.common.cache.k<K, V> entry, K key, int hash, V oldValue, long now, CacheLoader<? super K, V> loader) {
            V vRefresh;
            return (!this.map.G() || now - entry.getWriteTime() <= this.map.f7203r || entry.getValueReference().a() || (vRefresh = refresh(key, hash, loader, true)) == null) ? oldValue : vRefresh;
        }

        void setValue(com.google.common.cache.k<K, V> entry, K key, V value, long now) {
            s<K, V> valueReference = entry.getValueReference();
            int iWeigh = this.map.f7200o.weigh(key, value);
            com.google.common.base.l.x(iWeigh >= 0, "Weights must be non-negative");
            entry.setValueReference(this.map.f7198i.referenceValue(this, entry, value, iWeigh));
            recordWrite(entry, iWeigh, now);
            valueReference.b(value);
        }

        boolean storeLoadedValue(K key, int hash, k<K, V> oldValueReference, V newValue) {
            lock();
            try {
                long jA = this.map.f7206w.a();
                preWriteCleanup(jA);
                int i11 = this.count + 1;
                if (i11 > this.threshold) {
                    expand();
                    i11 = this.count + 1;
                }
                int i12 = i11;
                AtomicReferenceArray<com.google.common.cache.k<K, V>> atomicReferenceArray = this.table;
                int length = hash & (atomicReferenceArray.length() - 1);
                com.google.common.cache.k<K, V> kVar = atomicReferenceArray.get(length);
                com.google.common.cache.k<K, V> next = kVar;
                while (true) {
                    if (next == null) {
                        this.modCount++;
                        com.google.common.cache.k<K, V> kVarNewEntry = newEntry(key, hash, kVar);
                        setValue(kVarNewEntry, key, newValue, jA);
                        atomicReferenceArray.set(length, kVarNewEntry);
                        this.count = i12;
                        evictEntries(kVarNewEntry);
                        break;
                    }
                    K key2 = next.getKey();
                    if (next.getHash() == hash && key2 != null && this.map.f7195e.equivalent(key, key2)) {
                        s<K, V> valueReference = next.getValueReference();
                        V v11 = valueReference.get();
                        if (oldValueReference != valueReference && (v11 != null || valueReference == LocalCache.L)) {
                            enqueueNotification(key, hash, newValue, 0, RemovalCause.REPLACED);
                            unlock();
                            postWriteCleanup();
                            return false;
                        }
                        this.modCount++;
                        if (oldValueReference.isActive()) {
                            enqueueNotification(key, hash, v11, oldValueReference.c(), v11 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i12--;
                        }
                        setValue(next, key, newValue, jA);
                        this.count = i12;
                        evictEntries(next);
                    } else {
                        next = next.getNext();
                    }
                }
                return true;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        void tryExpireEntries(long now) {
            if (tryLock()) {
                try {
                    expireEntries(now);
                } finally {
                    unlock();
                }
            }
        }

        V waitForLoadingValue(com.google.common.cache.k<K, V> e11, K key, s<K, V> valueReference) throws ExecutionException {
            if (!valueReference.a()) {
                throw new AssertionError();
            }
            com.google.common.base.l.A(!Thread.holdsLock(e11), "Recursive load of: %s", key);
            try {
                V vD = valueReference.d();
                if (vD != null) {
                    recordRead(e11, this.map.f7206w.a());
                    return vD;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + key + ".");
            } finally {
                this.statsCounter.h(1);
            }
        }

        V get(Object key, int hash) {
            try {
                if (this.count != 0) {
                    long jA = this.map.f7206w.a();
                    com.google.common.cache.k<K, V> liveEntry = getLiveEntry(key, hash, jA);
                    if (liveEntry == null) {
                        return null;
                    }
                    V v11 = liveEntry.getValueReference().get();
                    if (v11 != null) {
                        recordRead(liveEntry, jA);
                        return scheduleRefresh(liveEntry, liveEntry.getKey(), hash, v11, jA, this.map.f7209z);
                    }
                    tryDrainReferenceQueues();
                }
                return null;
            } finally {
                postReadCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r10 = r6.getValueReference();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
        
            if (r12.map.f7196f.equivalent(r15, r9) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (r9 != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
        
            if (r10.isActive() == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
        
            r13 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
        
            r12.modCount++;
            r14 = removeValueFromChain(r5, r6, r7, r14, r9, r10, r13);
            r15 = r12.count - 1;
            r0.set(r1, r14);
            r12.count = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        
            if (r13 != com.google.common.cache.RemovalCause.EXPLICIT) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        
            return r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean remove(java.lang.Object r13, int r14, java.lang.Object r15) {
            /*
                r12 = this;
                r12.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r12.map     // Catch: java.lang.Throwable -> L84
                com.google.common.base.s r0 = r0.f7206w     // Catch: java.lang.Throwable -> L84
                long r0 = r0.a()     // Catch: java.lang.Throwable -> L84
                r12.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L84
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.k<K, V>> r0 = r12.table     // Catch: java.lang.Throwable -> L84
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L84
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r14
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L84
                r5 = r3
                com.google.common.cache.k r5 = (com.google.common.cache.k) r5     // Catch: java.lang.Throwable -> L84
                r6 = r5
            L1f:
                r3 = 0
                if (r6 == 0) goto L78
                java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L84
                int r4 = r6.getHash()     // Catch: java.lang.Throwable -> L84
                if (r4 != r14) goto L7f
                if (r7 == 0) goto L7f
                com.google.common.cache.LocalCache<K, V> r4 = r12.map     // Catch: java.lang.Throwable -> L84
                com.google.common.base.Equivalence<java.lang.Object> r4 = r4.f7195e     // Catch: java.lang.Throwable -> L84
                boolean r4 = r4.equivalent(r13, r7)     // Catch: java.lang.Throwable -> L84
                if (r4 == 0) goto L7f
                com.google.common.cache.LocalCache$s r10 = r6.getValueReference()     // Catch: java.lang.Throwable -> L84
                java.lang.Object r9 = r10.get()     // Catch: java.lang.Throwable -> L84
                com.google.common.cache.LocalCache<K, V> r13 = r12.map     // Catch: java.lang.Throwable -> L84
                com.google.common.base.Equivalence<java.lang.Object> r13 = r13.f7196f     // Catch: java.lang.Throwable -> L84
                boolean r13 = r13.equivalent(r15, r9)     // Catch: java.lang.Throwable -> L84
                if (r13 == 0) goto L4d
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L84
                goto L57
            L4d:
                if (r9 != 0) goto L78
                boolean r13 = r10.isActive()     // Catch: java.lang.Throwable -> L84
                if (r13 == 0) goto L78
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L84
            L57:
                int r15 = r12.modCount     // Catch: java.lang.Throwable -> L84
                int r15 = r15 + r2
                r12.modCount = r15     // Catch: java.lang.Throwable -> L84
                r4 = r12
                r8 = r14
                r11 = r13
                com.google.common.cache.k r14 = r4.removeValueFromChain(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L84
                int r15 = r12.count     // Catch: java.lang.Throwable -> L84
                int r15 = r15 - r2
                r0.set(r1, r14)     // Catch: java.lang.Throwable -> L84
                r12.count = r15     // Catch: java.lang.Throwable -> L84
                com.google.common.cache.RemovalCause r14 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L84
                if (r13 != r14) goto L70
                goto L71
            L70:
                r2 = r3
            L71:
                r12.unlock()
                r12.postWriteCleanup()
                return r2
            L78:
                r12.unlock()
                r12.postWriteCleanup()
                return r3
            L7f:
                com.google.common.cache.k r6 = r6.getNext()     // Catch: java.lang.Throwable -> L84
                goto L1f
            L84:
                r13 = move-exception
                r12.unlock()
                r12.postWriteCleanup()
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        V replace(K r18, int r19, V r20) {
            /*
                r17 = this;
                r9 = r17
                r0 = r19
                r17.lock()
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> La7
                com.google.common.base.s r1 = r1.f7206w     // Catch: java.lang.Throwable -> La7
                long r7 = r1.a()     // Catch: java.lang.Throwable -> La7
                r9.preWriteCleanup(r7)     // Catch: java.lang.Throwable -> La7
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.k<K, V>> r10 = r9.table     // Catch: java.lang.Throwable -> La7
                int r1 = r10.length()     // Catch: java.lang.Throwable -> La7
                int r1 = r1 + (-1)
                r11 = r0 & r1
                java.lang.Object r1 = r10.get(r11)     // Catch: java.lang.Throwable -> La7
                r2 = r1
                com.google.common.cache.k r2 = (com.google.common.cache.k) r2     // Catch: java.lang.Throwable -> La7
                r12 = r2
            L24:
                r13 = 0
                if (r12 == 0) goto L6c
                java.lang.Object r4 = r12.getKey()     // Catch: java.lang.Throwable -> La7
                int r1 = r12.getHash()     // Catch: java.lang.Throwable -> La7
                if (r1 != r0) goto L9f
                if (r4 == 0) goto L9f
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> La7
                com.google.common.base.Equivalence<java.lang.Object> r1 = r1.f7195e     // Catch: java.lang.Throwable -> La7
                r14 = r18
                boolean r1 = r1.equivalent(r14, r4)     // Catch: java.lang.Throwable -> La7
                if (r1 == 0) goto La1
                com.google.common.cache.LocalCache$s r15 = r12.getValueReference()     // Catch: java.lang.Throwable -> La7
                java.lang.Object r16 = r15.get()     // Catch: java.lang.Throwable -> La7
                if (r16 != 0) goto L73
                boolean r1 = r15.isActive()     // Catch: java.lang.Throwable -> La7
                if (r1 == 0) goto L6c
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> La7
                int r1 = r1 + 1
                r9.modCount = r1     // Catch: java.lang.Throwable -> La7
                com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> La7
                r1 = r17
                r3 = r12
                r5 = r19
                r6 = r16
                r7 = r15
                com.google.common.cache.k r0 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> La7
                int r1 = r9.count     // Catch: java.lang.Throwable -> La7
                int r1 = r1 + (-1)
                r10.set(r11, r0)     // Catch: java.lang.Throwable -> La7
                r9.count = r1     // Catch: java.lang.Throwable -> La7
            L6c:
                r17.unlock()
                r17.postWriteCleanup()
                return r13
            L73:
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> La7
                int r1 = r1 + 1
                r9.modCount = r1     // Catch: java.lang.Throwable -> La7
                int r5 = r15.c()     // Catch: java.lang.Throwable -> La7
                com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> La7
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r16
                r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> La7
                r1 = r17
                r2 = r12
                r3 = r18
                r4 = r20
                r5 = r7
                r1.setValue(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> La7
                r9.evictEntries(r12)     // Catch: java.lang.Throwable -> La7
                r17.unlock()
                r17.postWriteCleanup()
                return r16
            L9f:
                r14 = r18
            La1:
                com.google.common.cache.k r12 = r12.getNext()     // Catch: java.lang.Throwable -> La7
                goto L24
            La7:
                r0 = move-exception
                r17.unlock()
                r17.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object):java.lang.Object");
        }
    }
}
