package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkp extends zzkq {
    /* synthetic */ zzkp(zzkn zzknVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzkq
    final void zza(Object obj, long j11) {
        ((zzke) zzml.zzf(obj, j11)).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.android.gms.internal.measurement.zzke, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.google.android.gms.internal.measurement.zzkq
    final <E> void zzb(Object obj, Object obj2, long j11) {
        zzke zzkeVar = (zzke) zzml.zzf(obj, j11);
        ?? r62 = (zzke) zzml.zzf(obj2, j11);
        int size = zzkeVar.size();
        int size2 = r62.size();
        ?? r02 = zzkeVar;
        r02 = zzkeVar;
        if (size > 0 && size2 > 0) {
            boolean zZzc = zzkeVar.zzc();
            ?? Zzd = zzkeVar;
            if (!zZzc) {
                Zzd = zzkeVar.zzd(size2 + size);
            }
            Zzd.addAll(r62);
            r02 = Zzd;
        }
        if (size > 0) {
            r62 = r02;
        }
        zzml.zzs(obj, j11, r62);
    }

    private zzkp() {
        super(null);
    }
}
