package com.google.android.gms.internal.mlkit_common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgo<T> implements zzgy<T> {
    private final zzgh zza;
    private final zzhq<?, ?> zzb;
    private final boolean zzc;
    private final zzeq<?> zzd;

    private zzgo(zzhq<?, ?> zzhqVar, zzeq<?> zzeqVar, zzgh zzghVar) {
        this.zzb = zzhqVar;
        this.zzc = zzeqVar.zza(zzghVar);
        this.zzd = zzeqVar;
        this.zza = zzghVar;
    }

    static <T> zzgo<T> zza(zzhq<?, ?> zzhqVar, zzeq<?> zzeqVar, zzgh zzghVar) {
        return new zzgo<>(zzhqVar, zzeqVar, zzghVar);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgy
    public final void zzb(T t11, T t12) {
        zzha.zza(this.zzb, t11, t12);
        if (this.zzc) {
            zzha.zza(this.zzd, t11, t12);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgy
    public final void zzc(T t11) {
        this.zzb.zzb(t11);
        this.zzd.zzc(t11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgy
    public final boolean zzd(T t11) {
        return this.zzd.zza(t11).zzf();
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgy
    public final boolean zza(T t11, T t12) {
        if (!this.zzb.zza(t11).equals(this.zzb.zza(t12))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t11).equals(this.zzd.zza(t12));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgy
    public final int zzb(T t11) {
        zzhq<?, ?> zzhqVar = this.zzb;
        int iZzc = zzhqVar.zzc(zzhqVar.zza(t11)) + 0;
        return this.zzc ? iZzc + this.zzd.zza(t11).zzg() : iZzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgy
    public final int zza(T t11) {
        int iHashCode = this.zzb.zza(t11).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t11).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgy
    public final void zza(T t11, zzik zzikVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t11).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzet zzetVar = (zzet) entry.getKey();
            if (zzetVar.zzc() == zzih.MESSAGE && !zzetVar.zzd() && !zzetVar.zze()) {
                if (entry instanceof zzfo) {
                    zzikVar.zza(zzetVar.zza(), (Object) ((zzfo) entry).zza().zzc());
                } else {
                    zzikVar.zza(zzetVar.zza(), entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zzhq<?, ?> zzhqVar = this.zzb;
        zzhqVar.zzb(zzhqVar.zza(t11), zzikVar);
    }
}
