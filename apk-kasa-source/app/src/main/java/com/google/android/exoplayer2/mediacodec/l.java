package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;

/* JADX INFO: compiled from: MediaCodecInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final MediaCodecInfo.CodecCapabilities f4867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f4874k;

    @VisibleForTesting
    l(String name, String mimeType, String codecMimeType, @Nullable MediaCodecInfo.CodecCapabilities capabilities, boolean hardwareAccelerated, boolean softwareOnly, boolean vendor, boolean adaptive, boolean tunneling, boolean secure) {
        this.f4864a = (String) com.google.android.exoplayer2.util.a.e(name);
        this.f4865b = mimeType;
        this.f4866c = codecMimeType;
        this.f4867d = capabilities;
        this.f4871h = hardwareAccelerated;
        this.f4872i = softwareOnly;
        this.f4873j = vendor;
        this.f4868e = adaptive;
        this.f4869f = tunneling;
        this.f4870g = secure;
        this.f4874k = com.google.android.exoplayer2.util.w.q(mimeType);
    }

    public static l A(String name, String mimeType, String codecMimeType, @Nullable MediaCodecInfo.CodecCapabilities capabilities, boolean hardwareAccelerated, boolean softwareOnly, boolean vendor, boolean forceDisableAdaptive, boolean forceSecure) {
        return new l(name, mimeType, codecMimeType, capabilities, hardwareAccelerated, softwareOnly, vendor, (forceDisableAdaptive || capabilities == null || !h(capabilities) || y(name)) ? false : true, capabilities != null && r(capabilities), forceSecure || (capabilities != null && p(capabilities)));
    }

    private static int a(String name, String mimeType, int maxChannelCount) {
        if (maxChannelCount > 1 || ((s0.f6669a >= 26 && maxChannelCount > 0) || MediaMimeType.AUDIO_MPEG.equals(mimeType) || "audio/3gpp".equals(mimeType) || "audio/amr-wb".equals(mimeType) || MediaMimeType.AUDIO_AAC.equals(mimeType) || "audio/vorbis".equals(mimeType) || "audio/opus".equals(mimeType) || MediaMimeType.AUDIO_RAW.equals(mimeType) || "audio/flac".equals(mimeType) || MediaMimeType.AUDIO_G711_ALAW.equals(mimeType) || MediaMimeType.AUDIO_G711_MLAW.equals(mimeType) || "audio/gsm".equals(mimeType))) {
            return maxChannelCount;
        }
        int i11 = "audio/ac3".equals(mimeType) ? 6 : "audio/eac3".equals(mimeType) ? 16 : 30;
        StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 59);
        sb2.append("AssumedMaxChannelAdjustment: ");
        sb2.append(name);
        sb2.append(", [");
        sb2.append(maxChannelCount);
        sb2.append(" to ");
        sb2.append(i11);
        sb2.append("]");
        com.google.android.exoplayer2.util.s.h("MediaCodecInfo", sb2.toString());
        return i11;
    }

    @RequiresApi(21)
    private static Point c(MediaCodecInfo.VideoCapabilities capabilities, int width, int height) {
        int widthAlignment = capabilities.getWidthAlignment();
        int heightAlignment = capabilities.getHeightAlignment();
        return new Point(s0.l(width, widthAlignment) * widthAlignment, s0.l(height, heightAlignment) * heightAlignment);
    }

    @RequiresApi(21)
    private static boolean d(MediaCodecInfo.VideoCapabilities capabilities, int width, int height, double frameRate) {
        Point pointC = c(capabilities, width, height);
        int i11 = pointC.x;
        int i12 = pointC.y;
        return (frameRate == -1.0d || frameRate < 1.0d) ? capabilities.isSizeSupported(i11, i12) : capabilities.areSizeAndRateSupported(i11, i12, Math.floor(frameRate));
    }

    private static MediaCodecInfo.CodecProfileLevel[] f(@Nullable MediaCodecInfo.CodecCapabilities capabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (capabilities == null || (videoCapabilities = capabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        int i11 = iIntValue >= 180000000 ? 1024 : iIntValue >= 120000000 ? 512 : iIntValue >= 60000000 ? 256 : iIntValue >= 30000000 ? 128 : iIntValue >= 18000000 ? 64 : iIntValue >= 12000000 ? 32 : iIntValue >= 7200000 ? 16 : iIntValue >= 3600000 ? 8 : iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i11;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static boolean h(MediaCodecInfo.CodecCapabilities capabilities) {
        return s0.f6669a >= 19 && i(capabilities);
    }

    @RequiresApi(19)
    private static boolean i(MediaCodecInfo.CodecCapabilities capabilities) {
        return capabilities.isFeatureSupported("adaptive-playback");
    }

    private static boolean p(MediaCodecInfo.CodecCapabilities capabilities) {
        return s0.f6669a >= 21 && q(capabilities);
    }

    @RequiresApi(21)
    private static boolean q(MediaCodecInfo.CodecCapabilities capabilities) {
        return capabilities.isFeatureSupported("secure-playback");
    }

    private static boolean r(MediaCodecInfo.CodecCapabilities capabilities) {
        return s0.f6669a >= 21 && s(capabilities);
    }

    @RequiresApi(21)
    private static boolean s(MediaCodecInfo.CodecCapabilities capabilities) {
        return capabilities.isFeatureSupported("tunneled-playback");
    }

    private void u(String message) {
        String str = this.f4864a;
        String str2 = this.f4865b;
        String str3 = s0.f6673e;
        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 25 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append("AssumedSupport [");
        sb2.append(message);
        sb2.append("] [");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append("] [");
        sb2.append(str3);
        sb2.append("]");
        com.google.android.exoplayer2.util.s.b("MediaCodecInfo", sb2.toString());
    }

    private void v(String message) {
        String str = this.f4864a;
        String str2 = this.f4865b;
        String str3 = s0.f6673e;
        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 20 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append("NoSupport [");
        sb2.append(message);
        sb2.append("] [");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append("] [");
        sb2.append(str3);
        sb2.append("]");
        com.google.android.exoplayer2.util.s.b("MediaCodecInfo", sb2.toString());
    }

    private static boolean w(String mimeType) {
        return "audio/opus".equals(mimeType);
    }

    private static boolean x(String name) {
        return s0.f6672d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(name);
    }

    private static boolean y(String name) {
        if (s0.f6669a <= 22) {
            String str = s0.f6672d;
            if (("ODROID-XU3".equals(str) || "Nexus 10".equals(str)) && ("OMX.Exynos.AVC.Decoder".equals(name) || "OMX.Exynos.AVC.Decoder.secure".equals(name))) {
                return true;
            }
        }
        return false;
    }

    private static final boolean z(String name) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(name) && "mcv5a".equals(s0.f6670b)) ? false : true;
    }

    @Nullable
    @RequiresApi(21)
    public Point b(int width, int height) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4867d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, width, height);
    }

    public com.google.android.exoplayer2.decoder.e e(Format oldFormat, Format newFormat) {
        int i11 = !s0.c(oldFormat.f4038q, newFormat.f4038q) ? 8 : 0;
        if (this.f4874k) {
            if (oldFormat.A != newFormat.A) {
                i11 |= 1024;
            }
            if (!this.f4868e && (oldFormat.f4043x != newFormat.f4043x || oldFormat.f4044y != newFormat.f4044y)) {
                i11 |= 512;
            }
            if (!s0.c(oldFormat.L, newFormat.L)) {
                i11 |= 2048;
            }
            if (x(this.f4864a) && !oldFormat.d(newFormat)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new com.google.android.exoplayer2.decoder.e(this.f4864a, oldFormat, newFormat, oldFormat.d(newFormat) ? 3 : 2, 0);
            }
        } else {
            if (oldFormat.M != newFormat.M) {
                i11 |= 4096;
            }
            if (oldFormat.P != newFormat.P) {
                i11 |= 8192;
            }
            if (oldFormat.Q != newFormat.Q) {
                i11 |= 16384;
            }
            if (i11 == 0 && MediaMimeType.AUDIO_AAC.equals(this.f4865b)) {
                Pair<Integer, Integer> pairP = MediaCodecUtil.p(oldFormat);
                Pair<Integer, Integer> pairP2 = MediaCodecUtil.p(newFormat);
                if (pairP != null && pairP2 != null) {
                    int iIntValue = ((Integer) pairP.first).intValue();
                    int iIntValue2 = ((Integer) pairP2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new com.google.android.exoplayer2.decoder.e(this.f4864a, oldFormat, newFormat, 3, 0);
                    }
                }
            }
            if (!oldFormat.d(newFormat)) {
                i11 |= 32;
            }
            if (w(this.f4865b)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new com.google.android.exoplayer2.decoder.e(this.f4864a, oldFormat, newFormat, 1, 0);
            }
        }
        return new com.google.android.exoplayer2.decoder.e(this.f4864a, oldFormat, newFormat, 0, i11);
    }

    public MediaCodecInfo.CodecProfileLevel[] g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4867d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    @RequiresApi(21)
    public boolean j(int channelCount) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4867d;
        if (codecCapabilities == null) {
            v("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            v("channelCount.aCaps");
            return false;
        }
        if (a(this.f4864a, this.f4865b, audioCapabilities.getMaxInputChannelCount()) >= channelCount) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("channelCount.support, ");
        sb2.append(channelCount);
        v(sb2.toString());
        return false;
    }

    @RequiresApi(21)
    public boolean k(int sampleRate) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4867d;
        if (codecCapabilities == null) {
            v("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            v("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(sampleRate)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(31);
        sb2.append("sampleRate.support, ");
        sb2.append(sampleRate);
        v(sb2.toString());
        return false;
    }

    public boolean l(Format format) {
        String strG;
        String str = format.f4034k;
        if (str == null || this.f4865b == null || (strG = com.google.android.exoplayer2.util.w.g(str)) == null) {
            return true;
        }
        if (!this.f4865b.equals(strG)) {
            String str2 = format.f4034k;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 13 + strG.length());
            sb2.append("codec.mime ");
            sb2.append(str2);
            sb2.append(", ");
            sb2.append(strG);
            v(sb2.toString());
            return false;
        }
        Pair<Integer, Integer> pairP = MediaCodecUtil.p(format);
        if (pairP == null) {
            return true;
        }
        int iIntValue = ((Integer) pairP.first).intValue();
        int iIntValue2 = ((Integer) pairP.second).intValue();
        if (!this.f4874k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = g();
        if (s0.f6669a <= 23 && "video/x-vnd.on2.vp9".equals(this.f4865b) && codecProfileLevelArrG.length == 0) {
            codecProfileLevelArrG = f(this.f4867d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrG) {
            if (codecProfileLevel.profile == iIntValue && codecProfileLevel.level >= iIntValue2) {
                return true;
            }
        }
        String str3 = format.f4034k;
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 22 + strG.length());
        sb3.append("codec.profileLevel, ");
        sb3.append(str3);
        sb3.append(", ");
        sb3.append(strG);
        v(sb3.toString());
        return false;
    }

    public boolean m(Format format) throws MediaCodecUtil.DecoderQueryException {
        int i11;
        if (!l(format)) {
            return false;
        }
        if (!this.f4874k) {
            if (s0.f6669a >= 21) {
                int i12 = format.P;
                if (i12 != -1 && !k(i12)) {
                    return false;
                }
                int i13 = format.M;
                if (i13 != -1 && !j(i13)) {
                    return false;
                }
            }
            return true;
        }
        int i14 = format.f4043x;
        if (i14 <= 0 || (i11 = format.f4044y) <= 0) {
            return true;
        }
        if (s0.f6669a >= 21) {
            return t(i14, i11, format.f4045z);
        }
        boolean z11 = i14 * i11 <= MediaCodecUtil.M();
        if (!z11) {
            int i15 = format.f4043x;
            int i16 = format.f4044y;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("legacyFrameSize, ");
            sb2.append(i15);
            sb2.append("x");
            sb2.append(i16);
            v(sb2.toString());
        }
        return z11;
    }

    public boolean n() {
        if (s0.f6669a >= 29 && "video/x-vnd.on2.vp9".equals(this.f4865b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean o(Format format) {
        if (this.f4874k) {
            return this.f4868e;
        }
        Pair<Integer, Integer> pairP = MediaCodecUtil.p(format);
        return pairP != null && ((Integer) pairP.first).intValue() == 42;
    }

    @RequiresApi(21)
    public boolean t(int width, int height, double frameRate) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4867d;
        if (codecCapabilities == null) {
            v("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            v("sizeAndRate.vCaps");
            return false;
        }
        if (d(videoCapabilities, width, height, frameRate)) {
            return true;
        }
        if (width < height && z(this.f4864a) && d(videoCapabilities, height, width, frameRate)) {
            StringBuilder sb2 = new StringBuilder(69);
            sb2.append("sizeAndRate.rotated, ");
            sb2.append(width);
            sb2.append("x");
            sb2.append(height);
            sb2.append("x");
            sb2.append(frameRate);
            u(sb2.toString());
            return true;
        }
        StringBuilder sb3 = new StringBuilder(69);
        sb3.append("sizeAndRate.support, ");
        sb3.append(width);
        sb3.append("x");
        sb3.append(height);
        sb3.append("x");
        sb3.append(frameRate);
        v(sb3.toString());
        return false;
    }

    public String toString() {
        return this.f4864a;
    }
}
