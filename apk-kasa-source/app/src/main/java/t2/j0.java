package t2;

import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: compiled from: TsUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public static int a(byte[] data, int startPosition, int limitPosition) {
        while (startPosition < limitPosition && data[startPosition] != 71) {
            startPosition++;
        }
        return startPosition;
    }

    public static boolean b(byte[] data, int start, int limit, int searchPosition) {
        int i11 = 0;
        for (int i12 = -4; i12 <= 4; i12++) {
            int i13 = (i12 * BR.sortMode) + searchPosition;
            if (i13 < start || i13 >= limit || data[i13] != 71) {
                i11 = 0;
            } else {
                i11++;
                if (i11 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long c(com.google.android.exoplayer2.util.d0 packetBuffer, int startOfPacket, int pcrPid) {
        packetBuffer.P(startOfPacket);
        if (packetBuffer.a() < 5) {
            return -9223372036854775807L;
        }
        int iN = packetBuffer.n();
        if ((8388608 & iN) != 0 || ((2096896 & iN) >> 8) != pcrPid) {
            return -9223372036854775807L;
        }
        if (((iN & 32) != 0) && packetBuffer.D() >= 7 && packetBuffer.a() >= 7) {
            if ((packetBuffer.D() & 16) == 16) {
                byte[] bArr = new byte[6];
                packetBuffer.j(bArr, 0, 6);
                return d(bArr);
            }
        }
        return -9223372036854775807L;
    }

    private static long d(byte[] pcrBytes) {
        return ((((long) pcrBytes[0]) & 255) << 25) | ((((long) pcrBytes[1]) & 255) << 17) | ((((long) pcrBytes[2]) & 255) << 9) | ((((long) pcrBytes[3]) & 255) << 1) | ((255 & ((long) pcrBytes[4])) >> 7);
    }
}
