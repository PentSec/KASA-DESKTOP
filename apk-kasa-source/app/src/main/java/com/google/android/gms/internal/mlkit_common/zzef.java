package com.google.android.gms.internal.mlkit_common;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
class zzef extends zzeg {
    protected final byte[] zzb;

    zzef(byte[] bArr) {
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdv) || zza() != ((zzdv) obj).zza()) {
            return false;
        }
        if (zza() == 0) {
            return true;
        }
        if (!(obj instanceof zzef)) {
            return obj.equals(this);
        }
        zzef zzefVar = (zzef) obj;
        int iZzd = zzd();
        int iZzd2 = zzefVar.zzd();
        if (iZzd == 0 || iZzd2 == 0 || iZzd == iZzd2) {
            return zza(zzefVar, 0, zza());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    public byte zza(int i11) {
        return this.zzb[i11];
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    byte zzb(int i11) {
        return this.zzb[i11];
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    public final boolean zzc() {
        int iZze = zze();
        return zzhy.zza(this.zzb, iZze, zza() + iZze);
    }

    protected int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    public int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    public final zzdv zza(int i11, int i12) {
        int iZzb = zzdv.zzb(0, i12, zza());
        if (iZzb == 0) {
            return zzdv.zza;
        }
        return new zzec(this.zzb, zze(), iZzb);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    final void zza(zzdw zzdwVar) throws IOException {
        zzdwVar.zza(this.zzb, zze(), zza());
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    protected final String zza(Charset charset) {
        return new String(this.zzb, zze(), zza(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzeg
    final boolean zza(zzdv zzdvVar, int i11, int i12) {
        if (i12 <= zzdvVar.zza()) {
            if (i12 <= zzdvVar.zza()) {
                if (zzdvVar instanceof zzef) {
                    zzef zzefVar = (zzef) zzdvVar;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zzefVar.zzb;
                    int iZze = zze() + i12;
                    int iZze2 = zze();
                    int iZze3 = zzefVar.zze();
                    while (iZze2 < iZze) {
                        if (bArr[iZze2] != bArr2[iZze3]) {
                            return false;
                        }
                        iZze2++;
                        iZze3++;
                    }
                    return true;
                }
                return zzdvVar.zza(0, i12).equals(zza(0, i12));
            }
            int iZza = zzdvVar.zza();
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

    @Override // com.google.android.gms.internal.mlkit_common.zzdv
    protected final int zza(int i11, int i12, int i13) {
        return zzfc.zza(i11, this.zzb, zze(), i13);
    }
}
