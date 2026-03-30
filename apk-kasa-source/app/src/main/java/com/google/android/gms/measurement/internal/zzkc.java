package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zznu;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkc {
    final /* synthetic */ zzkd zza;

    zzkc(zzkd zzkdVar) {
        this.zza = zzkdVar;
    }

    @WorkerThread
    final void zza() {
        this.zza.zzg();
        if (this.zza.zzs.zzm().zzk(this.zza.zzs.zzav().currentTimeMillis())) {
            this.zza.zzs.zzm().zzg.zza(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.zza.zzs.zzay().zzj().zza("Detected application was in foreground");
                zzc(this.zza.zzs.zzav().currentTimeMillis(), false);
            }
        }
    }

    @WorkerThread
    final void zzb(long j11, boolean z11) {
        this.zza.zzg();
        this.zza.zzm();
        if (this.zza.zzs.zzm().zzk(j11)) {
            this.zza.zzs.zzm().zzg.zza(true);
        }
        this.zza.zzs.zzm().zzj.zzb(j11);
        if (this.zza.zzs.zzm().zzg.zzb()) {
            zzc(j11, z11);
        }
    }

    @VisibleForTesting
    @WorkerThread
    final void zzc(long j11, boolean z11) {
        this.zza.zzg();
        if (this.zza.zzs.zzJ()) {
            this.zza.zzs.zzm().zzj.zzb(j11);
            this.zza.zzs.zzay().zzj().zzb("Session started, time", Long.valueOf(this.zza.zzs.zzav().elapsedRealtime()));
            Long lValueOf = Long.valueOf(j11 / 1000);
            this.zza.zzs.zzq().zzZ(CurrentSmartMode.AUTO_MODE, "_sid", lValueOf, j11);
            this.zza.zzs.zzm().zzg.zza(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", lValueOf.longValue());
            if (this.zza.zzs.zzf().zzs(null, zzdy.zzad) && z11) {
                bundle.putLong("_aib", 1L);
            }
            this.zza.zzs.zzq().zzH(CurrentSmartMode.AUTO_MODE, "_s", j11, bundle);
            zznu.zzc();
            if (this.zza.zzs.zzf().zzs(null, zzdy.zzah)) {
                String strZza = this.zza.zzs.zzm().zzo.zza();
                if (TextUtils.isEmpty(strZza)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strZza);
                this.zza.zzs.zzq().zzH(CurrentSmartMode.AUTO_MODE, "_ssr", j11, bundle2);
            }
        }
    }
}
