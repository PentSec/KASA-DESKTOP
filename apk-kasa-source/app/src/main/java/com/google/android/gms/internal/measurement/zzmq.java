package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzmq {
    private static final zzmn zza;

    static {
        if (zzml.zzx() && zzml.zzy()) {
            int i11 = zzij.zza;
        }
        zza = new zzmo();
    }

    static /* synthetic */ int zza(byte[] bArr, int i11, int i12) {
        byte b11 = bArr[i11 - 1];
        int i13 = i12 - i11;
        if (i13 != 0) {
            if (i13 == 1) {
                byte b12 = bArr[i11];
                if (b11 <= -12 && b12 <= -65) {
                    return b11 ^ (b12 << 8);
                }
            } else {
                if (i13 != 2) {
                    throw new AssertionError();
                }
                byte b13 = bArr[i11];
                byte b14 = bArr[i11 + 1];
                if (b11 <= -12 && b13 <= -65 && b14 <= -65) {
                    return ((b13 << 8) ^ b11) ^ (b14 << 16);
                }
            }
        } else if (b11 <= -12) {
            return b11;
        }
        return -1;
    }

    static int zzb(CharSequence charSequence, byte[] bArr, int i11, int i12) {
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
                    if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i18 > i16 - 3) {
                        if (i18 > i16 - 4) {
                            if (cCharAt2 >= 55296 && cCharAt2 <= 57343 && ((i14 = i17 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i14)))) {
                                throw new zzmp(i17, length);
                            }
                            StringBuilder sb2 = new StringBuilder(37);
                            sb2.append("Failed writing ");
                            sb2.append(cCharAt2);
                            sb2.append(" at index ");
                            sb2.append(i18);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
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
                        throw new zzmp(i17 - 1, length);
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

    static int zzc(CharSequence charSequence) {
        int length = charSequence.length();
        int i11 = 0;
        int i12 = 0;
        while (i12 < length && charSequence.charAt(i12) < 128) {
            i12++;
        }
        int i13 = length;
        while (true) {
            if (i12 >= length) {
                break;
            }
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt < 2048) {
                i13 += (127 - cCharAt) >>> 31;
                i12++;
            } else {
                int length2 = charSequence.length();
                while (i12 < length2) {
                    char cCharAt2 = charSequence.charAt(i12);
                    if (cCharAt2 < 2048) {
                        i11 += (127 - cCharAt2) >>> 31;
                    } else {
                        i11 += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i12) < 65536) {
                                throw new zzmp(i12, length2);
                            }
                            i12++;
                        }
                    }
                    i12++;
                }
                i13 += i11;
            }
        }
        if (i13 >= length) {
            return i13;
        }
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(((long) i13) + 4294967296L);
        throw new IllegalArgumentException(sb2.toString());
    }

    static String zzd(byte[] bArr, int i11, int i12) throws zzkh {
        int length = bArr.length;
        if ((i11 | i12 | ((length - i11) - i12)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        int i13 = i11 + i12;
        char[] cArr = new char[i12];
        int i14 = 0;
        while (i11 < i13) {
            byte b11 = bArr[i11];
            if (!zzmm.zzd(b11)) {
                break;
            }
            i11++;
            cArr[i14] = (char) b11;
            i14++;
        }
        while (i11 < i13) {
            int i15 = i11 + 1;
            byte b12 = bArr[i11];
            if (zzmm.zzd(b12)) {
                int i16 = i14 + 1;
                cArr[i14] = (char) b12;
                i11 = i15;
                while (true) {
                    i14 = i16;
                    if (i11 < i13) {
                        byte b13 = bArr[i11];
                        if (!zzmm.zzd(b13)) {
                            break;
                        }
                        i11++;
                        i16 = i14 + 1;
                        cArr[i14] = (char) b13;
                    }
                }
            } else if (b12 < -32) {
                if (i15 >= i13) {
                    throw zzkh.zzc();
                }
                zzmm.zzb(b12, bArr[i15], cArr, i14);
                i11 = i15 + 1;
                i14++;
            } else if (b12 < -16) {
                if (i15 >= i13 - 1) {
                    throw zzkh.zzc();
                }
                int i17 = i15 + 1;
                zzmm.zzc(b12, bArr[i15], bArr[i17], cArr, i14);
                i11 = i17 + 1;
                i14++;
            } else {
                if (i15 >= i13 - 2) {
                    throw zzkh.zzc();
                }
                int i18 = i15 + 1;
                int i19 = i18 + 1;
                zzmm.zza(b12, bArr[i15], bArr[i18], bArr[i19], cArr, i14);
                i14 += 2;
                i11 = i19 + 1;
            }
        }
        return new String(cArr, 0, i14);
    }

    public static boolean zze(byte[] bArr) {
        return zza.zzb(bArr, 0, bArr.length);
    }

    public static boolean zzf(byte[] bArr, int i11, int i12) {
        return zza.zzb(bArr, i11, i12);
    }
}
