package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgz extends zzgu {
    private zzgz() {
        super();
    }

    private static <E> zzgl<E> zzb(Object obj, long j11) {
        return (zzgl) zziz.zzf(obj, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgu
    final void zza(Object obj, long j11) {
        zzb(obj, j11).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.mlkit_vision_barcode.zzgl, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgu
    final <E> void zza(Object obj, Object obj2, long j11) {
        zzgl zzglVarZzb = zzb(obj, j11);
        ?? Zzb = zzb(obj2, j11);
        int size = zzglVarZzb.size();
        int size2 = Zzb.size();
        ?? r02 = zzglVarZzb;
        r02 = zzglVarZzb;
        if (size > 0 && size2 > 0) {
            boolean zZza = zzglVarZzb.zza();
            ?? Zza = zzglVarZzb;
            if (!zZza) {
                Zza = zzglVarZzb.zza(size2 + size);
            }
            Zza.addAll(Zzb);
            r02 = Zza;
        }
        if (size > 0) {
            Zzb = r02;
        }
        zziz.zza(obj, j11, (Object) Zzb);
    }
}
