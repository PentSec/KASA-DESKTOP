package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzfl extends zzjt<zzfm, zzfl> implements zzld {
    private zzfl() {
        super(zzfm.zza);
    }

    public final zzfl zza(long j11) {
        if (this.zzb) {
            zzaE();
            this.zzb = false;
        }
        zzfm.zzf((zzfm) this.zza, j11);
        return this;
    }

    public final zzfl zzb(int i11) {
        if (this.zzb) {
            zzaE();
            this.zzb = false;
        }
        zzfm.zze((zzfm) this.zza, i11);
        return this;
    }

    /* synthetic */ zzfl(zzff zzffVar) {
        super(zzfm.zza);
    }
}
