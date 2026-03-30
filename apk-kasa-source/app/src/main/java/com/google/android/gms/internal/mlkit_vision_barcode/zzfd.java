package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfd extends zzfg {
    private final int zzc;
    private final int zzd;

    zzfd(byte[] bArr, int i11, int i12) {
        super(bArr);
        zzew.zzb(i11, i11 + i12, bArr.length);
        this.zzc = i11;
        this.zzd = i12;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfg, com.google.android.gms.internal.mlkit_vision_barcode.zzew
    public final byte zza(int i11) {
        int iZza = zza();
        if (((iZza - (i11 + 1)) | i11) >= 0) {
            return this.zzb[this.zzc + i11];
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(22);
            sb2.append("Index < 0: ");
            sb2.append(i11);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(40);
        sb3.append("Index > length: ");
        sb3.append(i11);
        sb3.append(", ");
        sb3.append(iZza);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfg, com.google.android.gms.internal.mlkit_vision_barcode.zzew
    final byte zzb(int i11) {
        return this.zzb[this.zzc + i11];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfg
    protected final int zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfg, com.google.android.gms.internal.mlkit_vision_barcode.zzew
    public final int zza() {
        return this.zzd;
    }
}
