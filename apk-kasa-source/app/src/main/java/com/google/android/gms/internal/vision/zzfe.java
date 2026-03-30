package com.google.android.gms.internal.vision;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfe {
    static int zza(byte[] bArr, int i11, zzfg zzfgVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return zza(b11, bArr, i12, zzfgVar);
        }
        zzfgVar.zzsd = b11;
        return i12;
    }

    static int zzb(byte[] bArr, int i11, zzfg zzfgVar) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 >= 0) {
            zzfgVar.zzse = j11;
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
        zzfgVar.zzse = j12;
        return i13;
    }

    static double zzc(byte[] bArr, int i11) {
        return Double.longBitsToDouble(zzb(bArr, i11));
    }

    static float zzd(byte[] bArr, int i11) {
        return Float.intBitsToFloat(zza(bArr, i11));
    }

    static int zze(byte[] bArr, int i11, zzfg zzfgVar) throws zzhh {
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd;
        if (i12 < 0) {
            throw zzhh.zzgo();
        }
        if (i12 > bArr.length - iZza) {
            throw zzhh.zzgn();
        }
        if (i12 == 0) {
            zzfgVar.zzsf = zzfm.zzsm;
            return iZza;
        }
        zzfgVar.zzsf = zzfm.zza(bArr, iZza, i12);
        return iZza + i12;
    }

    static int zzf(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzgg zzggVar = (zzgg) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            zzggVar.zzc(zzc(bArr, iZza));
            iZza += 8;
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zzg(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzfk zzfkVar = (zzfk) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            iZza = zzb(bArr, iZza, zzfgVar);
            zzfkVar.addBoolean(zzfgVar.zzse != 0);
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zzh(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzgz zzgzVar = (zzgz) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            iZza = zza(bArr, iZza, zzfgVar);
            zzgzVar.zzbm(zzfy.zzav(zzfgVar.zzsd));
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zzi(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzhv zzhvVar = (zzhv) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            iZza = zzb(bArr, iZza, zzfgVar);
            zzhvVar.zzac(zzfy.zzr(zzfgVar.zzse));
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zzc(byte[] bArr, int i11, zzfg zzfgVar) throws zzhh {
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd;
        if (i12 < 0) {
            throw zzhh.zzgo();
        }
        if (i12 == 0) {
            zzfgVar.zzsf = "";
            return iZza;
        }
        zzfgVar.zzsf = new String(bArr, iZza, i12, zzgy.UTF_8);
        return iZza + i12;
    }

    static int zzd(byte[] bArr, int i11, zzfg zzfgVar) throws zzhh {
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd;
        if (i12 < 0) {
            throw zzhh.zzgo();
        }
        if (i12 == 0) {
            zzfgVar.zzsf = "";
            return iZza;
        }
        zzfgVar.zzsf = zzjx.zzh(bArr, iZza, i12);
        return iZza + i12;
    }

    static int zza(int i11, byte[] bArr, int i12, zzfg zzfgVar) {
        int i13 = i11 & BR.liveTagVisible;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            zzfgVar.zzsd = i13 | (b11 << 7);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 7);
        int i16 = i14 + 1;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            zzfgVar.zzsd = i15 | (b12 << 14);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 14);
        int i18 = i16 + 1;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            zzfgVar.zzsd = i17 | (b13 << BinaryMemcacheOpcodes.INCREMENTQ);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 21);
        int i21 = i18 + 1;
        byte b14 = bArr[i18];
        if (b14 >= 0) {
            zzfgVar.zzsd = i19 | (b14 << BinaryMemcacheOpcodes.TOUCH);
            return i21;
        }
        int i22 = i19 | ((b14 & 127) << 28);
        while (true) {
            int i23 = i21 + 1;
            if (bArr[i21] >= 0) {
                zzfgVar.zzsd = i22;
                return i23;
            }
            i21 = i23;
        }
    }

    static long zzb(byte[] bArr, int i11) {
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    static int zzb(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzhv zzhvVar = (zzhv) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            iZza = zzb(bArr, iZza, zzfgVar);
            zzhvVar.zzac(zzfgVar.zzse);
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zzc(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzgz zzgzVar = (zzgz) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            zzgzVar.zzbm(zza(bArr, iZza));
            iZza += 4;
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zzd(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzhv zzhvVar = (zzhv) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            zzhvVar.zzac(zzb(bArr, iZza));
            iZza += 8;
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zze(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzgt zzgtVar = (zzgt) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            zzgtVar.zzu(zzd(bArr, iZza));
            iZza += 4;
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zza(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    static int zza(zziw zziwVar, byte[] bArr, int i11, int i12, zzfg zzfgVar) throws IOException {
        int iZza = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iZza = zza(i13, bArr, iZza, zzfgVar);
            i13 = zzfgVar.zzsd;
        }
        int i14 = iZza;
        if (i13 >= 0 && i13 <= i12 - i14) {
            Object objNewInstance = zziwVar.newInstance();
            int i15 = i13 + i14;
            zziwVar.zza(objNewInstance, bArr, i14, i15, zzfgVar);
            zziwVar.zzh(objNewInstance);
            zzfgVar.zzsf = objNewInstance;
            return i15;
        }
        throw zzhh.zzgn();
    }

    static int zza(zziw zziwVar, byte[] bArr, int i11, int i12, int i13, zzfg zzfgVar) throws IOException {
        zzil zzilVar = (zzil) zziwVar;
        Object objNewInstance = zzilVar.newInstance();
        int iZza = zzilVar.zza(objNewInstance, bArr, i11, i12, i13, zzfgVar);
        zzilVar.zzh(objNewInstance);
        zzfgVar.zzsf = objNewInstance;
        return iZza;
    }

    static int zza(int i11, byte[] bArr, int i12, int i13, zzhe<?> zzheVar, zzfg zzfgVar) {
        zzgz zzgzVar = (zzgz) zzheVar;
        int iZza = zza(bArr, i12, zzfgVar);
        zzgzVar.zzbm(zzfgVar.zzsd);
        while (iZza < i13) {
            int iZza2 = zza(bArr, iZza, zzfgVar);
            if (i11 != zzfgVar.zzsd) {
                break;
            }
            iZza = zza(bArr, iZza2, zzfgVar);
            zzgzVar.zzbm(zzfgVar.zzsd);
        }
        return iZza;
    }

    static int zza(byte[] bArr, int i11, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        zzgz zzgzVar = (zzgz) zzheVar;
        int iZza = zza(bArr, i11, zzfgVar);
        int i12 = zzfgVar.zzsd + iZza;
        while (iZza < i12) {
            iZza = zza(bArr, iZza, zzfgVar);
            zzgzVar.zzbm(zzfgVar.zzsd);
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzhh.zzgn();
    }

    static int zza(zziw<?> zziwVar, int i11, byte[] bArr, int i12, int i13, zzhe<?> zzheVar, zzfg zzfgVar) throws IOException {
        int iZza = zza(zziwVar, bArr, i12, i13, zzfgVar);
        zzheVar.add(zzfgVar.zzsf);
        while (iZza < i13) {
            int iZza2 = zza(bArr, iZza, zzfgVar);
            if (i11 != zzfgVar.zzsd) {
                break;
            }
            iZza = zza(zziwVar, bArr, iZza2, i13, zzfgVar);
            zzheVar.add(zzfgVar.zzsf);
        }
        return iZza;
    }

    static int zza(int i11, byte[] bArr, int i12, int i13, zzjr zzjrVar, zzfg zzfgVar) throws zzhh {
        if ((i11 >>> 3) == 0) {
            throw zzhh.zzgq();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            int iZzb = zzb(bArr, i12, zzfgVar);
            zzjrVar.zzb(i11, Long.valueOf(zzfgVar.zzse));
            return iZzb;
        }
        if (i14 == 1) {
            zzjrVar.zzb(i11, Long.valueOf(zzb(bArr, i12)));
            return i12 + 8;
        }
        if (i14 == 2) {
            int iZza = zza(bArr, i12, zzfgVar);
            int i15 = zzfgVar.zzsd;
            if (i15 >= 0) {
                if (i15 > bArr.length - iZza) {
                    throw zzhh.zzgn();
                }
                if (i15 == 0) {
                    zzjrVar.zzb(i11, zzfm.zzsm);
                } else {
                    zzjrVar.zzb(i11, zzfm.zza(bArr, iZza, i15));
                }
                return iZza + i15;
            }
            throw zzhh.zzgo();
        }
        if (i14 != 3) {
            if (i14 == 5) {
                zzjrVar.zzb(i11, Integer.valueOf(zza(bArr, i12)));
                return i12 + 4;
            }
            throw zzhh.zzgq();
        }
        zzjr zzjrVarZzii = zzjr.zzii();
        int i16 = (i11 & (-8)) | 4;
        int i17 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iZza2 = zza(bArr, i12, zzfgVar);
            int i18 = zzfgVar.zzsd;
            i17 = i18;
            if (i18 == i16) {
                i12 = iZza2;
                break;
            }
            int iZza3 = zza(i17, bArr, iZza2, i13, zzjrVarZzii, zzfgVar);
            i17 = i18;
            i12 = iZza3;
        }
        if (i12 <= i13 && i17 == i16) {
            zzjrVar.zzb(i11, zzjrVarZzii);
            return i12;
        }
        throw zzhh.zzgt();
    }

    static int zza(int i11, byte[] bArr, int i12, int i13, zzfg zzfgVar) throws zzhh {
        if ((i11 >>> 3) == 0) {
            throw zzhh.zzgq();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            return zzb(bArr, i12, zzfgVar);
        }
        if (i14 == 1) {
            return i12 + 8;
        }
        if (i14 == 2) {
            return zza(bArr, i12, zzfgVar) + zzfgVar.zzsd;
        }
        if (i14 != 3) {
            if (i14 == 5) {
                return i12 + 4;
            }
            throw zzhh.zzgq();
        }
        int i15 = (i11 & (-8)) | 4;
        int i16 = 0;
        while (i12 < i13) {
            i12 = zza(bArr, i12, zzfgVar);
            i16 = zzfgVar.zzsd;
            if (i16 == i15) {
                break;
            }
            i12 = zza(i16, bArr, i12, i13, zzfgVar);
        }
        if (i12 > i13 || i16 != i15) {
            throw zzhh.zzgt();
        }
        return i12;
    }
}
