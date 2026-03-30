package q3;

import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: WebvttCssStyle.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColorInt
    private int f86931f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f86933h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f86940o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f86926a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f86927b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f86928c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f86929d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private String f86930e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f86932g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f86934i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f86935j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f86936k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f86937l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f86938m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f86939n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f86941p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f86942q = false;

    private static int B(int currentScore, String target, @Nullable String actual, int score) {
        if (target.isEmpty() || currentScore == -1) {
            return currentScore;
        }
        if (target.equals(actual)) {
            return currentScore + score;
        }
        return -1;
    }

    public d A(boolean z11) {
        this.f86936k = z11 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f86934i) {
            return this.f86933h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f86942q;
    }

    public int c() {
        if (this.f86932g) {
            return this.f86931f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    @Nullable
    public String d() {
        return this.f86930e;
    }

    public float e() {
        return this.f86940o;
    }

    public int f() {
        return this.f86939n;
    }

    public int g() {
        return this.f86941p;
    }

    public int h(@Nullable String str, @Nullable String str2, Set<String> set, @Nullable String str3) {
        if (this.f86926a.isEmpty() && this.f86927b.isEmpty() && this.f86928c.isEmpty() && this.f86929d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iB = B(B(B(0, this.f86926a, str, 1073741824), this.f86927b, str2, 2), this.f86929d, str3, 4);
        if (iB == -1 || !set.containsAll(this.f86928c)) {
            return 0;
        }
        return iB + (this.f86928c.size() * 4);
    }

    public int i() {
        int i11 = this.f86937l;
        if (i11 == -1 && this.f86938m == -1) {
            return -1;
        }
        return (i11 == 1 ? 1 : 0) | (this.f86938m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f86934i;
    }

    public boolean k() {
        return this.f86932g;
    }

    public boolean l() {
        return this.f86935j == 1;
    }

    public boolean m() {
        return this.f86936k == 1;
    }

    public d n(int backgroundColor) {
        this.f86933h = backgroundColor;
        this.f86934i = true;
        return this;
    }

    public d o(boolean z11) {
        this.f86937l = z11 ? 1 : 0;
        return this;
    }

    public d p(boolean enabled) {
        this.f86942q = enabled;
        return this;
    }

    public d q(int color) {
        this.f86931f = color;
        this.f86932g = true;
        return this;
    }

    public d r(@Nullable String fontFamily) {
        this.f86930e = fontFamily == null ? null : com.google.common.base.a.e(fontFamily);
        return this;
    }

    public d s(float fontSize) {
        this.f86940o = fontSize;
        return this;
    }

    public d t(int unit) {
        this.f86939n = unit;
        return this;
    }

    public d u(boolean z11) {
        this.f86938m = z11 ? 1 : 0;
        return this;
    }

    public d v(int rubyPosition) {
        this.f86941p = rubyPosition;
        return this;
    }

    public void w(String[] targetClasses) {
        this.f86928c = new HashSet(Arrays.asList(targetClasses));
    }

    public void x(String targetId) {
        this.f86926a = targetId;
    }

    public void y(String targetTag) {
        this.f86927b = targetTag;
    }

    public void z(String targetVoice) {
        this.f86929d = targetVoice;
    }
}
