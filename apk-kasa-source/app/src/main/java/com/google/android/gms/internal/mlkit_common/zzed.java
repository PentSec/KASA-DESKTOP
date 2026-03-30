package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzed {
    private final zzem zza;
    private final byte[] zzb;

    private zzed(int i11) {
        byte[] bArr = new byte[i11];
        this.zzb = bArr;
        this.zza = zzem.zza(bArr);
    }

    public final zzdv zza() {
        this.zza.zzb();
        return new zzef(this.zzb);
    }

    public final zzem zzb() {
        return this.zza;
    }

    /* synthetic */ zzed(int i11, zzdy zzdyVar) {
        this(i11);
    }
}
