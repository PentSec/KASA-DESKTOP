package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzlg<T> implements zzln<T> {
    private final zzlc zza;
    private final zzmb<?, ?> zzb;
    private final boolean zzc;
    private final zzjk<?> zzd;

    private zzlg(zzmb<?, ?> zzmbVar, zzjk<?> zzjkVar, zzlc zzlcVar) {
        this.zzb = zzmbVar;
        this.zzc = zzjkVar.zzc(zzlcVar);
        this.zzd = zzjkVar;
        this.zza = zzlcVar;
    }

    static <T> zzlg<T> zzc(zzmb<?, ?> zzmbVar, zzjk<?> zzjkVar, zzlc zzlcVar) {
        return new zzlg<>(zzmbVar, zzjkVar, zzlcVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzln
    public final int zza(T t11) {
        zzmb<?, ?> zzmbVar = this.zzb;
        int iZzb = zzmbVar.zzb(zzmbVar.zzc(t11));
        if (!this.zzc) {
            return iZzb;
        }
        this.zzd.zza(t11);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzln
    public final int zzb(T t11) {
        int iHashCode = this.zzb.zzc(t11).hashCode();
        if (!this.zzc) {
            return iHashCode;
        }
        this.zzd.zza(t11);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzln
    public final T zze() {
        return (T) this.zza.zzbC().zzaC();
    }

    @Override // com.google.android.gms.internal.measurement.zzln
    public final void zzf(T t11) {
        this.zzb.zzg(t11);
        this.zzd.zzb(t11);
    }

    @Override // com.google.android.gms.internal.measurement.zzln
    public final void zzg(T t11, T t12) {
        zzlp.zzF(this.zzb, t11, t12);
        if (this.zzc) {
            zzlp.zzE(this.zzd, t11, t12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzln
    public final void zzh(T t11, byte[] bArr, int i11, int i12, zzik zzikVar) throws IOException {
        zzjx zzjxVar = (zzjx) t11;
        if (zzjxVar.zzc == zzmc.zzc()) {
            zzjxVar.zzc = zzmc.zze();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzln
    public final boolean zzi(T t11, T t12) {
        if (!this.zzb.zzc(t11).equals(this.zzb.zzc(t12))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zza(t11);
        this.zzd.zza(t12);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzln
    public final boolean zzj(T t11) {
        this.zzd.zza(t11);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzln
    public final void zzm(T t11, zzjf zzjfVar) throws IOException {
        this.zzd.zza(t11);
        throw null;
    }
}
