package p2;

import java.io.IOException;
import k2.i;

/* JADX INFO: compiled from: VarintReader.java */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f86211d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f86212a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f86214c;

    public static long a(byte[] varintBytes, int varintLength, boolean removeLengthMask) {
        long j11 = ((long) varintBytes[0]) & 255;
        if (removeLengthMask) {
            j11 &= ~f86211d[varintLength - 1];
        }
        for (int i11 = 1; i11 < varintLength; i11++) {
            j11 = (j11 << 8) | (((long) varintBytes[i11]) & 255);
        }
        return j11;
    }

    public static int c(int firstByte) {
        int i11 = 0;
        while (true) {
            long[] jArr = f86211d;
            if (i11 >= jArr.length) {
                return -1;
            }
            if ((jArr[i11] & ((long) firstByte)) != 0) {
                return i11 + 1;
            }
            i11++;
        }
    }

    public int b() {
        return this.f86214c;
    }

    public long d(i input, boolean allowEndOfInput, boolean removeLengthMask, int maximumAllowedLength) throws IOException {
        if (this.f86213b == 0) {
            if (!input.c(this.f86212a, 0, 1, allowEndOfInput)) {
                return -1L;
            }
            int iC = c(this.f86212a[0] & 255);
            this.f86214c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f86213b = 1;
        }
        int i11 = this.f86214c;
        if (i11 > maximumAllowedLength) {
            this.f86213b = 0;
            return -2L;
        }
        if (i11 != 1) {
            input.readFully(this.f86212a, 1, i11 - 1);
        }
        this.f86213b = 0;
        return a(this.f86212a, this.f86214c, removeLengthMask);
    }

    public void e() {
        this.f86213b = 0;
        this.f86214c = 0;
    }
}
