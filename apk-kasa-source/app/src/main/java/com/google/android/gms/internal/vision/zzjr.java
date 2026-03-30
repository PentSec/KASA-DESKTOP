package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgx;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzjr {
    private static final zzjr zzaay = new zzjr(0, new int[0], new Object[0], false);
    private int count;
    private int[] zzaaz;
    private boolean zzry;
    private int zzwt;
    private Object[] zzzk;

    private zzjr() {
        this(0, new int[8], new Object[8], true);
    }

    static zzjr zza(zzjr zzjrVar, zzjr zzjrVar2) {
        int i11 = zzjrVar.count + zzjrVar2.count;
        int[] iArrCopyOf = Arrays.copyOf(zzjrVar.zzaaz, i11);
        System.arraycopy(zzjrVar2.zzaaz, 0, iArrCopyOf, zzjrVar.count, zzjrVar2.count);
        Object[] objArrCopyOf = Arrays.copyOf(zzjrVar.zzzk, i11);
        System.arraycopy(zzjrVar2.zzzk, 0, objArrCopyOf, zzjrVar.count, zzjrVar2.count);
        return new zzjr(i11, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzjr zzih() {
        return zzaay;
    }

    static zzjr zzii() {
        return new zzjr();
    }

    public final boolean equals(Object obj) {
        boolean z11;
        boolean z12;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzjr)) {
            return false;
        }
        zzjr zzjrVar = (zzjr) obj;
        int i11 = this.count;
        if (i11 == zzjrVar.count) {
            int[] iArr = this.zzaaz;
            int[] iArr2 = zzjrVar.zzaaz;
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
                Object[] objArr = this.zzzk;
                Object[] objArr2 = zzjrVar.zzzk;
                int i13 = this.count;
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
        int i11 = this.count;
        int i12 = (i11 + 527) * 31;
        int[] iArr = this.zzaaz;
        int iHashCode = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i12 + i13) * 31;
        Object[] objArr = this.zzzk;
        int i16 = this.count;
        for (int i17 = 0; i17 < i16; i17++) {
            iHashCode = (iHashCode * 31) + objArr[i17].hashCode();
        }
        return i15 + iHashCode;
    }

    public final void zzb(zzkl zzklVar) throws IOException {
        if (this.count == 0) {
            return;
        }
        if (zzklVar.zzfk() == zzgx.zzf.zzxl) {
            for (int i11 = 0; i11 < this.count; i11++) {
                zzb(this.zzaaz[i11], this.zzzk[i11], zzklVar);
            }
            return;
        }
        for (int i12 = this.count - 1; i12 >= 0; i12--) {
            zzb(this.zzaaz[i12], this.zzzk[i12], zzklVar);
        }
    }

    public final void zzdq() {
        this.zzry = false;
    }

    public final int zzgg() {
        int iZze;
        int i11 = this.zzwt;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.count; i13++) {
            int i14 = this.zzaaz[i13];
            int i15 = i14 >>> 3;
            int i16 = i14 & 7;
            if (i16 == 0) {
                iZze = zzgf.zze(i15, ((Long) this.zzzk[i13]).longValue());
            } else if (i16 == 1) {
                iZze = zzgf.zzg(i15, ((Long) this.zzzk[i13]).longValue());
            } else if (i16 == 2) {
                iZze = zzgf.zzc(i15, (zzfm) this.zzzk[i13]);
            } else if (i16 == 3) {
                iZze = (zzgf.zzbb(i15) << 1) + ((zzjr) this.zzzk[i13]).zzgg();
            } else {
                if (i16 != 5) {
                    throw new IllegalStateException(zzhh.zzgs());
                }
                iZze = zzgf.zzo(i15, ((Integer) this.zzzk[i13]).intValue());
            }
            i12 += iZze;
        }
        this.zzwt = i12;
        return i12;
    }

    public final int zzij() {
        int i11 = this.zzwt;
        if (i11 != -1) {
            return i11;
        }
        int iZzd = 0;
        for (int i12 = 0; i12 < this.count; i12++) {
            iZzd += zzgf.zzd(this.zzaaz[i12] >>> 3, (zzfm) this.zzzk[i12]);
        }
        this.zzwt = iZzd;
        return iZzd;
    }

    private zzjr(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.zzwt = -1;
        this.count = i11;
        this.zzaaz = iArr;
        this.zzzk = objArr;
        this.zzry = z11;
    }

    private static void zzb(int i11, Object obj, zzkl zzklVar) throws IOException {
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            zzklVar.zzi(i12, ((Long) obj).longValue());
            return;
        }
        if (i13 == 1) {
            zzklVar.zzc(i12, ((Long) obj).longValue());
            return;
        }
        if (i13 == 2) {
            zzklVar.zza(i12, (zzfm) obj);
            return;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                zzklVar.zzk(i12, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzhh.zzgs());
        }
        if (zzklVar.zzfk() == zzgx.zzf.zzxl) {
            zzklVar.zzbk(i12);
            ((zzjr) obj).zzb(zzklVar);
            zzklVar.zzbl(i12);
        } else {
            zzklVar.zzbl(i12);
            ((zzjr) obj).zzb(zzklVar);
            zzklVar.zzbk(i12);
        }
    }

    final void zza(zzkl zzklVar) throws IOException {
        if (zzklVar.zzfk() == zzgx.zzf.zzxm) {
            for (int i11 = this.count - 1; i11 >= 0; i11--) {
                zzklVar.zza(this.zzaaz[i11] >>> 3, this.zzzk[i11]);
            }
            return;
        }
        for (int i12 = 0; i12 < this.count; i12++) {
            zzklVar.zza(this.zzaaz[i12] >>> 3, this.zzzk[i12]);
        }
    }

    final void zza(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.count; i12++) {
            zzii.zza(sb2, i11, String.valueOf(this.zzaaz[i12] >>> 3), this.zzzk[i12]);
        }
    }

    final void zzb(int i11, Object obj) {
        if (this.zzry) {
            int i12 = this.count;
            int[] iArr = this.zzaaz;
            if (i12 == iArr.length) {
                int i13 = i12 + (i12 < 4 ? 8 : i12 >> 1);
                this.zzaaz = Arrays.copyOf(iArr, i13);
                this.zzzk = Arrays.copyOf(this.zzzk, i13);
            }
            int[] iArr2 = this.zzaaz;
            int i14 = this.count;
            iArr2[i14] = i11;
            this.zzzk[i14] = obj;
            this.count = i14 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }
}
