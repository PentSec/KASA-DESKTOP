package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzff {
    private static final zzff zza;
    private static final zzff zzb;

    static {
        zzfe zzfeVar = null;
        zza = new zzfh();
        zzb = new zzfg();
    }

    private zzff() {
    }

    static zzff zza() {
        return zza;
    }

    static zzff zzb() {
        return zzb;
    }

    abstract void zza(Object obj, long j11);

    abstract <L> void zza(Object obj, Object obj2, long j11);
}
