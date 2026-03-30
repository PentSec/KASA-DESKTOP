package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdr {
    private final zzdw zza;
    private final byte[] zzb;

    private zzdr(int i11) {
        byte[] bArr = new byte[i11];
        this.zzb = bArr;
        this.zza = zzdw.zza(bArr);
    }

    public final zzdj zza() {
        this.zza.zzb();
        return new zzdt(this.zzb);
    }

    public final zzdw zzb() {
        return this.zza;
    }

    /* synthetic */ zzdr(int i11, zzdi zzdiVar) {
        this(i11);
    }
}
