package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;

/* JADX INFO: compiled from: MpegAudioUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f4206a = {"audio/mpeg-L1", "audio/mpeg-L2", MediaMimeType.AUDIO_MPEG};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f4207b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f4208c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f4209d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f4210e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f4211f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f4212g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: compiled from: MpegAudioUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f4214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4217e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4218f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4219g;

        public boolean a(int headerData) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!k0.l(headerData) || (i11 = (headerData >>> 19) & 3) == 1 || (i12 = (headerData >>> 17) & 3) == 0 || (i13 = (headerData >>> 12) & 15) == 0 || i13 == 15 || (i14 = (headerData >>> 10) & 3) == 3) {
                return false;
            }
            this.f4213a = i11;
            this.f4214b = k0.f4206a[3 - i12];
            int i15 = k0.f4207b[i14];
            this.f4216d = i15;
            if (i11 == 2) {
                this.f4216d = i15 / 2;
            } else if (i11 == 0) {
                this.f4216d = i15 / 4;
            }
            int i16 = (headerData >>> 9) & 1;
            this.f4219g = k0.k(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? k0.f4208c[i13 - 1] : k0.f4209d[i13 - 1];
                this.f4218f = i17;
                this.f4215c = (((i17 * 12) / this.f4216d) + i16) * 4;
            } else {
                int i18 = BR.monthSelectedListener;
                if (i11 == 3) {
                    int i19 = i12 == 2 ? k0.f4210e[i13 - 1] : k0.f4211f[i13 - 1];
                    this.f4218f = i19;
                    this.f4215c = ((i19 * BR.monthSelectedListener) / this.f4216d) + i16;
                } else {
                    int i21 = k0.f4212g[i13 - 1];
                    this.f4218f = i21;
                    if (i12 == 1) {
                        i18 = 72;
                    }
                    this.f4215c = ((i18 * i21) / this.f4216d) + i16;
                }
            }
            this.f4217e = ((headerData >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static int j(int headerData) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (!l(headerData) || (i11 = (headerData >>> 19) & 3) == 1 || (i12 = (headerData >>> 17) & 3) == 0 || (i13 = (headerData >>> 12) & 15) == 0 || i13 == 15 || (i14 = (headerData >>> 10) & 3) == 3) {
            return -1;
        }
        int i15 = f4207b[i14];
        if (i11 == 2) {
            i15 /= 2;
        } else if (i11 == 0) {
            i15 /= 4;
        }
        int i16 = (headerData >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f4208c[i13 - 1] : f4209d[i13 - 1]) * 12) / i15) + i16) * 4;
        }
        int i17 = i11 == 3 ? i12 == 2 ? f4210e[i13 - 1] : f4211f[i13 - 1] : f4212g[i13 - 1];
        int i18 = BR.monthSelectedListener;
        if (i11 == 3) {
            return ((i17 * BR.monthSelectedListener) / i15) + i16;
        }
        if (i12 == 1) {
            i18 = 72;
        }
        return ((i18 * i17) / i15) + i16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int version, int layer) {
        if (layer == 1) {
            return version == 3 ? 1152 : 576;
        }
        if (layer == 2) {
            return 1152;
        }
        if (layer == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(int headerData) {
        return (headerData & (-2097152)) == -2097152;
    }

    public static int m(int headerData) {
        int i11;
        int i12;
        if (!l(headerData) || (i11 = (headerData >>> 19) & 3) == 1 || (i12 = (headerData >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (headerData >>> 12) & 15;
        int i14 = (headerData >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return k(i11, i12);
    }
}
