package o3;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.t0;
import com.tplink.libtpcommonstream.stream.control.common.ClientType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: TtmlDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends h3.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f83858p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f83859q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f83860r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final Pattern f83861s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final Pattern f83862t = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f83863u = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pattern f83864v = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final b f83865w = new b(30.0f, 1, 1);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final a f83866x = new a(32, 15);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final XmlPullParserFactory f83867o;

    /* JADX INFO: compiled from: TtmlDecoder.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f83868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f83869b;

        a(int columns, int rows) {
            this.f83868a = columns;
            this.f83869b = rows;
        }
    }

    /* JADX INFO: compiled from: TtmlDecoder.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f83870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f83871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f83872c;

        b(float effectiveFrameRate, int subFrameRate, int tickRate) {
            this.f83870a = effectiveFrameRate;
            this.f83871b = subFrameRate;
            this.f83872c = tickRate;
        }
    }

    /* JADX INFO: renamed from: o3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TtmlDecoder.java */
    private static final class C0631c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f83873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f83874b;

        C0631c(int width, int height) {
            this.f83873a = width;
            this.f83874b = height;
        }
    }

    public c() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f83867o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e11) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e11);
        }
    }

    private static g B(@Nullable g style) {
        return style == null ? new g() : style;
    }

    private static boolean C(String tag) {
        return tag.equals("tt") || tag.equals("head") || tag.equals("body") || tag.equals("div") || tag.equals("p") || tag.equals("span") || tag.equals("br") || tag.equals("style") || tag.equals("styling") || tag.equals("layout") || tag.equals(AuthenticationConstants.FACET_REGION) || tag.equals(RetrieveActivityRequest.DATA_TYPE_METADATA) || tag.equals(ClientType.IMAGE) || tag.equals("data") || tag.equals("information");
    }

    @Nullable
    private static Layout.Alignment D(String alignment) {
        String strE = com.google.common.base.a.e(alignment);
        strE.hashCode();
        switch (strE) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static a E(XmlPullParser xmlParser, a defaultValue) throws SubtitleDecoderException {
        String attributeValue = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return defaultValue;
        }
        Matcher matcher = f83864v.matcher(attributeValue);
        if (!matcher.matches()) {
            s.h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return defaultValue;
        }
        try {
            int i11 = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
            int i12 = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(2)));
            if (i11 != 0 && i12 != 0) {
                return new a(i11, i12);
            }
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Invalid cell resolution ");
            sb2.append(i11);
            sb2.append(SSLClient.WHITE_SPACE);
            sb2.append(i12);
            throw new SubtitleDecoderException(sb2.toString());
        } catch (NumberFormatException unused) {
            s.h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return defaultValue;
        }
    }

    private static void F(String expression, g out) throws SubtitleDecoderException {
        Matcher matcher;
        String str;
        String[] strArrI0 = s0.I0(expression, "\\s+");
        if (strArrI0.length == 1) {
            matcher = f83860r.matcher(expression);
        } else {
            if (strArrI0.length != 2) {
                int length = strArrI0.length;
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Invalid number of entries for fontSize: ");
                sb2.append(length);
                sb2.append(".");
                throw new SubtitleDecoderException(sb2.toString());
            }
            matcher = f83860r.matcher(strArrI0[1]);
            s.h("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(expression).length() + 36);
            sb3.append("Invalid expression for fontSize: '");
            sb3.append(expression);
            sb3.append("'.");
            throw new SubtitleDecoderException(sb3.toString());
        }
        str = (String) com.google.android.exoplayer2.util.a.e(matcher.group(3));
        str.hashCode();
        switch (str) {
            case "%":
                out.z(3);
                break;
            case "em":
                out.z(2);
                break;
            case "px":
                out.z(1);
                break;
            default:
                StringBuilder sb4 = new StringBuilder(str.length() + 30);
                sb4.append("Invalid unit for fontSize: '");
                sb4.append(str);
                sb4.append("'.");
                throw new SubtitleDecoderException(sb4.toString());
        }
        out.y(Float.parseFloat((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))));
    }

    private static b G(XmlPullParser xmlParser) throws SubtitleDecoderException {
        float f11;
        String attributeValue = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i11 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (s0.I0(attributeValue2, SSLClient.WHITE_SPACE).length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f11 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f11 = 1.0f;
        }
        b bVar = f83865w;
        int i12 = bVar.f83871b;
        String attributeValue3 = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i12 = Integer.parseInt(attributeValue3);
        }
        int i13 = bVar.f83872c;
        String attributeValue4 = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i13 = Integer.parseInt(attributeValue4);
        }
        return new b(i11 * f11, i12, i13);
    }

    private static Map<String, g> H(XmlPullParser xmlParser, Map<String, g> globalStyles, a cellResolution, @Nullable C0631c ttsExtent, Map<String, e> globalRegions, Map<String, String> imageMap) throws XmlPullParserException, IOException {
        do {
            xmlParser.next();
            if (t0.e(xmlParser, "style")) {
                String strA = t0.a(xmlParser, "style");
                g gVarM = M(xmlParser, new g());
                if (strA != null) {
                    for (String str : N(strA)) {
                        gVarM.a(globalStyles.get(str));
                    }
                }
                String strG = gVarM.g();
                if (strG != null) {
                    globalStyles.put(strG, gVarM);
                }
            } else if (t0.e(xmlParser, AuthenticationConstants.FACET_REGION)) {
                e eVarK = K(xmlParser, cellResolution, ttsExtent);
                if (eVarK != null) {
                    globalRegions.put(eVarK.f83888a, eVarK);
                }
            } else if (t0.e(xmlParser, RetrieveActivityRequest.DATA_TYPE_METADATA)) {
                I(xmlParser, imageMap);
            }
        } while (!t0.c(xmlParser, "head"));
        return globalStyles;
    }

    private static void I(XmlPullParser xmlParser, Map<String, String> imageMap) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlParser.next();
            if (t0.e(xmlParser, ClientType.IMAGE) && (strA = t0.a(xmlParser, "id")) != null) {
                imageMap.put(strA, xmlParser.nextText());
            }
        } while (!t0.c(xmlParser, RetrieveActivityRequest.DATA_TYPE_METADATA));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static o3.d J(org.xmlpull.v1.XmlPullParser r20, @androidx.annotation.Nullable o3.d r21, java.util.Map<java.lang.String, o3.e> r22, o3.c.b r23) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.c.J(org.xmlpull.v1.XmlPullParser, o3.d, java.util.Map, o3.c$b):o3.d");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b8  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static o3.e K(org.xmlpull.v1.XmlPullParser r17, o3.c.a r18, @androidx.annotation.Nullable o3.c.C0631c r19) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.c.K(org.xmlpull.v1.XmlPullParser, o3.c$a, o3.c$c):o3.e");
    }

    private static float L(String expression) {
        Matcher matcher = f83861s.matcher(expression);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(expression);
            s.h("TtmlDecoder", strValueOf.length() != 0 ? "Invalid value for shear: ".concat(strValueOf) : new String("Invalid value for shear: "));
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)))));
        } catch (NumberFormatException e11) {
            String strValueOf2 = String.valueOf(expression);
            s.i("TtmlDecoder", strValueOf2.length() != 0 ? "Failed to parse shear: ".concat(strValueOf2) : new String("Failed to parse shear: "), e11);
            return Float.MAX_VALUE;
        }
    }

    private static g M(XmlPullParser parser, g style) {
        String attributeValue;
        int attributeCount = parser.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            attributeValue = parser.getAttributeValue(i11);
            String attributeName = parser.getAttributeName(i11);
            attributeName.hashCode();
            switch (attributeName) {
                case "fontStyle":
                    style = B(style).B("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    style = B(style).x(attributeValue);
                    break;
                case "textAlign":
                    style = B(style).H(D(attributeValue));
                    break;
                case "textDecoration":
                    String strE = com.google.common.base.a.e(attributeValue);
                    strE.hashCode();
                    switch (strE) {
                        case "nounderline":
                            style = B(style).K(false);
                            break;
                        case "underline":
                            style = B(style).K(true);
                            break;
                        case "nolinethrough":
                            style = B(style).C(false);
                            break;
                        case "linethrough":
                            style = B(style).C(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    style = B(style).v("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(parser.getName())) {
                        break;
                    } else {
                        style = B(style).A(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strE2 = com.google.common.base.a.e(attributeValue);
                    strE2.hashCode();
                    switch (strE2) {
                        case "baseContainer":
                        case "base":
                            style = B(style).F(2);
                            break;
                        case "container":
                            style = B(style).F(1);
                            break;
                        case "delimiter":
                            style = B(style).F(4);
                            break;
                        case "textContainer":
                        case "text":
                            style = B(style).F(3);
                            break;
                    }
                    break;
                case "color":
                    style = B(style);
                    try {
                        style.w(com.google.android.exoplayer2.util.e.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        String strValueOf = String.valueOf(attributeValue);
                        s.h("TtmlDecoder", strValueOf.length() != 0 ? "Failed parsing color value: ".concat(strValueOf) : new String("Failed parsing color value: "));
                        break;
                    }
                    break;
                case "shear":
                    style = B(style).G(L(attributeValue));
                    break;
                case "textCombine":
                    String strE3 = com.google.common.base.a.e(attributeValue);
                    strE3.hashCode();
                    if (!strE3.equals("all")) {
                        if (strE3.equals("none")) {
                            style = B(style).I(false);
                        }
                        break;
                    } else {
                        style = B(style).I(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        style = B(style);
                        F(attributeValue, style);
                        break;
                    } catch (SubtitleDecoderException unused2) {
                        String strValueOf2 = String.valueOf(attributeValue);
                        s.h("TtmlDecoder", strValueOf2.length() != 0 ? "Failed parsing fontSize value: ".concat(strValueOf2) : new String("Failed parsing fontSize value: "));
                        break;
                    }
                    break;
                case "textEmphasis":
                    style = B(style).J(o3.b.a(attributeValue));
                    break;
                case "rubyPosition":
                    String strE4 = com.google.common.base.a.e(attributeValue);
                    strE4.hashCode();
                    if (!strE4.equals("before")) {
                        if (strE4.equals("after")) {
                            style = B(style).E(2);
                        }
                        break;
                    } else {
                        style = B(style).E(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    style = B(style);
                    try {
                        style.u(com.google.android.exoplayer2.util.e.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        String strValueOf3 = String.valueOf(attributeValue);
                        s.h("TtmlDecoder", strValueOf3.length() != 0 ? "Failed parsing background value: ".concat(strValueOf3) : new String("Failed parsing background value: "));
                        break;
                    }
                    break;
                case "multiRowAlign":
                    style = B(style).D(D(attributeValue));
                    break;
            }
        }
        return style;
    }

    private static String[] N(String parentStyleIds) {
        String strTrim = parentStyleIds.trim();
        return strTrim.isEmpty() ? new String[0] : s0.I0(strTrim, "\\s+");
    }

    private static long O(String time, b frameAndTickRate) throws SubtitleDecoderException {
        double d11;
        double d12;
        double d13;
        Matcher matcher = f83858p.matcher(time);
        if (matcher.matches()) {
            double d14 = (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))) * 3600) + (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(2))) * 60) + Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(3)));
            String strGroup = matcher.group(4);
            return (long) ((d14 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / frameAndTickRate.f83870a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / ((double) frameAndTickRate.f83871b)) / ((double) frameAndTickRate.f83870a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f83859q.matcher(time);
        if (!matcher2.matches()) {
            String strValueOf = String.valueOf(time);
            throw new SubtitleDecoderException(strValueOf.length() != 0 ? "Malformed time expression: ".concat(strValueOf) : new String("Malformed time expression: "));
        }
        d11 = Double.parseDouble((String) com.google.android.exoplayer2.util.a.e(matcher2.group(1)));
        String str = (String) com.google.android.exoplayer2.util.a.e(matcher2.group(2));
        str.hashCode();
        switch (str) {
            case "f":
                d12 = frameAndTickRate.f83870a;
                d11 /= d12;
                return (long) (d11 * 1000000.0d);
            case "h":
                d13 = 3600.0d;
                break;
            case "m":
                d13 = 60.0d;
                break;
            case "t":
                d12 = frameAndTickRate.f83872c;
                d11 /= d12;
                return (long) (d11 * 1000000.0d);
            case "ms":
                d12 = 1000.0d;
                d11 /= d12;
                return (long) (d11 * 1000000.0d);
            default:
                return (long) (d11 * 1000000.0d);
        }
        d11 *= d13;
        return (long) (d11 * 1000000.0d);
    }

    @Nullable
    private static C0631c P(XmlPullParser xmlParser) {
        String strA = t0.a(xmlParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = f83863u.matcher(strA);
        if (!matcher.matches()) {
            s.h("TtmlDecoder", strA.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(strA) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            return new C0631c(Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))), Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            s.h("TtmlDecoder", strA.length() != 0 ? "Ignoring malformed tts extent: ".concat(strA) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // h3.c
    protected h3.e A(byte[] bytes, int length, boolean reset) throws SubtitleDecoderException {
        b bVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f83867o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            C0631c c0631cP = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bytes, 0, length), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVarG = f83865w;
            a aVarE = f83866x;
            int i11 = 0;
            h hVar = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                d dVar = (d) arrayDeque.peek();
                if (i11 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVarG = G(xmlPullParserNewPullParser);
                            aVarE = E(xmlPullParserNewPullParser, f83866x);
                            c0631cP = P(xmlPullParserNewPullParser);
                        }
                        C0631c c0631c = c0631cP;
                        b bVar2 = bVarG;
                        a aVar = aVarE;
                        if (C(name)) {
                            if ("head".equals(name)) {
                                bVar = bVar2;
                                H(xmlPullParserNewPullParser, map, aVar, c0631c, map2, map3);
                            } else {
                                bVar = bVar2;
                                try {
                                    d dVarJ = J(xmlPullParserNewPullParser, dVar, map2, bVar);
                                    arrayDeque.push(dVarJ);
                                    if (dVar != null) {
                                        dVar.a(dVarJ);
                                    }
                                } catch (SubtitleDecoderException e11) {
                                    s.i("TtmlDecoder", "Suppressing parser error", e11);
                                    i11++;
                                }
                            }
                            bVarG = bVar;
                        } else {
                            String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                            s.f("TtmlDecoder", strValueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(strValueOf) : new String("Ignoring unsupported tag: "));
                            i11++;
                            bVarG = bVar2;
                        }
                        c0631cP = c0631c;
                        aVarE = aVar;
                    } else if (eventType == 4) {
                        ((d) com.google.android.exoplayer2.util.a.e(dVar)).a(d.d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            hVar = new h((d) com.google.android.exoplayer2.util.a.e((d) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i11++;
                } else if (eventType == 3) {
                    i11--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (hVar != null) {
                return hVar;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e12) {
            throw new IllegalStateException("Unexpected error when reading input.", e12);
        } catch (XmlPullParserException e13) {
            throw new SubtitleDecoderException("Unable to decode source", e13);
        }
    }
}
