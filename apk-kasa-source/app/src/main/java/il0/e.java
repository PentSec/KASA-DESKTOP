package il0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;

/* JADX INFO: compiled from: SkinCompatTextHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextView f78601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78602b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78603c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f78604d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f78605e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f78606f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f78607g = 0;

    public e(TextView textView) {
        this.f78601a = textView;
    }

    private void e() {
        int iA = b.a(this.f78603c);
        this.f78603c = iA;
        if (iA == dl0.b.abc_hint_foreground_material_light || iA == 0) {
            return;
        }
        try {
            this.f78601a.setHintTextColor(fl0.d.b(this.f78601a.getContext(), this.f78603c));
        } catch (Exception unused) {
        }
    }

    private void f() {
        int iA = b.a(this.f78602b);
        this.f78602b = iA;
        if (iA == dl0.b.abc_primary_text_disable_only_material_light || iA == dl0.b.abc_secondary_text_material_light || iA == 0) {
            return;
        }
        try {
            this.f78601a.setTextColor(fl0.d.b(this.f78601a.getContext(), this.f78602b));
        } catch (Exception unused) {
        }
    }

    public static e g(TextView textView) {
        return new f(textView);
    }

    protected void b() {
        throw null;
    }

    protected void c() {
        int iA = b.a(this.f78605e);
        this.f78605e = iA;
        Drawable drawableD = iA != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78605e) : null;
        int iA2 = b.a(this.f78607g);
        this.f78607g = iA2;
        Drawable drawableD2 = iA2 != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78607g) : null;
        int iA3 = b.a(this.f78606f);
        this.f78606f = iA3;
        Drawable drawableD3 = iA3 != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78606f) : null;
        int iA4 = b.a(this.f78604d);
        this.f78604d = iA4;
        Drawable drawableD4 = iA4 != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78604d) : null;
        if (this.f78605e == 0 && this.f78607g == 0 && this.f78606f == 0 && this.f78604d == 0) {
            return;
        }
        this.f78601a.setCompoundDrawablesWithIntrinsicBounds(drawableD, drawableD2, drawableD3, drawableD4);
    }

    public void d() {
        b();
        f();
        e();
    }

    public int h() {
        return this.f78602b;
    }

    public void i(AttributeSet attributeSet, int i11) {
        Context context = this.f78601a.getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dl0.d.SkinCompatTextHelper, i11, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(dl0.d.SkinCompatTextHelper_android_textAppearance, 0);
        int i12 = dl0.d.SkinCompatTextHelper_android_drawableLeft;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.f78605e = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
        }
        int i13 = dl0.d.SkinCompatTextHelper_android_drawableTop;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.f78607g = typedArrayObtainStyledAttributes.getResourceId(i13, 0);
        }
        int i14 = dl0.d.SkinCompatTextHelper_android_drawableRight;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.f78606f = typedArrayObtainStyledAttributes.getResourceId(i14, 0);
        }
        int i15 = dl0.d.SkinCompatTextHelper_android_drawableBottom;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            this.f78604d = typedArrayObtainStyledAttributes.getResourceId(i15, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, dl0.d.SkinTextAppearance);
            int i16 = dl0.d.SkinTextAppearance_android_textColor;
            if (typedArrayObtainStyledAttributes2.hasValue(i16)) {
                this.f78602b = typedArrayObtainStyledAttributes2.getResourceId(i16, 0);
            }
            int i17 = dl0.d.SkinTextAppearance_android_textColorHint;
            if (typedArrayObtainStyledAttributes2.hasValue(i17)) {
                this.f78603c = typedArrayObtainStyledAttributes2.getResourceId(i17, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, dl0.d.SkinTextAppearance, i11, 0);
        int i18 = dl0.d.SkinTextAppearance_android_textColor;
        if (typedArrayObtainStyledAttributes3.hasValue(i18)) {
            this.f78602b = typedArrayObtainStyledAttributes3.getResourceId(i18, 0);
        }
        int i19 = dl0.d.SkinTextAppearance_android_textColorHint;
        if (typedArrayObtainStyledAttributes3.hasValue(i19)) {
            this.f78603c = typedArrayObtainStyledAttributes3.getResourceId(i19, 0);
        }
        typedArrayObtainStyledAttributes3.recycle();
        d();
    }

    public void j(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        throw null;
    }

    public void k(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        this.f78605e = i11;
        this.f78607g = i12;
        this.f78606f = i13;
        this.f78604d = i14;
        c();
    }

    public void l(Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, dl0.d.SkinTextAppearance);
        int i12 = dl0.d.SkinTextAppearance_android_textColor;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.f78602b = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
        }
        int i13 = dl0.d.SkinTextAppearance_android_textColorHint;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.f78603c = typedArrayObtainStyledAttributes.getResourceId(i13, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        f();
        e();
    }
}
