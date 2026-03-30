package com.google.android.gms.internal.mlkit_vision_common;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzj extends zzh {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzh zzc;

    zzj(zzh zzhVar, int i11, int i12) {
        this.zzc = zzhVar;
        this.zza = i11;
        this.zzb = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        zzd.zza(i11, this.zzb);
        return this.zzc.get(i11 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzh, java.util.List
    public final /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzh
    /* JADX INFO: renamed from: zza */
    public final zzh subList(int i11, int i12) {
        zzd.zza(i11, i12, this.zzb);
        zzh zzhVar = this.zzc;
        int i13 = this.zza;
        return (zzh) zzhVar.subList(i11 + i13, i12 + i13);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zze
    final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zze
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zze
    final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }
}
