package m3;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import h3.a;
import h3.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m3.c;

/* JADX INFO: compiled from: SsaDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h3.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f82461t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f82462o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final b f82463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map<String, c> f82464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f82465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f82466s;

    public a(@Nullable List<byte[]> initializationData) {
        super("SsaDecoder");
        this.f82465r = -3.4028235E38f;
        this.f82466s = -3.4028235E38f;
        if (initializationData == null || initializationData.isEmpty()) {
            this.f82462o = false;
            this.f82463p = null;
            return;
        }
        this.f82462o = true;
        String strC = s0.C(initializationData.get(0));
        com.google.android.exoplayer2.util.a.a(strC.startsWith("Format:"));
        this.f82463p = (b) com.google.android.exoplayer2.util.a.e(b.a(strC));
        G(new d0(initializationData.get(1)));
    }

    private static int B(long timeUs, List<Long> sortedCueTimesUs, List<List<h3.a>> cues) {
        int i11;
        int size = sortedCueTimesUs.size() - 1;
        while (true) {
            if (size < 0) {
                i11 = 0;
                break;
            }
            if (sortedCueTimesUs.get(size).longValue() == timeUs) {
                return size;
            }
            if (sortedCueTimesUs.get(size).longValue() < timeUs) {
                i11 = size + 1;
                break;
            }
            size--;
        }
        sortedCueTimesUs.add(i11, Long.valueOf(timeUs));
        cues.add(i11, i11 == 0 ? new ArrayList() : new ArrayList(cues.get(i11 - 1)));
        return i11;
    }

    private static float C(int anchor) {
        if (anchor == 0) {
            return 0.05f;
        }
        if (anchor != 1) {
            return anchor != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static h3.a D(String text, @Nullable c style, c.b styleOverrides, float screenWidth, float screenHeight) {
        SpannableString spannableString = new SpannableString(text);
        a.b bVarO = new a.b().o(spannableString);
        if (style != null) {
            if (style.f82474c != null) {
                spannableString.setSpan(new ForegroundColorSpan(style.f82474c.intValue()), 0, spannableString.length(), 33);
            }
            float f11 = style.f82475d;
            if (f11 != -3.4028235E38f && screenHeight != -3.4028235E38f) {
                bVarO.q(f11 / screenHeight, 1);
            }
            boolean z11 = style.f82476e;
            if (z11 && style.f82477f) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z11) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (style.f82477f) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (style.f82478g) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (style.f82479h) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i11 = styleOverrides.f82493a;
        if (i11 == -1) {
            i11 = style != null ? style.f82473b : -1;
        }
        bVarO.p(M(i11)).l(L(i11)).i(K(i11));
        PointF pointF = styleOverrides.f82494b;
        if (pointF == null || screenHeight == -3.4028235E38f || screenWidth == -3.4028235E38f) {
            bVarO.k(C(bVarO.d()));
            bVarO.h(C(bVarO.c()), 0);
        } else {
            bVarO.k(pointF.x / screenWidth);
            bVarO.h(styleOverrides.f82494b.y / screenHeight, 0);
        }
        return bVarO.a();
    }

    private void E(String dialogueLine, b format, List<List<h3.a>> cues, List<Long> cueTimesUs) {
        int i11;
        com.google.android.exoplayer2.util.a.a(dialogueLine.startsWith("Dialogue:"));
        String[] strArrSplit = dialogueLine.substring(9).split(SSLClient.COMMA, format.f82471e);
        if (strArrSplit.length != format.f82471e) {
            s.h("SsaDecoder", dialogueLine.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(dialogueLine) : new String("Skipping dialogue line with fewer columns than format: "));
            return;
        }
        long J = J(strArrSplit[format.f82467a]);
        if (J == -9223372036854775807L) {
            s.h("SsaDecoder", dialogueLine.length() != 0 ? "Skipping invalid timing: ".concat(dialogueLine) : new String("Skipping invalid timing: "));
            return;
        }
        long J2 = J(strArrSplit[format.f82468b]);
        if (J2 == -9223372036854775807L) {
            s.h("SsaDecoder", dialogueLine.length() != 0 ? "Skipping invalid timing: ".concat(dialogueLine) : new String("Skipping invalid timing: "));
            return;
        }
        Map<String, c> map = this.f82464q;
        c cVar = (map == null || (i11 = format.f82469c) == -1) ? null : map.get(strArrSplit[i11].trim());
        String str = strArrSplit[format.f82470d];
        h3.a aVarD = D(c.b.d(str).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), cVar, c.b.b(str), this.f82465r, this.f82466s);
        int iB = B(J2, cueTimesUs, cues);
        for (int iB2 = B(J, cueTimesUs, cues); iB2 < iB; iB2++) {
            cues.get(iB2).add(aVarD);
        }
    }

    private void F(d0 data, List<List<h3.a>> cues, List<Long> cueTimesUs) {
        b bVarA = this.f82462o ? this.f82463p : null;
        while (true) {
            String strP = data.p();
            if (strP == null) {
                return;
            }
            if (strP.startsWith("Format:")) {
                bVarA = b.a(strP);
            } else if (strP.startsWith("Dialogue:")) {
                if (bVarA == null) {
                    s.h("SsaDecoder", strP.length() != 0 ? "Skipping dialogue line before complete format: ".concat(strP) : new String("Skipping dialogue line before complete format: "));
                } else {
                    E(strP, bVarA, cues, cueTimesUs);
                }
            }
        }
    }

    private void G(d0 data) {
        while (true) {
            String strP = data.p();
            if (strP == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strP)) {
                H(data);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strP)) {
                this.f82464q = I(data);
            } else if ("[V4 Styles]".equalsIgnoreCase(strP)) {
                s.f("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strP)) {
                return;
            }
        }
    }

    private void H(d0 data) {
        while (true) {
            String strP = data.p();
            if (strP == null) {
                return;
            }
            if (data.a() != 0 && data.h() == 91) {
                return;
            }
            String[] strArrSplit = strP.split(SSLClient.COLON);
            if (strArrSplit.length == 2) {
                String strE = com.google.common.base.a.e(strArrSplit[0].trim());
                strE.hashCode();
                if (strE.equals("playresx")) {
                    this.f82465r = Float.parseFloat(strArrSplit[1].trim());
                } else if (strE.equals("playresy")) {
                    try {
                        this.f82466s = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, c> I(d0 data) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strP = data.p();
            if (strP == null || (data.a() != 0 && data.h() == 91)) {
                break;
            }
            if (strP.startsWith("Format:")) {
                aVarA = c.a.a(strP);
            } else if (strP.startsWith("Style:")) {
                if (aVarA == null) {
                    s.h("SsaDecoder", strP.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(strP) : new String("Skipping 'Style:' line before 'Format:' line: "));
                } else {
                    c cVarB = c.b(strP, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.f82472a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long J(String timeString) {
        Matcher matcher = f82461t.matcher(timeString.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) s0.j(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) s0.j(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) s0.j(matcher.group(3))) * 1000000) + (Long.parseLong((String) s0.j(matcher.group(4))) * WorkRequest.MIN_BACKOFF_MILLIS);
        }
        return -9223372036854775807L;
    }

    private static int K(int alignment) {
        switch (alignment) {
            case -1:
                break;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(alignment);
                s.h("SsaDecoder", sb2.toString());
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static int L(int alignment) {
        switch (alignment) {
            case -1:
                break;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(alignment);
                s.h("SsaDecoder", sb2.toString());
                break;
            case 1:
            case 4:
            case 7:
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 6:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    @Nullable
    private static Layout.Alignment M(int alignment) {
        switch (alignment) {
            case -1:
                return null;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(alignment);
                s.h("SsaDecoder", sb2.toString());
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // h3.c
    protected e A(byte[] bytes, int length, boolean reset) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        d0 d0Var = new d0(bytes, length);
        if (!this.f82462o) {
            G(d0Var);
        }
        F(d0Var, arrayList, arrayList2);
        return new d(arrayList, arrayList2);
    }
}
