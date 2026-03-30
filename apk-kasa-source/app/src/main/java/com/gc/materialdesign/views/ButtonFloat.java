package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import l1.b;
import r6.g;

/* JADX INFO: loaded from: classes.dex */
public class ButtonFloat extends Button {
    ImageView A;
    Drawable B;
    public boolean H;
    float I;
    float L;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f3683y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f3684z;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f3685a;

        a(boolean z11) {
            this.f3685a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            ButtonFloat buttonFloat = ButtonFloat.this;
            buttonFloat.I = t6.a.b(buttonFloat) - m1.a.a(24.0f, ButtonFloat.this.getResources());
            ButtonFloat buttonFloat2 = ButtonFloat.this;
            buttonFloat2.L = t6.a.b(buttonFloat2) + (ButtonFloat.this.getHeight() * 3);
            if (this.f3685a) {
                ButtonFloat buttonFloat3 = ButtonFloat.this;
                t6.a.d(buttonFloat3, buttonFloat3.L);
                ButtonFloat.this.e();
            }
        }
    }

    public ButtonFloat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3683y = 24;
        this.f3684z = 28;
        this.H = false;
        setBackgroundResource(b.background_button_float);
        setBackgroundColor(this.f3677r);
        this.f3684z = 28;
        c();
        ImageView imageView = new ImageView(context);
        this.A = imageView;
        imageView.setAdjustViewBounds(true);
        this.A.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawable = this.B;
        if (drawable != null) {
            this.A.setImageDrawable(drawable);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m1.a.a(this.f3683y, getResources()), m1.a.a(this.f3683y, getResources()));
        layoutParams.addRule(13, -1);
        this.A.setLayoutParams(layoutParams);
        addView(this.A);
    }

    @Override // com.gc.materialdesign.views.Button
    protected void c() {
        this.f3672i = m1.a.a(2.0f, getResources());
        this.f3673k = m1.a.a(5.0f, getResources());
        setMinimumWidth(m1.a.a(this.f3684z * 2, getResources()));
        setMinimumHeight(m1.a.a(this.f3684z * 2, getResources()));
        this.f3671g = b.background_button_float;
    }

    public Bitmap d(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public void e() {
        g gVarT = g.T(this, "y", this.I);
        gVarT.K(new BounceInterpolator());
        gVarT.H(1500L);
        gVarT.O();
        this.H = true;
    }

    public Drawable getDrawableIcon() {
        return this.B;
    }

    public ImageView getIcon() {
        return this.A;
    }

    @Override // com.gc.materialdesign.views.Button
    public TextView getTextView() {
        return null;
    }

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3679v != -1.0f) {
            canvas.drawBitmap(d(a()), new Rect(0, 0, getWidth(), getHeight()), new Rect(m1.a.a(1.0f, getResources()), m1.a.a(2.0f, getResources()), getWidth() - m1.a.a(1.0f, getResources()), getHeight() - m1.a.a(2.0f, getResources())), (Paint) null);
            invalidate();
        }
    }

    @Override // com.gc.materialdesign.views.Button
    protected void setAttributes(AttributeSet attributeSet) {
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue));
        } else {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
            this.f3671g = attributeIntValue;
            if (attributeIntValue != -1) {
                setBackgroundColor(attributeIntValue);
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
        int attributeResourceValue3 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res-auto", "iconDrawable", -1);
        if (attributeResourceValue3 != -1) {
            this.B = getResources().getDrawable(attributeResourceValue3);
        }
        post(new a(attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "animate", false)));
    }

    public void setDrawableIcon(Drawable drawable) {
        this.B = drawable;
        try {
            this.A.setBackground(drawable);
        } catch (NoSuchMethodError unused) {
            this.A.setBackgroundDrawable(drawable);
        }
    }

    public void setIcon(ImageView imageView) {
        this.A = imageView;
    }

    public void setRippleColor(int i11) {
        this.f3674o = Integer.valueOf(i11);
    }
}
