package com.google.android.gms.internal.measurement;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzil {
    static int zza(byte[] bArr, int i11, zzik zzikVar) throws zzkh {
        int iZzj = zzj(bArr, i11, zzikVar);
        int i12 = zzikVar.zza;
        if (i12 < 0) {
            throw zzkh.zzd();
        }
        if (i12 > bArr.length - iZzj) {
            throw zzkh.zzf();
        }
        if (i12 == 0) {
            zzikVar.zzc = zzix.zzb;
            return iZzj;
        }
        zzikVar.zzc = zzix.zzl(bArr, iZzj, i12);
        return iZzj + i12;
    }

    static int zzb(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    static int zzc(zzln zzlnVar, byte[] bArr, int i11, int i12, int i13, zzik zzikVar) throws IOException {
        zzlf zzlfVar = (zzlf) zzlnVar;
        Object objZze = zzlfVar.zze();
        int iZzc = zzlfVar.zzc(objZze, bArr, i11, i12, i13, zzikVar);
        zzlfVar.zzf(objZze);
        zzikVar.zzc = objZze;
        return iZzc;
    }

    static int zzd(zzln zzlnVar, byte[] bArr, int i11, int i12, zzik zzikVar) throws IOException {
        int iZzk = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iZzk = zzk(i13, bArr, iZzk, zzikVar);
            i13 = zzikVar.zza;
        }
        int i14 = iZzk;
        if (i13 < 0 || i13 > i12 - i14) {
            throw zzkh.zzf();
        }
        Object objZze = zzlnVar.zze();
        int i15 = i13 + i14;
        zzlnVar.zzh(objZze, bArr, i14, i15, zzikVar);
        zzlnVar.zzf(objZze);
        zzikVar.zzc = objZze;
        return i15;
    }

    static int zze(zzln<?> zzlnVar, int i11, byte[] bArr, int i12, int i13, zzke<?> zzkeVar, zzik zzikVar) throws IOException {
        int iZzd = zzd(zzlnVar, bArr, i12, i13, zzikVar);
        zzkeVar.add(zzikVar.zzc);
        while (iZzd < i13) {
            int iZzj = zzj(bArr, iZzd, zzikVar);
            if (i11 != zzikVar.zza) {
                break;
            }
            iZzd = zzd(zzlnVar, bArr, iZzj, i13, zzikVar);
            zzkeVar.add(zzikVar.zzc);
        }
        return iZzd;
    }

    static int zzf(byte[] bArr, int i11, zzke<?> zzkeVar, zzik zzikVar) throws IOException {
        zzjy zzjyVar = (zzjy) zzkeVar;
        int iZzj = zzj(bArr, i11, zzikVar);
        int i12 = zzikVar.zza + iZzj;
        while (iZzj < i12) {
            iZzj = zzj(bArr, iZzj, zzikVar);
            zzjyVar.zzh(zzikVar.zza);
        }
        if (iZzj == i12) {
            return iZzj;
        }
        throw zzkh.zzf();
    }

    static int zzg(byte[] bArr, int i11, zzik zzikVar) throws zzkh {
        int iZzj = zzj(bArr, i11, zzikVar);
        int i12 = zzikVar.zza;
        if (i12 < 0) {
            throw zzkh.zzd();
        }
        if (i12 == 0) {
            zzikVar.zzc = "";
            return iZzj;
        }
        zzikVar.zzc = new String(bArr, iZzj, i12, zzkf.zzb);
        return iZzj + i12;
    }

    static int zzh(byte[] bArr, int i11, zzik zzikVar) throws zzkh {
        int iZzj = zzj(bArr, i11, zzikVar);
        int i12 = zzikVar.zza;
        if (i12 < 0) {
            throw zzkh.zzd();
        }
        if (i12 == 0) {
            zzikVar.zzc = "";
            return iZzj;
        }
        zzikVar.zzc = zzmq.zzd(bArr, iZzj, i12);
        return iZzj + i12;
    }

    static int zzi(int i11, byte[] bArr, int i12, int i13, zzmc zzmcVar, zzik zzikVar) throws zzkh {
        if ((i11 >>> 3) == 0) {
            throw zzkh.zzb();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            int iZzm = zzm(bArr, i12, zzikVar);
            zzmcVar.zzh(i11, Long.valueOf(zzikVar.zzb));
            return iZzm;
        }
        if (i14 == 1) {
            zzmcVar.zzh(i11, Long.valueOf(zzn(bArr, i12)));
            return i12 + 8;
        }
        if (i14 == 2) {
            int iZzj = zzj(bArr, i12, zzikVar);
            int i15 = zzikVar.zza;
            if (i15 < 0) {
                throw zzkh.zzd();
            }
            if (i15 > bArr.length - iZzj) {
                throw zzkh.zzf();
            }
            if (i15 == 0) {
                zzmcVar.zzh(i11, zzix.zzb);
            } else {
                zzmcVar.zzh(i11, zzix.zzl(bArr, iZzj, i15));
            }
            return iZzj + i15;
        }
        if (i14 != 3) {
            if (i14 != 5) {
                throw zzkh.zzb();
            }
            zzmcVar.zzh(i11, Integer.valueOf(zzb(bArr, i12)));
            return i12 + 4;
        }
        int i16 = (i11 & (-8)) | 4;
        zzmc zzmcVarZze = zzmc.zze();
        int i17 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iZzj2 = zzj(bArr, i12, zzikVar);
            int i18 = zzikVar.zza;
            if (i18 == i16) {
                i17 = i18;
                i12 = iZzj2;
                break;
            }
            i17 = i18;
            i12 = zzi(i18, bArr, iZzj2, i13, zzmcVarZze, zzikVar);
        }
        if (i12 > i13 || i17 != i16) {
            throw zzkh.zze();
        }
        zzmcVar.zzh(i11, zzmcVarZze);
        return i12;
    }

    static int zzj(byte[] bArr, int i11, zzik zzikVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return zzk(b11, bArr, i12, zzikVar);
        }
        zzikVar.zza = b11;
        return i12;
    }

    static int zzk(int i11, byte[] bArr, int i12, zzik zzikVar) {
        int i13 = i11 & BR.liveTagVisible;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            zzikVar.zza = i13 | (b11 << 7);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 7);
        int i16 = i14 + 1;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            zzikVar.zza = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 14);
        int i18 = i16 + 1;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            zzikVar.zza = i17 | (b13 << BinaryMemcacheOpcodes.INCREMENTQ);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 21);
        int i21 = i18 + 1;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            zzikVar.zza = i19 | (b14 << BinaryMemcacheOpcodes.TOUCH);
            return i21;
        }
        int i22 = i19 | ((b14 & 127) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                zzikVar.zza = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    static int zzl(int i11, byte[] bArr, int i12, int i13, zzke<?> zzkeVar, zzik zzikVar) {
        zzjy zzjyVar = (zzjy) zzkeVar;
        int iZzj = zzj(bArr, i12, zzikVar);
        zzjyVar.zzh(zzikVar.zza);
        while (iZzj < i13) {
            int iZzj2 = zzj(bArr, iZzj, zzikVar);
            if (i11 != zzikVar.zza) {
                break;
            }
            iZzj = zzj(bArr, iZzj2, zzikVar);
            zzjyVar.zzh(zzikVar.zza);
        }
        return iZzj;
    }

    static int zzm(byte[] bArr, int i11, zzik zzikVar) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 >= 0) {
            zzikVar.zzb = j11;
            return i12;
        }
        int i13 = i12 + 1;
        byte b11 = bArr[i12];
        long j12 = (j11 & 127) | (((long) (b11 & 127)) << 7);
        int i14 = 7;
        while (b11 < 0) {
            int i15 = i13 + 1;
            byte b12 = bArr[i13];
            i14 += 7;
            j12 |= ((long) (b12 & 127)) << i14;
            b11 = b12;
            i13 = i15;
        }
        zzikVar.zzb = j12;
        return i13;
    }

    static long zzn(byte[] bArr, int i11) {
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }
}
