package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzi<K, V> extends zzl<K, V> implements zzat<K, V> {
    protected zzi(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzl
    final Collection<V> zza(K k11, Collection<V> collection) {
        return zza(k11, (List) collection, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzl
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public abstract List<V> zzb();

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzl, com.google.android.gms.internal.mlkit_vision_barcode.zzbb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public List<V> zzb(@NullableDecl K k11) {
        return (List) super.zzb(k11);
    }
}
