package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzga;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzis {
    private static final zzis zza = new zzis(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzis() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzis zza() {
        return zza;
    }

    public final boolean equals(Object obj) {
        boolean z11;
        boolean z12;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzis)) {
            return false;
        }
        zzis zzisVar = (zzis) obj;
        int i11 = this.zzb;
        if (i11 == zzisVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzisVar.zzc;
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    z11 = true;
                    break;
                }
                if (iArr[i12] != iArr2[i12]) {
                    z11 = false;
                    break;
                }
                i12++;
            }
            if (z11) {
                Object[] objArr = this.zzd;
                Object[] objArr2 = zzisVar.zzd;
                int i13 = this.zzb;
                int i14 = 0;
                while (true) {
                    if (i14 >= i13) {
                        z12 = true;
                        break;
                    }
                    if (!objArr[i14].equals(objArr2[i14])) {
                        z12 = false;
                        break;
                    }
                    i14++;
                }
                if (z12) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.zzb;
        int i12 = (i11 + 527) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i12 + i13) * 31;
        Object[] objArr = this.zzd;
        int i16 = this.zzb;
        for (int i17 = 0; i17 < i16; i17++) {
            iHashCode = (iHashCode * 31) + objArr[i17].hashCode();
        }
        return i15 + iHashCode;
    }

    public final void zzb() {
        this.zzf = false;
    }

    public final int zzc() {
        int i11 = this.zze;
        if (i11 != -1) {
            return i11;
        }
        int iZzd = 0;
        for (int i12 = 0; i12 < this.zzb; i12++) {
            iZzd += zzfn.zzd(this.zzc[i12] >>> 3, (zzew) this.zzd[i12]);
        }
        this.zze = iZzd;
        return iZzd;
    }

    public final int zzd() {
        int iZze;
        int i11 = this.zze;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.zzb; i13++) {
            int i14 = this.zzc[i13];
            int i15 = i14 >>> 3;
            int i16 = i14 & 7;
            if (i16 == 0) {
                iZze = zzfn.zze(i15, ((Long) this.zzd[i13]).longValue());
            } else if (i16 == 1) {
                iZze = zzfn.zzg(i15, ((Long) this.zzd[i13]).longValue());
            } else if (i16 == 2) {
                iZze = zzfn.zzc(i15, (zzew) this.zzd[i13]);
            } else if (i16 == 3) {
                iZze = (zzfn.zze(i15) << 1) + ((zzis) this.zzd[i13]).zzd();
            } else {
                if (i16 != 5) {
                    throw new IllegalStateException(zzgk.zza());
                }
                iZze = zzfn.zzi(i15, ((Integer) this.zzd[i13]).intValue());
            }
            i12 += iZze;
        }
        this.zze = i12;
        return i12;
    }

    private zzis(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.zze = -1;
        this.zzb = i11;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z11;
    }

    static zzis zza(zzis zzisVar, zzis zzisVar2) {
        int i11 = zzisVar.zzb + zzisVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzisVar.zzc, i11);
        System.arraycopy(zzisVar2.zzc, 0, iArrCopyOf, zzisVar.zzb, zzisVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzisVar.zzd, i11);
        System.arraycopy(zzisVar2.zzd, 0, objArrCopyOf, zzisVar.zzb, zzisVar2.zzb);
        return new zzis(i11, iArrCopyOf, objArrCopyOf, true);
    }

    public final void zzb(zzjn zzjnVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        if (zzjnVar.zza() == zzga.zze.zzj) {
            for (int i11 = 0; i11 < this.zzb; i11++) {
                zza(this.zzc[i11], this.zzd[i11], zzjnVar);
            }
            return;
        }
        for (int i12 = this.zzb - 1; i12 >= 0; i12--) {
            zza(this.zzc[i12], this.zzd[i12], zzjnVar);
        }
    }

    final void zza(zzjn zzjnVar) throws IOException {
        if (zzjnVar.zza() == zzga.zze.zzk) {
            for (int i11 = this.zzb - 1; i11 >= 0; i11--) {
                zzjnVar.zza(this.zzc[i11] >>> 3, this.zzd[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < this.zzb; i12++) {
            zzjnVar.zza(this.zzc[i12] >>> 3, this.zzd[i12]);
        }
    }

    private static void zza(int i11, Object obj, zzjn zzjnVar) throws IOException {
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            zzjnVar.zza(i12, ((Long) obj).longValue());
            return;
        }
        if (i13 == 1) {
            zzjnVar.zzd(i12, ((Long) obj).longValue());
            return;
        }
        if (i13 == 2) {
            zzjnVar.zza(i12, (zzew) obj);
            return;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                zzjnVar.zzd(i12, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzgk.zza());
        }
        if (zzjnVar.zza() == zzga.zze.zzj) {
            zzjnVar.zza(i12);
            ((zzis) obj).zzb(zzjnVar);
            zzjnVar.zzb(i12);
        } else {
            zzjnVar.zzb(i12);
            ((zzis) obj).zzb(zzjnVar);
            zzjnVar.zza(i12);
        }
    }

    final void zza(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.zzb; i12++) {
            zzhp.zza(sb2, i11, String.valueOf(this.zzc[i12] >>> 3), this.zzd[i12]);
        }
    }
}
