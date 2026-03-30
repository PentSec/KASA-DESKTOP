package m3;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.common.primitives.Ints;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SsaStyle.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @ColorInt
    public final Integer f82474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f82475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f82477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f82478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f82479h;

    /* JADX INFO: compiled from: SsaStyle.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f82481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f82482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f82483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f82484e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f82485f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f82486g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f82487h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f82488i;

        private a(int nameIndex, int alignmentIndex, int primaryColorIndex, int fontSizeIndex, int boldIndex, int italicIndex, int underlineIndex, int strikeoutIndex, int length) {
            this.f82480a = nameIndex;
            this.f82481b = alignmentIndex;
            this.f82482c = primaryColorIndex;
            this.f82483d = fontSizeIndex;
            this.f82484e = boldIndex;
            this.f82485f = italicIndex;
            this.f82486g = underlineIndex;
            this.f82487h = strikeoutIndex;
            this.f82488i = length;
        }

        @Nullable
        public static a a(String styleFormatLine) {
            String[] strArrSplit = TextUtils.split(styleFormatLine.substring(7), SSLClient.COMMA);
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            for (int i19 = 0; i19 < strArrSplit.length; i19++) {
                String strE = com.google.common.base.a.e(strArrSplit[i19].trim());
                strE.hashCode();
                switch (strE) {
                    case "italic":
                        i16 = i19;
                        break;
                    case "underline":
                        i17 = i19;
                        break;
                    case "strikeout":
                        i18 = i19;
                        break;
                    case "primarycolour":
                        i13 = i19;
                        break;
                    case "bold":
                        i15 = i19;
                        break;
                    case "name":
                        i11 = i19;
                        break;
                    case "fontsize":
                        i14 = i19;
                        break;
                    case "alignment":
                        i12 = i19;
                        break;
                }
            }
            if (i11 != -1) {
                return new a(i11, i12, i13, i14, i15, i16, i17, i18, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: SsaStyle.java */
    static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f82489c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f82490d = Pattern.compile(s0.B("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f82491e = Pattern.compile(s0.B("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Pattern f82492f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final PointF f82494b;

        private b(int alignment, @Nullable PointF position) {
            this.f82493a = alignment;
            this.f82494b = position;
        }

        private static int a(String braceContents) {
            Matcher matcher = f82492f.matcher(braceContents);
            if (matcher.find()) {
                return c.d((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String text) {
            Matcher matcher = f82489c.matcher(text);
            PointF pointF = null;
            int i11 = -1;
            while (matcher.find()) {
                String str = (String) com.google.android.exoplayer2.util.a.e(matcher.group(1));
                try {
                    PointF pointFC = c(str);
                    if (pointFC != null) {
                        pointF = pointFC;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(str);
                    if (iA != -1) {
                        i11 = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i11, pointF);
        }

        @Nullable
        private static PointF c(String styleOverride) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f82490d.matcher(styleOverride);
            Matcher matcher2 = f82491e.matcher(styleOverride);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(styleOverride).length() + 82);
                    sb2.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb2.append(styleOverride);
                    sb2.append("'");
                    s.f("SsaStyle.Overrides", sb2.toString());
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) com.google.android.exoplayer2.util.a.e(strGroup)).trim()), Float.parseFloat(((String) com.google.android.exoplayer2.util.a.e(strGroup2)).trim()));
        }

        public static String d(String dialogueLine) {
            return f82489c.matcher(dialogueLine).replaceAll("");
        }
    }

    private c(String name, int alignment, @Nullable @ColorInt Integer primaryColor, float fontSize, boolean bold, boolean italic, boolean underline, boolean strikeout) {
        this.f82472a = name;
        this.f82473b = alignment;
        this.f82474c = primaryColor;
        this.f82475d = fontSize;
        this.f82476e = bold;
        this.f82477f = italic;
        this.f82478g = underline;
        this.f82479h = strikeout;
    }

    @Nullable
    public static c b(String styleLine, a format) {
        com.google.android.exoplayer2.util.a.a(styleLine.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(styleLine.substring(6), SSLClient.COMMA);
        int length = strArrSplit.length;
        int i11 = format.f82488i;
        if (length != i11) {
            s.h("SsaStyle", s0.B("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i11), Integer.valueOf(strArrSplit.length), styleLine));
            return null;
        }
        try {
            String strTrim = strArrSplit[format.f82480a].trim();
            int i12 = format.f82481b;
            int iD = i12 != -1 ? d(strArrSplit[i12].trim()) : -1;
            int i13 = format.f82482c;
            Integer numF = i13 != -1 ? f(strArrSplit[i13].trim()) : null;
            int i14 = format.f82483d;
            float fG = i14 != -1 ? g(strArrSplit[i14].trim()) : -3.4028235E38f;
            int i15 = format.f82484e;
            boolean z11 = i15 != -1 && e(strArrSplit[i15].trim());
            int i16 = format.f82485f;
            boolean z12 = i16 != -1 && e(strArrSplit[i16].trim());
            int i17 = format.f82486g;
            boolean z13 = i17 != -1 && e(strArrSplit[i17].trim());
            int i18 = format.f82487h;
            return new c(strTrim, iD, numF, fG, z11, z12, z13, i18 != -1 && e(strArrSplit[i18].trim()));
        } catch (RuntimeException e11) {
            StringBuilder sb2 = new StringBuilder(styleLine.length() + 36);
            sb2.append("Skipping malformed 'Style:' line: '");
            sb2.append(styleLine);
            sb2.append("'");
            s.i("SsaStyle", sb2.toString(), e11);
            return null;
        }
    }

    private static boolean c(int alignment) {
        switch (alignment) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(String alignmentStr) {
        try {
            int i11 = Integer.parseInt(alignmentStr.trim());
            if (c(i11)) {
                return i11;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(alignmentStr);
        s.h("SsaStyle", strValueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(strValueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    private static boolean e(String booleanValue) {
        try {
            int i11 = Integer.parseInt(booleanValue);
            return i11 == 1 || i11 == -1;
        } catch (NumberFormatException e11) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(booleanValue).length() + 33);
            sb2.append("Failed to parse boolean value: '");
            sb2.append(booleanValue);
            sb2.append("'");
            s.i("SsaStyle", sb2.toString(), e11);
            return false;
        }
    }

    @Nullable
    @ColorInt
    public static Integer f(String ssaColorExpression) {
        try {
            long j11 = ssaColorExpression.startsWith("&H") ? Long.parseLong(ssaColorExpression.substring(2), 16) : Long.parseLong(ssaColorExpression);
            com.google.android.exoplayer2.util.a.a(j11 <= 4294967295L);
            return Integer.valueOf(Color.argb(Ints.c(((j11 >> 24) & 255) ^ 255), Ints.c(j11 & 255), Ints.c((j11 >> 8) & 255), Ints.c((j11 >> 16) & 255)));
        } catch (IllegalArgumentException e11) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(ssaColorExpression).length() + 36);
            sb2.append("Failed to parse color expression: '");
            sb2.append(ssaColorExpression);
            sb2.append("'");
            s.i("SsaStyle", sb2.toString(), e11);
            return null;
        }
    }

    private static float g(String fontSize) {
        try {
            return Float.parseFloat(fontSize);
        } catch (NumberFormatException e11) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(fontSize).length() + 29);
            sb2.append("Failed to parse font size: '");
            sb2.append(fontSize);
            sb2.append("'");
            s.i("SsaStyle", sb2.toString(), e11);
            return -3.4028235E38f;
        }
    }
}
