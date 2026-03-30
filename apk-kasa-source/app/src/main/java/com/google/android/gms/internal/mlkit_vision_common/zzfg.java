package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfg extends zzff {
    private zzfg() {
        super();
    }

    private static <E> zzes<E> zzb(Object obj, long j11) {
        return (zzes) zzhg.zzf(obj, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzff
    final void zza(Object obj, long j11) {
        zzb(obj, j11).b_();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.mlkit_vision_common.zzes, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.gms.internal.mlkit_vision_common.zzff
    final <E> void zza(Object obj, Object obj2, long j11) {
        zzes zzesVarZzb = zzb(obj, j11);
        ?? Zzb = zzb(obj2, j11);
        int size = zzesVarZzb.size();
        int size2 = Zzb.size();
        ?? r02 = zzesVarZzb;
        r02 = zzesVarZzb;
        if (size > 0 && size2 > 0) {
            boolean zZza = zzesVarZzb.zza();
            ?? Zzb2 = zzesVarZzb;
            if (!zZza) {
                Zzb2 = zzesVarZzb.zzb(size2 + size);
            }
            Zzb2.addAll(Zzb);
            r02 = Zzb2;
        }
        if (size > 0) {
            Zzb = r02;
        }
        zzhg.zza(obj, j11, (Object) Zzb);
    }
}
