package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import l1.c;
import m1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class Button extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f3670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f3671g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f3672i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f3673k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Integer f3674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View.OnClickListener f3675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f3676q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f3677r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    TextView f3678s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    float f3679v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    float f3680w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f3681x;

    public Button(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3672i = 12.0f;
        this.f3673k = 3;
        this.f3676q = true;
        this.f3677r = Color.parseColor("#1E88E5");
        this.f3679v = -1.0f;
        this.f3680w = -1.0f;
        this.f3681x = -1.0f;
        c();
        this.f3676q = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "animate", true);
        setAttributes(attributeSet);
        this.f3699b = this.f3677r;
        if (this.f3674o == null) {
            this.f3674o = Integer.valueOf(b());
        }
    }

    public Bitmap a() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth() - a.a(6.0f, getResources()), getHeight() - a.a(7.0f, getResources()), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f3674o.intValue());
        canvas.drawCircle(this.f3679v, this.f3680w, this.f3681x, paint);
        if (this.f3681x > getHeight() / this.f3673k) {
            this.f3681x += this.f3672i;
        }
        if (this.f3681x >= getWidth()) {
            this.f3679v = -1.0f;
            this.f3680w = -1.0f;
            this.f3681x = getHeight() / this.f3673k;
            View.OnClickListener onClickListener = this.f3675p;
            if (onClickListener != null && this.f3676q) {
                onClickListener.onClick(this);
            }
        }
        return bitmapCreateBitmap;
    }

    protected int b() {
        int i11 = this.f3677r;
        int i12 = (i11 >> 16) & 255;
        int i13 = (i11 >> 8) & 255;
        int i14 = (i11 >> 0) & 255;
        int i15 = i12 - 30;
        if (i15 < 0) {
            i15 = 0;
        }
        int i16 = i13 - 30;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = i14 - 30;
        return Color.rgb(i15, i16, i17 >= 0 ? i17 : 0);
    }

    protected void c() {
        setMinimumHeight(a.a(this.f3670f, getResources()));
        setMinimumWidth(a.a(this.f3669e, getResources()));
        setBackgroundResource(this.f3671g);
        setBackgroundColor(this.f3677r);
    }

    public float getRippleSpeed() {
        return this.f3672i;
    }

    public String getText() {
        return this.f3678s.getText().toString();
    }

    public TextView getTextView() {
        return this.f3678s;
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z11, int i11, Rect rect) {
        if (z11) {
            return;
        }
        this.f3679v = -1.0f;
        this.f3680w = -1.0f;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        invalidate();
        if (isEnabled()) {
            this.f3700c = true;
            if (motionEvent.getAction() == 0) {
                this.f3681x = getHeight() / this.f3673k;
                this.f3679v = motionEvent.getX();
                this.f3680w = motionEvent.getY();
            } else if (motionEvent.getAction() == 2) {
                this.f3681x = getHeight() / this.f3673k;
                this.f3679v = motionEvent.getX();
                this.f3680w = motionEvent.getY();
                if (motionEvent.getX() > getWidth() || motionEvent.getX() < 0.0f || motionEvent.getY() > getHeight() || motionEvent.getY() < 0.0f) {
                    this.f3700c = false;
                    this.f3679v = -1.0f;
                    this.f3680w = -1.0f;
                }
            } else if (motionEvent.getAction() == 1) {
                if (motionEvent.getX() > getWidth() || motionEvent.getX() < 0.0f || motionEvent.getY() > getHeight() || motionEvent.getY() < 0.0f) {
                    this.f3700c = false;
                    this.f3679v = -1.0f;
                    this.f3680w = -1.0f;
                } else {
                    this.f3681x += 1.0f;
                    if (!this.f3676q && (onClickListener = this.f3675p) != null) {
                        onClickListener.onClick(this);
                    }
                }
            } else if (motionEvent.getAction() == 3) {
                this.f3700c = false;
                this.f3679v = -1.0f;
                this.f3680w = -1.0f;
            }
        }
        return true;
    }

    protected abstract void setAttributes(AttributeSet attributeSet);

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f3677r = i11;
        if (isEnabled()) {
            this.f3699b = this.f3677r;
        }
        try {
            ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(c.shape_bacground)).setColor(this.f3677r);
            this.f3674o = Integer.valueOf(b());
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f3675p = onClickListener;
    }

    public void setRippleSpeed(float f11) {
        this.f3672i = f11;
    }

    public void setText(String str) {
        this.f3678s.setText(str);
    }

    public void setTextColor(int i11) {
        this.f3678s.setTextColor(i11);
    }
}
