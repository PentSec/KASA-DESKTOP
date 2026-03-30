package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: NalUnitUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f6693a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f6694b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f6695c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int[] f6696d = new int[10];

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6699c;

        public a(int picParameterSetId, int seqParameterSetId, boolean bottomFieldPicOrderInFramePresentFlag) {
            this.f6697a = picParameterSetId;
            this.f6698b = seqParameterSetId;
            this.f6699c = bottomFieldPicOrderInFramePresentFlag;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f6705f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f6706g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f6707h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f6708i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f6709j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f6710k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f6711l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f6712m;

        public b(int profileIdc, int constraintsFlagsAndReservedZero2Bits, int levelIdc, int seqParameterSetId, int width, int height, float pixelWidthAspectRatio, boolean separateColorPlaneFlag, boolean frameMbsOnlyFlag, int frameNumLength, int picOrderCountType, int picOrderCntLsbLength, boolean deltaPicOrderAlwaysZeroFlag) {
            this.f6700a = profileIdc;
            this.f6701b = constraintsFlagsAndReservedZero2Bits;
            this.f6702c = levelIdc;
            this.f6703d = seqParameterSetId;
            this.f6704e = width;
            this.f6705f = height;
            this.f6706g = pixelWidthAspectRatio;
            this.f6707h = separateColorPlaneFlag;
            this.f6708i = frameMbsOnlyFlag;
            this.f6709j = frameNumLength;
            this.f6710k = picOrderCountType;
            this.f6711l = picOrderCntLsbLength;
            this.f6712m = deltaPicOrderAlwaysZeroFlag;
        }
    }

    public static void a(boolean[] prefixFlags) {
        prefixFlags[0] = false;
        prefixFlags[1] = false;
        prefixFlags[2] = false;
    }

    public static void b(ByteBuffer data) {
        int iPosition = data.position();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = i11 + 1;
            if (i13 >= iPosition) {
                data.clear();
                return;
            }
            int i14 = data.get(i11) & 255;
            if (i12 == 3) {
                if (i14 == 1 && (data.get(i13) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = data.duplicate();
                    byteBufferDuplicate.position(i11 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    data.position(0);
                    data.put(byteBufferDuplicate);
                    return;
                }
            } else if (i14 == 0) {
                i12++;
            }
            if (i14 != 0) {
                i12 = 0;
            }
            i11 = i13;
        }
    }

    public static int c(byte[] data, int startOffset, int endOffset, boolean[] prefixFlags) {
        int i11 = endOffset - startOffset;
        com.google.android.exoplayer2.util.a.g(i11 >= 0);
        if (i11 == 0) {
            return endOffset;
        }
        if (prefixFlags[0]) {
            a(prefixFlags);
            return startOffset - 3;
        }
        if (i11 > 1 && prefixFlags[1] && data[startOffset] == 1) {
            a(prefixFlags);
            return startOffset - 2;
        }
        if (i11 > 2 && prefixFlags[2] && data[startOffset] == 0 && data[startOffset + 1] == 1) {
            a(prefixFlags);
            return startOffset - 1;
        }
        int i12 = endOffset - 1;
        int i13 = startOffset + 2;
        while (i13 < i12) {
            byte b11 = data[i13];
            if ((b11 & 254) == 0) {
                int i14 = i13 - 2;
                if (data[i14] == 0 && data[i13 - 1] == 0 && b11 == 1) {
                    a(prefixFlags);
                    return i14;
                }
                i13 -= 2;
            }
            i13 += 3;
        }
        prefixFlags[0] = i11 <= 2 ? !(i11 != 2 ? !(prefixFlags[1] && data[i12] == 1) : !(prefixFlags[2] && data[endOffset + (-2)] == 0 && data[i12] == 1)) : data[endOffset + (-3)] == 0 && data[endOffset + (-2)] == 0 && data[i12] == 1;
        prefixFlags[1] = i11 <= 1 ? prefixFlags[2] && data[i12] == 0 : data[endOffset + (-2)] == 0 && data[i12] == 0;
        prefixFlags[2] = data[i12] == 0;
        return endOffset;
    }

    private static int d(byte[] bytes, int offset, int limit) {
        while (offset < limit - 2) {
            if (bytes[offset] == 0 && bytes[offset + 1] == 0 && bytes[offset + 2] == 3) {
                return offset;
            }
            offset++;
        }
        return limit;
    }

    public static int e(byte[] data, int offset) {
        return (data[offset + 3] & 126) >> 1;
    }

    public static int f(byte[] data, int offset) {
        return data[offset + 3] & 31;
    }

    public static boolean g(@Nullable String mimeType, byte nalUnitHeaderFirstByte) {
        if (MediaMimeType.VIDEO_AVC.equals(mimeType) && (nalUnitHeaderFirstByte & 31) == 6) {
            return true;
        }
        return MediaMimeType.VIDEO_HEVC.equals(mimeType) && ((nalUnitHeaderFirstByte & 126) >> 1) == 39;
    }

    public static a h(byte[] nalData, int nalOffset, int nalLimit) {
        e0 e0Var = new e0(nalData, nalOffset, nalLimit);
        e0Var.l(8);
        int iH = e0Var.h();
        int iH2 = e0Var.h();
        e0Var.k();
        return new a(iH, iH2, e0Var.d());
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016f A[PHI: r2
  0x016f: PHI (r2v8 float) = (r2v7 float), (r2v7 float), (r2v7 float), (r2v7 float), (r2v7 float), (r2v10 float) binds: [B:71:0x0129, B:73:0x012f, B:83:0x0157, B:77:0x0145, B:78:0x0147, B:79:0x0149] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.util.x.b i(byte[] r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.x.i(byte[], int, int):com.google.android.exoplayer2.util.x$b");
    }

    private static void j(e0 bitArray, int size) {
        int iG = 8;
        int i11 = 8;
        for (int i12 = 0; i12 < size; i12++) {
            if (iG != 0) {
                iG = ((bitArray.g() + i11) + 256) % 256;
            }
            if (iG != 0) {
                i11 = iG;
            }
        }
    }

    public static int k(byte[] data, int limit) {
        int i11;
        synchronized (f6695c) {
            int iD = 0;
            int i12 = 0;
            while (iD < limit) {
                try {
                    iD = d(data, iD, limit);
                    if (iD < limit) {
                        int[] iArr = f6696d;
                        if (iArr.length <= i12) {
                            f6696d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f6696d[i12] = iD;
                        iD += 3;
                        i12++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i11 = limit - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = f6696d[i15] - i14;
                System.arraycopy(data, i14, data, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                data[i17] = 0;
                i13 = i18 + 1;
                data[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(data, i14, data, i13, i11 - i13);
        }
        return i11;
    }
}
