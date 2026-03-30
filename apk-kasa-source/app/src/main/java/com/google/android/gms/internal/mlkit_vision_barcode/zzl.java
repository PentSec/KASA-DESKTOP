package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzl<K, V> extends zzx<K, V> implements Serializable {
    private transient Map<K, Collection<V>> zza;
    private transient int zzb;

    protected zzl(Map<K, Collection<V>> map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzx, com.google.android.gms.internal.mlkit_vision_barcode.zzbb
    public boolean zza(@NullableDecl K k11, @NullableDecl V v11) {
        Collection<V> collection = this.zza.get(k11);
        if (collection != null) {
            if (!collection.add(v11)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection<V> collectionZzb = zzb();
        if (!collectionZzb.add(v11)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        this.zza.put(k11, collectionZzb);
        return true;
    }

    abstract Collection<V> zzb();

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbb
    public Collection<V> zzb(@NullableDecl K k11) {
        Collection<V> collectionZzb = this.zza.get(k11);
        if (collectionZzb == null) {
            collectionZzb = zzb();
        }
        return zza((Object) k11, (Collection) collectionZzb);
    }

    public void zzc() {
        Iterator<Collection<V>> it = this.zza.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzx
    final Set<K> zzd() {
        return new zzp(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzx
    final Map<K, Collection<V>> zze() {
        return new zzk(this, this.zza);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> zzb(Collection<E> collection) {
        if (collection instanceof List) {
            return ((List) collection).listIterator();
        }
        return collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzc(Object obj) {
        Collection collection = (Collection) zzas.zzc(this.zza, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.zzb -= size;
        }
    }

    static /* synthetic */ int zzb(zzl zzlVar) {
        int i11 = zzlVar.zzb;
        zzlVar.zzb = i11 - 1;
        return i11;
    }

    static /* synthetic */ int zzb(zzl zzlVar, int i11) {
        int i12 = zzlVar.zzb - i11;
        zzlVar.zzb = i12;
        return i12;
    }

    static /* synthetic */ int zzc(zzl zzlVar) {
        int i11 = zzlVar.zzb;
        zzlVar.zzb = i11 + 1;
        return i11;
    }

    Collection<V> zza(@NullableDecl K k11, Collection<V> collection) {
        return new zzq(this, k11, collection, null);
    }

    final List<V> zza(@NullableDecl K k11, List<V> list, @NullableDecl zzq zzqVar) {
        if (list instanceof RandomAccess) {
            return new zzr(this, k11, list, zzqVar);
        }
        return new zzs(this, k11, list, zzqVar);
    }

    static /* synthetic */ int zza(zzl zzlVar, int i11) {
        int i12 = zzlVar.zzb + i11;
        zzlVar.zzb = i12;
        return i12;
    }
}
