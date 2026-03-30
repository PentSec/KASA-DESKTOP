package com.tplink.libtpcontrols.materialnormalcompat.seekbar.internal;

import a60.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import b60.a;
import com.tplink.libtpcontrols.e;
import com.tplink.libtpcontrols.m;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class Marker extends ViewGroup implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f69087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f69089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    a f69090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f69091e;

    public Marker(Context context) {
        this(context, null);
    }

    @Override // b60.a.b
    public void a() {
        if (getParent() instanceof a.b) {
            ((a.b) getParent()).a();
        }
    }

    @Override // b60.a.b
    public void b() {
        this.f69087a.setVisibility(0);
        if (getParent() instanceof a.b) {
            ((a.b) getParent()).b();
        }
    }

    public void c() {
        this.f69090d.stop();
        this.f69087a.setVisibility(4);
        this.f69090d.l();
    }

    public void d() {
        this.f69090d.stop();
        this.f69090d.m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.f69090d.draw(canvas);
        super.dispatchDraw(canvas);
    }

    public void e(String str) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f69087a.setText("-" + str);
        this.f69087a.measure(View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE));
        this.f69088b = Math.max(this.f69087a.getMeasuredWidth(), this.f69087a.getMeasuredHeight());
        removeView(this.f69087a);
        TextView textView = this.f69087a;
        int i11 = this.f69088b;
        addView(textView, new FrameLayout.LayoutParams(i11, i11, 51));
    }

    public CharSequence getValue() {
        return this.f69087a.getText();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f69090d.stop();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        TextView textView = this.f69087a;
        int i15 = this.f69088b;
        textView.layout(paddingLeft, paddingTop, paddingLeft + i15, i15 + paddingTop);
        this.f69090d.setBounds(paddingLeft, paddingTop, width, height);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        measureChildren(i11, i12);
        int paddingLeft = this.f69088b + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f69088b + getPaddingTop() + getPaddingBottom();
        int i13 = this.f69088b;
        setMeasuredDimension(paddingLeft, paddingTop + (((int) ((i13 * 1.41f) - i13)) / 2) + this.f69089c);
    }

    public void setColors(int i11, int i12) {
        this.f69090d.r(i11, i12);
    }

    public void setValue(CharSequence charSequence) {
        this.f69087a.setText(charSequence);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f69090d || super.verifyDrawable(drawable);
    }

    public Marker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e.discreteSeekBarStyle);
    }

    public Marker(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, "0");
    }

    public Marker(Context context, AttributeSet attributeSet, int i11, String str) {
        super(context, attributeSet, i11);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.DiscreteSeekBar, e.discreteSeekBarStyle, m.DefaultSeekBar);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.DiscreteSeekBar_dsb_indicatorPadding, -1);
        this.f69091e = dimensionPixelSize;
        int i12 = dimensionPixelSize > 0 ? dimensionPixelSize * 2 : 0;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.DiscreteSeekBar_dsb_indicatorTextAppearance, m.DefaultIndicatorTextAppearance);
        TextView textView = new TextView(context);
        this.f69087a = textView;
        textView.setPadding(i12, 0, i12, 0);
        this.f69087a.setTextAppearance(context, resourceId);
        this.f69087a.setGravity(17);
        this.f69087a.setText(str);
        this.f69087a.setMaxLines(1);
        this.f69087a.setSingleLine(true);
        c.g(this.f69087a, 5);
        this.f69087a.setVisibility(4);
        setPadding(i12, i12, i12, i12);
        e(str);
        float f11 = displayMetrics.density;
        this.f69089c = (int) (30.0f * f11);
        a aVar = new a(typedArrayObtainStyledAttributes.getColorStateList(n.DiscreteSeekBar_dsb_indicatorColor), (int) (f11 * 22.0f));
        this.f69090d = aVar;
        aVar.setCallback(this);
        this.f69090d.t(this);
        this.f69090d.s(i12);
        ViewCompat.setElevation(this, typedArrayObtainStyledAttributes.getDimension(n.DiscreteSeekBar_dsb_indicatorElevation, displayMetrics.density * 8.0f));
        c.f(this, this.f69090d);
        typedArrayObtainStyledAttributes.recycle();
    }
}
