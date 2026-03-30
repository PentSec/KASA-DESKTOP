package com.google.android.gms.internal.vision;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkb extends zzjy {
    zzkb() {
    }

    @Override // com.google.android.gms.internal.vision.zzjy
    final int zzb(int i11, byte[] bArr, int i12, int i13) {
        while (i12 < i13 && bArr[i12] >= 0) {
            i12++;
        }
        if (i12 >= i13) {
            return 0;
        }
        while (i12 < i13) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 < 0) {
                if (b11 < -32) {
                    if (i14 >= i13) {
                        return b11;
                    }
                    if (b11 >= -62) {
                        i12 = i14 + 1;
                        if (bArr[i14] > -65) {
                        }
                    }
                    return -1;
                }
                if (b11 >= -16) {
                    if (i14 >= i13 - 2) {
                        return zzjx.zzg(bArr, i14, i13);
                    }
                    int i15 = i14 + 1;
                    byte b12 = bArr[i14];
                    if (b12 <= -65 && (((b11 << BinaryMemcacheOpcodes.TOUCH) + (b12 + 112)) >> 30) == 0) {
                        int i16 = i15 + 1;
                        if (bArr[i15] <= -65) {
                            i14 = i16 + 1;
                            if (bArr[i16] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i14 >= i13 - 1) {
                    return zzjx.zzg(bArr, i14, i13);
                }
                int i17 = i14 + 1;
                byte b13 = bArr[i14];
                if (b13 <= -65 && ((b11 != -32 || b13 >= -96) && (b11 != -19 || b13 < -96))) {
                    i12 = i17 + 1;
                    if (bArr[i17] > -65) {
                    }
                }
                return -1;
            }
            i12 = i14;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.vision.zzjy
    final String zzh(byte[] bArr, int i11, int i12) throws zzhh {
        if ((i11 | i12 | ((bArr.length - i11) - i12)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        int i13 = i11 + i12;
        char[] cArr = new char[i12];
        int i14 = 0;
        while (i11 < i13) {
            byte b11 = bArr[i11];
            if (!zzjz.zzd(b11)) {
                break;
            }
            i11++;
            zzjz.zza(b11, cArr, i14);
            i14++;
        }
        int i15 = i14;
        while (i11 < i13) {
            int i16 = i11 + 1;
            byte b12 = bArr[i11];
            if (zzjz.zzd(b12)) {
                int i17 = i15 + 1;
                zzjz.zza(b12, cArr, i15);
                while (i16 < i13) {
                    byte b13 = bArr[i16];
                    if (!zzjz.zzd(b13)) {
                        break;
                    }
                    i16++;
                    zzjz.zza(b13, cArr, i17);
                    i17++;
                }
                i11 = i16;
                i15 = i17;
            } else if (zzjz.zze(b12)) {
                if (i16 >= i13) {
                    throw zzhh.zzgu();
                }
                zzjz.zza(b12, bArr[i16], cArr, i15);
                i11 = i16 + 1;
                i15++;
            } else if (zzjz.zzf(b12)) {
                if (i16 >= i13 - 1) {
                    throw zzhh.zzgu();
                }
                int i18 = i16 + 1;
                zzjz.zza(b12, bArr[i16], bArr[i18], cArr, i15);
                i11 = i18 + 1;
                i15++;
            } else {
                if (i16 >= i13 - 2) {
                    throw zzhh.zzgu();
                }
                int i19 = i16 + 1;
                byte b14 = bArr[i16];
                int i21 = i19 + 1;
                zzjz.zza(b12, b14, bArr[i19], bArr[i21], cArr, i15);
                i11 = i21 + 1;
                i15 = i15 + 1 + 1;
            }
        }
        return new String(cArr, 0, i15);
    }

    @Override // com.google.android.gms.internal.vision.zzjy
    final int zzb(CharSequence charSequence, byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        char cCharAt;
        int length = charSequence.length();
        int i16 = i12 + i11;
        int i17 = 0;
        while (i17 < length && (i15 = i17 + i11) < i16 && (cCharAt = charSequence.charAt(i17)) < 128) {
            bArr[i15] = (byte) cCharAt;
            i17++;
        }
        if (i17 == length) {
            return i11 + length;
        }
        int i18 = i11 + i17;
        while (i17 < length) {
            char cCharAt2 = charSequence.charAt(i17);
            if (cCharAt2 >= 128 || i18 >= i16) {
                if (cCharAt2 < 2048 && i18 <= i16 - 2) {
                    int i19 = i18 + 1;
                    bArr[i18] = (byte) ((cCharAt2 >>> 6) | 960);
                    i18 = i19 + 1;
                    bArr[i19] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i18 > i16 - 3) {
                        if (i18 <= i16 - 4) {
                            int i21 = i17 + 1;
                            if (i21 != charSequence.length()) {
                                char cCharAt3 = charSequence.charAt(i21);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i22 = i18 + 1;
                                    bArr[i18] = (byte) ((codePoint >>> 18) | 240);
                                    int i23 = i22 + 1;
                                    bArr[i22] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i24 = i23 + 1;
                                    bArr[i23] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i18 = i24 + 1;
                                    bArr[i24] = (byte) ((codePoint & 63) | 128);
                                    i17 = i21;
                                } else {
                                    i17 = i21;
                                }
                            }
                            throw new zzka(i17 - 1, length);
                        }
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i14 = i17 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i14)))) {
                            throw new zzka(i17, length);
                        }
                        StringBuilder sb2 = new StringBuilder(37);
                        sb2.append("Failed writing ");
                        sb2.append(cCharAt2);
                        sb2.append(" at index ");
                        sb2.append(i18);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    int i25 = i18 + 1;
                    bArr[i18] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i26 = i25 + 1;
                    bArr[i25] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i13 = i26 + 1;
                    bArr[i26] = (byte) ((cCharAt2 & '?') | 128);
                }
                i17++;
            } else {
                i13 = i18 + 1;
                bArr[i18] = (byte) cCharAt2;
            }
            i18 = i13;
            i17++;
        }
        return i18;
    }
}
