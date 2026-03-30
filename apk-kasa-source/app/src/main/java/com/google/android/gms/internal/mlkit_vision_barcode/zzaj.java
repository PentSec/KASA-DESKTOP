package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzaj extends zzu {

    @NullableDecl
    private final Object zza;
    private int zzb;
    private final /* synthetic */ zzaa zzc;

    zzaj(zzaa zzaaVar, int i11) {
        this.zzc = zzaaVar;
        this.zza = zzaaVar.zzb[i11];
        this.zzb = i11;
    }

    private final void zza() {
        int i11 = this.zzb;
        if (i11 == -1 || i11 >= this.zzc.size() || !zze.zza(this.zza, this.zzc.zzb[this.zzb])) {
            this.zzb = this.zzc.zza(this.zza);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzu, java.util.Map.Entry
    @NullableDecl
    public final Object getKey() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzu, java.util.Map.Entry
    @NullableDecl
    public final Object getValue() {
        Map mapZzb = this.zzc.zzb();
        if (mapZzb != null) {
            return mapZzb.get(this.zza);
        }
        zza();
        int i11 = this.zzb;
        if (i11 == -1) {
            return null;
        }
        return this.zzc.zzc[i11];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzu, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapZzb = this.zzc.zzb();
        if (mapZzb != null) {
            return mapZzb.put(this.zza, obj);
        }
        zza();
        int i11 = this.zzb;
        if (i11 == -1) {
            this.zzc.put(this.zza, obj);
            return null;
        }
        Object[] objArr = this.zzc.zzc;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }
}
