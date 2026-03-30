package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfw extends zzfr {
    private zzfw() {
        super();
    }

    private static <E> zzfi<E> zzb(Object obj, long j11) {
        return (zzfi) zzhw.zzf(obj, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzfr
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
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.mlkit_common.zzfi, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.gms.internal.mlkit_common.zzfr
    final <E> void zza(Object obj, Object obj2, long j11) {
        zzfi zzfiVarZzb = zzb(obj, j11);
        ?? Zzb = zzb(obj2, j11);
        int size = zzfiVarZzb.size();
        int size2 = Zzb.size();
        ?? r02 = zzfiVarZzb;
        r02 = zzfiVarZzb;
        if (size > 0 && size2 > 0) {
            boolean zZza = zzfiVarZzb.zza();
            ?? Zzb2 = zzfiVarZzb;
            if (!zZza) {
                Zzb2 = zzfiVarZzb.zzb(size2 + size);
            }
            Zzb2.addAll(Zzb);
            r02 = Zzb2;
        }
        if (size > 0) {
            Zzb = r02;
        }
        zzhw.zza(obj, j11, (Object) Zzb);
    }
}
