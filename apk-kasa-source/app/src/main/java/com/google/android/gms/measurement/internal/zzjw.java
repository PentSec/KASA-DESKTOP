package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjw implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ zzkd zzb;

    zzjw(zzkd zzkdVar, long j11) {
        this.zzb = zzkdVar;
        this.zza = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkd.zzj(this.zzb, this.zza);
    }
}
