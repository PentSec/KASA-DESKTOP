package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzfr {
    private static final zzfr zza;
    private static final zzfr zzb;

    static {
        zzfu zzfuVar = null;
        zza = new zzft();
        zzb = new zzfw();
    }

    private zzfr() {
    }

    static zzfr zza() {
        return zza;
    }

    static zzfr zzb() {
        return zzb;
    }

    abstract void zza(Object obj, long j11);

    abstract <L> void zza(Object obj, Object obj2, long j11);
}
