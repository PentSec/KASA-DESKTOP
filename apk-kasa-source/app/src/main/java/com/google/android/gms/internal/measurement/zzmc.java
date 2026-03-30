package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzmc {
    private static final zzmc zza = new zzmc(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzmc(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.zze = -1;
        this.zzb = i11;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z11;
    }

    public static zzmc zzc() {
        return zza;
    }

    static zzmc zzd(zzmc zzmcVar, zzmc zzmcVar2) {
        int i11 = zzmcVar.zzb + zzmcVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzmcVar.zzc, i11);
        System.arraycopy(zzmcVar2.zzc, 0, iArrCopyOf, zzmcVar.zzb, zzmcVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzmcVar.zzd, i11);
        System.arraycopy(zzmcVar2.zzd, 0, objArrCopyOf, zzmcVar.zzb, zzmcVar2.zzb);
        return new zzmc(i11, iArrCopyOf, objArrCopyOf, true);
    }

    static zzmc zze() {
        return new zzmc(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzmc)) {
            return false;
        }
        zzmc zzmcVar = (zzmc) obj;
        int i11 = this.zzb;
        if (i11 == zzmcVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzmcVar.zzc;
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzmcVar.zzd;
                    int i13 = this.zzb;
                    for (int i14 = 0; i14 < i13; i14++) {
                        if (objArr[i14].equals(objArr2[i14])) {
                        }
                    }
                    return true;
                }
                if (iArr[i12] != iArr2[i12]) {
                    break;
                }
                i12++;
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

    public final int zza() {
        int iZzA;
        int iZzB;
        int iZzA2;
        int i11 = this.zze;
        if (i11 != -1) {
            return i11;
        }
        int iZzA3 = 0;
        for (int i12 = 0; i12 < this.zzb; i12++) {
            int i13 = this.zzc[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.zzd[i12]).longValue();
                    iZzA2 = zzje.zzA(i14 << 3) + 8;
                } else if (i15 == 2) {
                    zzix zzixVar = (zzix) this.zzd[i12];
                    int iZzA4 = zzje.zzA(i14 << 3);
                    int iZzd = zzixVar.zzd();
                    iZzA3 += iZzA4 + zzje.zzA(iZzd) + iZzd;
                } else if (i15 == 3) {
                    int iZzz = zzje.zzz(i14);
                    iZzA = iZzz + iZzz;
                    iZzB = ((zzmc) this.zzd[i12]).zza();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(zzkh.zza());
                    }
                    ((Integer) this.zzd[i12]).intValue();
                    iZzA2 = zzje.zzA(i14 << 3) + 4;
                }
                iZzA3 += iZzA2;
            } else {
                long jLongValue = ((Long) this.zzd[i12]).longValue();
                iZzA = zzje.zzA(i14 << 3);
                iZzB = zzje.zzB(jLongValue);
            }
            iZzA2 = iZzA + iZzB;
            iZzA3 += iZzA2;
        }
        this.zze = iZzA3;
        return iZzA3;
    }

    public final int zzb() {
        int i11 = this.zze;
        if (i11 != -1) {
            return i11;
        }
        int iZzA = 0;
        for (int i12 = 0; i12 < this.zzb; i12++) {
            int i13 = this.zzc[i12];
            zzix zzixVar = (zzix) this.zzd[i12];
            int iZzA2 = zzje.zzA(8);
            int iZzd = zzixVar.zzd();
            iZzA += iZzA2 + iZzA2 + zzje.zzA(16) + zzje.zzA(i13 >>> 3) + zzje.zzA(24) + zzje.zzA(iZzd) + iZzd;
        }
        this.zze = iZzA;
        return iZzA;
    }

    public final void zzf() {
        this.zzf = false;
    }

    final void zzg(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.zzb; i12++) {
            zzle.zzb(sb2, i11, String.valueOf(this.zzc[i12] >>> 3), this.zzd[i12]);
        }
    }

    final void zzh(int i11, Object obj) {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
        int i12 = this.zzb;
        int[] iArr = this.zzc;
        if (i12 == iArr.length) {
            int i13 = i12 + (i12 < 4 ? 8 : i12 >> 1);
            this.zzc = Arrays.copyOf(iArr, i13);
            this.zzd = Arrays.copyOf(this.zzd, i13);
        }
        int[] iArr2 = this.zzc;
        int i14 = this.zzb;
        iArr2[i14] = i11;
        this.zzd[i14] = obj;
        this.zzb = i14 + 1;
    }

    public final void zzi(zzjf zzjfVar) throws IOException {
        if (this.zzb != 0) {
            for (int i11 = 0; i11 < this.zzb; i11++) {
                int i12 = this.zzc[i11];
                Object obj = this.zzd[i11];
                int i13 = i12 >>> 3;
                int i14 = i12 & 7;
                if (i14 == 0) {
                    zzjfVar.zzt(i13, ((Long) obj).longValue());
                } else if (i14 == 1) {
                    zzjfVar.zzm(i13, ((Long) obj).longValue());
                } else if (i14 == 2) {
                    zzjfVar.zzd(i13, (zzix) obj);
                } else if (i14 == 3) {
                    zzjfVar.zzE(i13);
                    ((zzmc) obj).zzi(zzjfVar);
                    zzjfVar.zzh(i13);
                } else {
                    if (i14 != 5) {
                        throw new RuntimeException(zzkh.zza());
                    }
                    zzjfVar.zzk(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzmc() {
        this(0, new int[8], new Object[8], true);
    }
}
