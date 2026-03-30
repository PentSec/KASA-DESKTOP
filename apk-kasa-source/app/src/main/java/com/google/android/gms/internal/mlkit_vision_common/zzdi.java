package com.google.android.gms.internal.mlkit_vision_common;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdi extends zzdk {
    private int zza = 0;
    private final int zzb;
    private final /* synthetic */ zzdj zzc;

    zzdi(zzdj zzdjVar) {
        this.zzc = zzdjVar;
        this.zzb = zzdjVar.zza();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza < this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzdo
    public final byte zza() {
        int i11 = this.zza;
        if (i11 >= this.zzb) {
            throw new NoSuchElementException();
        }
        this.zza = i11 + 1;
        return this.zzc.zzb(i11);
    }
}
