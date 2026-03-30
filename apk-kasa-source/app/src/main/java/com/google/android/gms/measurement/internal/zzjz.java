package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjz {
    final /* synthetic */ zzkd zza;
    private zzjy zzb;

    zzjz(zzkd zzkdVar) {
        this.zza = zzkdVar;
    }

    @WorkerThread
    final void zza(long j11) {
        this.zzb = new zzjy(this, this.zza.zzs.zzav().currentTimeMillis(), j11);
        this.zza.zzd.postDelayed(this.zzb, 2000L);
    }

    @WorkerThread
    final void zzb() {
        this.zza.zzg();
        if (this.zzb != null) {
            this.zza.zzd.removeCallbacks(this.zzb);
        }
        this.zza.zzs.zzm().zzl.zza(false);
    }
}
