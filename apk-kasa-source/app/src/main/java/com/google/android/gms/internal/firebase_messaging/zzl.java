package com.google.android.gms.internal.firebase_messaging;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@23.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzl {
    private static final OutputStream zza = new zzj();

    public static InputStream zza(InputStream inputStream, long j11) {
        return new zzk(inputStream, 1048577L);
    }

    public static byte[] zzb(InputStream inputStream) throws IOException {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int i11 = 8192;
        int i12 = 0;
        while (i12 < 2147483639) {
            int iMin = Math.min(i11, 2147483639 - i12);
            byte[] bArr = new byte[iMin];
            arrayDeque.add(bArr);
            int i13 = 0;
            while (i13 < iMin) {
                int i14 = inputStream.read(bArr, i13, iMin - i13);
                if (i14 == -1) {
                    return zzc(arrayDeque, i12);
                }
                i13 += i14;
                i12 += i14;
            }
            long j11 = i11;
            long j12 = j11 + j11;
            i11 = j12 > 2147483647L ? Integer.MAX_VALUE : j12 < -2147483648L ? Integer.MIN_VALUE : (int) j12;
        }
        if (inputStream.read() == -1) {
            return zzc(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    private static byte[] zzc(Queue<byte[]> queue, int i11) {
        byte[] bArr = new byte[i11];
        int i12 = i11;
        while (i12 > 0) {
            byte[] bArrRemove = queue.remove();
            int iMin = Math.min(i12, bArrRemove.length);
            System.arraycopy(bArrRemove, 0, bArr, i11 - i12, iMin);
            i12 -= iMin;
        }
        return bArr;
    }
}
