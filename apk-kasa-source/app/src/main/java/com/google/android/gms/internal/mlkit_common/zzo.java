package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzo<E> extends zzk<E> {
    private final zzl<E> zza;

    zzo(zzl<E> zzlVar, int i11) {
        super(zzlVar.size(), i11);
        this.zza = zzlVar;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzk
    protected final E zza(int i11) {
        return this.zza.get(i11);
    }
}
