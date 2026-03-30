package o3;

import android.text.Layout;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: TtmlStyle.java */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private String f83898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f83900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f83902e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f83908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private String f83909l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private Layout.Alignment f83912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private Layout.Alignment f83913p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private b f83915r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f83903f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f83904g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f83905h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f83906i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f83907j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f83910m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f83911n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f83914q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f83916s = Float.MAX_VALUE;

    private g r(@Nullable g ancestor, boolean chaining) {
        int i11;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (ancestor != null) {
            if (!this.f83900c && ancestor.f83900c) {
                w(ancestor.f83899b);
            }
            if (this.f83905h == -1) {
                this.f83905h = ancestor.f83905h;
            }
            if (this.f83906i == -1) {
                this.f83906i = ancestor.f83906i;
            }
            if (this.f83898a == null && (str = ancestor.f83898a) != null) {
                this.f83898a = str;
            }
            if (this.f83903f == -1) {
                this.f83903f = ancestor.f83903f;
            }
            if (this.f83904g == -1) {
                this.f83904g = ancestor.f83904g;
            }
            if (this.f83911n == -1) {
                this.f83911n = ancestor.f83911n;
            }
            if (this.f83912o == null && (alignment2 = ancestor.f83912o) != null) {
                this.f83912o = alignment2;
            }
            if (this.f83913p == null && (alignment = ancestor.f83913p) != null) {
                this.f83913p = alignment;
            }
            if (this.f83914q == -1) {
                this.f83914q = ancestor.f83914q;
            }
            if (this.f83907j == -1) {
                this.f83907j = ancestor.f83907j;
                this.f83908k = ancestor.f83908k;
            }
            if (this.f83915r == null) {
                this.f83915r = ancestor.f83915r;
            }
            if (this.f83916s == Float.MAX_VALUE) {
                this.f83916s = ancestor.f83916s;
            }
            if (chaining && !this.f83902e && ancestor.f83902e) {
                u(ancestor.f83901d);
            }
            if (chaining && this.f83910m == -1 && (i11 = ancestor.f83910m) != -1) {
                this.f83910m = i11;
            }
        }
        return this;
    }

    public g A(@Nullable String id2) {
        this.f83909l = id2;
        return this;
    }

    public g B(boolean z11) {
        this.f83906i = z11 ? 1 : 0;
        return this;
    }

    public g C(boolean z11) {
        this.f83903f = z11 ? 1 : 0;
        return this;
    }

    public g D(@Nullable Layout.Alignment multiRowAlign) {
        this.f83913p = multiRowAlign;
        return this;
    }

    public g E(int position) {
        this.f83911n = position;
        return this;
    }

    public g F(int rubyType) {
        this.f83910m = rubyType;
        return this;
    }

    public g G(float shearPercentage) {
        this.f83916s = shearPercentage;
        return this;
    }

    public g H(@Nullable Layout.Alignment textAlign) {
        this.f83912o = textAlign;
        return this;
    }

    public g I(boolean z11) {
        this.f83914q = z11 ? 1 : 0;
        return this;
    }

    public g J(@Nullable b textEmphasis) {
        this.f83915r = textEmphasis;
        return this;
    }

    public g K(boolean z11) {
        this.f83904g = z11 ? 1 : 0;
        return this;
    }

    public g a(@Nullable g ancestor) {
        return r(ancestor, true);
    }

    public int b() {
        if (this.f83902e) {
            return this.f83901d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f83900c) {
            return this.f83899b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    @Nullable
    public String d() {
        return this.f83898a;
    }

    public float e() {
        return this.f83908k;
    }

    public int f() {
        return this.f83907j;
    }

    @Nullable
    public String g() {
        return this.f83909l;
    }

    @Nullable
    public Layout.Alignment h() {
        return this.f83913p;
    }

    public int i() {
        return this.f83911n;
    }

    public int j() {
        return this.f83910m;
    }

    public float k() {
        return this.f83916s;
    }

    public int l() {
        int i11 = this.f83905h;
        if (i11 == -1 && this.f83906i == -1) {
            return -1;
        }
        return (i11 == 1 ? 1 : 0) | (this.f83906i == 1 ? 2 : 0);
    }

    @Nullable
    public Layout.Alignment m() {
        return this.f83912o;
    }

    public boolean n() {
        return this.f83914q == 1;
    }

    @Nullable
    public b o() {
        return this.f83915r;
    }

    public boolean p() {
        return this.f83902e;
    }

    public boolean q() {
        return this.f83900c;
    }

    public boolean s() {
        return this.f83903f == 1;
    }

    public boolean t() {
        return this.f83904g == 1;
    }

    public g u(int backgroundColor) {
        this.f83901d = backgroundColor;
        this.f83902e = true;
        return this;
    }

    public g v(boolean z11) {
        this.f83905h = z11 ? 1 : 0;
        return this;
    }

    public g w(int fontColor) {
        this.f83899b = fontColor;
        this.f83900c = true;
        return this;
    }

    public g x(@Nullable String fontFamily) {
        this.f83898a = fontFamily;
        return this;
    }

    public g y(float fontSize) {
        this.f83908k = fontSize;
        return this;
    }

    public g z(int fontSizeUnit) {
        this.f83907j = fontSizeUnit;
        return this;
    }
}
