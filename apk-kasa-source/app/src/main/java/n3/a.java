package n3;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.t;
import h3.c;
import h3.e;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SubripDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f83170q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f83171r = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final StringBuilder f83172o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList<String> f83173p;

    public a() {
        super("SubripDecoder");
        this.f83172o = new StringBuilder();
        this.f83173p = new ArrayList<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private h3.a B(android.text.Spanned r17, @androidx.annotation.Nullable java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n3.a.B(android.text.Spanned, java.lang.String):h3.a");
    }

    static float C(int anchorType) {
        if (anchorType == 0) {
            return 0.08f;
        }
        if (anchorType == 1) {
            return 0.5f;
        }
        if (anchorType == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long D(Matcher matcher, int groupOffset) {
        String strGroup = matcher.group(groupOffset + 1);
        long j11 = (strGroup != null ? Long.parseLong(strGroup) * 60 * 60 * 1000 : 0L) + (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(groupOffset + 2))) * 60 * 1000) + (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(groupOffset + 3))) * 1000);
        String strGroup2 = matcher.group(groupOffset + 4);
        if (strGroup2 != null) {
            j11 += Long.parseLong(strGroup2);
        }
        return j11 * 1000;
    }

    private String E(String line, ArrayList<String> tags) {
        String strTrim = line.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f83171r.matcher(strTrim);
        int i11 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            tags.add(strGroup);
            int iStart = matcher.start() - i11;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i11 += length;
        }
        return sb2.toString();
    }

    @Override // h3.c
    protected e A(byte[] bytes, int length, boolean reset) {
        String str;
        ArrayList arrayList = new ArrayList();
        t tVar = new t();
        d0 d0Var = new d0(bytes, length);
        while (true) {
            String strP = d0Var.p();
            int i11 = 0;
            if (strP == null) {
                break;
            }
            if (strP.length() != 0) {
                try {
                    Integer.parseInt(strP);
                    String strP2 = d0Var.p();
                    if (strP2 == null) {
                        s.h("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f83170q.matcher(strP2);
                    if (matcher.matches()) {
                        tVar.a(D(matcher, 1));
                        tVar.a(D(matcher, 6));
                        this.f83172o.setLength(0);
                        this.f83173p.clear();
                        for (String strP3 = d0Var.p(); !TextUtils.isEmpty(strP3); strP3 = d0Var.p()) {
                            if (this.f83172o.length() > 0) {
                                this.f83172o.append("<br>");
                            }
                            this.f83172o.append(E(strP3, this.f83173p));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f83172o.toString());
                        while (true) {
                            if (i11 >= this.f83173p.size()) {
                                str = null;
                                break;
                            }
                            str = this.f83173p.get(i11);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i11++;
                        }
                        arrayList.add(B(spannedFromHtml, str));
                        arrayList.add(h3.a.f76980r);
                    } else {
                        s.h("SubripDecoder", strP2.length() != 0 ? "Skipping invalid timing: ".concat(strP2) : new String("Skipping invalid timing: "));
                    }
                } catch (NumberFormatException unused) {
                    s.h("SubripDecoder", strP.length() != 0 ? "Skipping invalid index: ".concat(strP) : new String("Skipping invalid index: "));
                }
            }
        }
        return new b((h3.a[]) arrayList.toArray(new h3.a[0]), tVar.d());
    }
}
