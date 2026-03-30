package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfk extends zzfi {
    private final byte[] zza;
    private final boolean zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    private zzfk(byte[] bArr, int i11, int i12, boolean z11) {
        super();
        this.zzg = Integer.MAX_VALUE;
        this.zza = bArr;
        this.zzc = i12 + i11;
        this.zze = i11;
        this.zzf = i11;
        this.zzb = z11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfi
    public final int zza(int i11) throws zzgk {
        if (i11 < 0) {
            throw new zzgk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iZza = i11 + zza();
        int i12 = this.zzg;
        if (iZza > i12) {
            throw new zzgk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzg = iZza;
        int i13 = this.zzc + this.zzd;
        this.zzc = i13;
        int i14 = i13 - this.zzf;
        if (i14 > iZza) {
            int i15 = i14 - iZza;
            this.zzd = i15;
            this.zzc = i13 - i15;
        } else {
            this.zzd = 0;
        }
        return i12;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfi
    public final int zza() {
        return this.zze - this.zzf;
    }
}
