package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjx {
    private static final zzjy zzabz;

    static {
        zzabz = (!(zzju.zzik() && zzju.zzil()) || zzff.zzds()) ? new zzkb() : new zzkd();
    }

    static int zza(CharSequence charSequence) {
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
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i12) < 65536) {
                                throw new zzka(i12, length2);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzbx(int i11) {
        if (i11 > -12) {
            return -1;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzd(int i11, int i12, int i13) {
        if (i11 > -12 || i12 > -65 || i13 > -65) {
            return -1;
        }
        return (i11 ^ (i12 << 8)) ^ (i13 << 16);
    }

    public static boolean zzf(byte[] bArr, int i11, int i12) {
        return zzabz.zzf(bArr, i11, i12);
    }

    public static boolean zzg(byte[] bArr) {
        return zzabz.zzf(bArr, 0, bArr.length);
    }

    static String zzh(byte[] bArr, int i11, int i12) throws zzhh {
        return zzabz.zzh(bArr, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzv(int i11, int i12) {
        if (i11 > -12 || i12 > -65) {
            return -1;
        }
        return i11 ^ (i12 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzg(byte[] bArr, int i11, int i12) {
        byte b11 = bArr[i11 - 1];
        int i13 = i12 - i11;
        if (i13 == 0) {
            return zzbx(b11);
        }
        if (i13 == 1) {
            return zzv(b11, bArr[i11]);
        }
        if (i13 == 2) {
            return zzd(b11, bArr[i11], bArr[i11 + 1]);
        }
        throw new AssertionError();
    }

    static int zza(CharSequence charSequence, byte[] bArr, int i11, int i12) {
        return zzabz.zzb(charSequence, bArr, i11, i12);
    }
}
