package com.google.android.gms.internal.mlkit_common;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzn extends zzl {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzl zzc;

    zzn(zzl zzlVar, int i11, int i12) {
        this.zzc = zzlVar;
        this.zza = i11;
        this.zzb = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        zzi.zza(i11, this.zzb);
        return this.zzc.get(i11 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzl, java.util.List
    public final /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzl
    /* JADX INFO: renamed from: zza */
    public final zzl subList(int i11, int i12) {
        zzi.zza(i11, i12, this.zzb);
        zzl zzlVar = this.zzc;
        int i13 = this.zza;
        return (zzl) zzlVar.subList(i11 + i13, i12 + i13);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzm
    final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzm
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzm
    final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }
}
