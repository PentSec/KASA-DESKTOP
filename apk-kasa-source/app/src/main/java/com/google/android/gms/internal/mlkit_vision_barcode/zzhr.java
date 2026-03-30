package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhr<T> implements zzib<T> {
    private final zzhk zza;
    private final zzit<?, ?> zzb;
    private final boolean zzc;
    private final zzfr<?> zzd;

    private zzhr(zzit<?, ?> zzitVar, zzfr<?> zzfrVar, zzhk zzhkVar) {
        this.zzb = zzitVar;
        this.zzc = zzfrVar.zza(zzhkVar);
        this.zzd = zzfrVar;
        this.zza = zzhkVar;
    }

    static <T> zzhr<T> zza(zzit<?, ?> zzitVar, zzfr<?> zzfrVar, zzhk zzhkVar) {
        return new zzhr<>(zzitVar, zzfrVar, zzhkVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzib
    public final void zzb(T t11, T t12) {
        zzid.zza(this.zzb, t11, t12);
        if (this.zzc) {
            zzid.zza(this.zzd, t11, t12);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzib
    public final void zzc(T t11) {
        this.zzb.zzb(t11);
        this.zzd.zzc(t11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzib
    public final boolean zzd(T t11) {
        return this.zzd.zza(t11).zzf();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzib
    public final boolean zza(T t11, T t12) {
        if (!this.zzb.zza(t11).equals(this.zzb.zza(t12))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t11).equals(this.zzd.zza(t12));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzib
    public final int zzb(T t11) {
        zzit<?, ?> zzitVar = this.zzb;
        int iZzc = zzitVar.zzc(zzitVar.zza(t11)) + 0;
        return this.zzc ? iZzc + this.zzd.zza(t11).zzg() : iZzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzib
    public final int zza(T t11) {
        int iHashCode = this.zzb.zza(t11).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t11).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzib
    public final void zza(T t11, zzjn zzjnVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t11).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzfu zzfuVar = (zzfu) entry.getKey();
            if (zzfuVar.zzc() == zzjk.MESSAGE && !zzfuVar.zzd() && !zzfuVar.zze()) {
                if (entry instanceof zzgr) {
                    zzjnVar.zza(zzfuVar.zza(), (Object) ((zzgr) entry).zza().zzc());
                } else {
                    zzjnVar.zza(zzfuVar.zza(), entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zzit<?, ?> zzitVar = this.zzb;
        zzitVar.zzb(zzitVar.zza(t11), zzjnVar);
    }
}
