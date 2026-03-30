package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.ParserException;

/* JADX INFO: compiled from: AacUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f4145a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f4146b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: compiled from: AacUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4149c;

        private b(int sampleRateHz, int channelCount, String codecs) {
            this.f4147a = sampleRateHz;
            this.f4148b = channelCount;
            this.f4149c = codecs;
        }
    }

    public static byte[] a(int audioObjectType, int sampleRateIndex, int channelConfig) {
        return new byte[]{(byte) (((audioObjectType << 3) & 248) | ((sampleRateIndex >> 1) & 7)), (byte) (((sampleRateIndex << 7) & 128) | ((channelConfig << 3) & 120))};
    }

    private static int b(com.google.android.exoplayer2.util.c0 bitArray) {
        int iH = bitArray.h(5);
        return iH == 31 ? bitArray.h(6) + 32 : iH;
    }

    public static int c(int audioObjectType) {
        if (audioObjectType == 2) {
            return 10;
        }
        if (audioObjectType == 5) {
            return 11;
        }
        if (audioObjectType == 29) {
            return 12;
        }
        if (audioObjectType == 42) {
            return 16;
        }
        if (audioObjectType != 22) {
            return audioObjectType != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    private static int d(com.google.android.exoplayer2.util.c0 bitArray) throws ParserException {
        int iH = bitArray.h(4);
        if (iH == 15) {
            return bitArray.h(24);
        }
        if (iH < 13) {
            return f4145a[iH];
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static b e(com.google.android.exoplayer2.util.c0 bitArray, boolean forceReadToEnd) throws ParserException {
        int iB = b(bitArray);
        int iD = d(bitArray);
        int iH = bitArray.h(4);
        StringBuilder sb2 = new StringBuilder(19);
        sb2.append("mp4a.40.");
        sb2.append(iB);
        String string = sb2.toString();
        if (iB == 5 || iB == 29) {
            iD = d(bitArray);
            iB = b(bitArray);
            if (iB == 22) {
                iH = bitArray.h(4);
            }
        }
        if (forceReadToEnd) {
            if (iB != 1 && iB != 2 && iB != 3 && iB != 4 && iB != 6 && iB != 7 && iB != 17) {
                switch (iB) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(42);
                        sb3.append("Unsupported audio object type: ");
                        sb3.append(iB);
                        throw ParserException.createForUnsupportedContainerFeature(sb3.toString());
                }
            }
            g(bitArray, iB, iH);
            switch (iB) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH2 = bitArray.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        StringBuilder sb4 = new StringBuilder(33);
                        sb4.append("Unsupported epConfig: ");
                        sb4.append(iH2);
                        throw ParserException.createForUnsupportedContainerFeature(sb4.toString());
                    }
                    break;
            }
        }
        int i11 = f4146b[iH];
        if (i11 != -1) {
            return new b(iD, i11, string);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static b f(byte[] audioSpecificConfig) throws ParserException {
        return e(new com.google.android.exoplayer2.util.c0(audioSpecificConfig), false);
    }

    private static void g(com.google.android.exoplayer2.util.c0 bitArray, int audioObjectType, int channelConfiguration) {
        if (bitArray.g()) {
            com.google.android.exoplayer2.util.s.h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (bitArray.g()) {
            bitArray.r(14);
        }
        boolean zG = bitArray.g();
        if (channelConfiguration == 0) {
            throw new UnsupportedOperationException();
        }
        if (audioObjectType == 6 || audioObjectType == 20) {
            bitArray.r(3);
        }
        if (zG) {
            if (audioObjectType == 22) {
                bitArray.r(16);
            }
            if (audioObjectType == 17 || audioObjectType == 19 || audioObjectType == 20 || audioObjectType == 23) {
                bitArray.r(3);
            }
            bitArray.r(1);
        }
    }
}
