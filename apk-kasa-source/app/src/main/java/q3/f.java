package q3;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import h3.a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q3.f;

/* JADX INFO: compiled from: WebvttCueParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f86946a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f86947b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, Integer> f86948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, Integer> f86949d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebvttCueParser.java */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<b> f86950c = new Comparator() { // from class: q3.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f.b.e((f.b) obj, (f.b) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f86951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f86952b;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(b bVar, b bVar2) {
            return Integer.compare(bVar.f86951a.f86954b, bVar2.f86951a.f86954b);
        }

        private b(c startTag, int endPosition) {
            this.f86951a = startTag;
            this.f86952b = endPosition;
        }
    }

    /* JADX INFO: compiled from: WebvttCueParser.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f86953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f86955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<String> f86956d;

        private c(String name, int position, String voice, Set<String> classes) {
            this.f86954b = position;
            this.f86953a = name;
            this.f86955c = voice;
            this.f86956d = classes;
        }

        public static c a(String fullTagExpression, int position) {
            String str;
            String strTrim = fullTagExpression.trim();
            com.google.android.exoplayer2.util.a.a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(SSLClient.WHITE_SPACE);
            if (iIndexOf == -1) {
                str = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str = strTrim2;
            }
            String[] strArrI0 = s0.I0(strTrim, "\\.");
            String str2 = strArrI0[0];
            HashSet hashSet = new HashSet();
            for (int i11 = 1; i11 < strArrI0.length; i11++) {
                hashSet.add(strArrI0[i11]);
            }
            return new c(str2, position, str, hashSet);
        }

        public static c b() {
            return new c("", 0, "", Collections.emptySet());
        }
    }

    /* JADX INFO: compiled from: WebvttCueParser.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f86957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q3.d f86958b;

        public d(int score, q3.d style) {
            this.f86957a = score;
            this.f86958b = style;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d another) {
            return Integer.compare(this.f86957a, another.f86957a);
        }
    }

    /* JADX INFO: compiled from: WebvttCueParser.java */
    private static final class e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f86961c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f86959a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f86960b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f86962d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f86963e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f86964f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f86965g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f86966h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f86967i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f86968j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f86969k = Integer.MIN_VALUE;

        private static float b(float line, int lineType) {
            if (line == -3.4028235E38f || lineType != 0 || (line >= 0.0f && line <= 1.0f)) {
                return line != -3.4028235E38f ? line : lineType == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        @Nullable
        private static Layout.Alignment c(int textAlignment) {
            if (textAlignment != 1) {
                if (textAlignment == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (textAlignment != 3) {
                    if (textAlignment != 4) {
                        if (textAlignment != 5) {
                            StringBuilder sb2 = new StringBuilder(34);
                            sb2.append("Unknown textAlignment: ");
                            sb2.append(textAlignment);
                            s.h("WebvttCueParser", sb2.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float d(int positionAnchor, float position) {
            if (positionAnchor == 0) {
                return 1.0f - position;
            }
            if (positionAnchor == 1) {
                return position <= 0.5f ? position * 2.0f : (1.0f - position) * 2.0f;
            }
            if (positionAnchor == 2) {
                return position;
            }
            throw new IllegalStateException(String.valueOf(positionAnchor));
        }

        private static float e(int textAlignment) {
            if (textAlignment != 4) {
                return textAlignment != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int f(int textAlignment) {
            if (textAlignment == 1) {
                return 0;
            }
            if (textAlignment == 3) {
                return 2;
            }
            if (textAlignment != 4) {
                return textAlignment != 5 ? 1 : 2;
            }
            return 0;
        }

        public q3.e a() {
            return new q3.e(g().a(), this.f86959a, this.f86960b);
        }

        public a.b g() {
            float fE = this.f86966h;
            if (fE == -3.4028235E38f) {
                fE = e(this.f86962d);
            }
            int iF = this.f86967i;
            if (iF == Integer.MIN_VALUE) {
                iF = f(this.f86962d);
            }
            a.b bVarR = new a.b().p(c(this.f86962d)).h(b(this.f86963e, this.f86964f), this.f86964f).i(this.f86965g).k(fE).l(iF).n(Math.min(this.f86968j, d(iF, fE))).r(this.f86969k);
            CharSequence charSequence = this.f86961c;
            if (charSequence != null) {
                bVarR.o(charSequence);
            }
            return bVarR;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f86948c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f86949d = Collections.unmodifiableMap(map2);
    }

    private static void a(SpannableStringBuilder text, Set<String> classes, int start, int end) {
        for (String str : classes) {
            Map<String, Integer> map = f86948c;
            if (map.containsKey(str)) {
                text.setSpan(new ForegroundColorSpan(map.get(str).intValue()), start, end, 33);
            } else {
                Map<String, Integer> map2 = f86949d;
                if (map2.containsKey(str)) {
                    text.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), start, end, 33);
                }
            }
        }
    }

    private static void b(String entity, SpannableStringBuilder spannedText) {
        entity.hashCode();
        switch (entity) {
            case "gt":
                spannedText.append('>');
                break;
            case "lt":
                spannedText.append('<');
                break;
            case "amp":
                spannedText.append('&');
                break;
            case "nbsp":
                spannedText.append(' ');
                break;
            default:
                StringBuilder sb2 = new StringBuilder(entity.length() + 33);
                sb2.append("ignoring unsupported entity: '&");
                sb2.append(entity);
                sb2.append(";'");
                s.h("WebvttCueParser", sb2.toString());
                break;
        }
    }

    private static void c(SpannableStringBuilder text, @Nullable String cueId, c startTag, List<b> nestedElements, List<q3.d> styles) {
        int i11 = i(styles, cueId, startTag);
        ArrayList arrayList = new ArrayList(nestedElements.size());
        arrayList.addAll(nestedElements);
        Collections.sort(arrayList, b.f86950c);
        int i12 = startTag.f86954b;
        int length = 0;
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            if ("rt".equals(((b) arrayList.get(i13)).f86951a.f86953a)) {
                b bVar = (b) arrayList.get(i13);
                int iG = g(i(styles, cueId, bVar.f86951a), i11, 1);
                int i14 = bVar.f86951a.f86954b - length;
                int i15 = bVar.f86952b - length;
                CharSequence charSequenceSubSequence = text.subSequence(i14, i15);
                text.delete(i14, i15);
                text.setSpan(new l3.c(charSequenceSubSequence.toString(), iG), i12, i14, 33);
                length += charSequenceSubSequence.length();
                i12 = i14;
            }
        }
    }

    private static void d(@Nullable String cueId, c startTag, List<b> nestedElements, SpannableStringBuilder text, List<q3.d> styles) {
        int i11;
        int length;
        i11 = startTag.f86954b;
        length = text.length();
        String str = startTag.f86953a;
        str.hashCode();
        switch (str) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                text.setSpan(new StyleSpan(1), i11, length, 33);
                break;
            case "c":
                a(text, startTag.f86956d, i11, length);
                break;
            case "i":
                text.setSpan(new StyleSpan(2), i11, length, 33);
                break;
            case "u":
                text.setSpan(new UnderlineSpan(), i11, length, 33);
                break;
            case "ruby":
                c(text, cueId, startTag, nestedElements, styles);
                break;
            default:
                return;
        }
        List<d> listH = h(styles, cueId, startTag);
        for (int i12 = 0; i12 < listH.size(); i12++) {
            e(text, listH.get(i12).f86958b, i11, length);
        }
    }

    private static void e(SpannableStringBuilder spannedText, q3.d style, int start, int end) {
        if (style == null) {
            return;
        }
        if (style.i() != -1) {
            l3.d.a(spannedText, new StyleSpan(style.i()), start, end, 33);
        }
        if (style.l()) {
            spannedText.setSpan(new StrikethroughSpan(), start, end, 33);
        }
        if (style.m()) {
            spannedText.setSpan(new UnderlineSpan(), start, end, 33);
        }
        if (style.k()) {
            l3.d.a(spannedText, new ForegroundColorSpan(style.c()), start, end, 33);
        }
        if (style.j()) {
            l3.d.a(spannedText, new BackgroundColorSpan(style.a()), start, end, 33);
        }
        if (style.d() != null) {
            l3.d.a(spannedText, new TypefaceSpan(style.d()), start, end, 33);
        }
        int iF = style.f();
        if (iF == 1) {
            l3.d.a(spannedText, new AbsoluteSizeSpan((int) style.e(), true), start, end, 33);
        } else if (iF == 2) {
            l3.d.a(spannedText, new RelativeSizeSpan(style.e()), start, end, 33);
        } else if (iF == 3) {
            l3.d.a(spannedText, new RelativeSizeSpan(style.e() / 100.0f), start, end, 33);
        }
        if (style.b()) {
            spannedText.setSpan(new l3.a(), start, end, 33);
        }
    }

    private static int f(String markup, int startPos) {
        int iIndexOf = markup.indexOf(62, startPos);
        return iIndexOf == -1 ? markup.length() : iIndexOf + 1;
    }

    private static int g(int position1, int position2, int position3) {
        if (position1 != -1) {
            return position1;
        }
        if (position2 != -1) {
            return position2;
        }
        if (position3 != -1) {
            return position3;
        }
        throw new IllegalArgumentException();
    }

    private static List<d> h(List<q3.d> declaredStyles, @Nullable String id2, c tag) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < declaredStyles.size(); i11++) {
            q3.d dVar = declaredStyles.get(i11);
            int iH = dVar.h(id2, tag.f86953a, tag.f86956d, tag.f86955c);
            if (iH > 0) {
                arrayList.add(new d(iH, dVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int i(List<q3.d> styles, @Nullable String cueId, c startTag) {
        List<d> listH = h(styles, cueId, startTag);
        for (int i11 = 0; i11 < listH.size(); i11++) {
            q3.d dVar = listH.get(i11).f86958b;
            if (dVar.g() != -1) {
                return dVar.g();
            }
        }
        return -1;
    }

    private static String j(String tagExpression) {
        String strTrim = tagExpression.trim();
        com.google.android.exoplayer2.util.a.a(!strTrim.isEmpty());
        return s0.J0(strTrim, "[ \\.]")[0];
    }

    private static boolean k(String tagName) {
        tagName.hashCode();
        switch (tagName) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    static h3.a l(CharSequence text) {
        e eVar = new e();
        eVar.f86961c = text;
        return eVar.g().a();
    }

    @Nullable
    public static q3.e m(d0 webvttData, List<q3.d> styles) {
        String strP = webvttData.p();
        if (strP == null) {
            return null;
        }
        Pattern pattern = f86946a;
        Matcher matcher = pattern.matcher(strP);
        if (matcher.matches()) {
            return n(null, matcher, webvttData, styles);
        }
        String strP2 = webvttData.p();
        if (strP2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strP2);
        if (matcher2.matches()) {
            return n(strP.trim(), matcher2, webvttData, styles);
        }
        return null;
    }

    @Nullable
    private static q3.e n(@Nullable String id2, Matcher cueHeaderMatcher, d0 webvttData, List<q3.d> styles) {
        e eVar = new e();
        try {
            eVar.f86959a = i.d((String) com.google.android.exoplayer2.util.a.e(cueHeaderMatcher.group(1)));
            eVar.f86960b = i.d((String) com.google.android.exoplayer2.util.a.e(cueHeaderMatcher.group(2)));
            p((String) com.google.android.exoplayer2.util.a.e(cueHeaderMatcher.group(3)), eVar);
            StringBuilder sb2 = new StringBuilder();
            String strP = webvttData.p();
            while (!TextUtils.isEmpty(strP)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strP.trim());
                strP = webvttData.p();
            }
            eVar.f86961c = q(id2, sb2.toString(), styles);
            return eVar.a();
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(cueHeaderMatcher.group());
            s.h("WebvttCueParser", strValueOf.length() != 0 ? "Skipping cue with bad header: ".concat(strValueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    static a.b o(String cueSettingsList) {
        e eVar = new e();
        p(cueSettingsList, eVar);
        return eVar.g();
    }

    private static void p(String cueSettingsList, e builder) {
        Matcher matcher = f86947b.matcher(cueSettingsList);
        while (matcher.find()) {
            String str = (String) com.google.android.exoplayer2.util.a.e(matcher.group(1));
            String str2 = (String) com.google.android.exoplayer2.util.a.e(matcher.group(2));
            try {
                if ("line".equals(str)) {
                    s(str2, builder);
                } else if ("align".equals(str)) {
                    builder.f86962d = v(str2);
                } else if ("position".equals(str)) {
                    u(str2, builder);
                } else if ("size".equals(str)) {
                    builder.f86968j = i.c(str2);
                } else if ("vertical".equals(str)) {
                    builder.f86969k = w(str2);
                } else {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
                    sb2.append("Unknown cue setting ");
                    sb2.append(str);
                    sb2.append(SSLClient.COLON);
                    sb2.append(str2);
                    s.h("WebvttCueParser", sb2.toString());
                }
            } catch (NumberFormatException unused) {
                String strValueOf = String.valueOf(matcher.group());
                s.h("WebvttCueParser", strValueOf.length() != 0 ? "Skipping bad cue setting: ".concat(strValueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    static SpannedString q(@Nullable String id2, String markup, List<q3.d> styles) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < markup.length()) {
            char cCharAt = markup.charAt(i11);
            if (cCharAt == '&') {
                i11++;
                int iIndexOf = markup.indexOf(59, i11);
                int iIndexOf2 = markup.indexOf(32, i11);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    b(markup.substring(i11, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) SSLClient.WHITE_SPACE);
                    }
                    i11 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i11++;
            } else {
                int iF = i11 + 1;
                if (iF < markup.length()) {
                    boolean z11 = markup.charAt(iF) == '/';
                    iF = f(markup, iF);
                    int i12 = iF - 2;
                    boolean z12 = markup.charAt(i12) == '/';
                    int i13 = i11 + (z11 ? 2 : 1);
                    if (!z12) {
                        i12 = iF - 1;
                    }
                    String strSubstring = markup.substring(i13, i12);
                    if (!strSubstring.trim().isEmpty()) {
                        String strJ = j(strSubstring);
                        if (k(strJ)) {
                            if (z11) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    d(id2, cVar, arrayList, spannableStringBuilder, styles);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f86953a.equals(strJ)) {
                                        break;
                                    }
                                }
                            } else if (!z12) {
                                arrayDeque.push(c.a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i11 = iF;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(id2, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, styles);
        }
        d(id2, c.b(), Collections.emptyList(), spannableStringBuilder, styles);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static int r(String s11) {
        s11.hashCode();
        switch (s11) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                s.h("WebvttCueParser", s11.length() != 0 ? "Invalid anchor value: ".concat(s11) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    private static void s(String s11, e builder) {
        int iIndexOf = s11.indexOf(44);
        if (iIndexOf != -1) {
            builder.f86965g = r(s11.substring(iIndexOf + 1));
            s11 = s11.substring(0, iIndexOf);
        }
        if (s11.endsWith("%")) {
            builder.f86963e = i.c(s11);
            builder.f86964f = 0;
        } else {
            builder.f86963e = Integer.parseInt(s11);
            builder.f86964f = 1;
        }
    }

    private static int t(String s11) {
        s11.hashCode();
        switch (s11) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                s.h("WebvttCueParser", s11.length() != 0 ? "Invalid anchor value: ".concat(s11) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    private static void u(String s11, e builder) {
        int iIndexOf = s11.indexOf(44);
        if (iIndexOf != -1) {
            builder.f86967i = t(s11.substring(iIndexOf + 1));
            s11 = s11.substring(0, iIndexOf);
        }
        builder.f86966h = i.c(s11);
    }

    private static int v(String s11) {
        s11.hashCode();
        switch (s11) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                s.h("WebvttCueParser", s11.length() != 0 ? "Invalid alignment value: ".concat(s11) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    private static int w(String s11) {
        s11.hashCode();
        if (s11.equals("lr")) {
            return 2;
        }
        if (s11.equals("rl")) {
            return 1;
        }
        s.h("WebvttCueParser", s11.length() != 0 ? "Invalid 'vertical' value: ".concat(s11) : new String("Invalid 'vertical' value: "));
        return Integer.MIN_VALUE;
    }
}
