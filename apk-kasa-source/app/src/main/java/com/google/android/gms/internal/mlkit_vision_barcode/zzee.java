package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzbl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzeg;
import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzee implements zzeg.zzc {
    public static final Component<?> zza = Component.builder(zzeg.zzc.class).add(Dependency.required(zzed.class)).factory(zzeh.zza).build();
    private final zzed zzb;

    public zzee(zzed zzedVar) {
        this.zzb = zzedVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzeg.zzc
    public final void zza(zzbl.zzad zzadVar) {
        this.zzb.zza((zzbl.zzad) ((zzga) zzbl.zzad.zza(zzadVar).zza(zzbl.zzbh.zza(zzadVar.zza()).zza(true)).zzg()));
    }
}
