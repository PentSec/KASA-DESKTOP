package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfe {
    private final zzfn zza;
    private final byte[] zzb;

    private zzfe(int i11) {
        byte[] bArr = new byte[i11];
        this.zzb = bArr;
        this.zza = zzfn.zza(bArr);
    }

    public final zzew zza() {
        this.zza.zzb();
        return new zzfg(this.zzb);
    }

    public final zzfn zzb() {
        return this.zza;
    }

    /* synthetic */ zzfe(int i11, zzez zzezVar) {
        this(i11);
    }
}
