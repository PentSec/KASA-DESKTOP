package com.google.android.gms.internal.vision;

import java.util.AbstractMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzds extends zzdk {
    private final /* synthetic */ zzdp zzmo;

    zzds(zzdp zzdpVar) {
        this.zzmo = zzdpVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i11) {
        zzcy.zzd(i11, this.zzmo.size);
        int i12 = i11 * 2;
        return new AbstractMap.SimpleImmutableEntry(this.zzmo.zzmk[i12], this.zzmo.zzmk[i12 + 1]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzmo.size;
    }
}
