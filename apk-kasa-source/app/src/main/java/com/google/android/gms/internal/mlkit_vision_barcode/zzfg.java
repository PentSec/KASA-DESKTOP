package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class zzfg extends zzfh {
    protected final byte[] zzb;

    zzfg(byte[] bArr) {
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzew) || zza() != ((zzew) obj).zza()) {
            return false;
        }
        if (zza() == 0) {
            return true;
        }
        if (!(obj instanceof zzfg)) {
            return obj.equals(this);
        }
        zzfg zzfgVar = (zzfg) obj;
        int iZzd = zzd();
        int iZzd2 = zzfgVar.zzd();
        if (iZzd == 0 || iZzd2 == 0 || iZzd == iZzd2) {
            return zza(zzfgVar, 0, zza());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    public byte zza(int i11) {
        return this.zzb[i11];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    byte zzb(int i11) {
        return this.zzb[i11];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    public final boolean zzc() {
        int iZze = zze();
        return zzjb.zza(this.zzb, iZze, zza() + iZze);
    }

    protected int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    public int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    public final zzew zza(int i11, int i12) {
        int iZzb = zzew.zzb(0, i12, zza());
        if (iZzb == 0) {
            return zzew.zza;
        }
        return new zzfd(this.zzb, zze(), iZzb);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    final void zza(zzex zzexVar) throws IOException {
        zzexVar.zza(this.zzb, zze(), zza());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    protected final String zza(Charset charset) {
        return new String(this.zzb, zze(), zza(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfh
    final boolean zza(zzew zzewVar, int i11, int i12) {
        if (i12 <= zzewVar.zza()) {
            if (i12 <= zzewVar.zza()) {
                if (zzewVar instanceof zzfg) {
                    zzfg zzfgVar = (zzfg) zzewVar;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zzfgVar.zzb;
                    int iZze = zze() + i12;
                    int iZze2 = zze();
                    int iZze3 = zzfgVar.zze();
                    while (iZze2 < iZze) {
                        if (bArr[iZze2] != bArr2[iZze3]) {
                            return false;
                        }
                        iZze2++;
                        iZze3++;
                    }
                    return true;
                }
                return zzewVar.zza(0, i12).equals(zza(0, i12));
            }
            int iZza = zzewVar.zza();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(iZza);
            throw new IllegalArgumentException(sb2.toString());
        }
        int iZza2 = zza();
        StringBuilder sb3 = new StringBuilder(40);
        sb3.append("Length too large: ");
        sb3.append(i12);
        sb3.append(iZza2);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzew
    protected final int zza(int i11, int i12, int i13) {
        return zzgc.zza(i11, this.zzb, zze(), i13);
    }
}
