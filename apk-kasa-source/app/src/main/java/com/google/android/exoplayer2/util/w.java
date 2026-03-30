package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MimeTypes.java */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ArrayList<a> f6686a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f6687b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: compiled from: MimeTypes.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6690c;
    }

    /* JADX INFO: compiled from: MimeTypes.java */
    @VisibleForTesting
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6692b;

        public b(int objectTypeIndication, int audioObjectTypeIndication) {
            this.f6691a = objectTypeIndication;
            this.f6692b = audioObjectTypeIndication;
        }
    }

    public static boolean a(@Nullable String mimeType, @Nullable String codec) {
        b bVarI;
        int iC;
        if (mimeType == null) {
            return false;
        }
        switch (mimeType) {
            case "audio/mp4a-latm":
                if (codec != null && (bVarI = i(codec)) != null && (iC = com.google.android.exoplayer2.audio.a.c(bVarI.f6692b)) != 0 && iC != 16) {
                    break;
                }
                break;
        }
        return false;
    }

    public static boolean b(@Nullable String codecs, String mimeType) {
        return d(codecs, mimeType) != null;
    }

    @Nullable
    public static String c(@Nullable String codecs) {
        if (codecs == null) {
            return null;
        }
        for (String str : s0.K0(codecs)) {
            String strG = g(str);
            if (strG != null && o(strG)) {
                return strG;
            }
        }
        return null;
    }

    @Nullable
    public static String d(@Nullable String codecs, @Nullable String mimeType) {
        if (codecs == null || mimeType == null) {
            return null;
        }
        String[] strArrK0 = s0.K0(codecs);
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArrK0) {
            if (mimeType.equals(g(str))) {
                if (sb2.length() > 0) {
                    sb2.append(SSLClient.COMMA);
                }
                sb2.append(str);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    @Nullable
    private static String e(String codec) {
        int size = f6686a.size();
        for (int i11 = 0; i11 < size; i11++) {
            a aVar = f6686a.get(i11);
            if (codec.startsWith(aVar.f6689b)) {
                return aVar.f6688a;
            }
        }
        return null;
    }

    public static int f(String mimeType, @Nullable String codec) {
        b bVarI;
        mimeType.hashCode();
        switch (mimeType) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (codec == null || (bVarI = i(codec)) == null) {
                    return 0;
                }
                return com.google.android.exoplayer2.audio.a.c(bVarI.f6692b);
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    @Nullable
    public static String g(@Nullable String codec) {
        b bVarI;
        String strH = null;
        if (codec == null) {
            return null;
        }
        String strE = com.google.common.base.a.e(codec.trim());
        if (strE.startsWith("avc1") || strE.startsWith("avc3")) {
            return MediaMimeType.VIDEO_AVC;
        }
        if (strE.startsWith("hev1") || strE.startsWith("hvc1")) {
            return MediaMimeType.VIDEO_HEVC;
        }
        if (strE.startsWith("dvav") || strE.startsWith("dva1") || strE.startsWith("dvhe") || strE.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strE.startsWith("av01")) {
            return "video/av01";
        }
        if (strE.startsWith("vp9") || strE.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strE.startsWith("vp8") || strE.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (!strE.startsWith("mp4a")) {
            return strE.startsWith("mha1") ? "audio/mha1" : strE.startsWith("mhm1") ? "audio/mhm1" : (strE.startsWith("ac-3") || strE.startsWith("dac3")) ? "audio/ac3" : (strE.startsWith("ec-3") || strE.startsWith("dec3")) ? "audio/eac3" : strE.startsWith("ec+3") ? "audio/eac3-joc" : (strE.startsWith("ac-4") || strE.startsWith("dac4")) ? "audio/ac4" : strE.startsWith("dtsc") ? "audio/vnd.dts" : strE.startsWith("dtse") ? "audio/vnd.dts.hd;profile=lbr" : (strE.startsWith("dtsh") || strE.startsWith("dtsl")) ? "audio/vnd.dts.hd" : strE.startsWith("dtsx") ? "audio/vnd.dts.uhd" : strE.startsWith("opus") ? "audio/opus" : strE.startsWith("vorbis") ? "audio/vorbis" : strE.startsWith("flac") ? "audio/flac" : strE.startsWith("stpp") ? "application/ttml+xml" : strE.startsWith("wvtt") ? "text/vtt" : strE.contains("cea708") ? "application/cea-708" : (strE.contains("eia608") || strE.contains("cea608")) ? "application/cea-608" : e(strE);
        }
        if (strE.startsWith("mp4a.") && (bVarI = i(strE)) != null) {
            strH = h(bVarI.f6691a);
        }
        return strH == null ? MediaMimeType.AUDIO_AAC : strH;
    }

    @Nullable
    public static String h(int objectType) {
        if (objectType == 32) {
            return "video/mp4v-es";
        }
        if (objectType == 33) {
            return MediaMimeType.VIDEO_AVC;
        }
        if (objectType == 35) {
            return MediaMimeType.VIDEO_HEVC;
        }
        if (objectType == 64) {
            return MediaMimeType.AUDIO_AAC;
        }
        if (objectType == 163) {
            return "video/wvc1";
        }
        if (objectType == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (objectType == 165) {
            return "audio/ac3";
        }
        if (objectType == 166) {
            return "audio/eac3";
        }
        switch (objectType) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return MediaMimeType.AUDIO_AAC;
            case 105:
            case 107:
                return MediaMimeType.AUDIO_MPEG;
            case 106:
                return "video/mpeg";
            default:
                switch (objectType) {
                    case BR.recommendVisible /* 169 */:
                    case BR.resolutionEventSubject /* 172 */:
                        return "audio/vnd.dts";
                    case BR.recordDuration /* 170 */:
                    case BR.relayEventSubject /* 171 */:
                        return "audio/vnd.dts.hd";
                    case BR.resolutionVisible /* 173 */:
                        return "audio/opus";
                    case BR.richNotificationStatus /* 174 */:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    @Nullable
    @VisibleForTesting
    static b i(String codec) {
        Matcher matcher = f6687b.matcher(codec);
        if (!matcher.matches()) {
            return null;
        }
        String str = (String) com.google.android.exoplayer2.util.a.e(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new b(Integer.parseInt(str, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Nullable
    private static String j(@Nullable String mimeType) {
        int iIndexOf;
        if (mimeType == null || (iIndexOf = mimeType.indexOf(47)) == -1) {
            return null;
        }
        return mimeType.substring(0, iIndexOf);
    }

    public static int k(@Nullable String mimeType) {
        if (TextUtils.isEmpty(mimeType)) {
            return -1;
        }
        if (o(mimeType)) {
            return 1;
        }
        if (q(mimeType)) {
            return 2;
        }
        if (p(mimeType)) {
            return 3;
        }
        if ("application/id3".equals(mimeType) || "application/x-emsg".equals(mimeType) || "application/x-scte35".equals(mimeType)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(mimeType)) {
            return 6;
        }
        return l(mimeType);
    }

    private static int l(String mimeType) {
        int size = f6686a.size();
        for (int i11 = 0; i11 < size; i11++) {
            a aVar = f6686a.get(i11);
            if (mimeType.equals(aVar.f6688a)) {
                return aVar.f6690c;
            }
        }
        return -1;
    }

    public static int m(String codec) {
        return k(g(codec));
    }

    @Nullable
    public static String n(@Nullable String codecs) {
        if (codecs == null) {
            return null;
        }
        for (String str : s0.K0(codecs)) {
            String strG = g(str);
            if (strG != null && q(strG)) {
                return strG;
            }
        }
        return null;
    }

    public static boolean o(@Nullable String mimeType) {
        return "audio".equals(j(mimeType));
    }

    public static boolean p(@Nullable String mimeType) {
        return "text".equals(j(mimeType)) || "application/cea-608".equals(mimeType) || "application/cea-708".equals(mimeType) || "application/x-mp4-cea-608".equals(mimeType) || "application/x-subrip".equals(mimeType) || "application/ttml+xml".equals(mimeType) || "application/x-quicktime-tx3g".equals(mimeType) || "application/x-mp4-vtt".equals(mimeType) || "application/x-rawcc".equals(mimeType) || "application/vobsub".equals(mimeType) || "application/pgs".equals(mimeType) || "application/dvbsubs".equals(mimeType);
    }

    public static boolean q(@Nullable String mimeType) {
        return "video".equals(j(mimeType));
    }

    public static String r(String mimeType) {
        mimeType.hashCode();
        switch (mimeType) {
            case "audio/x-flac":
                return "audio/flac";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mp3":
                return MediaMimeType.AUDIO_MPEG;
            default:
                return mimeType;
        }
    }
}
