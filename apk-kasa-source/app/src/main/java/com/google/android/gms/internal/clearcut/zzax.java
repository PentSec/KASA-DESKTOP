package com.google.android.gms.internal.clearcut;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzax {
    static int zza(int i11, byte[] bArr, int i12, int i13, zzay zzayVar) throws zzco {
        if ((i11 >>> 3) == 0) {
            throw zzco.zzbm();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            return zzb(bArr, i12, zzayVar);
        }
        if (i14 == 1) {
            return i12 + 8;
        }
        if (i14 == 2) {
            return zza(bArr, i12, zzayVar) + zzayVar.zzfd;
        }
        if (i14 != 3) {
            if (i14 == 5) {
                return i12 + 4;
            }
            throw zzco.zzbm();
        }
        int i15 = (i11 & (-8)) | 4;
        int i16 = 0;
        while (i12 < i13) {
            i12 = zza(bArr, i12, zzayVar);
            i16 = zzayVar.zzfd;
            if (i16 == i15) {
                break;
            }
            i12 = zza(i16, bArr, i12, i13, zzayVar);
        }
        if (i12 > i13 || i16 != i15) {
            throw zzco.zzbo();
        }
        return i12;
    }

    static int zzb(byte[] bArr, int i11, zzay zzayVar) {
        int i12 = i11 + 1;
        long j11 = bArr[i11];
        if (j11 >= 0) {
            zzayVar.zzfe = j11;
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
        zzayVar.zzfe = j12;
        return i13;
    }

    static int zzc(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    static int zzd(byte[] bArr, int i11, zzay zzayVar) throws IOException {
        int iZza = zza(bArr, i11, zzayVar);
        int i12 = zzayVar.zzfd;
        if (i12 == 0) {
            zzayVar.zzff = "";
            return iZza;
        }
        int i13 = iZza + i12;
        if (!zzff.zze(bArr, iZza, i13)) {
            throw zzco.zzbp();
        }
        zzayVar.zzff = new String(bArr, iZza, i12, zzci.UTF_8);
        return i13;
    }

    static double zze(byte[] bArr, int i11) {
        return Double.longBitsToDouble(zzd(bArr, i11));
    }

    static float zzf(byte[] bArr, int i11) {
        return Float.intBitsToFloat(zzc(bArr, i11));
    }

    static int zza(int i11, byte[] bArr, int i12, int i13, zzcn<?> zzcnVar, zzay zzayVar) {
        zzch zzchVar = (zzch) zzcnVar;
        int iZza = zza(bArr, i12, zzayVar);
        while (true) {
            zzchVar.zzac(zzayVar.zzfd);
            if (iZza >= i13) {
                break;
            }
            int iZza2 = zza(bArr, iZza, zzayVar);
            if (i11 != zzayVar.zzfd) {
                break;
            }
            iZza = zza(bArr, iZza2, zzayVar);
        }
        return iZza;
    }

    static int zzc(byte[] bArr, int i11, zzay zzayVar) {
        int iZza = zza(bArr, i11, zzayVar);
        int i12 = zzayVar.zzfd;
        if (i12 == 0) {
            zzayVar.zzff = "";
            return iZza;
        }
        zzayVar.zzff = new String(bArr, iZza, i12, zzci.UTF_8);
        return iZza + i12;
    }

    static long zzd(byte[] bArr, int i11) {
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    static int zze(byte[] bArr, int i11, zzay zzayVar) {
        int iZza = zza(bArr, i11, zzayVar);
        int i12 = zzayVar.zzfd;
        if (i12 == 0) {
            zzayVar.zzff = zzbb.zzfi;
            return iZza;
        }
        zzayVar.zzff = zzbb.zzb(bArr, iZza, i12);
        return iZza + i12;
    }

    static int zza(int i11, byte[] bArr, int i12, int i13, zzey zzeyVar, zzay zzayVar) throws IOException {
        if ((i11 >>> 3) == 0) {
            throw zzco.zzbm();
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            int iZzb = zzb(bArr, i12, zzayVar);
            zzeyVar.zzb(i11, Long.valueOf(zzayVar.zzfe));
            return iZzb;
        }
        if (i14 == 1) {
            zzeyVar.zzb(i11, Long.valueOf(zzd(bArr, i12)));
            return i12 + 8;
        }
        if (i14 == 2) {
            int iZza = zza(bArr, i12, zzayVar);
            int i15 = zzayVar.zzfd;
            zzeyVar.zzb(i11, i15 == 0 ? zzbb.zzfi : zzbb.zzb(bArr, iZza, i15));
            return iZza + i15;
        }
        if (i14 != 3) {
            if (i14 != 5) {
                throw zzco.zzbm();
            }
            zzeyVar.zzb(i11, Integer.valueOf(zzc(bArr, i12)));
            return i12 + 4;
        }
        zzey zzeyVarZzeb = zzey.zzeb();
        int i16 = (i11 & (-8)) | 4;
        int i17 = 0;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            int iZza2 = zza(bArr, i12, zzayVar);
            int i18 = zzayVar.zzfd;
            i17 = i18;
            if (i18 == i16) {
                i12 = iZza2;
                break;
            }
            int iZza3 = zza(i17, bArr, iZza2, i13, zzeyVarZzeb, zzayVar);
            i17 = i18;
            i12 = iZza3;
        }
        if (i12 > i13 || i17 != i16) {
            throw zzco.zzbo();
        }
        zzeyVar.zzb(i11, zzeyVarZzeb);
        return i12;
    }

    static int zza(int i11, byte[] bArr, int i12, zzay zzayVar) {
        int i13;
        int i14;
        int i15 = i11 & BR.liveTagVisible;
        int i16 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 < 0) {
            int i17 = i15 | ((b11 & 127) << 7);
            int i18 = i16 + 1;
            byte b12 = bArr[i16];
            if (b12 >= 0) {
                i13 = b12 << 14;
            } else {
                i15 = i17 | ((b12 & 127) << 14);
                i16 = i18 + 1;
                byte b13 = bArr[i18];
                if (b13 >= 0) {
                    i14 = b13 << BinaryMemcacheOpcodes.INCREMENTQ;
                } else {
                    i17 = i15 | ((b13 & 127) << 21);
                    i18 = i16 + 1;
                    byte b14 = bArr[i16];
                    if (b14 >= 0) {
                        i13 = b14 << BinaryMemcacheOpcodes.TOUCH;
                    } else {
                        int i19 = i17 | ((b14 & 127) << 28);
                        while (true) {
                            int i21 = i18 + 1;
                            if (bArr[i18] >= 0) {
                                zzayVar.zzfd = i19;
                                return i21;
                            }
                            i18 = i21;
                        }
                    }
                }
            }
            zzayVar.zzfd = i17 | i13;
            return i18;
        }
        i14 = b11 << 7;
        zzayVar.zzfd = i15 | i14;
        return i16;
    }

    static int zza(byte[] bArr, int i11, zzay zzayVar) {
        int i12 = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 < 0) {
            return zza(b11, bArr, i12, zzayVar);
        }
        zzayVar.zzfd = b11;
        return i12;
    }

    static int zza(byte[] bArr, int i11, zzcn<?> zzcnVar, zzay zzayVar) throws IOException {
        zzch zzchVar = (zzch) zzcnVar;
        int iZza = zza(bArr, i11, zzayVar);
        int i12 = zzayVar.zzfd + iZza;
        while (iZza < i12) {
            iZza = zza(bArr, iZza, zzayVar);
            zzchVar.zzac(zzayVar.zzfd);
        }
        if (iZza == i12) {
            return iZza;
        }
        throw zzco.zzbl();
    }
}
