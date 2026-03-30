package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzar extends zzap {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzap zzc;

    zzar(zzap zzapVar, int i11, int i12) {
        this.zzc = zzapVar;
        this.zza = i11;
        this.zzb = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        zzh.zza(i11, this.zzb);
        return this.zzc.get(i11 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzap, java.util.List
    public final /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzap
    /* JADX INFO: renamed from: zza */
    public final zzap subList(int i11, int i12) {
        zzh.zza(i11, i12, this.zzb);
        zzap zzapVar = this.zzc;
        int i13 = this.zza;
        return (zzap) zzapVar.subList(i11 + i13, i12 + i13);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzan
    final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzan
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzan
    final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }
}
