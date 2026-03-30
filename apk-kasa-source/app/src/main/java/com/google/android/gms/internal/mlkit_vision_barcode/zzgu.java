package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzgu {
    private static final zzgu zza;
    private static final zzgu zzb;

    static {
        zzgx zzgxVar = null;
        zza = new zzgw();
        zzb = new zzgz();
    }

    private zzgu() {
    }

    static zzgu zza() {
        return zza;
    }

    static zzgu zzb() {
        return zzb;
    }

    abstract void zza(Object obj, long j11);

    abstract <L> void zza(Object obj, Object obj2, long j11);
}
