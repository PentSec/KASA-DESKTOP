package androidx.core.util;

import android.util.LruCache;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import pf0.j;
import yf0.l;
import yf0.p;
import yf0.r;

/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0092\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u001a\b\u0006\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00052\u0016\b\u0006\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00072(\b\u0006\u0010\f\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\u000b0\tH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "maxSize", "Lkotlin/Function2;", "sizeOf", "Lkotlin/Function1;", "create", "Lkotlin/Function4;", "", "Lpf0/j;", "onEntryRemoved", "Landroid/util/LruCache;", "lruCache", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class LruCacheKt {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$4, reason: invalid class name */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\f\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/util/LruCacheKt$lruCache$4", "Landroid/util/LruCache;", "key", "value", "", "sizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "create", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "evicted", "oldValue", "newValue", "Lpf0/j;", "entryRemoved", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass4<K, V> extends LruCache<K, V> {
        final /* synthetic */ l<K, V> $create;
        final /* synthetic */ r<Boolean, K, V, V, j> $onEntryRemoved;
        final /* synthetic */ p<K, V, Integer> $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(int i11, p<? super K, ? super V, Integer> pVar, l<? super K, ? extends V> lVar, r<? super Boolean, ? super K, ? super V, ? super V, j> rVar) {
            super(i11);
            this.$sizeOf = pVar;
            this.$create = lVar;
            this.$onEntryRemoved = rVar;
        }

        @Override // android.util.LruCache
        protected V create(K key) {
            kotlin.jvm.internal.j.h(key, "key");
            return this.$create.invoke(key);
        }

        @Override // android.util.LruCache
        protected void entryRemoved(boolean evicted, K key, V oldValue, V newValue) {
            kotlin.jvm.internal.j.h(key, "key");
            kotlin.jvm.internal.j.h(oldValue, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(evicted), key, oldValue, newValue);
        }

        @Override // android.util.LruCache
        protected int sizeOf(K key, V value) {
            kotlin.jvm.internal.j.h(key, "key");
            kotlin.jvm.internal.j.h(value, "value");
            return this.$sizeOf.mo6invoke(key, value).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i11, p<? super K, ? super V, Integer> sizeOf, l<? super K, ? extends V> create, r<? super Boolean, ? super K, ? super V, ? super V, j> onEntryRemoved) {
        kotlin.jvm.internal.j.h(sizeOf, "sizeOf");
        kotlin.jvm.internal.j.h(create, "create");
        kotlin.jvm.internal.j.h(onEntryRemoved, "onEntryRemoved");
        return new AnonymousClass4(i11, sizeOf, create, onEntryRemoved);
    }

    public static /* synthetic */ LruCache lruCache$default(int i11, p sizeOf, l create, r onEntryRemoved, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            sizeOf = new p() { // from class: androidx.core.util.LruCacheKt.lruCache.1
                @Override // yf0.p
                /* JADX INFO: renamed from: invoke */
                public final Integer mo6invoke(Object obj2, Object obj3) {
                    kotlin.jvm.internal.j.h(obj2, "<anonymous parameter 0>");
                    kotlin.jvm.internal.j.h(obj3, "<anonymous parameter 1>");
                    return 1;
                }
            };
        }
        if ((i12 & 4) != 0) {
            create = new l() { // from class: androidx.core.util.LruCacheKt.lruCache.2
                @Override // yf0.l
                public final Object invoke(Object it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    return null;
                }
            };
        }
        if ((i12 & 8) != 0) {
            onEntryRemoved = new r() { // from class: androidx.core.util.LruCacheKt.lruCache.3
                public final void invoke(boolean z11, Object obj2, Object obj3, Object obj4) {
                    kotlin.jvm.internal.j.h(obj2, "<anonymous parameter 1>");
                    kotlin.jvm.internal.j.h(obj3, "<anonymous parameter 2>");
                }

                @Override // yf0.r
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke(((Boolean) obj2).booleanValue(), obj3, obj4, obj5);
                    return j.f86523a;
                }
            };
        }
        kotlin.jvm.internal.j.h(sizeOf, "sizeOf");
        kotlin.jvm.internal.j.h(create, "create");
        kotlin.jvm.internal.j.h(onEntryRemoved, "onEntryRemoved");
        return new AnonymousClass4(i11, sizeOf, create, onEntryRemoved);
    }
}
