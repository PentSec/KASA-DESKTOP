package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzg<E> extends zzf<E> {
    private final zzh<E> zza;

    zzg(zzh<E> zzhVar, int i11) {
        super(zzhVar.size(), i11);
        this.zza = zzhVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzf
    protected final E zza(int i11) {
        return this.zza.get(i11);
    }
}
