package com.google.android.gms.internal.vision;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdl<K, V> implements Serializable, Map<K, V> {
    private static final Map.Entry<?, ?>[] zzmb = new Map.Entry[0];
    private transient zzdo<Map.Entry<K, V>> zzmc;
    private transient zzdo<K> zzmd;
    private transient zzdh<V> zzme;

    zzdl() {
    }

    public static <K, V> zzdl<K, V> zza(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        zzdf.zza(k11, v11);
        zzdf.zza(k12, v12);
        zzdf.zza(k13, v13);
        zzdf.zza(k14, v14);
        return zzdq.zza(4, new Object[]{k11, v11, k12, v12, k13, v13, k14, v14});
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        return ((zzdh) values()).contains(obj);
    }

    @Override // java.util.Map
    public /* synthetic */ Set entrySet() {
        zzdo<Map.Entry<K, V>> zzdoVar = this.zzmc;
        if (zzdoVar != null) {
            return zzdoVar;
        }
        zzdo<Map.Entry<K, V>> zzdoVarZzcf = zzcf();
        this.zzmc = zzdoVarZzcf;
        return zzdoVarZzcf;
    }

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract V get(@NullableDecl Object obj);

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v11) {
        V v12 = get(obj);
        return v12 != null ? v12 : v11;
    }

    @Override // java.util.Map
    public int hashCode() {
        return zzdt.zza((zzdo) entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public /* synthetic */ Set keySet() {
        zzdo<K> zzdoVar = this.zzmd;
        if (zzdoVar != null) {
            return zzdoVar;
        }
        zzdo<K> zzdoVarZzcg = zzcg();
        this.zzmd = zzdoVarZzcg;
        return zzdoVarZzcg;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k11, V v11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        int size = size();
        if (size < 0) {
            StringBuilder sb2 = new StringBuilder("size".length() + 40);
            sb2.append("size");
            sb2.append(" cannot be negative but was: ");
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder((int) Math.min(((long) size) << 3, 1073741824L));
        sb3.append('{');
        boolean z11 = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z11) {
                sb3.append(", ");
            }
            sb3.append(entry.getKey());
            sb3.append('=');
            sb3.append(entry.getValue());
            z11 = false;
        }
        sb3.append('}');
        return sb3.toString();
    }

    @Override // java.util.Map
    public /* synthetic */ Collection values() {
        zzdh<V> zzdhVar = this.zzme;
        if (zzdhVar != null) {
            return zzdhVar;
        }
        zzdh<V> zzdhVarZzch = zzch();
        this.zzme = zzdhVarZzch;
        return zzdhVarZzch;
    }

    abstract zzdo<Map.Entry<K, V>> zzcf();

    abstract zzdo<K> zzcg();

    abstract zzdh<V> zzch();
}
