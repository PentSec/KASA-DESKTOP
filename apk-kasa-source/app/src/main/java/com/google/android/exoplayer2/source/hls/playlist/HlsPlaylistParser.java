package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.i;
import com.google.android.exoplayer2.source.hls.playlist.c;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.quartz.utils.Key;
import r2.l;

/* JADX INFO: loaded from: classes.dex */
public final class HlsPlaylistParser implements j.a<g3.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f5547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final d f5548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f5523c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f5524d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f5525e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f5526f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f5527g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f5528h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f5529i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f5530j = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f5531k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f5532l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f5533m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f5534n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f5535o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f5536p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f5537q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f5538r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Pattern f5539s = c("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f5540t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f5541u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pattern f5542v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Pattern f5543w = c("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Pattern f5544x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Pattern f5545y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f5546z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    private static final Pattern A = Pattern.compile("LAST-MSN=(\\d+)\\b");
    private static final Pattern B = Pattern.compile("LAST-PART=(\\d+)\\b");
    private static final Pattern C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    private static final Pattern F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    private static final Pattern G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    private static final Pattern H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    private static final Pattern I = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    private static final Pattern J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    private static final Pattern K = Pattern.compile("URI=\"(.+?)\"");
    private static final Pattern L = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern N = Pattern.compile("TYPE=(PART|MAP)");
    private static final Pattern O = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern P = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern Q = Pattern.compile("GROUP-ID=\"(.+?)\"");
    private static final Pattern R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    private static final Pattern S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern T = c("AUTOSELECT");
    private static final Pattern U = c(Key.DEFAULT_GROUP);
    private static final Pattern V = c("FORCED");
    private static final Pattern W = c("INDEPENDENT");
    private static final Pattern X = c("GAP");
    private static final Pattern Y = c("PRECISE");
    private static final Pattern Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final Pattern f5521a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Pattern f5522b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public static final class DeltaUpdateException extends IOException {
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BufferedReader f5549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Queue<String> f5550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f5551c;

        public a(Queue<String> extraLines, BufferedReader reader) {
            this.f5550b = extraLines;
            this.f5549a = reader;
        }

        public boolean a() throws IOException {
            String strTrim;
            if (this.f5551c != null) {
                return true;
            }
            if (!this.f5550b.isEmpty()) {
                this.f5551c = (String) com.google.android.exoplayer2.util.a.e(this.f5550b.poll());
                return true;
            }
            do {
                String line = this.f5549a.readLine();
                this.f5551c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f5551c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String b() throws IOException {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.f5551c;
            this.f5551c = null;
            return str;
        }
    }

    public HlsPlaylistParser() {
        this(c.f5582n, null);
    }

    private static String A(String string, Map<String, String> variableDefinitions) {
        Matcher matcher = f5522b0.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (variableDefinitions.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(variableDefinitions.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static int B(BufferedReader reader, boolean skipLinebreaks, int c11) throws IOException {
        while (c11 != -1 && Character.isWhitespace(c11) && (skipLinebreaks || !s0.n0(c11))) {
            c11 = reader.read();
        }
        return c11;
    }

    private static boolean b(BufferedReader reader) throws IOException {
        int i11 = reader.read();
        if (i11 == 239) {
            if (reader.read() != 187 || reader.read() != 191) {
                return false;
            }
            i11 = reader.read();
        }
        int iB = B(reader, true, i11);
        for (int i12 = 0; i12 < 7; i12++) {
            if (iB != "#EXTM3U".charAt(i12)) {
                return false;
            }
            iB = reader.read();
        }
        return s0.n0(B(reader, false, iB));
    }

    private static Pattern c(String attribute) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(attribute).length() + 9);
        sb2.append(attribute);
        sb2.append("=(");
        sb2.append("NO");
        sb2.append("|");
        sb2.append("YES");
        sb2.append(")");
        return Pattern.compile(sb2.toString());
    }

    private static DrmInitData d(@Nullable String encryptionScheme, DrmInitData.SchemeData[] schemeDatas) {
        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[schemeDatas.length];
        for (int i11 = 0; i11 < schemeDatas.length; i11++) {
            schemeDataArr[i11] = schemeDatas[i11].a(null);
        }
        return new DrmInitData(encryptionScheme, schemeDataArr);
    }

    @Nullable
    private static String e(long segmentMediaSequence, @Nullable String fullSegmentEncryptionKeyUri, @Nullable String fullSegmentEncryptionIV) {
        if (fullSegmentEncryptionKeyUri == null) {
            return null;
        }
        return fullSegmentEncryptionIV != null ? fullSegmentEncryptionIV : Long.toHexString(segmentMediaSequence);
    }

    @Nullable
    private static c.b f(ArrayList<c.b> variants, String groupId) {
        for (int i11 = 0; i11 < variants.size(); i11++) {
            c.b bVar = variants.get(i11);
            if (groupId.equals(bVar.f5600d)) {
                return bVar;
            }
        }
        return null;
    }

    @Nullable
    private static c.b g(ArrayList<c.b> variants, String groupId) {
        for (int i11 = 0; i11 < variants.size(); i11++) {
            c.b bVar = variants.get(i11);
            if (groupId.equals(bVar.f5601e)) {
                return bVar;
            }
        }
        return null;
    }

    @Nullable
    private static c.b h(ArrayList<c.b> variants, String groupId) {
        for (int i11 = 0; i11 < variants.size(); i11++) {
            c.b bVar = variants.get(i11);
            if (groupId.equals(bVar.f5599c)) {
                return bVar;
            }
        }
        return null;
    }

    private static double j(String line, Pattern pattern) throws ParserException {
        return Double.parseDouble(z(line, pattern, Collections.emptyMap()));
    }

    @Nullable
    private static DrmInitData.SchemeData k(String line, String keyFormat, Map<String, String> variableDefinitions) throws ParserException {
        String strU = u(line, J, "1", variableDefinitions);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(keyFormat)) {
            String strZ = z(line, K, variableDefinitions);
            return new DrmInitData.SchemeData(i.f4678d, "video/mp4", Base64.decode(strZ.substring(strZ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(keyFormat)) {
            return new DrmInitData.SchemeData(i.f4678d, "hls", s0.g0(line));
        }
        if (!"com.microsoft.playready".equals(keyFormat) || !"1".equals(strU)) {
            return null;
        }
        String strZ2 = z(line, K, variableDefinitions);
        byte[] bArrDecode = Base64.decode(strZ2.substring(strZ2.indexOf(44)), 0);
        UUID uuid = i.f4679e;
        return new DrmInitData.SchemeData(uuid, "video/mp4", l.a(uuid, bArrDecode));
    }

    private static String l(String method) {
        return ("SAMPLE-AES-CENC".equals(method) || "SAMPLE-AES-CTR".equals(method)) ? "cenc" : "cbcs";
    }

    private static int m(String line, Pattern pattern) throws ParserException {
        return Integer.parseInt(z(line, pattern, Collections.emptyMap()));
    }

    private static long n(String line, Pattern pattern) throws ParserException {
        return Long.parseLong(z(line, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0339  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.source.hls.playlist.c o(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.a r36, java.lang.String r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.o(com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser$a, java.lang.String):com.google.android.exoplayer2.source.hls.playlist.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0329 A[PHI: r78
  0x0329: PHI (r78v22 java.lang.String) = (r78v20 java.lang.String), (r78v1 java.lang.String) binds: [B:120:0x033b, B:112:0x0320] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.source.hls.playlist.d p(com.google.android.exoplayer2.source.hls.playlist.c r93, @androidx.annotation.Nullable com.google.android.exoplayer2.source.hls.playlist.d r94, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.a r95, java.lang.String r96) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser.p(com.google.android.exoplayer2.source.hls.playlist.c, com.google.android.exoplayer2.source.hls.playlist.d, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser$a, java.lang.String):com.google.android.exoplayer2.source.hls.playlist.d");
    }

    private static boolean q(String line, Pattern pattern, boolean defaultValue) {
        Matcher matcher = pattern.matcher(line);
        return matcher.find() ? "YES".equals(matcher.group(1)) : defaultValue;
    }

    private static double r(String line, Pattern pattern, double defaultValue) {
        Matcher matcher = pattern.matcher(line);
        return matcher.find() ? Double.parseDouble((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))) : defaultValue;
    }

    private static int s(String line, Pattern pattern, int defaultValue) {
        Matcher matcher = pattern.matcher(line);
        return matcher.find() ? Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))) : defaultValue;
    }

    private static long t(String line, Pattern pattern, long defaultValue) {
        Matcher matcher = pattern.matcher(line);
        return matcher.find() ? Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))) : defaultValue;
    }

    private static String u(String line, Pattern pattern, String defaultValue, Map<String, String> variableDefinitions) {
        Matcher matcher = pattern.matcher(line);
        if (matcher.find()) {
            defaultValue = (String) com.google.android.exoplayer2.util.a.e(matcher.group(1));
        }
        return (variableDefinitions.isEmpty() || defaultValue == null) ? defaultValue : A(defaultValue, variableDefinitions);
    }

    @Nullable
    private static String v(String line, Pattern pattern, Map<String, String> variableDefinitions) {
        return u(line, pattern, null, variableDefinitions);
    }

    private static int w(String line, Map<String, String> variableDefinitions) {
        String strV = v(line, R, variableDefinitions);
        if (TextUtils.isEmpty(strV)) {
            return 0;
        }
        String[] strArrI0 = s0.I0(strV, SSLClient.COMMA);
        int i11 = s0.s(strArrI0, "public.accessibility.describes-video") ? 512 : 0;
        if (s0.s(strArrI0, "public.accessibility.transcribes-spoken-dialog")) {
            i11 |= 4096;
        }
        if (s0.s(strArrI0, "public.accessibility.describes-music-and-sound")) {
            i11 |= 1024;
        }
        return s0.s(strArrI0, "public.easy-to-read") ? i11 | 8192 : i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    private static int x(String str) {
        boolean zQ = q(str, U, false);
        ?? r02 = zQ;
        if (q(str, V, false)) {
            r02 = (zQ ? 1 : 0) | 2;
        }
        return q(str, T, false) ? r02 | 4 : r02;
    }

    private static d.f y(String line) {
        double dR = r(line, f5538r, -9.223372036854776E18d);
        long j11 = dR == -9.223372036854776E18d ? -9223372036854775807L : (long) (dR * 1000000.0d);
        boolean zQ = q(line, f5539s, false);
        double dR2 = r(line, f5541u, -9.223372036854776E18d);
        long j12 = dR2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dR2 * 1000000.0d);
        double dR3 = r(line, f5542v, -9.223372036854776E18d);
        return new d.f(j11, zQ, j12, dR3 != -9.223372036854776E18d ? (long) (dR3 * 1000000.0d) : -9223372036854775807L, q(line, f5543w, false));
    }

    private static String z(String line, Pattern pattern, Map<String, String> variableDefinitions) throws ParserException {
        String strV = v(line, pattern, variableDefinitions);
        if (strV != null) {
            return strV;
        }
        String strPattern = pattern.pattern();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strPattern).length() + 19 + String.valueOf(line).length());
        sb2.append("Couldn't match ");
        sb2.append(strPattern);
        sb2.append(" in ");
        sb2.append(line);
        throw ParserException.createForMalformedManifest(sb2.toString(), null);
    }

    @Override // com.google.android.exoplayer2.upstream.j.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public g3.d a(Uri uri, InputStream inputStream) throws IOException {
        String strTrim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!b(bufferedReader)) {
                throw ParserException.createForMalformedManifest("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    s0.n(bufferedReader);
                    throw ParserException.createForMalformedManifest("Failed to parse the playlist, could not identify any tags.", null);
                }
                strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (!strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        if (strTrim.startsWith("#EXT-X-TARGETDURATION") || strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") || strTrim.startsWith("#EXTINF") || strTrim.startsWith("#EXT-X-KEY") || strTrim.startsWith("#EXT-X-BYTERANGE") || strTrim.equals("#EXT-X-DISCONTINUITY") || strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || strTrim.equals("#EXT-X-ENDLIST")) {
                            break;
                        }
                        arrayDeque.add(strTrim);
                    } else {
                        arrayDeque.add(strTrim);
                        return o(new a(arrayDeque, bufferedReader), uri.toString());
                    }
                }
            }
            arrayDeque.add(strTrim);
            return p(this.f5547a, this.f5548b, new a(arrayDeque, bufferedReader), uri.toString());
        } finally {
            s0.n(bufferedReader);
        }
    }

    public HlsPlaylistParser(c masterPlaylist, @Nullable d previousMediaPlaylist) {
        this.f5547a = masterPlaylist;
        this.f5548b = previousMediaPlaylist;
    }
}
