package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhs extends zzhr {
    private zzhs() {
        super();
    }

    private static <E> zzhe<E> zzc(Object obj, long j11) {
        return (zzhe) zzju.zzp(obj, j11);
    }

    @Override // com.google.android.gms.internal.vision.zzhr
    final <L> List<L> zza(Object obj, long j11) {
        zzhe zzheVarZzc = zzc(obj, j11);
        if (zzheVarZzc.zzdp()) {
            return zzheVarZzc;
        }
        int size = zzheVarZzc.size();
        zzhe zzheVarZzah = zzheVarZzc.zzah(size == 0 ? 10 : size << 1);
        zzju.zza(obj, j11, zzheVarZzah);
        return zzheVarZzah;
    }

    @Override // com.google.android.gms.internal.vision.zzhr
    final void zzb(Object obj, long j11) {
        zzc(obj, j11).zzdq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.vision.zzhe, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.gms.internal.vision.zzhr
    final <E> void zza(Object obj, Object obj2, long j11) {
        zzhe zzheVarZzc = zzc(obj, j11);
        ?? Zzc = zzc(obj2, j11);
        int size = zzheVarZzc.size();
        int size2 = Zzc.size();
        ?? r02 = zzheVarZzc;
        r02 = zzheVarZzc;
        if (size > 0 && size2 > 0) {
            boolean zZzdp = zzheVarZzc.zzdp();
            ?? Zzah = zzheVarZzc;
            if (!zZzdp) {
                Zzah = zzheVarZzc.zzah(size2 + size);
            }
            Zzah.addAll(Zzc);
            r02 = Zzah;
        }
        if (size > 0) {
            Zzc = r02;
        }
        zzju.zza(obj, j11, (Object) Zzc);
    }
}
