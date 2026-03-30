package com.google.android.gms.internal.clearcut;

import androidx.databinding.library.baseAdapters.BR;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfs {
    private final ByteBuffer zzgd;
    private zzbn zzrh;
    private int zzri;

    private zzfs(ByteBuffer byteBuffer) {
        this.zzgd = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    private static int zza(CharSequence charSequence) {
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
                                StringBuilder sb2 = new StringBuilder(39);
                                sb2.append("Unpaired surrogate at index ");
                                sb2.append(i12);
                                throw new IllegalArgumentException(sb2.toString());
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
        StringBuilder sb3 = new StringBuilder(54);
        sb3.append("UTF-8 length does not fit in int: ");
        sb3.append(((long) i13) + 4294967296L);
        throw new IllegalArgumentException(sb3.toString());
    }

    private final void zzao(int i11) throws IOException {
        byte b11 = (byte) i11;
        if (!this.zzgd.hasRemaining()) {
            throw new zzft(this.zzgd.position(), this.zzgd.limit());
        }
        this.zzgd.put(b11);
    }

    private final void zzap(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            zzao((i11 & BR.liveTagVisible) | 128);
            i11 >>>= 7;
        }
        zzao(i11);
    }

    public static int zzb(int i11, zzfz zzfzVar) {
        int iZzr = zzr(i11);
        int iZzas = zzfzVar.zzas();
        return iZzr + zzz(iZzas) + iZzas;
    }

    public static int zzd(int i11, long j11) {
        return zzr(i11) + zzo(j11);
    }

    public static zzfs zzg(byte[] bArr) {
        return zzh(bArr, 0, bArr.length);
    }

    public static int zzh(String str) {
        int iZza = zza(str);
        return zzz(iZza) + iZza;
    }

    public static long zzj(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    public static int zzo(long j11) {
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (((-16384) & j11) == 0) {
            return 2;
        }
        if (((-2097152) & j11) == 0) {
            return 3;
        }
        if (((-268435456) & j11) == 0) {
            return 4;
        }
        if (((-34359738368L) & j11) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j11) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j11) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j11) == 0) {
            return 8;
        }
        return (j11 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int zzr(int i11) {
        return zzz(i11 << 3);
    }

    public static int zzs(int i11) {
        if (i11 >= 0) {
            return zzz(i11);
        }
        return 10;
    }

    private static int zzz(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    public final void zzc(int i11, int i12) throws IOException {
        zzb(i11, 0);
        if (i12 >= 0) {
            zzap(i12);
        } else {
            zzn(i12);
        }
    }

    public final void zze(int i11, zzdo zzdoVar) throws IOException {
        if (this.zzrh != null) {
            if (this.zzri != this.zzgd.position()) {
                this.zzrh.write(this.zzgd.array(), this.zzri, this.zzgd.position() - this.zzri);
            }
            zzbn zzbnVar = this.zzrh;
            zzbnVar.zza(i11, zzdoVar);
            zzbnVar.flush();
            this.zzri = this.zzgd.position();
        }
        this.zzrh = zzbn.zza(this.zzgd);
        this.zzri = this.zzgd.position();
        zzbn zzbnVar2 = this.zzrh;
        zzbnVar2.zza(i11, zzdoVar);
        zzbnVar2.flush();
        this.zzri = this.zzgd.position();
    }

    public final void zzem() {
        if (this.zzgd.remaining() != 0) {
            throw new IllegalStateException(String.format("Did not write as much data as expected, %s bytes remaining.", Integer.valueOf(this.zzgd.remaining())));
        }
    }

    public final void zzi(int i11, long j11) throws IOException {
        zzb(i11, 0);
        zzn(j11);
    }

    public final void zzn(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            zzao((((int) j11) & BR.liveTagVisible) | 128);
            j11 >>>= 7;
        }
        zzao((int) j11);
    }

    private zzfs(byte[] bArr, int i11, int i12) {
        this(ByteBuffer.wrap(bArr, i11, i12));
    }

    public static int zzb(int i11, String str) {
        return zzr(i11) + zzh(str);
    }

    private static void zzd(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i11;
        int i12;
        char cCharAt;
        int i13;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        int i14 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i14 < length) {
                char cCharAt2 = charSequence.charAt(i14);
                int i15 = cCharAt2;
                if (cCharAt2 >= 128) {
                    if (cCharAt2 < 2048) {
                        i13 = (cCharAt2 >>> 6) | 960;
                    } else {
                        if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                            int i16 = i14 + 1;
                            if (i16 != charSequence.length()) {
                                char cCharAt3 = charSequence.charAt(i16);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i14 = i16;
                                } else {
                                    i14 = i16;
                                }
                            }
                            StringBuilder sb2 = new StringBuilder(39);
                            sb2.append("Unpaired surrogate at index ");
                            sb2.append(i14 - 1);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        byteBuffer.put((byte) ((cCharAt2 >>> '\f') | 480));
                        i13 = ((cCharAt2 >>> 6) & 63) | 128;
                    }
                    byteBuffer.put((byte) i13);
                    i15 = (cCharAt2 & '?') | 128;
                    byteBuffer.put((byte) i15);
                } else {
                    byteBuffer.put((byte) i15);
                }
                i14++;
            }
            return;
        }
        try {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i17 = iRemaining + iArrayOffset;
            while (i14 < length2) {
                int i18 = i14 + iArrayOffset;
                if (i18 >= i17 || (cCharAt = charSequence.charAt(i14)) >= 128) {
                    break;
                }
                bArrArray[i18] = (byte) cCharAt;
                i14++;
            }
            if (i14 == length2) {
                i11 = iArrayOffset + length2;
            } else {
                i11 = iArrayOffset + i14;
                while (i14 < length2) {
                    char cCharAt4 = charSequence.charAt(i14);
                    if (cCharAt4 >= 128 || i11 >= i17) {
                        if (cCharAt4 < 2048 && i11 <= i17 - 2) {
                            int i19 = i11 + 1;
                            bArrArray[i11] = (byte) ((cCharAt4 >>> 6) | 960);
                            i11 = i19 + 1;
                            bArrArray[i19] = (byte) ((cCharAt4 & '?') | 128);
                        } else {
                            if ((cCharAt4 >= 55296 && 57343 >= cCharAt4) || i11 > i17 - 3) {
                                if (i11 > i17 - 4) {
                                    StringBuilder sb3 = new StringBuilder(37);
                                    sb3.append("Failed writing ");
                                    sb3.append(cCharAt4);
                                    sb3.append(" at index ");
                                    sb3.append(i11);
                                    throw new ArrayIndexOutOfBoundsException(sb3.toString());
                                }
                                int i21 = i14 + 1;
                                if (i21 != charSequence.length()) {
                                    char cCharAt5 = charSequence.charAt(i21);
                                    if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt4, cCharAt5);
                                        int i22 = i11 + 1;
                                        bArrArray[i11] = (byte) ((codePoint2 >>> 18) | 240);
                                        int i23 = i22 + 1;
                                        bArrArray[i22] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                        int i24 = i23 + 1;
                                        bArrArray[i23] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                        i11 = i24 + 1;
                                        bArrArray[i24] = (byte) ((codePoint2 & 63) | 128);
                                        i14 = i21;
                                    } else {
                                        i14 = i21;
                                    }
                                }
                                StringBuilder sb4 = new StringBuilder(39);
                                sb4.append("Unpaired surrogate at index ");
                                sb4.append(i14 - 1);
                                throw new IllegalArgumentException(sb4.toString());
                            }
                            int i25 = i11 + 1;
                            bArrArray[i11] = (byte) ((cCharAt4 >>> '\f') | 480);
                            int i26 = i25 + 1;
                            bArrArray[i25] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                            i12 = i26 + 1;
                            bArrArray[i26] = (byte) ((cCharAt4 & '?') | 128);
                        }
                        i14++;
                    } else {
                        i12 = i11 + 1;
                        bArrArray[i11] = (byte) cCharAt4;
                    }
                    i11 = i12;
                    i14++;
                }
            }
            byteBuffer.position(i11 - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e11) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e11);
            throw bufferOverflowException;
        }
    }

    public static int zzh(byte[] bArr) {
        return zzz(bArr.length) + bArr.length;
    }

    public final void zza(int i11, zzfz zzfzVar) throws IOException {
        zzb(i11, 2);
        if (zzfzVar.zzrs < 0) {
            zzfzVar.zzas();
        }
        zzap(zzfzVar.zzrs);
        zzfzVar.zza(this);
    }

    public static int zzb(int i11, byte[] bArr) {
        return zzr(i11) + zzh(bArr);
    }

    public static zzfs zzh(byte[] bArr, int i11, int i12) {
        return new zzfs(bArr, 0, i12);
    }

    public final void zza(int i11, String str) throws IOException {
        zzb(i11, 2);
        try {
            int iZzz = zzz(str.length());
            if (iZzz != zzz(str.length() * 3)) {
                zzap(zza(str));
                zzd(str, this.zzgd);
                return;
            }
            int iPosition = this.zzgd.position();
            if (this.zzgd.remaining() < iZzz) {
                throw new zzft(iPosition + iZzz, this.zzgd.limit());
            }
            this.zzgd.position(iPosition + iZzz);
            zzd(str, this.zzgd);
            int iPosition2 = this.zzgd.position();
            this.zzgd.position(iPosition);
            zzap((iPosition2 - iPosition) - iZzz);
            this.zzgd.position(iPosition2);
        } catch (BufferOverflowException e11) {
            zzft zzftVar = new zzft(this.zzgd.position(), this.zzgd.limit());
            zzftVar.initCause(e11);
            throw zzftVar;
        }
    }

    public final void zza(int i11, byte[] bArr) throws IOException {
        zzb(i11, 2);
        zzap(bArr.length);
        int length = bArr.length;
        if (this.zzgd.remaining() < length) {
            throw new zzft(this.zzgd.position(), this.zzgd.limit());
        }
        this.zzgd.put(bArr, 0, length);
    }

    public final void zzb(int i11, int i12) throws IOException {
        zzap((i11 << 3) | i12);
    }

    public final void zzb(int i11, boolean z11) throws IOException {
        zzb(25, 0);
        byte b11 = z11 ? (byte) 1 : (byte) 0;
        if (!this.zzgd.hasRemaining()) {
            throw new zzft(this.zzgd.position(), this.zzgd.limit());
        }
        this.zzgd.put(b11);
    }
}
