package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import androidx.core.location.LocationRequestCompat;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzey {

    @VisibleForTesting
    final String zza;
    final /* synthetic */ zzfa zzb;
    private final String zzc;
    private final String zzd;
    private final long zze;

    /* synthetic */ zzey(zzfa zzfaVar, String str, long j11, zzex zzexVar) {
        this.zzb = zzfaVar;
        Preconditions.checkNotEmpty("health_monitor");
        Preconditions.checkArgument(j11 > 0);
        this.zza = "health_monitor:start";
        this.zzc = "health_monitor:count";
        this.zzd = "health_monitor:value";
        this.zze = j11;
    }

    @WorkerThread
    private final long zzc() {
        return this.zzb.zza().getLong(this.zza, 0L);
    }

    @WorkerThread
    private final void zzd() {
        this.zzb.zzg();
        long jCurrentTimeMillis = this.zzb.zzs.zzav().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.zzb.zza().edit();
        editorEdit.remove(this.zzc);
        editorEdit.remove(this.zzd);
        editorEdit.putLong(this.zza, jCurrentTimeMillis);
        editorEdit.apply();
    }

    @WorkerThread
    public final Pair<String, Long> zza() {
        long jAbs;
        this.zzb.zzg();
        this.zzb.zzg();
        long jZzc = zzc();
        if (jZzc == 0) {
            zzd();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jZzc - this.zzb.zzs.zzav().currentTimeMillis());
        }
        long j11 = this.zze;
        if (jAbs < j11) {
            return null;
        }
        if (jAbs > j11 + j11) {
            zzd();
            return null;
        }
        String string = this.zzb.zza().getString(this.zzd, null);
        long j12 = this.zzb.zza().getLong(this.zzc, 0L);
        zzd();
        return (string == null || j12 <= 0) ? zzfa.zza : new Pair<>(string, Long.valueOf(j12));
    }

    @WorkerThread
    public final void zzb(String str, long j11) {
        this.zzb.zzg();
        if (zzc() == 0) {
            zzd();
        }
        if (str == null) {
            str = "";
        }
        long j12 = this.zzb.zza().getLong(this.zzc, 0L);
        if (j12 <= 0) {
            SharedPreferences.Editor editorEdit = this.zzb.zza().edit();
            editorEdit.putString(this.zzd, str);
            editorEdit.putLong(this.zzc, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = this.zzb.zzs.zzv().zzF().nextLong();
        long j13 = j12 + 1;
        long j14 = LocationRequestCompat.PASSIVE_INTERVAL / j13;
        SharedPreferences.Editor editorEdit2 = this.zzb.zza().edit();
        if ((LocationRequestCompat.PASSIVE_INTERVAL & jNextLong) < j14) {
            editorEdit2.putString(this.zzd, str);
        }
        editorEdit2.putLong(this.zzc, j13);
        editorEdit2.apply();
    }
}
