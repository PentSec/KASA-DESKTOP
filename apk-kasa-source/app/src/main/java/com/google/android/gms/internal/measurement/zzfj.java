package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzfj extends zzjt<zzfk, zzfj> implements zzld {
    private zzfj() {
        super(zzfk.zza);
    }

    public final zzfj zza(int i11) {
        if (this.zzb) {
            zzaE();
            this.zzb = false;
        }
        zzfk.zzf((zzfk) this.zza, i11);
        return this;
    }

    public final zzfj zzb(zzgc zzgcVar) {
        if (this.zzb) {
            zzaE();
            this.zzb = false;
        }
        zzfk.zzg((zzfk) this.zza, zzgcVar.zzaA());
        return this;
    }

    public final zzfj zzc(boolean z11) {
        if (this.zzb) {
            zzaE();
            this.zzb = false;
        }
        zzfk.zzi((zzfk) this.zza, z11);
        return this;
    }

    public final zzfj zzd(zzgd zzgdVar) {
        if (this.zzb) {
            zzaE();
            this.zzb = false;
        }
        zzfk.zzh((zzfk) this.zza, zzgdVar);
        return this;
    }

    /* synthetic */ zzfj(zzff zzffVar) {
        super(zzfk.zza);
    }
}
