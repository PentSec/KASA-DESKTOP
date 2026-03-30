package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzao<E> extends zzj<E> {
    private final zzap<E> zza;

    zzao(zzap<E> zzapVar, int i11) {
        super(zzapVar.size(), i11);
        this.zza = zzapVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzj
    protected final E zza(int i11) {
        return this.zza.get(i11);
    }
}
