package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzam<K, V> extends zzu<K, V> implements Serializable {

    @NullableDecl
    private final K zza;

    @NullableDecl
    private final V zzb;

    zzam(@NullableDecl K k11, @NullableDecl V v11) {
        this.zza = k11;
        this.zzb = v11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzu, java.util.Map.Entry
    @NullableDecl
    public final K getKey() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzu, java.util.Map.Entry
    @NullableDecl
    public final V getValue() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzu, java.util.Map.Entry
    public final V setValue(V v11) {
        throw new UnsupportedOperationException();
    }
}
