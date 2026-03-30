package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes2.dex */
final class zzdb extends zzcy {
    private zzdb() {
        super();
    }

    private static <E> zzcn<E> zzc(Object obj, long j11) {
        return (zzcn) zzfd.zzo(obj, j11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzcy
    final void zza(Object obj, long j11) {
        zzc(obj, j11).zzv();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.clearcut.zzcn, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.gms.internal.clearcut.zzcy
    final <E> void zza(Object obj, Object obj2, long j11) {
        zzcn zzcnVarZzc = zzc(obj, j11);
        ?? Zzc = zzc(obj2, j11);
        int size = zzcnVarZzc.size();
        int size2 = Zzc.size();
        ?? r02 = zzcnVarZzc;
        r02 = zzcnVarZzc;
        if (size > 0 && size2 > 0) {
            boolean zZzu = zzcnVarZzc.zzu();
            ?? Zzi = zzcnVarZzc;
            if (!zZzu) {
                Zzi = zzcnVarZzc.zzi(size2 + size);
            }
            Zzi.addAll(Zzc);
            r02 = Zzi;
        }
        if (size > 0) {
            Zzc = r02;
        }
        zzfd.zza(obj, j11, (Object) Zzc);
    }
}
