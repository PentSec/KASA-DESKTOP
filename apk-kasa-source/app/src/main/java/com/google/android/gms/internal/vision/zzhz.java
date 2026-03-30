package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhz<K, V> {
    static <K, V> void zza(zzgf zzgfVar, zzhy<K, V> zzhyVar, K k11, V v11) throws IOException {
        zzgn.zza(zzgfVar, zzhyVar.zzzb, 1, k11);
        zzgn.zza(zzgfVar, zzhyVar.zzzd, 2, v11);
    }

    static <K, V> int zza(zzhy<K, V> zzhyVar, K k11, V v11) {
        return zzgn.zza(zzhyVar.zzzb, 1, k11) + zzgn.zza(zzhyVar.zzzd, 2, v11);
    }
}
