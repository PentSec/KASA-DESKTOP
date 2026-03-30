package rw;

import android.R;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private Paint A;
    private float B;
    private float C;
    private float D;
    private int[] E;
    private boolean F;
    private Interpolator H;
    private Interpolator I;
    private float J;
    private float K;
    private float L;
    private int M;
    private float N;
    private float O;
    private float P;
    private int Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f88463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f88464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f88465c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f88473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f88474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f88475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f88476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f88477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f88478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f88479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f88480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Typeface f88481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Typeface f88482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Typeface f88483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CharSequence f88484v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f88485w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f88486x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f88487y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Bitmap f88488z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f88469g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f88470h = 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f88471i = 15.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f88472j = 15.0f;
    private final TextPaint G = new TextPaint(BR.location);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f88467e = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f88466d = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f88468f = new RectF();

    public b(View view) {
        this.f88463a = view;
    }

    private void H(float f11) {
        f(f11);
        this.f88487y = false;
        ViewCompat.postInvalidateOnAnimation(this.f88463a);
    }

    private static int a(int i11, int i12, float f11) {
        float f12 = 1.0f - f11;
        return Color.argb((int) ((Color.alpha(i11) * f12) + (Color.alpha(i12) * f11)), (int) ((Color.red(i11) * f12) + (Color.red(i12) * f11)), (int) ((Color.green(i11) * f12) + (Color.green(i12) * f11)), (int) ((Color.blue(i11) * f12) + (Color.blue(i12) * f11)));
    }

    private void b() {
        float f11 = this.D;
        f(this.f88472j);
        CharSequence charSequence = this.f88485w;
        float fMeasureText = charSequence != null ? this.G.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int absoluteGravity = GravityCompat.getAbsoluteGravity(this.f88470h, this.f88486x ? 1 : 0);
        int i11 = absoluteGravity & 112;
        if (i11 == 48) {
            this.f88476n = this.f88467e.top - this.G.ascent();
        } else if (i11 != 80) {
            this.f88476n = this.f88467e.centerY() + (((this.G.descent() - this.G.ascent()) / 2.0f) - this.G.descent());
        } else {
            this.f88476n = this.f88467e.bottom;
        }
        int i12 = absoluteGravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i12 == 1) {
            this.f88478p = this.f88467e.centerX() - (fMeasureText / 2.0f);
        } else if (i12 != 5) {
            this.f88478p = this.f88467e.left;
        } else {
            this.f88478p = this.f88467e.right - fMeasureText;
        }
        f(this.f88471i);
        CharSequence charSequence2 = this.f88485w;
        float fMeasureText2 = charSequence2 != null ? this.G.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity2 = GravityCompat.getAbsoluteGravity(this.f88469g, this.f88486x ? 1 : 0);
        int i13 = absoluteGravity2 & 112;
        if (i13 == 48) {
            this.f88475m = this.f88466d.top - this.G.ascent();
        } else if (i13 != 80) {
            this.f88475m = this.f88466d.centerY() + (((this.G.descent() - this.G.ascent()) / 2.0f) - this.G.descent());
        } else {
            this.f88475m = this.f88466d.bottom;
        }
        int i14 = absoluteGravity2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i14 == 1) {
            this.f88477o = this.f88466d.centerX() - (fMeasureText2 / 2.0f);
        } else if (i14 != 5) {
            this.f88477o = this.f88466d.left;
        } else {
            this.f88477o = this.f88466d.right - fMeasureText2;
        }
        g();
        H(f11);
    }

    private void c() {
        e(this.f88465c);
    }

    private boolean d(CharSequence charSequence) {
        return (ViewCompat.getLayoutDirection(this.f88463a) == 1 ? TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL : TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR).isRtl(charSequence, 0, charSequence.length());
    }

    private void e(float f11) {
        p(f11);
        this.f88479q = s(this.f88477o, this.f88478p, f11, this.H);
        this.f88480r = s(this.f88475m, this.f88476n, f11, this.H);
        H(s(this.f88471i, this.f88472j, f11, this.I));
        if (this.f88474l != this.f88473k) {
            this.G.setColor(a(m(), l(), f11));
        } else {
            this.G.setColor(l());
        }
        this.G.setShadowLayer(s(this.N, this.J, f11, null), s(this.O, this.K, f11, null), s(this.P, this.L, f11, null), a(this.Q, this.M, f11));
        ViewCompat.postInvalidateOnAnimation(this.f88463a);
    }

    private void f(float f11) {
        boolean z11;
        float f12;
        boolean z12;
        if (this.f88484v == null) {
            return;
        }
        float fWidth = this.f88467e.width();
        float fWidth2 = this.f88466d.width();
        if (q(f11, this.f88472j)) {
            f12 = this.f88472j;
            this.C = 1.0f;
            Typeface typeface = this.f88483u;
            Typeface typeface2 = this.f88481s;
            if (typeface != typeface2) {
                this.f88483u = typeface2;
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            float f13 = this.f88471i;
            Typeface typeface3 = this.f88483u;
            Typeface typeface4 = this.f88482t;
            if (typeface3 != typeface4) {
                this.f88483u = typeface4;
                z11 = true;
            } else {
                z11 = false;
            }
            if (q(f11, f13)) {
                this.C = 1.0f;
            } else {
                this.C = f11 / this.f88471i;
            }
            float f14 = this.f88472j / this.f88471i;
            fWidth = fWidth2 * f14 > fWidth ? Math.min(fWidth / f14, fWidth2) : fWidth2;
            f12 = f13;
            z12 = z11;
        }
        if (fWidth > 0.0f) {
            z12 = this.D != f12 || this.F || z12;
            this.D = f12;
            this.F = false;
        }
        if (this.f88485w == null || z12) {
            this.G.setTextSize(this.D);
            this.G.setTypeface(this.f88483u);
            this.G.setLinearText(this.C != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.f88484v, this.G, fWidth, TextUtils.TruncateAt.END);
            if (TextUtils.equals(charSequenceEllipsize, this.f88485w)) {
                return;
            }
            this.f88485w = charSequenceEllipsize;
            this.f88486x = d(charSequenceEllipsize);
        }
    }

    private void g() {
        Bitmap bitmap = this.f88488z;
        if (bitmap != null) {
            bitmap.recycle();
            this.f88488z = null;
        }
    }

    @ColorInt
    private int l() {
        int[] iArr = this.E;
        return iArr != null ? this.f88474l.getColorForState(iArr, 0) : this.f88474l.getDefaultColor();
    }

    @ColorInt
    private int m() {
        int[] iArr = this.E;
        return iArr != null ? this.f88473k.getColorForState(iArr, 0) : this.f88473k.getDefaultColor();
    }

    private void p(float f11) {
        this.f88468f.left = s(this.f88466d.left, this.f88467e.left, f11, this.H);
        this.f88468f.top = s(this.f88475m, this.f88476n, f11, this.H);
        this.f88468f.right = s(this.f88466d.right, this.f88467e.right, f11, this.H);
        this.f88468f.bottom = s(this.f88466d.bottom, this.f88467e.bottom, f11, this.H);
    }

    private static boolean q(float f11, float f12) {
        return Math.abs(f11 - f12) < 0.001f;
    }

    private static float s(float f11, float f12, float f13, Interpolator interpolator) {
        if (interpolator != null) {
            f13 = interpolator.getInterpolation(f13);
        }
        return a.a(f11, f12, f13);
    }

    private Typeface u(int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f88463a.getContext().obtainStyledAttributes(i11, new int[]{R.attr.fontFamily});
        try {
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                return Typeface.create(string, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
            return null;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static boolean w(Rect rect, int i11, int i12, int i13, int i14) {
        return rect.left == i11 && rect.top == i12 && rect.right == i13 && rect.bottom == i14;
    }

    public void A(int i11) {
        if (this.f88470h != i11) {
            this.f88470h = i11;
            v();
        }
    }

    public void B(float f11) {
        if (this.f88472j != f11) {
            this.f88472j = f11;
            v();
        }
    }

    public void C(int i11, int i12, int i13, int i14) {
        if (w(this.f88466d, i11, i12, i13, i14)) {
            return;
        }
        this.f88466d.set(i11, i12, i13, i14);
        this.F = true;
        t();
    }

    public void D(ColorStateList colorStateList) {
        if (this.f88473k != colorStateList) {
            this.f88473k = colorStateList;
            v();
        }
    }

    public void E(int i11) {
        if (this.f88469g != i11) {
            this.f88469g = i11;
            v();
        }
    }

    public void F(float f11) {
        if (this.f88471i != f11) {
            this.f88471i = f11;
            v();
        }
    }

    public void G(float f11) {
        float fA = c.a(f11, 0.0f, 1.0f);
        if (fA != this.f88465c) {
            this.f88465c = fA;
            c();
        }
    }

    public void I(Interpolator interpolator) {
        this.H = interpolator;
        v();
    }

    public final boolean J(int[] iArr) {
        this.E = iArr;
        if (!r()) {
            return false;
        }
        v();
        return true;
    }

    public void K(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.f88484v)) {
            this.f88484v = charSequence;
            this.f88485w = null;
            g();
            v();
        }
    }

    public void L(Interpolator interpolator) {
        this.I = interpolator;
        v();
    }

    public void M(Typeface typeface) {
        this.f88482t = typeface;
        this.f88481s = typeface;
        v();
    }

    public void h(Canvas canvas) {
        float fAscent;
        int iSave = canvas.save();
        if (this.f88485w != null && this.f88464b) {
            float f11 = this.f88479q;
            float f12 = this.f88480r;
            boolean z11 = this.f88487y && this.f88488z != null;
            if (z11) {
                fAscent = this.B * this.C;
            } else {
                fAscent = this.G.ascent() * this.C;
                this.G.descent();
            }
            if (z11) {
                f12 += fAscent;
            }
            float f13 = f12;
            float f14 = this.C;
            if (f14 != 1.0f) {
                canvas.scale(f14, f14, f11, f13);
            }
            if (z11) {
                canvas.drawBitmap(this.f88488z, f11, f13, this.A);
            } else {
                CharSequence charSequence = this.f88485w;
                canvas.drawText(charSequence, 0, charSequence.length(), f11, f13, this.G);
            }
        }
        canvas.restoreToCount(iSave);
    }

    public ColorStateList i() {
        return this.f88474l;
    }

    public float j() {
        return this.f88472j;
    }

    public Typeface k() {
        Typeface typeface = this.f88481s;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public float n() {
        return this.f88465c;
    }

    public CharSequence o() {
        return this.f88484v;
    }

    final boolean r() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f88474l;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f88473k) != null && colorStateList.isStateful());
    }

    void t() {
        this.f88464b = this.f88467e.width() > 0 && this.f88467e.height() > 0 && this.f88466d.width() > 0 && this.f88466d.height() > 0;
    }

    public void v() {
        if (this.f88463a.getHeight() <= 0 || this.f88463a.getWidth() <= 0) {
            return;
        }
        b();
        c();
    }

    public void x(int i11, int i12, int i13, int i14) {
        if (w(this.f88467e, i11, i12, i13, i14)) {
            return;
        }
        this.f88467e.set(i11, i12, i13, i14);
        this.F = true;
        t();
    }

    @SuppressLint({"RestrictedApi"})
    public void y(int i11) {
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.f88463a.getContext(), i11, oo.b.TextAppearance);
        if (tintTypedArrayObtainStyledAttributes.hasValue(3)) {
            this.f88474l = tintTypedArrayObtainStyledAttributes.getColorStateList(3);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(0)) {
            this.f88472j = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) this.f88472j);
        }
        this.M = tintTypedArrayObtainStyledAttributes.getInt(7, 0);
        this.K = tintTypedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.L = tintTypedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        this.J = tintTypedArrayObtainStyledAttributes.getFloat(10, 0.0f);
        tintTypedArrayObtainStyledAttributes.recycle();
        this.f88481s = u(i11);
        v();
    }

    public void z(ColorStateList colorStateList) {
        if (this.f88474l != colorStateList) {
            this.f88474l = colorStateList;
            v();
        }
    }
}
