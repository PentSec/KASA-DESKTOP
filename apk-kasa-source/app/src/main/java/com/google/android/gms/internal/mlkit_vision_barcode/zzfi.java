package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfi {
    private int zza;
    private int zzb;
    private boolean zzc;

    private zzfi() {
        this.zza = 100;
        this.zzb = Integer.MAX_VALUE;
        this.zzc = false;
    }

    static zzfi zza(byte[] bArr, int i11, int i12, boolean z11) {
        zzfk zzfkVar = new zzfk(bArr, 0, i12, false);
        try {
            zzfkVar.zza(i12);
            return zzfkVar;
        } catch (zzgk e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public abstract int zza();

    public abstract int zza(int i11) throws zzgk;
}
