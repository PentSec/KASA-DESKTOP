package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzx<K, V> implements zzbb<K, V> {

    @NullableDecl
    private transient Set<K> zza;

    @NullableDecl
    private transient Map<K, Collection<V>> zzb;

    zzx() {
    }

    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbb) {
            return zzg().equals(((zzbb) obj).zzg());
        }
        return false;
    }

    public int hashCode() {
        return zzg().hashCode();
    }

    public String toString() {
        return zzg().toString();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbb
    public boolean zza(@NullableDecl K k11, @NullableDecl V v11) {
        return zzb(k11).add(v11);
    }

    abstract Set<K> zzd();

    abstract Map<K, Collection<V>> zze();

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbb
    public Map<K, Collection<V>> zzg() {
        Map<K, Collection<V>> map = this.zzb;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapZze = zze();
        this.zzb = mapZze;
        return mapZze;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbb
    public Set<K> zzh() {
        Set<K> set = this.zza;
        if (set != null) {
            return set;
        }
        Set<K> setZzd = zzd();
        this.zza = setZzd;
        return setZzd;
    }
}
