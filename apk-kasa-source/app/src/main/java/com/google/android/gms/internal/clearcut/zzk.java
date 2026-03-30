package com.google.android.gms.internal.clearcut;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk {
    private static int zza(byte[] bArr, int i11) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    private static long zzb(byte[] bArr, int i11) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i11, 8);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getLong();
    }

    private static long zza(long j11, long j12, long j13) {
        long j14 = (j11 ^ j12) * j13;
        long j15 = ((j14 ^ (j14 >>> 47)) ^ j12) * j13;
        return (j15 ^ (j15 >>> 47)) * j13;
    }

    public static long zza(byte[] bArr) {
        int length = bArr.length;
        if (length < 0 || length > bArr.length) {
            StringBuilder sb2 = new StringBuilder(67);
            sb2.append("Out of bound index with offput: 0 and length: ");
            sb2.append(length);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i11 = 37;
        if (length <= 32) {
            if (length > 16) {
                long j11 = ((long) (length << 1)) - 7286425919675154353L;
                long jZzb = zzb(bArr, 0) * (-5435081209227447693L);
                long jZzb2 = zzb(bArr, 8);
                int i12 = length + 0;
                long jZzb3 = zzb(bArr, i12 - 8) * j11;
                return zza(Long.rotateRight(jZzb + jZzb2, 43) + Long.rotateRight(jZzb3, 30) + (zzb(bArr, i12 - 16) * (-7286425919675154353L)), jZzb + Long.rotateRight(jZzb2 - 7286425919675154353L, 18) + jZzb3, j11);
            }
            if (length >= 8) {
                long j12 = ((long) (length << 1)) - 7286425919675154353L;
                long jZzb4 = zzb(bArr, 0) - 7286425919675154353L;
                long jZzb5 = zzb(bArr, (length + 0) - 8);
                return zza((Long.rotateRight(jZzb5, 37) * j12) + jZzb4, (Long.rotateRight(jZzb4, 25) + jZzb5) * j12, j12);
            }
            if (length >= 4) {
                return zza(((long) length) + ((((long) zza(bArr, 0)) & 4294967295L) << 3), ((long) zza(bArr, (length + 0) - 4)) & 4294967295L, ((long) (length << 1)) - 7286425919675154353L);
            }
            if (length <= 0) {
                return -7286425919675154353L;
            }
            long j13 = (((long) ((bArr[0] & 255) + ((bArr[(length >> 1) + 0] & 255) << 8))) * (-7286425919675154353L)) ^ (((long) (length + ((bArr[(length - 1) + 0] & 255) << 2))) * (-4348849565147123417L));
            return (j13 ^ (j13 >>> 47)) * (-7286425919675154353L);
        }
        if (length <= 64) {
            long j14 = ((long) (length << 1)) - 7286425919675154353L;
            long jZzb6 = zzb(bArr, 0) * (-7286425919675154353L);
            long jZzb7 = zzb(bArr, 8);
            int i13 = length + 0;
            long jZzb8 = zzb(bArr, i13 - 8) * j14;
            long jRotateRight = Long.rotateRight(jZzb6 + jZzb7, 43) + Long.rotateRight(jZzb8, 30) + (zzb(bArr, i13 - 16) * (-7286425919675154353L));
            long jZza = zza(jRotateRight, Long.rotateRight((-7286425919675154353L) + jZzb7, 18) + jZzb6 + jZzb8, j14);
            long jZzb9 = zzb(bArr, 16) * j14;
            long jZzb10 = zzb(bArr, 24);
            long jZzb11 = (jRotateRight + zzb(bArr, i13 - 32)) * j14;
            return zza(Long.rotateRight(jZzb9 + jZzb10, 43) + Long.rotateRight(jZzb11, 30) + ((jZza + zzb(bArr, i13 - 24)) * j14), jZzb9 + Long.rotateRight(jZzb10 + jZzb6, 18) + jZzb11, j14);
        }
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jZzb12 = zzb(bArr, 0) + 95310865018149119L;
        int i14 = length - 1;
        int i15 = ((i14 / 64) << 6) + 0;
        int i16 = i14 & 63;
        int i17 = (i15 + i16) - 63;
        long j15 = 2480279821605975764L;
        long j16 = 1390051526045402406L;
        int i18 = 0;
        while (true) {
            long jRotateRight2 = Long.rotateRight(jZzb12 + j15 + jArr[0] + zzb(bArr, i18 + 8), i11) * (-5435081209227447693L);
            long jRotateRight3 = Long.rotateRight(j15 + jArr[1] + zzb(bArr, i18 + 48), 42) * (-5435081209227447693L);
            long j17 = jRotateRight2 ^ jArr2[1];
            long jZzb13 = jRotateRight3 + jArr[0] + zzb(bArr, i18 + 40);
            long jRotateRight4 = Long.rotateRight(j16 + jArr2[0], 33) * (-5435081209227447693L);
            int i19 = i16;
            int i21 = i15;
            zza(bArr, i18, jArr[1] * (-5435081209227447693L), j17 + jArr2[0], jArr);
            zza(bArr, i18 + 32, jRotateRight4 + jArr2[1], jZzb13 + zzb(bArr, i18 + 16), jArr2);
            int i22 = i18 + 64;
            if (i22 == i21) {
                long j18 = ((j17 & 255) << 1) - 5435081209227447693L;
                long j19 = jArr2[0] + ((long) i19);
                jArr2[0] = j19;
                long j21 = jArr[0] + j19;
                jArr[0] = j21;
                jArr2[0] = jArr2[0] + j21;
                long jRotateRight5 = Long.rotateRight(jRotateRight4 + jZzb13 + jArr[0] + zzb(bArr, i17 + 8), 37) * j18;
                long jRotateRight6 = Long.rotateRight(jZzb13 + jArr[1] + zzb(bArr, i17 + 48), 42) * j18;
                long j22 = jRotateRight5 ^ (jArr2[1] * 9);
                long jZzb14 = jRotateRight6 + (jArr[0] * 9) + zzb(bArr, i17 + 40);
                long jRotateRight7 = Long.rotateRight(j17 + jArr2[0], 33) * j18;
                zza(bArr, i17, jArr[1] * j18, j22 + jArr2[0], jArr);
                zza(bArr, i17 + 32, jRotateRight7 + jArr2[1], zzb(bArr, i17 + 16) + jZzb14, jArr2);
                return zza(zza(jArr[0], jArr2[0], j18) + (((jZzb14 >>> 47) ^ jZzb14) * (-4348849565147123417L)) + j22, zza(jArr[1], jArr2[1], j18) + jRotateRight7, j18);
            }
            i18 = i22;
            i15 = i21;
            i16 = i19;
            jZzb12 = jRotateRight4;
            j16 = j17;
            j15 = jZzb13;
            i11 = 37;
        }
    }

    private static void zza(byte[] bArr, int i11, long j11, long j12, long[] jArr) {
        long jZzb = zzb(bArr, i11);
        long jZzb2 = zzb(bArr, i11 + 8);
        long jZzb3 = zzb(bArr, i11 + 16);
        long jZzb4 = zzb(bArr, i11 + 24);
        long j13 = j11 + jZzb;
        long j14 = jZzb2 + j13 + jZzb3;
        long jRotateRight = Long.rotateRight(j12 + j13 + jZzb4, 21) + Long.rotateRight(j14, 44);
        jArr[0] = j14 + jZzb4;
        jArr[1] = jRotateRight + j13;
    }
}
