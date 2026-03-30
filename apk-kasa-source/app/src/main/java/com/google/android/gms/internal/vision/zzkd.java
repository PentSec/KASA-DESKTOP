package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkd extends zzjy {
    zzkd() {
    }

    private static int zza(byte[] bArr, int i11, long j11, int i12) {
        if (i12 == 0) {
            return zzjx.zzbx(i11);
        }
        if (i12 == 1) {
            return zzjx.zzv(i11, zzju.zza(bArr, j11));
        }
        if (i12 == 2) {
            return zzjx.zzd(i11, zzju.zza(bArr, j11), zzju.zza(bArr, j11 + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008f, code lost:
    
        return -1;
     */
    @Override // com.google.android.gms.internal.vision.zzjy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int zzb(int r18, byte[] r19, int r20, int r21) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzkd.zzb(int, byte[], int, int):int");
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
            byte bZza = zzju.zza(bArr, i11);
            if (!zzjz.zzd(bZza)) {
                break;
            }
            i11++;
            zzjz.zza(bZza, cArr, i14);
            i14++;
        }
        int i15 = i14;
        while (i11 < i13) {
            int i16 = i11 + 1;
            byte bZza2 = zzju.zza(bArr, i11);
            if (zzjz.zzd(bZza2)) {
                int i17 = i15 + 1;
                zzjz.zza(bZza2, cArr, i15);
                while (i16 < i13) {
                    byte bZza3 = zzju.zza(bArr, i16);
                    if (!zzjz.zzd(bZza3)) {
                        break;
                    }
                    i16++;
                    zzjz.zza(bZza3, cArr, i17);
                    i17++;
                }
                i11 = i16;
                i15 = i17;
            } else if (zzjz.zze(bZza2)) {
                if (i16 >= i13) {
                    throw zzhh.zzgu();
                }
                zzjz.zza(bZza2, zzju.zza(bArr, i16), cArr, i15);
                i11 = i16 + 1;
                i15++;
            } else if (zzjz.zzf(bZza2)) {
                if (i16 >= i13 - 1) {
                    throw zzhh.zzgu();
                }
                int i18 = i16 + 1;
                zzjz.zza(bZza2, zzju.zza(bArr, i16), zzju.zza(bArr, i18), cArr, i15);
                i11 = i18 + 1;
                i15++;
            } else {
                if (i16 >= i13 - 2) {
                    throw zzhh.zzgu();
                }
                int i19 = i16 + 1;
                byte bZza4 = zzju.zza(bArr, i16);
                int i21 = i19 + 1;
                zzjz.zza(bZza2, bZza4, zzju.zza(bArr, i19), zzju.zza(bArr, i21), cArr, i15);
                i11 = i21 + 1;
                i15 = i15 + 1 + 1;
            }
        }
        return new String(cArr, 0, i15);
    }

    @Override // com.google.android.gms.internal.vision.zzjy
    final int zzb(CharSequence charSequence, byte[] bArr, int i11, int i12) {
        char c11;
        long j11;
        long j12;
        long j13;
        char c12;
        int i13;
        char cCharAt;
        long j14 = i11;
        long j15 = ((long) i12) + j14;
        int length = charSequence.length();
        if (length > i12 || bArr.length - i12 < i11) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Failed writing ");
            sb2.append(cCharAt2);
            sb2.append(" at index ");
            sb2.append(i11 + i12);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        int i14 = 0;
        while (true) {
            c11 = 128;
            j11 = 1;
            if (i14 >= length || (cCharAt = charSequence.charAt(i14)) >= 128) {
                break;
            }
            zzju.zza(bArr, j14, (byte) cCharAt);
            i14++;
            j14 = 1 + j14;
        }
        if (i14 == length) {
            return (int) j14;
        }
        while (i14 < length) {
            char cCharAt3 = charSequence.charAt(i14);
            if (cCharAt3 < c11 && j14 < j15) {
                long j16 = j14 + j11;
                zzju.zza(bArr, j14, (byte) cCharAt3);
                j13 = j11;
                j12 = j16;
                c12 = c11;
            } else if (cCharAt3 < 2048 && j14 <= j15 - 2) {
                long j17 = j14 + j11;
                zzju.zza(bArr, j14, (byte) ((cCharAt3 >>> 6) | 960));
                long j18 = j17 + j11;
                zzju.zza(bArr, j17, (byte) ((cCharAt3 & '?') | 128));
                long j19 = j11;
                c12 = 128;
                j12 = j18;
                j13 = j19;
            } else {
                if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j14 > j15 - 3) {
                    if (j14 <= j15 - 4) {
                        int i15 = i14 + 1;
                        if (i15 != length) {
                            char cCharAt4 = charSequence.charAt(i15);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                long j21 = j14 + 1;
                                zzju.zza(bArr, j14, (byte) ((codePoint >>> 18) | 240));
                                long j22 = j21 + 1;
                                c12 = 128;
                                zzju.zza(bArr, j21, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j23 = j22 + 1;
                                zzju.zza(bArr, j22, (byte) (((codePoint >>> 6) & 63) | 128));
                                j13 = 1;
                                j12 = j23 + 1;
                                zzju.zza(bArr, j23, (byte) ((codePoint & 63) | 128));
                                i14 = i15;
                            } else {
                                i14 = i15;
                            }
                        }
                        throw new zzka(i14 - 1, length);
                    }
                    if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i13 = i14 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i13)))) {
                        throw new zzka(i14, length);
                    }
                    StringBuilder sb3 = new StringBuilder(46);
                    sb3.append("Failed writing ");
                    sb3.append(cCharAt3);
                    sb3.append(" at index ");
                    sb3.append(j14);
                    throw new ArrayIndexOutOfBoundsException(sb3.toString());
                }
                long j24 = j14 + j11;
                zzju.zza(bArr, j14, (byte) ((cCharAt3 >>> '\f') | 480));
                long j25 = j24 + j11;
                zzju.zza(bArr, j24, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                zzju.zza(bArr, j25, (byte) ((cCharAt3 & '?') | 128));
                j12 = j25 + 1;
                j13 = 1;
                c12 = 128;
            }
            i14++;
            c11 = c12;
            long j26 = j13;
            j14 = j12;
            j11 = j26;
        }
        return (int) j14;
    }
}
