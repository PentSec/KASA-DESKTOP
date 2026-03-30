package com.google.android.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.video.ColorInfo;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class MediaCodecUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f4797a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("MediaCodecUtil.class")
    private static final HashMap<b, List<l>> f4798b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f4799c = -1;

    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable cause) {
            super("Failed to query underlying media codecs", cause);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4802c;

        public b(String mimeType, boolean secure, boolean tunneling) {
            this.f4800a = mimeType;
            this.f4801b = secure;
            this.f4802c = tunneling;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f4800a, bVar.f4800a) && this.f4801b == bVar.f4801b && this.f4802c == bVar.f4802c;
        }

        public int hashCode() {
            return ((((this.f4800a.hashCode() + 31) * 31) + (this.f4801b ? 1231 : 1237)) * 31) + (this.f4802c ? 1231 : 1237);
        }
    }

    private interface c {
        boolean a(String feature, String mimeType, MediaCodecInfo.CodecCapabilities capabilities);

        MediaCodecInfo b(int index);

        boolean c(String feature, String mimeType, MediaCodecInfo.CodecCapabilities capabilities);

        int d();

        boolean e();
    }

    private static final class d implements c {
        private d() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean a(String feature, String mimeType, MediaCodecInfo.CodecCapabilities capabilities) {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo b(int index) {
            return MediaCodecList.getCodecInfoAt(index);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean c(String feature, String mimeType, MediaCodecInfo.CodecCapabilities capabilities) {
            return "secure-playback".equals(feature) && MediaMimeType.VIDEO_AVC.equals(mimeType);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public int d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean e() {
            return false;
        }
    }

    @RequiresApi(21)
    private static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private MediaCodecInfo[] f4804b;

        public e(boolean includeSecure, boolean includeTunneling) {
            this.f4803a = (includeSecure || includeTunneling) ? 1 : 0;
        }

        private void f() {
            if (this.f4804b == null) {
                this.f4804b = new MediaCodecList(this.f4803a).getCodecInfos();
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean a(String feature, String mimeType, MediaCodecInfo.CodecCapabilities capabilities) {
            return capabilities.isFeatureRequired(feature);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo b(int index) {
            f();
            return this.f4804b[index];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean c(String feature, String mimeType, MediaCodecInfo.CodecCapabilities capabilities) {
            return capabilities.isFeatureSupported(feature);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public int d() {
            f();
            return this.f4804b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f<T> {
        int a(T t11);
    }

    @RequiresApi(29)
    private static boolean A(MediaCodecInfo info) {
        return info.isAlias();
    }

    private static boolean B(MediaCodecInfo info, String name, boolean secureDecodersExplicit, String mimeType) {
        if (info.isEncoder() || (!secureDecodersExplicit && name.endsWith(".secure"))) {
            return false;
        }
        int i11 = s0.f6669a;
        if (i11 < 21 && ("CIPAACDecoder".equals(name) || "CIPMP3Decoder".equals(name) || "CIPVorbisDecoder".equals(name) || "CIPAMRNBDecoder".equals(name) || "AACDecoder".equals(name) || "MP3Decoder".equals(name))) {
            return false;
        }
        if (i11 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(name)) {
            String str = s0.f6670b;
            if ("a70".equals(str) || ("Xiaomi".equals(s0.f6671c) && str.startsWith("HM"))) {
                return false;
            }
        }
        if (i11 == 16 && "OMX.qcom.audio.decoder.mp3".equals(name)) {
            String str2 = s0.f6670b;
            if ("dlxu".equals(str2) || "protou".equals(str2) || "ville".equals(str2) || "villeplus".equals(str2) || "villec2".equals(str2) || str2.startsWith("gee") || "C6602".equals(str2) || "C6603".equals(str2) || "C6606".equals(str2) || "C6616".equals(str2) || "L36h".equals(str2) || "SO-02E".equals(str2)) {
                return false;
            }
        }
        if (i11 == 16 && "OMX.qcom.audio.decoder.aac".equals(name)) {
            String str3 = s0.f6670b;
            if ("C1504".equals(str3) || "C1505".equals(str3) || "C1604".equals(str3) || "C1605".equals(str3)) {
                return false;
            }
        }
        if (i11 < 24 && (("OMX.SEC.aac.dec".equals(name) || "OMX.Exynos.AAC.Decoder".equals(name)) && "samsung".equals(s0.f6671c))) {
            String str4 = s0.f6670b;
            if (str4.startsWith("zeroflte") || str4.startsWith("zerolte") || str4.startsWith("zenlte") || "SC-05G".equals(str4) || "marinelteatt".equals(str4) || "404SC".equals(str4) || "SC-04G".equals(str4) || "SCV31".equals(str4)) {
                return false;
            }
        }
        if (i11 <= 19 && "OMX.SEC.vp8.dec".equals(name) && "samsung".equals(s0.f6671c)) {
            String str5 = s0.f6670b;
            if (str5.startsWith("d2") || str5.startsWith("serrano") || str5.startsWith("jflte") || str5.startsWith("santos") || str5.startsWith("t0")) {
                return false;
            }
        }
        if (i11 <= 19 && s0.f6670b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(name)) {
            return false;
        }
        return ("audio/eac3-joc".equals(mimeType) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(name)) ? false : true;
    }

    private static boolean C(MediaCodecInfo codecInfo) {
        return s0.f6669a >= 29 ? D(codecInfo) : !E(codecInfo);
    }

    @RequiresApi(29)
    private static boolean D(MediaCodecInfo codecInfo) {
        return codecInfo.isHardwareAccelerated();
    }

    private static boolean E(MediaCodecInfo codecInfo) {
        if (s0.f6669a >= 29) {
            return F(codecInfo);
        }
        String strE = com.google.common.base.a.e(codecInfo.getName());
        if (strE.startsWith("arc.")) {
            return false;
        }
        return strE.startsWith("omx.google.") || strE.startsWith("omx.ffmpeg.") || (strE.startsWith("omx.sec.") && strE.contains(".sw.")) || strE.equals("omx.qcom.video.decoder.hevcswvdec") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.") || !(strE.startsWith("omx.") || strE.startsWith("c2."));
    }

    @RequiresApi(29)
    private static boolean F(MediaCodecInfo codecInfo) {
        return codecInfo.isSoftwareOnly();
    }

    private static boolean G(MediaCodecInfo codecInfo) {
        if (s0.f6669a >= 29) {
            return H(codecInfo);
        }
        String strE = com.google.common.base.a.e(codecInfo.getName());
        return (strE.startsWith("omx.google.") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.")) ? false : true;
    }

    @RequiresApi(29)
    private static boolean H(MediaCodecInfo codecInfo) {
        return codecInfo.isVendor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int I(l lVar) {
        String str = lVar.f4864a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (s0.f6669a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int J(l lVar) {
        return lVar.f4864a.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int K(Format format, l lVar) {
        try {
            return lVar.m(format) ? 1 : 0;
        } catch (DecoderQueryException unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int L(f fVar, Object obj, Object obj2) {
        return fVar.a(obj2) - fVar.a(obj);
    }

    public static int M() throws DecoderQueryException {
        if (f4799c == -1) {
            int iMax = 0;
            l lVarQ = q(MediaMimeType.VIDEO_AVC, false, false);
            if (lVarQ != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = lVarQ.g();
                int length = codecProfileLevelArrG.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(h(codecProfileLevelArrG[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, s0.f6669a >= 21 ? 345600 : 172800);
            }
            f4799c = iMax;
        }
        return f4799c;
    }

    private static int N(int profileNumber) {
        int i11 = 17;
        if (profileNumber != 17) {
            i11 = 20;
            if (profileNumber != 20) {
                i11 = 23;
                if (profileNumber != 23) {
                    i11 = 29;
                    if (profileNumber != 29) {
                        i11 = 39;
                        if (profileNumber != 39) {
                            i11 = 42;
                            if (profileNumber != 42) {
                                switch (profileNumber) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i11;
    }

    private static <T> void O(List<T> list, final f<T> scoreProvider) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.exoplayer2.mediacodec.v
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.L(scoreProvider, obj, obj2);
            }
        });
    }

    private static int P(int levelNumber) {
        if (levelNumber == 10) {
            return 1;
        }
        if (levelNumber == 11) {
            return 2;
        }
        if (levelNumber == 20) {
            return 4;
        }
        if (levelNumber == 21) {
            return 8;
        }
        if (levelNumber == 30) {
            return 16;
        }
        if (levelNumber == 31) {
            return 32;
        }
        if (levelNumber == 40) {
            return 64;
        }
        if (levelNumber == 41) {
            return 128;
        }
        if (levelNumber == 50) {
            return 256;
        }
        if (levelNumber == 51) {
            return 512;
        }
        switch (levelNumber) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int Q(int profileNumber) {
        if (profileNumber == 0) {
            return 1;
        }
        if (profileNumber == 1) {
            return 2;
        }
        if (profileNumber != 2) {
            return profileNumber != 3 ? -1 : 8;
        }
        return 4;
    }

    private static void e(String mimeType, List<l> decoderInfos) {
        if (MediaMimeType.AUDIO_RAW.equals(mimeType)) {
            if (s0.f6669a < 26 && s0.f6670b.equals("R9") && decoderInfos.size() == 1 && decoderInfos.get(0).f4864a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                decoderInfos.add(l.A("OMX.google.raw.decoder", MediaMimeType.AUDIO_RAW, MediaMimeType.AUDIO_RAW, null, false, true, false, false, false));
            }
            O(decoderInfos, new f() { // from class: com.google.android.exoplayer2.mediacodec.s
                @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.f
                public final int a(Object obj) {
                    return MediaCodecUtil.I((l) obj);
                }
            });
        }
        int i11 = s0.f6669a;
        if (i11 < 21 && decoderInfos.size() > 1) {
            String str = decoderInfos.get(0).f4864a;
            if ("OMX.SEC.mp3.dec".equals(str) || "OMX.SEC.MP3.Decoder".equals(str) || "OMX.brcm.audio.mp3.decoder".equals(str)) {
                O(decoderInfos, new f() { // from class: com.google.android.exoplayer2.mediacodec.t
                    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.f
                    public final int a(Object obj) {
                        return MediaCodecUtil.J((l) obj);
                    }
                });
            }
        }
        if (i11 >= 30 || decoderInfos.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(decoderInfos.get(0).f4864a)) {
            return;
        }
        decoderInfos.add(decoderInfos.remove(0));
    }

    private static int f(int levelNumber) {
        switch (levelNumber) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int g(int levelNumber) {
        switch (levelNumber) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (levelNumber) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (levelNumber) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (levelNumber) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (levelNumber) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int h(int avcLevel) {
        if (avcLevel == 1 || avcLevel == 2) {
            return 25344;
        }
        switch (avcLevel) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    private static int i(int profileNumber) {
        if (profileNumber == 66) {
            return 1;
        }
        if (profileNumber == 77) {
            return 2;
        }
        if (profileNumber == 88) {
            return 4;
        }
        if (profileNumber == 100) {
            return 8;
        }
        if (profileNumber == 110) {
            return 16;
        }
        if (profileNumber != 122) {
            return profileNumber != 244 ? -1 : 64;
        }
        return 32;
    }

    @Nullable
    private static Integer j(@Nullable String levelString) {
        if (levelString == null) {
            return null;
        }
        switch (levelString) {
        }
        return null;
    }

    @Nullable
    private static Integer k(@Nullable String profileString) {
        if (profileString == null) {
            return null;
        }
        switch (profileString) {
        }
        return null;
    }

    @Nullable
    private static Pair<Integer, Integer> l(String codec, String[] parts) {
        int iN;
        if (parts.length != 3) {
            String strValueOf = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf) : new String("Ignoring malformed MP4A codec string: "));
            return null;
        }
        try {
            if (MediaMimeType.AUDIO_AAC.equals(com.google.android.exoplayer2.util.w.h(Integer.parseInt(parts[1], 16))) && (iN = N(Integer.parseInt(parts[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iN), 0);
            }
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf2) : new String("Ignoring malformed MP4A codec string: "));
        }
        return null;
    }

    @Nullable
    private static Pair<Integer, Integer> m(String codec, String[] parts, @Nullable ColorInfo colorInfo) {
        int i11;
        if (parts.length < 4) {
            String strValueOf = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
        try {
            int i12 = Integer.parseInt(parts[1]);
            int i13 = Integer.parseInt(parts[2].substring(0, 2));
            int i14 = Integer.parseInt(parts[3]);
            if (i12 != 0) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown AV1 profile: ");
                sb2.append(i12);
                com.google.android.exoplayer2.util.s.h("MediaCodecUtil", sb2.toString());
                return null;
            }
            if (i14 != 8 && i14 != 10) {
                StringBuilder sb3 = new StringBuilder(34);
                sb3.append("Unknown AV1 bit depth: ");
                sb3.append(i14);
                com.google.android.exoplayer2.util.s.h("MediaCodecUtil", sb3.toString());
                return null;
            }
            int i15 = i14 != 8 ? (colorInfo == null || !(colorInfo.f6731d != null || (i11 = colorInfo.f6730c) == 7 || i11 == 6)) ? 2 : 4096 : 1;
            int iF = f(i13);
            if (iF != -1) {
                return new Pair<>(Integer.valueOf(i15), Integer.valueOf(iF));
            }
            StringBuilder sb4 = new StringBuilder(30);
            sb4.append("Unknown AV1 level: ");
            sb4.append(i13);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", sb4.toString());
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf2) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
    }

    @Nullable
    private static Pair<Integer, Integer> n(String codec, String[] parts) {
        int i11;
        int i12;
        if (parts.length < 2) {
            String strValueOf = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
        try {
            if (parts[1].length() == 6) {
                i12 = Integer.parseInt(parts[1].substring(0, 2), 16);
                i11 = Integer.parseInt(parts[1].substring(4), 16);
            } else {
                if (parts.length < 3) {
                    String strValueOf2 = String.valueOf(codec);
                    com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf2) : new String("Ignoring malformed AVC codec string: "));
                    return null;
                }
                int i13 = Integer.parseInt(parts[1]);
                i11 = Integer.parseInt(parts[2]);
                i12 = i13;
            }
            int i14 = i(i12);
            if (i14 == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown AVC profile: ");
                sb2.append(i12);
                com.google.android.exoplayer2.util.s.h("MediaCodecUtil", sb2.toString());
                return null;
            }
            int iG = g(i11);
            if (iG != -1) {
                return new Pair<>(Integer.valueOf(i14), Integer.valueOf(iG));
            }
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Unknown AVC level: ");
            sb3.append(i11);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", sb3.toString());
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf3 = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf3.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf3) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
    }

    @Nullable
    private static String o(MediaCodecInfo info, String name, String mimeType) {
        for (String str : info.getSupportedTypes()) {
            if (str.equalsIgnoreCase(mimeType)) {
                return str;
            }
        }
        if (mimeType.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(name)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(name) || "OMX.realtek.video.decoder.tunneled".equals(name)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (mimeType.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
            return "audio/x-lg-alac";
        }
        if (mimeType.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    @Nullable
    public static Pair<Integer, Integer> p(Format format) {
        String str = format.f4034k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(format.f4038q)) {
            return v(format.f4034k, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2) {
            case "av01":
                return m(format.f4034k, strArrSplit, format.L);
            case "avc1":
            case "avc2":
                return n(format.f4034k, strArrSplit);
            case "hev1":
            case "hvc1":
                return w(format.f4034k, strArrSplit);
            case "mp4a":
                return l(format.f4034k, strArrSplit);
            case "vp09":
                return x(format.f4034k, strArrSplit);
            default:
                return null;
        }
    }

    @Nullable
    public static l q(String mimeType, boolean secure, boolean tunneling) throws DecoderQueryException {
        List<l> listR = r(mimeType, secure, tunneling);
        if (listR.isEmpty()) {
            return null;
        }
        return listR.get(0);
    }

    public static synchronized List<l> r(String mimeType, boolean secure, boolean tunneling) throws DecoderQueryException {
        b bVar = new b(mimeType, secure, tunneling);
        HashMap<b, List<l>> map = f4798b;
        List<l> list = map.get(bVar);
        if (list != null) {
            return list;
        }
        int i11 = s0.f6669a;
        ArrayList<l> arrayListS = s(bVar, i11 >= 21 ? new e(secure, tunneling) : new d());
        if (secure && arrayListS.isEmpty() && 21 <= i11 && i11 <= 23) {
            arrayListS = s(bVar, new d());
            if (!arrayListS.isEmpty()) {
                String str = arrayListS.get(0).f4864a;
                StringBuilder sb2 = new StringBuilder(String.valueOf(mimeType).length() + 63 + String.valueOf(str).length());
                sb2.append("MediaCodecList API didn't list secure decoder for: ");
                sb2.append(mimeType);
                sb2.append(". Assuming: ");
                sb2.append(str);
                com.google.android.exoplayer2.util.s.h("MediaCodecUtil", sb2.toString());
            }
        }
        e(mimeType, arrayListS);
        List<l> listUnmodifiableList = Collections.unmodifiableList(arrayListS);
        map.put(bVar, listUnmodifiableList);
        return listUnmodifiableList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.ArrayList<com.google.android.exoplayer2.mediacodec.l> s(com.google.android.exoplayer2.mediacodec.MediaCodecUtil.b r24, com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c r25) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.s(com.google.android.exoplayer2.mediacodec.MediaCodecUtil$b, com.google.android.exoplayer2.mediacodec.MediaCodecUtil$c):java.util.ArrayList");
    }

    @CheckResult
    public static List<l> t(List<l> decoderInfos, final Format format) {
        ArrayList arrayList = new ArrayList(decoderInfos);
        O(arrayList, new f() { // from class: com.google.android.exoplayer2.mediacodec.u
            @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.f
            public final int a(Object obj) {
                return MediaCodecUtil.K(format, (l) obj);
            }
        });
        return arrayList;
    }

    @Nullable
    public static l u() throws DecoderQueryException {
        return q(MediaMimeType.AUDIO_RAW, false, false);
    }

    @Nullable
    private static Pair<Integer, Integer> v(String codec, String[] parts) {
        if (parts.length < 3) {
            String strValueOf = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        Matcher matcher = f4797a.matcher(parts[1]);
        if (!matcher.matches()) {
            String strValueOf2 = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf2) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numK = k(strGroup);
        if (numK == null) {
            String strValueOf3 = String.valueOf(strGroup);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown Dolby Vision profile string: ".concat(strValueOf3) : new String("Unknown Dolby Vision profile string: "));
            return null;
        }
        String str = parts[2];
        Integer numJ = j(str);
        if (numJ != null) {
            return new Pair<>(numK, numJ);
        }
        String strValueOf4 = String.valueOf(str);
        com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf4.length() != 0 ? "Unknown Dolby Vision level string: ".concat(strValueOf4) : new String("Unknown Dolby Vision level string: "));
        return null;
    }

    @Nullable
    private static Pair<Integer, Integer> w(String codec, String[] parts) {
        if (parts.length < 4) {
            String strValueOf = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        int i11 = 1;
        Matcher matcher = f4797a.matcher(parts[1]);
        if (!matcher.matches()) {
            String strValueOf2 = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf2) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!ExifInterface.GPS_MEASUREMENT_2D.equals(strGroup)) {
                String strValueOf3 = String.valueOf(strGroup);
                com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown HEVC profile string: ".concat(strValueOf3) : new String("Unknown HEVC profile string: "));
                return null;
            }
            i11 = 2;
        }
        String str = parts[3];
        Integer numY = y(str);
        if (numY != null) {
            return new Pair<>(Integer.valueOf(i11), numY);
        }
        String strValueOf4 = String.valueOf(str);
        com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf4.length() != 0 ? "Unknown HEVC level string: ".concat(strValueOf4) : new String("Unknown HEVC level string: "));
        return null;
    }

    @Nullable
    private static Pair<Integer, Integer> x(String codec, String[] parts) {
        if (parts.length < 3) {
            String strValueOf = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
        try {
            int i11 = Integer.parseInt(parts[1]);
            int i12 = Integer.parseInt(parts[2]);
            int iQ = Q(i11);
            if (iQ == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown VP9 profile: ");
                sb2.append(i11);
                com.google.android.exoplayer2.util.s.h("MediaCodecUtil", sb2.toString());
                return null;
            }
            int iP = P(i12);
            if (iP != -1) {
                return new Pair<>(Integer.valueOf(iQ), Integer.valueOf(iP));
            }
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Unknown VP9 level: ");
            sb3.append(i12);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", sb3.toString());
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(codec);
            com.google.android.exoplayer2.util.s.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf2) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    private static Integer y(@Nullable String codecString) {
        if (codecString == null) {
            return null;
        }
        byte b11 = -1;
        switch (codecString.hashCode()) {
            case 70821:
                if (codecString.equals("H30")) {
                    b11 = 0;
                }
                break;
            case 70914:
                if (codecString.equals("H60")) {
                    b11 = 1;
                }
                break;
            case 70917:
                if (codecString.equals("H63")) {
                    b11 = 2;
                }
                break;
            case 71007:
                if (codecString.equals("H90")) {
                    b11 = 3;
                }
                break;
            case 71010:
                if (codecString.equals("H93")) {
                    b11 = 4;
                }
                break;
            case 74665:
                if (codecString.equals("L30")) {
                    b11 = 5;
                }
                break;
            case 74758:
                if (codecString.equals("L60")) {
                    b11 = 6;
                }
                break;
            case 74761:
                if (codecString.equals("L63")) {
                    b11 = 7;
                }
                break;
            case 74851:
                if (codecString.equals("L90")) {
                    b11 = 8;
                }
                break;
            case 74854:
                if (codecString.equals("L93")) {
                    b11 = 9;
                }
                break;
            case 2193639:
                if (codecString.equals("H120")) {
                    b11 = 10;
                }
                break;
            case 2193642:
                if (codecString.equals("H123")) {
                    b11 = 11;
                }
                break;
            case 2193732:
                if (codecString.equals("H150")) {
                    b11 = 12;
                }
                break;
            case 2193735:
                if (codecString.equals("H153")) {
                    b11 = 13;
                }
                break;
            case 2193738:
                if (codecString.equals("H156")) {
                    b11 = 14;
                }
                break;
            case 2193825:
                if (codecString.equals("H180")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 2193828:
                if (codecString.equals("H183")) {
                    b11 = 16;
                }
                break;
            case 2193831:
                if (codecString.equals("H186")) {
                    b11 = 17;
                }
                break;
            case 2312803:
                if (codecString.equals("L120")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 2312806:
                if (codecString.equals("L123")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 2312896:
                if (codecString.equals("L150")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 2312899:
                if (codecString.equals("L153")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 2312902:
                if (codecString.equals("L156")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 2312989:
                if (codecString.equals("L180")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 2312992:
                if (codecString.equals("L183")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 2312995:
                if (codecString.equals("L186")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
        }
        switch (b11) {
        }
        return null;
    }

    private static boolean z(MediaCodecInfo info) {
        return s0.f6669a >= 29 && A(info);
    }
}
