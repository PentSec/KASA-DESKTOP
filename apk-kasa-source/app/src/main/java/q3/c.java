package q3;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttCssParser.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f86922c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f86923d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f86924a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f86925b = new StringBuilder();

    private void a(d style, String selector) {
        if ("".equals(selector)) {
            return;
        }
        int iIndexOf = selector.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f86922c.matcher(selector.substring(iIndexOf));
            if (matcher.matches()) {
                style.z((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
            }
            selector = selector.substring(0, iIndexOf);
        }
        String[] strArrI0 = s0.I0(selector, "\\.");
        String str = strArrI0[0];
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            style.y(str.substring(0, iIndexOf2));
            style.x(str.substring(iIndexOf2 + 1));
        } else {
            style.y(str);
        }
        if (strArrI0.length > 1) {
            style.w((String[]) s0.z0(strArrI0, 1, strArrI0.length));
        }
    }

    private static boolean b(d0 input) {
        int iE = input.e();
        int iF = input.f();
        byte[] bArrD = input.d();
        if (iE + 2 > iF) {
            return false;
        }
        int i11 = iE + 1;
        if (bArrD[iE] != 47) {
            return false;
        }
        int i12 = i11 + 1;
        if (bArrD[i11] != 42) {
            return false;
        }
        while (true) {
            int i13 = i12 + 1;
            if (i13 >= iF) {
                input.Q(iF - input.e());
                return true;
            }
            if (((char) bArrD[i12]) == '*' && ((char) bArrD[i13]) == '/') {
                i12 = i13 + 1;
                iF = i12;
            } else {
                i12 = i13;
            }
        }
    }

    private static boolean c(d0 input) {
        char cK = k(input, input.e());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        input.Q(1);
        return true;
    }

    private static void e(String fontSize, d style) {
        Matcher matcher = f86923d.matcher(com.google.common.base.a.e(fontSize));
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(fontSize).length() + 22);
            sb2.append("Invalid font-size: '");
            sb2.append(fontSize);
            sb2.append("'.");
            s.h("WebvttCssParser", sb2.toString());
            return;
        }
        String str = (String) com.google.android.exoplayer2.util.a.e(matcher.group(2));
        str.hashCode();
        switch (str) {
            case "%":
                style.t(3);
                break;
            case "em":
                style.t(2);
                break;
            case "px":
                style.t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        style.s(Float.parseFloat((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))));
    }

    private static String f(d0 input, StringBuilder stringBuilder) {
        boolean z11 = false;
        stringBuilder.setLength(0);
        int iE = input.e();
        int iF = input.f();
        while (iE < iF && !z11) {
            char c11 = (char) input.d()[iE];
            if ((c11 < 'A' || c11 > 'Z') && ((c11 < 'a' || c11 > 'z') && !((c11 >= '0' && c11 <= '9') || c11 == '#' || c11 == '-' || c11 == '.' || c11 == '_'))) {
                z11 = true;
            } else {
                iE++;
                stringBuilder.append(c11);
            }
        }
        input.Q(iE - input.e());
        return stringBuilder.toString();
    }

    @Nullable
    static String g(d0 input, StringBuilder stringBuilder) {
        n(input);
        if (input.a() == 0) {
            return null;
        }
        String strF = f(input, stringBuilder);
        if (!"".equals(strF)) {
            return strF;
        }
        char cD = (char) input.D();
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append(cD);
        return sb2.toString();
    }

    @Nullable
    private static String h(d0 input, StringBuilder stringBuilder) {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = false;
        while (!z11) {
            int iE = input.e();
            String strG = g(input, stringBuilder);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                input.P(iE);
                z11 = true;
            } else {
                sb2.append(strG);
            }
        }
        return sb2.toString();
    }

    @Nullable
    private static String i(d0 input, StringBuilder stringBuilder) {
        n(input);
        if (input.a() < 5 || !"::cue".equals(input.A(5))) {
            return null;
        }
        int iE = input.e();
        String strG = g(input, stringBuilder);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            input.P(iE);
            return "";
        }
        String strL = "(".equals(strG) ? l(input) : null;
        if (")".equals(g(input, stringBuilder))) {
            return strL;
        }
        return null;
    }

    private static void j(d0 input, d style, StringBuilder stringBuilder) {
        n(input);
        String strF = f(input, stringBuilder);
        if (!"".equals(strF) && SSLClient.COLON.equals(g(input, stringBuilder))) {
            n(input);
            String strH = h(input, stringBuilder);
            if (strH == null || "".equals(strH)) {
                return;
            }
            int iE = input.e();
            String strG = g(input, stringBuilder);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    input.P(iE);
                }
            }
            if ("color".equals(strF)) {
                style.q(com.google.android.exoplayer2.util.e.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                style.n(com.google.android.exoplayer2.util.e.b(strH));
                return;
            }
            boolean z11 = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    style.v(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        style.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z11 = false;
                }
                style.p(z11);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    style.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                style.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    style.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    style.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, style);
            }
        }
    }

    private static char k(d0 input, int position) {
        return (char) input.d()[position];
    }

    private static String l(d0 input) {
        int iE = input.e();
        int iF = input.f();
        boolean z11 = false;
        while (iE < iF && !z11) {
            int i11 = iE + 1;
            z11 = ((char) input.d()[iE]) == ')';
            iE = i11;
        }
        return input.A((iE - 1) - input.e()).trim();
    }

    static void m(d0 input) {
        while (!TextUtils.isEmpty(input.p())) {
        }
    }

    static void n(d0 input) {
        while (true) {
            for (boolean z11 = true; input.a() > 0 && z11; z11 = false) {
                if (c(input) || b(input)) {
                    break;
                }
            }
            return;
        }
    }

    public List<d> d(d0 input) {
        this.f86925b.setLength(0);
        int iE = input.e();
        m(input);
        this.f86924a.N(input.d(), input.e());
        this.f86924a.P(iE);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f86924a, this.f86925b);
            if (strI == null) {
                return arrayList;
            }
            if (!"{".equals(g(this.f86924a, this.f86925b))) {
                return arrayList;
            }
            d dVar = new d();
            a(dVar, strI);
            String str = null;
            boolean z11 = false;
            while (!z11) {
                int iE2 = this.f86924a.e();
                String strG = g(this.f86924a, this.f86925b);
                boolean z12 = strG == null || "}".equals(strG);
                if (!z12) {
                    this.f86924a.P(iE2);
                    j(this.f86924a, dVar, this.f86925b);
                }
                str = strG;
                z11 = z12;
            }
            if ("}".equals(str)) {
                arrayList.add(dVar);
            }
        }
    }
}
