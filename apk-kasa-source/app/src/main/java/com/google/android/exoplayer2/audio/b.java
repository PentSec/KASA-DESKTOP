package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Ac3Util.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f4150a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f4151b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f4152c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f4153d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f4154e = {32, 40, 48, 56, 64, 80, 96, 112, 128, BR.playbackViewModel, BR.speedTagValue, BR.visible, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f4155f = {69, 87, 104, 121, BR.markPointName, BR.richNotificationStatus, BR.timeChangedListener, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ac3Util.java */
    public static final class C0073b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f4156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4159d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4160e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4161f;

        private C0073b(@Nullable String mimeType, int streamType, int channelCount, int sampleRate, int frameSize, int sampleCount) {
            this.f4156a = mimeType;
            this.f4157b = streamType;
            this.f4159d = channelCount;
            this.f4158c = sampleRate;
            this.f4160e = frameSize;
            this.f4161f = sampleCount;
        }
    }

    public static int a(ByteBuffer buffer) {
        int iPosition = buffer.position();
        int iLimit = buffer.limit() - 10;
        for (int i11 = iPosition; i11 <= iLimit; i11++) {
            if ((s0.F(buffer, i11 + 4) & (-2)) == -126718022) {
                return i11 - iPosition;
            }
        }
        return -1;
    }

    private static int b(int fscod, int frmsizecod) {
        int i11 = frmsizecod / 2;
        if (fscod < 0) {
            return -1;
        }
        int[] iArr = f4151b;
        if (fscod >= iArr.length || frmsizecod < 0) {
            return -1;
        }
        int[] iArr2 = f4155f;
        if (i11 >= iArr2.length) {
            return -1;
        }
        int i12 = iArr[fscod];
        if (i12 == 44100) {
            return (iArr2[i11] + (frmsizecod % 2)) * 2;
        }
        int i13 = f4154e[i11];
        return i12 == 32000 ? i13 * 6 : i13 * 4;
    }

    public static Format c(com.google.android.exoplayer2.util.d0 data, String trackId, String language, @Nullable DrmInitData drmInitData) {
        int i11 = f4151b[(data.D() & BR.speedTagValue) >> 6];
        int iD = data.D();
        int i12 = f4153d[(iD & 56) >> 3];
        if ((iD & 4) != 0) {
            i12++;
        }
        return new Format.b().S(trackId).e0("audio/ac3").H(i12).f0(i11).L(drmInitData).V(language).E();
    }

    public static int d(ByteBuffer buffer) {
        if (((buffer.get(buffer.position() + 5) & 248) >> 3) > 10) {
            return f4150a[((buffer.get(buffer.position() + 4) & 192) >> 6) != 3 ? (buffer.get(buffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0073b e(com.google.android.exoplayer2.util.c0 c0Var) {
        int iB;
        int i11;
        int i12;
        int i13;
        int i14;
        String str;
        int iH;
        int i15;
        int i16;
        int i17;
        int i18;
        int iE = c0Var.e();
        c0Var.r(40);
        boolean z11 = c0Var.h(5) > 10;
        c0Var.p(iE);
        int i19 = -1;
        if (z11) {
            c0Var.r(16);
            int iH2 = c0Var.h(2);
            if (iH2 == 0) {
                i19 = 0;
            } else if (iH2 == 1) {
                i19 = 1;
            } else if (iH2 == 2) {
                i19 = 2;
            }
            c0Var.r(3);
            iB = (c0Var.h(11) + 1) * 2;
            int iH3 = c0Var.h(2);
            if (iH3 == 3) {
                i11 = f4152c[c0Var.h(2)];
                i15 = 6;
                iH = 3;
            } else {
                iH = c0Var.h(2);
                i15 = f4150a[iH];
                i11 = f4151b[iH3];
            }
            i13 = i15 * 256;
            int iH4 = c0Var.h(3);
            boolean zG = c0Var.g();
            i12 = f4153d[iH4] + (zG ? 1 : 0);
            c0Var.r(10);
            if (c0Var.g()) {
                c0Var.r(8);
            }
            if (iH4 == 0) {
                c0Var.r(5);
                if (c0Var.g()) {
                    c0Var.r(8);
                }
            }
            if (i19 == 1 && c0Var.g()) {
                c0Var.r(16);
            }
            if (c0Var.g()) {
                if (iH4 > 2) {
                    c0Var.r(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i17 = 6;
                } else {
                    i17 = 6;
                    c0Var.r(6);
                }
                if ((iH4 & 4) != 0) {
                    c0Var.r(i17);
                }
                if (zG && c0Var.g()) {
                    c0Var.r(5);
                }
                if (i19 == 0) {
                    if (c0Var.g()) {
                        i18 = 6;
                        c0Var.r(6);
                    } else {
                        i18 = 6;
                    }
                    if (iH4 == 0 && c0Var.g()) {
                        c0Var.r(i18);
                    }
                    if (c0Var.g()) {
                        c0Var.r(i18);
                    }
                    int iH5 = c0Var.h(2);
                    if (iH5 == 1) {
                        c0Var.r(5);
                    } else if (iH5 == 2) {
                        c0Var.r(12);
                    } else if (iH5 == 3) {
                        int iH6 = c0Var.h(5);
                        if (c0Var.g()) {
                            c0Var.r(5);
                            if (c0Var.g()) {
                                c0Var.r(4);
                            }
                            if (c0Var.g()) {
                                c0Var.r(4);
                            }
                            if (c0Var.g()) {
                                c0Var.r(4);
                            }
                            if (c0Var.g()) {
                                c0Var.r(4);
                            }
                            if (c0Var.g()) {
                                c0Var.r(4);
                            }
                            if (c0Var.g()) {
                                c0Var.r(4);
                            }
                            if (c0Var.g()) {
                                c0Var.r(4);
                            }
                            if (c0Var.g()) {
                                if (c0Var.g()) {
                                    c0Var.r(4);
                                }
                                if (c0Var.g()) {
                                    c0Var.r(4);
                                }
                            }
                        }
                        if (c0Var.g()) {
                            c0Var.r(5);
                            if (c0Var.g()) {
                                c0Var.r(7);
                                if (c0Var.g()) {
                                    c0Var.r(8);
                                }
                            }
                        }
                        c0Var.r((iH6 + 2) * 8);
                        c0Var.c();
                    }
                    if (iH4 < 2) {
                        if (c0Var.g()) {
                            c0Var.r(14);
                        }
                        if (iH4 == 0 && c0Var.g()) {
                            c0Var.r(14);
                        }
                    }
                    if (c0Var.g()) {
                        if (iH == 0) {
                            c0Var.r(5);
                        } else {
                            for (int i21 = 0; i21 < i15; i21++) {
                                if (c0Var.g()) {
                                    c0Var.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c0Var.g()) {
                c0Var.r(5);
                if (iH4 == 2) {
                    c0Var.r(4);
                }
                if (iH4 >= 6) {
                    c0Var.r(2);
                }
                if (c0Var.g()) {
                    c0Var.r(8);
                }
                if (iH4 == 0 && c0Var.g()) {
                    c0Var.r(8);
                }
                if (iH3 < 3) {
                    c0Var.q();
                }
            }
            if (i19 == 0 && iH != 3) {
                c0Var.q();
            }
            if (i19 == 2 && (iH == 3 || c0Var.g())) {
                i16 = 6;
                c0Var.r(6);
            } else {
                i16 = 6;
            }
            str = (c0Var.g() && c0Var.h(i16) == 1 && c0Var.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i14 = i19;
        } else {
            c0Var.r(32);
            int iH7 = c0Var.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            iB = b(iH7, c0Var.h(6));
            c0Var.r(8);
            int iH8 = c0Var.h(3);
            if ((iH8 & 1) != 0 && iH8 != 1) {
                c0Var.r(2);
            }
            if ((iH8 & 4) != 0) {
                c0Var.r(2);
            }
            if (iH8 == 2) {
                c0Var.r(2);
            }
            int[] iArr = f4151b;
            i11 = iH7 < iArr.length ? iArr[iH7] : -1;
            i12 = f4153d[iH8] + (c0Var.g() ? 1 : 0);
            i13 = 1536;
            i14 = -1;
            str = str2;
        }
        return new C0073b(str, i14, i12, i11, iB, i13);
    }

    public static int f(byte[] data) {
        if (data.length < 6) {
            return -1;
        }
        if (((data[5] & 248) >> 3) > 10) {
            return (((data[3] & 255) | ((data[2] & 7) << 8)) + 1) * 2;
        }
        byte b11 = data[4];
        return b((b11 & 192) >> 6, b11 & 63);
    }

    public static Format g(com.google.android.exoplayer2.util.d0 data, String trackId, String language, @Nullable DrmInitData drmInitData) {
        data.Q(2);
        int i11 = f4151b[(data.D() & BR.speedTagValue) >> 6];
        int iD = data.D();
        int i12 = f4153d[(iD & 14) >> 1];
        if ((iD & 1) != 0) {
            i12++;
        }
        if (((data.D() & 30) >> 1) > 0 && (2 & data.D()) != 0) {
            i12 += 2;
        }
        return new Format.b().S(trackId).e0((data.a() <= 0 || (data.D() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").H(i12).f0(i11).L(drmInitData).V(language).E();
    }

    public static int h(ByteBuffer buffer, int offset) {
        return 40 << ((buffer.get((buffer.position() + offset) + ((buffer.get((buffer.position() + offset) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int i(byte[] syncframe) {
        if (syncframe[4] == -8 && syncframe[5] == 114 && syncframe[6] == 111) {
            byte b11 = syncframe[7];
            if ((b11 & 254) == 186) {
                return 40 << ((syncframe[(b11 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
