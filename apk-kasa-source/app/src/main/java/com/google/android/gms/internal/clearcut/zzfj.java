package com.google.android.gms.internal.clearcut;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class zzfj extends zzfg {
    zzfj() {
    }

    private static int zza(byte[] bArr, int i11, long j11, int i12) {
        if (i12 == 0) {
            return zzff.zzam(i11);
        }
        if (i12 == 1) {
            return zzff.zzp(i11, zzfd.zza(bArr, j11));
        }
        if (i12 == 2) {
            return zzff.zzd(i11, zzfd.zza(bArr, j11), zzfd.zza(bArr, j11 + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008f, code lost:
    
        return -1;
     */
    @Override // com.google.android.gms.internal.clearcut.zzfg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int zzb(int r18, byte[] r19, int r20, int r21) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzfj.zzb(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.clearcut.zzfg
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
            zzfd.zza(bArr, j14, (byte) cCharAt);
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
                zzfd.zza(bArr, j14, (byte) cCharAt3);
                j13 = j11;
                j12 = j16;
                c12 = c11;
            } else if (cCharAt3 < 2048 && j14 <= j15 - 2) {
                long j17 = j14 + j11;
                zzfd.zza(bArr, j14, (byte) ((cCharAt3 >>> 6) | 960));
                long j18 = j17 + j11;
                zzfd.zza(bArr, j17, (byte) ((cCharAt3 & '?') | 128));
                long j19 = j11;
                c12 = 128;
                j12 = j18;
                j13 = j19;
            } else {
                if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j14 > j15 - 3) {
                    if (j14 > j15 - 4) {
                        if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i13 = i14 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i13)))) {
                            throw new zzfi(i14, length);
                        }
                        StringBuilder sb3 = new StringBuilder(46);
                        sb3.append("Failed writing ");
                        sb3.append(cCharAt3);
                        sb3.append(" at index ");
                        sb3.append(j14);
                        throw new ArrayIndexOutOfBoundsException(sb3.toString());
                    }
                    int i15 = i14 + 1;
                    if (i15 != length) {
                        char cCharAt4 = charSequence.charAt(i15);
                        if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                            long j21 = j14 + 1;
                            zzfd.zza(bArr, j14, (byte) ((codePoint >>> 18) | 240));
                            long j22 = j21 + 1;
                            c12 = 128;
                            zzfd.zza(bArr, j21, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j23 = j22 + 1;
                            zzfd.zza(bArr, j22, (byte) (((codePoint >>> 6) & 63) | 128));
                            j13 = 1;
                            j12 = j23 + 1;
                            zzfd.zza(bArr, j23, (byte) ((codePoint & 63) | 128));
                            i14 = i15;
                        } else {
                            i14 = i15;
                        }
                    }
                    throw new zzfi(i14 - 1, length);
                }
                long j24 = j14 + j11;
                zzfd.zza(bArr, j14, (byte) ((cCharAt3 >>> '\f') | 480));
                long j25 = j24 + j11;
                zzfd.zza(bArr, j24, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                zzfd.zza(bArr, j25, (byte) ((cCharAt3 & '?') | 128));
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

    @Override // com.google.android.gms.internal.clearcut.zzfg
    final void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        char c11;
        int i11;
        long j11;
        int i12;
        int i13;
        long j12;
        char c12;
        char cCharAt;
        ByteBuffer byteBuffer2 = byteBuffer;
        long jZzb = zzfd.zzb(byteBuffer);
        long jPosition = ((long) byteBuffer.position()) + jZzb;
        long jLimit = ((long) byteBuffer.limit()) + jZzb;
        int length = charSequence.length();
        if (length > jLimit - jPosition) {
            char cCharAt2 = charSequence.charAt(length - 1);
            int iLimit = byteBuffer.limit();
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Failed writing ");
            sb2.append(cCharAt2);
            sb2.append(" at index ");
            sb2.append(iLimit);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        int i14 = 0;
        while (true) {
            c11 = 128;
            if (i14 >= length || (cCharAt = charSequence.charAt(i14)) >= 128) {
                break;
            }
            zzfd.zza(jPosition, (byte) cCharAt);
            i14++;
            jPosition++;
        }
        if (i14 == length) {
            i11 = (int) (jPosition - jZzb);
        } else {
            while (i14 < length) {
                char cCharAt3 = charSequence.charAt(i14);
                if (cCharAt3 >= c11 || jPosition >= jLimit) {
                    if (cCharAt3 >= 2048 || jPosition > jLimit - 2) {
                        j11 = jZzb;
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || jPosition > jLimit - 3) {
                            if (jPosition > jLimit - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i12 = i14 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i12)))) {
                                    throw new zzfi(i14, length);
                                }
                                StringBuilder sb3 = new StringBuilder(46);
                                sb3.append("Failed writing ");
                                sb3.append(cCharAt3);
                                sb3.append(" at index ");
                                sb3.append(jPosition);
                                throw new ArrayIndexOutOfBoundsException(sb3.toString());
                            }
                            i13 = i14 + 1;
                            if (i13 != length) {
                                char cCharAt4 = charSequence.charAt(i13);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    j12 = jLimit;
                                    long j13 = jPosition + 1;
                                    zzfd.zza(jPosition, (byte) ((codePoint >>> 18) | 240));
                                    long j14 = j13 + 1;
                                    c12 = 128;
                                    zzfd.zza(j13, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j15 = j14 + 1;
                                    zzfd.zza(j14, (byte) (((codePoint >>> 6) & 63) | 128));
                                    zzfd.zza(j15, (byte) ((codePoint & 63) | 128));
                                    jPosition = j15 + 1;
                                } else {
                                    i14 = i13;
                                }
                            }
                            throw new zzfi(i14 - 1, length);
                        }
                        long j16 = jPosition + 1;
                        zzfd.zza(jPosition, (byte) ((cCharAt3 >>> '\f') | 480));
                        long j17 = j16 + 1;
                        zzfd.zza(j16, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        zzfd.zza(j17, (byte) ((cCharAt3 & '?') | 128));
                        jPosition = j17 + 1;
                    } else {
                        j11 = jZzb;
                        long j18 = jPosition + 1;
                        zzfd.zza(jPosition, (byte) ((cCharAt3 >>> 6) | 960));
                        zzfd.zza(j18, (byte) ((cCharAt3 & '?') | 128));
                        jPosition = j18 + 1;
                    }
                    j12 = jLimit;
                    i13 = i14;
                    c12 = 128;
                } else {
                    zzfd.zza(jPosition, (byte) cCharAt3);
                    j12 = jLimit;
                    i13 = i14;
                    c12 = c11;
                    jPosition++;
                    j11 = jZzb;
                }
                c11 = c12;
                jZzb = j11;
                jLimit = j12;
                i14 = i13 + 1;
            }
            i11 = (int) (jPosition - jZzb);
            byteBuffer2 = byteBuffer;
        }
        byteBuffer2.position(i11);
    }
}
