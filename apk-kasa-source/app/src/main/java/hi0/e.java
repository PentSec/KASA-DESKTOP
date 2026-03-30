package hi0;

import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f77345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char f77347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private StringBuffer f77348d;

    public e(String str) {
        this(str, StringUtil.COMMA);
    }

    public boolean a() {
        return this.f77346b != this.f77345a.length();
    }

    public String b() {
        if (this.f77346b == this.f77345a.length()) {
            return null;
        }
        int i11 = this.f77346b + 1;
        this.f77348d.setLength(0);
        boolean z11 = false;
        boolean z12 = false;
        while (i11 != this.f77345a.length()) {
            char cCharAt = this.f77345a.charAt(i11);
            if (cCharAt != '\"') {
                if (!z11 && !z12) {
                    if (cCharAt == '\\') {
                        this.f77348d.append(cCharAt);
                        z11 = true;
                    } else {
                        if (cCharAt == this.f77347c) {
                            break;
                        }
                        this.f77348d.append(cCharAt);
                    }
                }
                i11++;
            } else if (!z11) {
                z12 = !z12;
            }
            this.f77348d.append(cCharAt);
            z11 = false;
            i11++;
        }
        this.f77346b = i11;
        return this.f77348d.toString();
    }

    public e(String str, char c11) {
        this.f77348d = new StringBuffer();
        this.f77345a = str;
        this.f77346b = -1;
        this.f77347c = c11;
    }
}
