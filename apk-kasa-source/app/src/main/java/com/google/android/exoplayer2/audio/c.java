package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Ac4Util.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f4162a = {PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: compiled from: Ac4Util.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4167e;

        private b(int bitstreamVersion, int channelCount, int sampleRate, int frameSize, int sampleCount) {
            this.f4163a = bitstreamVersion;
            this.f4165c = channelCount;
            this.f4164b = sampleRate;
            this.f4166d = frameSize;
            this.f4167e = sampleCount;
        }
    }

    public static void a(int size, com.google.android.exoplayer2.util.d0 buffer) {
        buffer.L(7);
        byte[] bArrD = buffer.d();
        bArrD[0] = -84;
        bArrD[1] = 64;
        bArrD[2] = -1;
        bArrD[3] = -1;
        bArrD[4] = (byte) ((size >> 16) & 255);
        bArrD[5] = (byte) ((size >> 8) & 255);
        bArrD[6] = (byte) (size & 255);
    }

    public static Format b(com.google.android.exoplayer2.util.d0 data, String trackId, String language, @Nullable DrmInitData drmInitData) {
        data.Q(1);
        return new Format.b().S(trackId).e0("audio/ac4").H(2).f0(((data.D() & 32) >> 5) == 1 ? 48000 : 44100).L(drmInitData).V(language).E();
    }

    public static int c(ByteBuffer buffer) {
        byte[] bArr = new byte[16];
        int iPosition = buffer.position();
        buffer.get(bArr);
        buffer.position(iPosition);
        return d(new com.google.android.exoplayer2.util.c0(bArr)).f4167e;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.audio.c.b d(com.google.android.exoplayer2.util.c0 r11) {
        /*
            r0 = 16
            int r1 = r11.h(r0)
            int r0 = r11.h(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.h(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r11.h(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = f(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.h(r1)
            boolean r4 = r11.g()
            if (r4 == 0) goto L45
            int r4 = r11.h(r2)
            if (r4 <= 0) goto L45
            r11.r(r0)
        L45:
            boolean r4 = r11.g()
            r6 = 48000(0xbb80, float:6.7262E-41)
            r7 = 44100(0xac44, float:6.1797E-41)
            if (r4 == 0) goto L53
            r9 = r6
            goto L54
        L53:
            r9 = r7
        L54:
            int r11 = r11.h(r3)
            if (r9 != r7) goto L63
            r4 = 13
            if (r11 != r4) goto L63
            int[] r0 = com.google.android.exoplayer2.audio.c.f4162a
            r11 = r0[r11]
            goto L93
        L63:
            if (r9 != r6) goto L92
            int[] r4 = com.google.android.exoplayer2.audio.c.f4162a
            int r6 = r4.length
            if (r11 >= r6) goto L92
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 8
            r7 = 1
            if (r1 == r7) goto L88
            r7 = 11
            if (r1 == r0) goto L83
            if (r1 == r2) goto L88
            if (r1 == r3) goto L7c
            goto L8d
        L7c:
            if (r11 == r2) goto L8f
            if (r11 == r6) goto L8f
            if (r11 != r7) goto L8d
            goto L8f
        L83:
            if (r11 == r6) goto L8f
            if (r11 != r7) goto L8d
            goto L8f
        L88:
            if (r11 == r2) goto L8f
            if (r11 != r6) goto L8d
            goto L8f
        L8d:
            r11 = r4
            goto L93
        L8f:
            int r4 = r4 + 1
            goto L8d
        L92:
            r11 = 0
        L93:
            com.google.android.exoplayer2.audio.c$b r0 = new com.google.android.exoplayer2.audio.c$b
            r6 = 2
            r10 = 0
            r4 = r0
            r7 = r9
            r9 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.c.d(com.google.android.exoplayer2.util.c0):com.google.android.exoplayer2.audio.c$b");
    }

    public static int e(byte[] data, int syncword) {
        int i11 = 7;
        if (data.length < 7) {
            return -1;
        }
        int i12 = ((data[2] & 255) << 8) | (data[3] & 255);
        if (i12 == 65535) {
            i12 = ((data[4] & 255) << 16) | ((data[5] & 255) << 8) | (data[6] & 255);
        } else {
            i11 = 4;
        }
        if (syncword == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    private static int f(com.google.android.exoplayer2.util.c0 data, int bitsPerRead) {
        int i11 = 0;
        while (true) {
            int iH = i11 + data.h(bitsPerRead);
            if (!data.g()) {
                return iH;
            }
            i11 = (iH + 1) << bitsPerRead;
        }
    }
}
