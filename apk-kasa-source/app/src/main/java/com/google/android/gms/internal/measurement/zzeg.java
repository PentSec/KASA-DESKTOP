package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzeg extends zzjt<zzeh, zzeg> implements zzld {
    private zzeg() {
        super(zzeh.zza);
    }

    public final int zza() {
        return ((zzeh) this.zza).zzb();
    }

    public final int zzb() {
        return ((zzeh) this.zza).zzc();
    }

    public final zzeg zzc(int i11, zzei zzeiVar) {
        if (this.zzb) {
            zzaE();
            this.zzb = false;
        }
        zzeh.zzj((zzeh) this.zza, i11, zzeiVar.zzaA());
        return this;
    }

    public final zzeg zzd(int i11, zzer zzerVar) {
        if (this.zzb) {
            zzaE();
            this.zzb = false;
        }
        zzeh.zzi((zzeh) this.zza, i11, zzerVar.zzaA());
        return this;
    }

    public final zzej zze(int i11) {
        return ((zzeh) this.zza).zze(i11);
    }

    public final zzes zzf(int i11) {
        return ((zzeh) this.zza).zzf(i11);
    }

    /* synthetic */ zzeg(zzef zzefVar) {
        super(zzeh.zza);
    }
}
