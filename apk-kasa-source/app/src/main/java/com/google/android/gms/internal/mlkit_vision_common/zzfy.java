package com.google.android.gms.internal.mlkit_vision_common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfy<T> implements zzgi<T> {
    private final zzfv zza;
    private final zzha<?, ?> zzb;
    private final boolean zzc;
    private final zzea<?> zzd;

    private zzfy(zzha<?, ?> zzhaVar, zzea<?> zzeaVar, zzfv zzfvVar) {
        this.zzb = zzhaVar;
        this.zzc = zzeaVar.zza(zzfvVar);
        this.zzd = zzeaVar;
        this.zza = zzfvVar;
    }

    static <T> zzfy<T> zza(zzha<?, ?> zzhaVar, zzea<?> zzeaVar, zzfv zzfvVar) {
        return new zzfy<>(zzhaVar, zzeaVar, zzfvVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final void zzb(T t11, T t12) {
        zzgk.zza(this.zzb, t11, t12);
        if (this.zzc) {
            zzgk.zza(this.zzd, t11, t12);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final boolean zzc(T t11) {
        return this.zzd.zza(t11).zzf();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final int zzd(T t11) {
        zzha<?, ?> zzhaVar = this.zzb;
        int iZzc = zzhaVar.zzc(zzhaVar.zza(t11)) + 0;
        return this.zzc ? iZzc + this.zzd.zza(t11).zzg() : iZzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final boolean zza(T t11, T t12) {
        if (!this.zzb.zza(t11).equals(this.zzb.zza(t12))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t11).equals(this.zzd.zza(t12));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final void zzb(T t11) {
        this.zzb.zzb(t11);
        this.zzd.zzc(t11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final int zza(T t11) {
        int iHashCode = this.zzb.zza(t11).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t11).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final void zza(T t11, zzhu zzhuVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t11).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzeh zzehVar = (zzeh) entry.getKey();
            if (zzehVar.zzc() == zzhv.MESSAGE && !zzehVar.zzd() && !zzehVar.zze()) {
                if (entry instanceof zzey) {
                    zzhuVar.zza(zzehVar.zza(), (Object) ((zzey) entry).zza().zzc());
                } else {
                    zzhuVar.zza(zzehVar.zza(), entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zzha<?, ?> zzhaVar = this.zzb;
        zzhaVar.zzb(zzhaVar.zza(t11), zzhuVar);
    }
}
