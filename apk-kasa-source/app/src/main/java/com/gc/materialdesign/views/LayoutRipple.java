package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class LayoutRipple extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f3703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f3704g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View.OnClickListener f3705i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f3706k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Integer f3707o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Float f3708p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Float f3709q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    float f3710r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f3711s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    float f3712v;

    public LayoutRipple(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3703f = 10.0f;
        this.f3704g = 3;
        this.f3706k = Color.parseColor("#FFFFFF");
        this.f3710r = -1.0f;
        this.f3711s = -1.0f;
        this.f3712v = -1.0f;
        setAttributes(attributeSet);
    }

    public Bitmap a() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        if (this.f3707o == null) {
            this.f3707o = Integer.valueOf(b());
        }
        paint.setColor(this.f3707o.intValue());
        Float f11 = this.f3708p;
        this.f3710r = f11 == null ? this.f3710r : f11.floatValue();
        Float f12 = this.f3709q;
        float fFloatValue = f12 == null ? this.f3711s : f12.floatValue();
        this.f3711s = fFloatValue;
        canvas.drawCircle(this.f3710r, fFloatValue, this.f3712v, paint);
        if (this.f3712v > getHeight() / this.f3704g) {
            this.f3712v += this.f3703f;
        }
        if (this.f3712v >= getWidth()) {
            this.f3710r = -1.0f;
            this.f3711s = -1.0f;
            this.f3712v = getHeight() / this.f3704g;
            View.OnClickListener onClickListener = this.f3705i;
            if (onClickListener != null) {
                onClickListener.onClick(this);
            }
        }
        return bitmapCreateBitmap;
    }

    protected int b() {
        int i11 = this.f3706k;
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

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3710r != -1.0f) {
            canvas.drawBitmap(a(), new Rect(0, 0, getWidth(), getHeight()), new Rect(0, 0, getWidth(), getHeight()), (Paint) null);
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z11, int i11, Rect rect) {
        if (z11) {
            return;
        }
        this.f3710r = -1.0f;
        this.f3711s = -1.0f;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        invalidate();
        if (isEnabled()) {
            this.f3700c = true;
            if (motionEvent.getAction() == 0) {
                this.f3712v = getHeight() / this.f3704g;
                this.f3710r = motionEvent.getX();
                this.f3711s = motionEvent.getY();
            } else if (motionEvent.getAction() == 2) {
                this.f3712v = getHeight() / this.f3704g;
                this.f3710r = motionEvent.getX();
                this.f3711s = motionEvent.getY();
                if (motionEvent.getX() > getWidth() || motionEvent.getX() < 0.0f || motionEvent.getY() > getHeight() || motionEvent.getY() < 0.0f) {
                    this.f3700c = false;
                    this.f3710r = -1.0f;
                    this.f3711s = -1.0f;
                }
            } else if (motionEvent.getAction() == 1) {
                if (motionEvent.getX() > getWidth() || motionEvent.getX() < 0.0f || motionEvent.getY() > getHeight() || motionEvent.getY() < 0.0f) {
                    this.f3700c = false;
                    this.f3710r = -1.0f;
                    this.f3711s = -1.0f;
                } else {
                    this.f3712v += 1.0f;
                }
            }
            if (motionEvent.getAction() == 3) {
                this.f3700c = false;
                this.f3710r = -1.0f;
                this.f3711s = -1.0f;
            }
        }
        return true;
    }

    protected void setAttributes(AttributeSet attributeSet) {
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue));
        } else {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
            this.f3702e = attributeIntValue;
            if (attributeIntValue != -1) {
                setBackgroundColor(attributeIntValue);
            } else {
                setBackgroundColor(this.f3706k);
            }
        }
        int attributeResourceValue2 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res-auto", "rippleColor", -1);
        if (attributeResourceValue2 != -1) {
            setRippleColor(getResources().getColor(attributeResourceValue2));
        } else {
            int attributeIntValue2 = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "rippleColor", -1);
            if (attributeIntValue2 != -1) {
                setRippleColor(attributeIntValue2);
            } else {
                setRippleColor(b());
            }
        }
        this.f3703f = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/res-auto", "rippleSpeed", 20.0f);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f3706k = i11;
        if (isEnabled()) {
            this.f3699b = this.f3706k;
        }
        super.setBackgroundColor(i11);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f3705i = onClickListener;
    }

    public void setRippleColor(int i11) {
        this.f3707o = Integer.valueOf(i11);
    }

    public void setRippleSpeed(int i11) {
        this.f3703f = i11;
    }

    public void setxRippleOrigin(Float f11) {
        this.f3708p = f11;
    }

    public void setyRippleOrigin(Float f11) {
        this.f3709q = f11;
    }
}
