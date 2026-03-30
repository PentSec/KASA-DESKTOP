package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: DtsUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f4185a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f4186b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f4187c = {64, 112, 128, BR.speedTagValue, BR.visible, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 6
            r4 = 7
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4a
            r2 = -1
            if (r1 == r2) goto L32
            r2 = 31
            if (r1 == r2) goto L21
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L58
        L21:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
            goto L42
        L32:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
        L42:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = r5
            goto L5d
        L4a:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L58:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
        L5d:
            if (r0 == 0) goto L63
            int r7 = r7 * 16
            int r7 = r7 / 14
        L63:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.h0.a(byte[]):int");
    }

    private static com.google.android.exoplayer2.util.c0 b(byte[] frameHeader) {
        if (frameHeader[0] == 127) {
            return new com.google.android.exoplayer2.util.c0(frameHeader);
        }
        byte[] bArrCopyOf = Arrays.copyOf(frameHeader, frameHeader.length);
        if (c(bArrCopyOf)) {
            for (int i11 = 0; i11 < bArrCopyOf.length - 1; i11 += 2) {
                byte b11 = bArrCopyOf[i11];
                int i12 = i11 + 1;
                bArrCopyOf[i11] = bArrCopyOf[i12];
                bArrCopyOf[i12] = b11;
            }
        }
        com.google.android.exoplayer2.util.c0 c0Var = new com.google.android.exoplayer2.util.c0(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            com.google.android.exoplayer2.util.c0 c0Var2 = new com.google.android.exoplayer2.util.c0(bArrCopyOf);
            while (c0Var2.b() >= 16) {
                c0Var2.r(2);
                c0Var.f(c0Var2.h(14), 14);
            }
        }
        c0Var.n(bArrCopyOf);
        return c0Var;
    }

    private static boolean c(byte[] frameHeader) {
        byte b11 = frameHeader[0];
        return b11 == -2 || b11 == -1;
    }

    public static boolean d(int word) {
        return word == 2147385345 || word == -25230976 || word == 536864768 || word == -14745368;
    }

    public static int e(ByteBuffer buffer) {
        int i11;
        byte b11;
        int i12;
        byte b12;
        int iPosition = buffer.position();
        byte b13 = buffer.get(iPosition);
        if (b13 != -2) {
            if (b13 == -1) {
                i11 = (buffer.get(iPosition + 4) & 7) << 4;
                b12 = buffer.get(iPosition + 7);
            } else if (b13 != 31) {
                i11 = (buffer.get(iPosition + 4) & 1) << 6;
                b11 = buffer.get(iPosition + 5);
            } else {
                i11 = (buffer.get(iPosition + 5) & 7) << 4;
                b12 = buffer.get(iPosition + 6);
            }
            i12 = b12 & 60;
            return (((i12 >> 2) | i11) + 1) * 32;
        }
        i11 = (buffer.get(iPosition + 5) & 1) << 6;
        b11 = buffer.get(iPosition + 4);
        i12 = b11 & 252;
        return (((i12 >> 2) | i11) + 1) * 32;
    }

    public static int f(byte[] data) {
        int i11;
        byte b11;
        int i12;
        byte b12;
        byte b13 = data[0];
        if (b13 != -2) {
            if (b13 == -1) {
                i11 = (data[4] & 7) << 4;
                b12 = data[7];
            } else if (b13 != 31) {
                i11 = (data[4] & 1) << 6;
                b11 = data[5];
            } else {
                i11 = (data[5] & 7) << 4;
                b12 = data[6];
            }
            i12 = b12 & 60;
            return (((i12 >> 2) | i11) + 1) * 32;
        }
        i11 = (data[5] & 1) << 6;
        b11 = data[4];
        i12 = b11 & 252;
        return (((i12 >> 2) | i11) + 1) * 32;
    }

    public static Format g(byte[] frame, @Nullable String trackId, @Nullable String language, @Nullable DrmInitData drmInitData) {
        com.google.android.exoplayer2.util.c0 c0VarB = b(frame);
        c0VarB.r(60);
        int i11 = f4185a[c0VarB.h(6)];
        int i12 = f4186b[c0VarB.h(4)];
        int iH = c0VarB.h(5);
        int[] iArr = f4187c;
        int i13 = iH >= iArr.length ? -1 : (iArr[iH] * 1000) / 2;
        c0VarB.r(10);
        return new Format.b().S(trackId).e0("audio/vnd.dts").G(i13).H(i11 + (c0VarB.h(2) > 0 ? 1 : 0)).f0(i12).L(drmInitData).V(language).E();
    }
}
