package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.graphics.drawable.DrawableCompat;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class RadioButtonPlus extends AppCompatRadioButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ColorStateList f22133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PorterDuff.Mode f22134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f22135c;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Drawable[] f22136a = new Drawable[4];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ColorStateList f22137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PorterDuff.Mode f22138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f22139d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f22140e;

        a() {
        }
    }

    public RadioButtonPlus(Context context) {
        super(context);
        c();
    }

    private void b() {
        a aVar;
        if (isInEditMode() || (aVar = this.f22135c) == null) {
            return;
        }
        if (aVar.f22139d || this.f22135c.f22140e) {
            ColorStateList colorStateList = this.f22135c.f22137b;
            PorterDuff.Mode mode = this.f22135c.f22138c;
            boolean z11 = this.f22135c.f22139d;
            boolean z12 = this.f22135c.f22140e;
            int[] drawableState = getDrawableState();
            for (Drawable drawable : this.f22135c.f22136a) {
                if (drawable != null) {
                    Drawable drawableMutate = drawable.mutate();
                    if (z11) {
                        DrawableCompat.setTintList(drawableMutate, colorStateList);
                    }
                    if (z12) {
                        DrawableCompat.setTintMode(drawableMutate, mode);
                    }
                    if (drawable.isStateful()) {
                        drawable.setState(drawableState);
                    }
                }
            }
        }
    }

    private void c() {
        if (this.f22133a == null && this.f22134b == null) {
            return;
        }
        if (this.f22135c == null) {
            this.f22135c = new a();
            Drawable[] compoundDrawables = getCompoundDrawables();
            Drawable[] drawableArr = this.f22135c.f22136a;
            drawableArr[0] = compoundDrawables[0];
            drawableArr[1] = compoundDrawables[1];
            drawableArr[2] = compoundDrawables[2];
            drawableArr[3] = compoundDrawables[3];
        }
        ColorStateList colorStateList = this.f22133a;
        if (colorStateList != null) {
            this.f22135c.f22137b = colorStateList;
            this.f22135c.f22139d = true;
        }
        PorterDuff.Mode mode = this.f22134b;
        if (mode != null) {
            this.f22135c.f22138c = mode;
            this.f22135c.f22140e = true;
        }
        if (this.f22135c.f22139d && this.f22135c.f22140e) {
            b();
        }
    }

    private static PorterDuff.Mode d(String str, PorterDuff.Mode mode) {
        return PorterDuff.Mode.SRC_OVER.toString().equalsIgnoreCase(str) ? PorterDuff.Mode.SRC_OVER : PorterDuff.Mode.SRC_IN.toString().equalsIgnoreCase(str) ? PorterDuff.Mode.SRC_IN : PorterDuff.Mode.SRC_ATOP.toString().equalsIgnoreCase(str) ? PorterDuff.Mode.SRC_ATOP : PorterDuff.Mode.MULTIPLY.toString().equalsIgnoreCase(str) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SCREEN.toString().equalsIgnoreCase(str) ? PorterDuff.Mode.SCREEN : PorterDuff.Mode.ADD.toString().equalsIgnoreCase(str) ? PorterDuff.Mode.ADD : mode;
    }

    private void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.TextViewPlus);
        f(context, typedArrayObtainStyledAttributes.getString(r.TextViewPlus_customFont));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setupAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, r.TextViewPlus, 0, 0);
        try {
            this.f22133a = typedArrayObtainStyledAttributes.getColorStateList(r.TextViewPlus_drawableTintCompat);
            this.f22134b = d(typedArrayObtainStyledAttributes.getString(r.TextViewPlus_drawableTintModeCompat), PorterDuff.Mode.SRC_IN);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public boolean f(Context context, String str) {
        Typeface typefaceA = o.a(context, str);
        if (typefaceA == null) {
            return false;
        }
        setTypeface(typefaceA);
        return true;
    }

    public ColorStateList getDrawableTint() {
        return this.f22133a;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        a aVar = this.f22135c;
        if (aVar != null) {
            Drawable[] drawableArr = aVar.f22136a;
            drawableArr[0] = drawable;
            drawableArr[1] = drawable2;
            drawableArr[2] = drawable3;
            drawableArr[3] = drawable4;
        }
        b();
        invalidate();
        requestLayout();
    }

    public void setDrawableTintCompat(ColorStateList colorStateList) {
        this.f22133a = colorStateList;
        if (colorStateList != null) {
            this.f22135c.f22137b = colorStateList;
            this.f22135c.f22139d = true;
        }
        b();
        invalidate();
        requestLayout();
    }

    public RadioButtonPlus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context, attributeSet);
        setupAttributes(attributeSet);
        c();
    }

    public RadioButtonPlus(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        e(context, attributeSet);
        setupAttributes(attributeSet);
        c();
    }
}
