package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjy implements Runnable {
    final long zza;
    final long zzb;
    final /* synthetic */ zzjz zzc;

    zzjy(zzjz zzjzVar, long j11, long j12) {
        this.zzc = zzjzVar;
        this.zza = j11;
        this.zzb = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzs.zzaz().zzp(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjx
            @Override // java.lang.Runnable
            public final void run() {
                zzjy zzjyVar = this.zza;
                zzjz zzjzVar = zzjyVar.zzc;
                long j11 = zzjyVar.zza;
                long j12 = zzjyVar.zzb;
                zzjzVar.zza.zzg();
                zzjzVar.zza.zzs.zzay().zzc().zza("Application going to the background");
                boolean z11 = true;
                zzjzVar.zza.zzs.zzm().zzl.zza(true);
                Bundle bundle = new Bundle();
                if (!zzjzVar.zza.zzs.zzf().zzu()) {
                    zzjzVar.zza.zzb.zzb(j12);
                    if (zzjzVar.zza.zzs.zzf().zzs(null, zzdy.zzaf)) {
                        zzkb zzkbVar = zzjzVar.zza.zzb;
                        long j13 = zzkbVar.zzb;
                        zzkbVar.zzb = j12;
                        bundle.putLong("_et", j12 - j13);
                        zzkz.zzJ(zzjzVar.zza.zzs.zzs().zzj(true), bundle, true);
                    } else {
                        z11 = false;
                    }
                    zzjzVar.zza.zzb.zzd(false, z11, j12);
                }
                zzjzVar.zza.zzs.zzq().zzH(CurrentSmartMode.AUTO_MODE, "_ab", j11, bundle);
            }
        });
    }
}
