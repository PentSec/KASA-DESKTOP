package com.google.android.gms.internal.clearcut;

import androidx.databinding.library.baseAdapters.BR;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzfg {
    zzfg() {
    }

    static void zzc(CharSequence charSequence, ByteBuffer byteBuffer) {
        int length = charSequence.length();
        int iPosition = byteBuffer.position();
        int i11 = 0;
        while (i11 < length) {
            try {
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt >= 128) {
                    break;
                }
                byteBuffer.put(iPosition + i11, (byte) cCharAt);
                i11++;
            } catch (IndexOutOfBoundsException unused) {
                int iPosition2 = byteBuffer.position() + Math.max(i11, (iPosition - byteBuffer.position()) + 1);
                char cCharAt2 = charSequence.charAt(i11);
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Failed writing ");
                sb2.append(cCharAt2);
                sb2.append(" at index ");
                sb2.append(iPosition2);
                throw new ArrayIndexOutOfBoundsException(sb2.toString());
            }
        }
        if (i11 == length) {
            byteBuffer.position(iPosition + i11);
            return;
        }
        iPosition += i11;
        while (i11 < length) {
            char cCharAt3 = charSequence.charAt(i11);
            if (cCharAt3 < 128) {
                byteBuffer.put(iPosition, (byte) cCharAt3);
            } else if (cCharAt3 < 2048) {
                int i12 = iPosition + 1;
                try {
                    byteBuffer.put(iPosition, (byte) ((cCharAt3 >>> 6) | BR.speedTagValue));
                    byteBuffer.put(i12, (byte) ((cCharAt3 & '?') | 128));
                    iPosition = i12;
                } catch (IndexOutOfBoundsException unused2) {
                    iPosition = i12;
                    int iPosition22 = byteBuffer.position() + Math.max(i11, (iPosition - byteBuffer.position()) + 1);
                    char cCharAt22 = charSequence.charAt(i11);
                    StringBuilder sb22 = new StringBuilder(37);
                    sb22.append("Failed writing ");
                    sb22.append(cCharAt22);
                    sb22.append(" at index ");
                    sb22.append(iPosition22);
                    throw new ArrayIndexOutOfBoundsException(sb22.toString());
                }
            } else {
                if (cCharAt3 >= 55296 && 57343 >= cCharAt3) {
                    int i13 = i11 + 1;
                    if (i13 != length) {
                        try {
                            char cCharAt4 = charSequence.charAt(i13);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                int i14 = iPosition + 1;
                                try {
                                    byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | 240));
                                    int i15 = i14 + 1;
                                    byteBuffer.put(i14, (byte) (((codePoint >>> 12) & 63) | 128));
                                    int i16 = i15 + 1;
                                    byteBuffer.put(i15, (byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put(i16, (byte) ((codePoint & 63) | 128));
                                    iPosition = i16;
                                    i11 = i13;
                                } catch (IndexOutOfBoundsException unused3) {
                                    iPosition = i14;
                                    i11 = i13;
                                    int iPosition222 = byteBuffer.position() + Math.max(i11, (iPosition - byteBuffer.position()) + 1);
                                    char cCharAt222 = charSequence.charAt(i11);
                                    StringBuilder sb222 = new StringBuilder(37);
                                    sb222.append("Failed writing ");
                                    sb222.append(cCharAt222);
                                    sb222.append(" at index ");
                                    sb222.append(iPosition222);
                                    throw new ArrayIndexOutOfBoundsException(sb222.toString());
                                }
                            } else {
                                i11 = i13;
                            }
                        } catch (IndexOutOfBoundsException unused4) {
                        }
                    }
                    throw new zzfi(i11, length);
                }
                int i17 = iPosition + 1;
                byteBuffer.put(iPosition, (byte) ((cCharAt3 >>> '\f') | BR.visible));
                iPosition = i17 + 1;
                byteBuffer.put(i17, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                byteBuffer.put(iPosition, (byte) ((cCharAt3 & '?') | 128));
            }
            i11++;
            iPosition++;
        }
        byteBuffer.position(iPosition);
    }

    abstract int zzb(int i11, byte[] bArr, int i12, int i13);

    abstract int zzb(CharSequence charSequence, byte[] bArr, int i11, int i12);

    abstract void zzb(CharSequence charSequence, ByteBuffer byteBuffer);

    final boolean zze(byte[] bArr, int i11, int i12) {
        return zzb(0, bArr, i11, i12) == 0;
    }
}
