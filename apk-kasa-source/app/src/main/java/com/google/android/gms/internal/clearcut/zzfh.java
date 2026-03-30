package com.google.android.gms.internal.clearcut;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class zzfh extends zzfg {
    zzfh() {
    }

    @Override // com.google.android.gms.internal.clearcut.zzfg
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
                        return zzff.zzf(bArr, i14, i13);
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
                    return zzff.zzf(bArr, i14, i13);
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

    @Override // com.google.android.gms.internal.clearcut.zzfg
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
                        if (i18 > i16 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i14 = i17 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i14)))) {
                                throw new zzfi(i17, length);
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
                        throw new zzfi(i17 - 1, length);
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

    @Override // com.google.android.gms.internal.clearcut.zzfg
    final void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        zzfg.zzc(charSequence, byteBuffer);
    }
}
