package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfa extends zzgp {

    @VisibleForTesting
    static final Pair<String, Long> zza = new Pair<>("", 0L);
    public zzey zzb;
    public final zzew zzc;
    public final zzew zzd;
    public final zzez zze;
    public final zzew zzf;
    public final zzeu zzg;
    public final zzez zzh;
    public final zzeu zzi;
    public final zzew zzj;
    public boolean zzk;
    public final zzeu zzl;
    public final zzeu zzm;
    public final zzew zzn;
    public final zzez zzo;
    public final zzez zzp;
    public final zzew zzq;
    public final zzev zzr;
    private SharedPreferences zzt;
    private String zzu;
    private boolean zzv;
    private long zzw;

    zzfa(zzfv zzfvVar) {
        super(zzfvVar);
        this.zzf = new zzew(this, "session_timeout", 1800000L);
        this.zzg = new zzeu(this, "start_new_session", true);
        this.zzj = new zzew(this, "last_pause_time", 0L);
        this.zzh = new zzez(this, "non_personalized_ads", null);
        this.zzi = new zzeu(this, "allow_remote_dynamite", false);
        this.zzc = new zzew(this, "first_open_time", 0L);
        this.zzd = new zzew(this, "app_install_time", 0L);
        this.zze = new zzez(this, "app_instance_id", null);
        this.zzl = new zzeu(this, "app_backgrounded", false);
        this.zzm = new zzeu(this, "deep_link_retrieval_complete", false);
        this.zzn = new zzew(this, "deep_link_retrieval_attempts", 0L);
        this.zzo = new zzez(this, "firebase_feature_rollouts", null);
        this.zzp = new zzez(this, "deferred_attribution_cache", null);
        this.zzq = new zzew(this, "deferred_attribution_cache_timestamp", 0L);
        this.zzr = new zzev(this, "default_event_parameters", null);
    }

    @VisibleForTesting
    @WorkerThread
    protected final SharedPreferences zza() {
        zzg();
        zzu();
        Preconditions.checkNotNull(this.zzt);
        return this.zzt;
    }

    @Override // com.google.android.gms.measurement.internal.zzgp
    @WorkerThread
    protected final void zzaA() {
        SharedPreferences sharedPreferences = this.zzs.zzau().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.zzt = sharedPreferences;
        boolean z11 = sharedPreferences.getBoolean("has_been_opened", false);
        this.zzk = z11;
        if (!z11) {
            SharedPreferences.Editor editorEdit = this.zzt.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.zzs.zzf();
        this.zzb = new zzey(this, "health_monitor", Math.max(0L, zzdy.zzb.zza(null).longValue()), null);
    }

    @WorkerThread
    final Pair<String, Boolean> zzb(String str) {
        zzg();
        long jElapsedRealtime = this.zzs.zzav().elapsedRealtime();
        String str2 = this.zzu;
        if (str2 != null && jElapsedRealtime < this.zzw) {
            return new Pair<>(str2, Boolean.valueOf(this.zzv));
        }
        this.zzw = jElapsedRealtime + this.zzs.zzf().zzi(str, zzdy.zza);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.zzs.zzau());
            this.zzu = "";
            String id2 = advertisingIdInfo.getId();
            if (id2 != null) {
                this.zzu = id2;
            }
            this.zzv = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Exception e11) {
            this.zzs.zzay().zzc().zzb("Unable to get advertising id", e11);
            this.zzu = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair<>(this.zzu, Boolean.valueOf(this.zzv));
    }

    @WorkerThread
    final zzag zzc() {
        zzg();
        return zzag.zzb(zza().getString("consent_settings", "G1"));
    }

    @WorkerThread
    final Boolean zzd() {
        zzg();
        if (zza().contains("measurement_enabled")) {
            return Boolean.valueOf(zza().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.zzgp
    protected final boolean zzf() {
        return true;
    }

    @WorkerThread
    final void zzh(Boolean bool) {
        zzg();
        SharedPreferences.Editor editorEdit = zza().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    @WorkerThread
    final void zzi(boolean z11) {
        zzg();
        this.zzs.zzay().zzj().zzb("App measurement setting deferred collection", Boolean.valueOf(z11));
        SharedPreferences.Editor editorEdit = zza().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z11);
        editorEdit.apply();
    }

    @WorkerThread
    final boolean zzj() {
        SharedPreferences sharedPreferences = this.zzt;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean zzk(long j11) {
        return j11 - this.zzf.zza() > this.zzj.zza();
    }

    @WorkerThread
    final boolean zzl(int i11) {
        return zzag.zzl(i11, zza().getInt("consent_source", 100));
    }
}
