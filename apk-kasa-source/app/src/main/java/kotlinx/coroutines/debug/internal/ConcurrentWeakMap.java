package kotlinx.coroutines.debug.internal;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import eg0.g;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.debug.internal.ConcurrentWeakMap;
import yf0.p;

/* JADX INFO: compiled from: ConcurrentWeakMap.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010'\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0003\u0012\u001a\u0016B\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\b\u0010\t\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0007R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR&\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001b¨\u0006\""}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/collections/e;", "Lpf0/j;", "g", "()V", "key", "value", "h", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "remove", "clear", "Ljava/lang/ref/ReferenceQueue;", "a", "Ljava/lang/ref/ReferenceQueue;", "weakRefQueue", "", "c", "()I", "size", "", "b", "()Ljava/util/Set;", "keys", "", "entries", "", "<init>", "(Z)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class ConcurrentWeakMap<K, V> extends kotlin.collections.e<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f81319b = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size");
    private volatile /* synthetic */ int _size;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ReferenceQueue<K> weakRefQueue;
    volatile /* synthetic */ Object core;

    /* JADX INFO: compiled from: ConcurrentWeakMap.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00018\u00012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00120\u0000R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00020\u0018\"\u0004\b\u0002\u0010\u00152\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001c¨\u0006\""}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$a;", "", "", "hash", "c", "(I)I", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "h", "(I)V", "key", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "Lkotlinx/coroutines/debug/internal/e;", "weakKey0", "e", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlinx/coroutines/debug/internal/e;)Ljava/lang/Object;", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "g", "()Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$a;", ExifInterface.LONGITUDE_EAST, "Lkotlin/Function2;", "factory", "", "d", "(Lyf0/p;)Ljava/util/Iterator;", "a", "I", "allocated", "shift", "threshold", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;I)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private final class a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f81321g = AtomicIntegerFieldUpdater.newUpdater(a.class, "load");

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int allocated;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int shift;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int threshold;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ AtomicReferenceArray f81325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ AtomicReferenceArray f81326e;
        private volatile /* synthetic */ int load = 0;

        /* JADX INFO: renamed from: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConcurrentWeakMap.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B!\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\t\u0010\u0006\u001a\u00020\u0005H\u0096\u0002J\u0010\u0010\u0007\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0016R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0016\u0010\u0013\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00028\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$a$a;", ExifInterface.LONGITUDE_EAST, "", "Lpf0/j;", "a", "", "hasNext", "next", "()Ljava/lang/Object;", "", "b", "Lkotlin/Function2;", "Lyf0/p;", "factory", "", "I", FirebaseAnalytics.Param.INDEX, "c", "Ljava/lang/Object;", "key", "d", "value", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$a;Lyf0/p;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
        private final class C0589a<E> implements Iterator<E>, zf0.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final p<K, V, E> factory;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private int index = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private K key;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
            private V value;

            /* JADX WARN: Multi-variable type inference failed */
            public C0589a(p<? super K, ? super V, ? extends E> pVar) {
                this.factory = pVar;
                a();
            }

            private final void a() {
                while (true) {
                    int i11 = this.index + 1;
                    this.index = i11;
                    if (i11 >= ((a) a.this).allocated) {
                        return;
                    }
                    e eVar = (e) a.this.f81325d.get(this.index);
                    K k11 = eVar == null ? null : (K) eVar.get();
                    if (k11 != null) {
                        this.key = k11;
                        Object obj = (V) a.this.f81326e.get(this.index);
                        if (obj instanceof f) {
                            obj = (V) ((f) obj).ref;
                        }
                        if (obj != null) {
                            this.value = (V) obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void remove() {
                kotlinx.coroutines.debug.internal.a.e();
                throw new KotlinNothingValueException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < ((a) a.this).allocated;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.Iterator
            public E next() {
                if (this.index >= ((a) a.this).allocated) {
                    throw new NoSuchElementException();
                }
                p<K, V, E> pVar = this.factory;
                K k11 = this.key;
                if (k11 == false) {
                    j.y("key");
                    k11 = (K) pf0.j.f86523a;
                }
                V v11 = this.value;
                if (v11 == false) {
                    j.y("value");
                    v11 = (V) pf0.j.f86523a;
                }
                E e11 = (E) pVar.mo6invoke(k11, v11);
                a();
                return e11;
            }
        }

        public a(int i11) {
            this.allocated = i11;
            this.shift = Integer.numberOfLeadingZeros(i11) + 1;
            this.threshold = (i11 * 2) / 3;
            this.f81325d = new AtomicReferenceArray(i11);
            this.f81326e = new AtomicReferenceArray(i11);
        }

        private final int c(int hash) {
            return (hash * (-1640531527)) >>> this.shift;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object f(a aVar, Object obj, Object obj2, e eVar, int i11, Object obj3) {
            if ((i11 & 4) != 0) {
                eVar = null;
            }
            return aVar.e(obj, obj2, eVar);
        }

        private final void h(int index) {
            Object obj;
            do {
                obj = this.f81326e.get(index);
                if (obj == null || (obj instanceof f)) {
                    return;
                }
            } while (!io.netty.util.a.a(this.f81326e, index, obj, null));
            ConcurrentWeakMap.this.g();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final V b(K key) {
            int iC = c(key.hashCode());
            while (true) {
                e eVar = (e) this.f81325d.get(iC);
                if (eVar == null) {
                    return null;
                }
                T t11 = eVar.get();
                if (j.c(key, t11)) {
                    V v11 = (V) this.f81326e.get(iC);
                    return v11 instanceof f ? (V) ((f) v11).ref : v11;
                }
                if (t11 == 0) {
                    h(iC);
                }
                if (iC == 0) {
                    iC = this.allocated;
                }
                iC--;
            }
        }

        public final <E> Iterator<E> d(p<? super K, ? super V, ? extends E> factory) {
            return new C0589a(factory);
        }

        public final Object e(K key, V value, e<K> weakKey0) {
            int i11;
            Object obj;
            int iC = c(key.hashCode());
            boolean z11 = false;
            while (true) {
                e eVar = (e) this.f81325d.get(iC);
                if (eVar != null) {
                    T t11 = eVar.get();
                    if (!j.c(key, t11)) {
                        if (t11 == 0) {
                            h(iC);
                        }
                        if (iC == 0) {
                            iC = this.allocated;
                        }
                        iC--;
                    } else if (z11) {
                        f81321g.decrementAndGet(this);
                    }
                } else {
                    if (value == null) {
                        return null;
                    }
                    if (!z11) {
                        do {
                            i11 = this.load;
                            if (i11 >= this.threshold) {
                                return kotlinx.coroutines.debug.internal.a.f81337a;
                            }
                        } while (!f81321g.compareAndSet(this, i11, i11 + 1));
                        z11 = true;
                    }
                    if (weakKey0 == null) {
                        weakKey0 = new e<>(key, ((ConcurrentWeakMap) ConcurrentWeakMap.this).weakRefQueue);
                    }
                    if (io.netty.util.a.a(this.f81325d, iC, null, weakKey0)) {
                        break;
                    }
                }
            }
            do {
                obj = this.f81326e.get(iC);
                if (obj instanceof f) {
                    return kotlinx.coroutines.debug.internal.a.f81337a;
                }
            } while (!io.netty.util.a.a(this.f81326e, iC, obj, value));
            return obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ConcurrentWeakMap<K, V>.a g() {
            int i11;
            Object obj;
            while (true) {
                ConcurrentWeakMap<K, V>.a aVar = (ConcurrentWeakMap<K, V>.a) ConcurrentWeakMap.this.new a(Integer.highestOneBit(g.b(ConcurrentWeakMap.this.size(), 4)) * 4);
                int i12 = this.allocated;
                while (i11 < i12) {
                    int i13 = i11 + 1;
                    e eVar = (e) this.f81325d.get(i11);
                    Object obj2 = eVar == null ? null : eVar.get();
                    if (eVar != null && obj2 == null) {
                        h(i11);
                    }
                    while (true) {
                        obj = this.f81326e.get(i11);
                        if (obj instanceof f) {
                            obj = ((f) obj).ref;
                            break;
                        }
                        if (io.netty.util.a.a(this.f81326e, i11, obj, kotlinx.coroutines.debug.internal.a.d(obj))) {
                            break;
                        }
                    }
                    i11 = (obj2 == null || obj == null || aVar.e(obj2, obj, eVar) != kotlinx.coroutines.debug.internal.a.f81337a) ? i13 : 0;
                }
                return aVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ConcurrentWeakMap.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u000e\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B\u0017\u0012\u0006\u0010\u000b\u001a\u00028\u0002\u0012\u0006\u0010\u000e\u001a\u00028\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0005\u001a\u00028\u00032\u0006\u0010\u0004\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00028\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$b;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "key", "b", "getValue", "value", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    static final class b<K, V> implements Map.Entry<K, V>, zf0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final K key;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final V value;

        public b(K k11, V v11) {
            this.key = k11;
            this.value = v11;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public V setValue(V newValue) {
            kotlinx.coroutines.debug.internal.a.e();
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: ConcurrentWeakMap.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B!\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u0096\u0002R&\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$c;", ExifInterface.LONGITUDE_EAST, "Lkotlin/collections/f;", "element", "", "add", "(Ljava/lang/Object;)Z", "", "iterator", "Lkotlin/Function2;", "a", "Lyf0/p;", "factory", "", "getSize", "()I", "size", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;Lyf0/p;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private final class c<E> extends kotlin.collections.f<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final p<K, V, E> factory;

        /* JADX WARN: Multi-variable type inference failed */
        public c(p<? super K, ? super V, ? extends E> pVar) {
            this.factory = pVar;
        }

        @Override // kotlin.collections.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(E element) {
            kotlinx.coroutines.debug.internal.a.e();
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.collections.f
        public int getSize() {
            return ConcurrentWeakMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return ((a) ConcurrentWeakMap.this.core).d(this.factory);
        }
    }

    public ConcurrentWeakMap() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        f81319b.decrementAndGet(this);
    }

    private final synchronized V h(K key, V value) {
        V v11;
        a aVarG = (a) this.core;
        while (true) {
            v11 = (V) a.f(aVarG, key, value, null, 4, null);
            if (v11 == kotlinx.coroutines.debug.internal.a.f81337a) {
                aVarG = aVarG.g();
                this.core = aVarG;
            }
        }
        return v11;
    }

    @Override // kotlin.collections.e
    public Set<Map.Entry<K, V>> a() {
        return new c(new p<K, V, Map.Entry<K, V>>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$entries$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public final Map.Entry<K, V> mo6invoke(K k11, V v11) {
                return new ConcurrentWeakMap.b(k11, v11);
            }
        });
    }

    @Override // kotlin.collections.e
    public Set<K> b() {
        return new c(new p<K, V, K>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$keys$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public final K mo6invoke(K k11, V v11) {
                return k11;
            }
        });
    }

    @Override // kotlin.collections.e
    /* JADX INFO: renamed from: c, reason: from getter */
    public int get_size() {
        return this._size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        if (key == null) {
            return null;
        }
        return (V) ((a) this.core).b(key);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        V vH = (V) a.f((a) this.core, key, value, null, 4, null);
        if (vH == kotlinx.coroutines.debug.internal.a.f81337a) {
            vH = h(key, value);
        }
        if (vH == null) {
            f81319b.incrementAndGet(this);
        }
        return vH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        if (key == 0) {
            return null;
        }
        V vH = (V) a.f((a) this.core, key, null, null, 4, null);
        if (vH == kotlinx.coroutines.debug.internal.a.f81337a) {
            vH = h(key, null);
        }
        if (vH != null) {
            f81319b.decrementAndGet(this);
        }
        return vH;
    }

    public /* synthetic */ ConcurrentWeakMap(boolean z11, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? false : z11);
    }

    public ConcurrentWeakMap(boolean z11) {
        this._size = 0;
        this.core = new a(16);
        this.weakRefQueue = z11 ? new ReferenceQueue<>() : null;
    }
}
