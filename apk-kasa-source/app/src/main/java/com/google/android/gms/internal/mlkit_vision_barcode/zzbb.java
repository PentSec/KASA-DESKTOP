package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface zzbb<K, V> {
    boolean zza(@NullableDecl K k11, @NullableDecl V v11);

    Collection<V> zzb(@NullableDecl K k11);

    Map<K, Collection<V>> zzg();

    Set<K> zzh();
}
