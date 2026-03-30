package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdm extends zzdk {
    private final transient int length;
    private final transient int offset;
    private final /* synthetic */ zzdk zzmf;

    zzdm(zzdk zzdkVar, int i11, int i12) {
        this.zzmf = zzdkVar;
        this.offset = i11;
        this.length = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        zzcy.zzd(i11, this.length);
        return this.zzmf.get(i11 + this.offset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.length;
    }

    @Override // com.google.android.gms.internal.vision.zzdk, java.util.List
    public final /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }

    @Override // com.google.android.gms.internal.vision.zzdh
    final Object[] zzca() {
        return this.zzmf.zzca();
    }

    @Override // com.google.android.gms.internal.vision.zzdh
    final int zzcb() {
        return this.zzmf.zzcb() + this.offset;
    }

    @Override // com.google.android.gms.internal.vision.zzdh
    final int zzcc() {
        return this.zzmf.zzcb() + this.offset + this.length;
    }

    @Override // com.google.android.gms.internal.vision.zzdk
    /* JADX INFO: renamed from: zzf */
    public final zzdk subList(int i11, int i12) {
        zzcy.zza(i11, i12, this.length);
        zzdk zzdkVar = this.zzmf;
        int i13 = this.offset;
        return (zzdk) zzdkVar.subList(i11 + i13, i12 + i13);
    }
}
