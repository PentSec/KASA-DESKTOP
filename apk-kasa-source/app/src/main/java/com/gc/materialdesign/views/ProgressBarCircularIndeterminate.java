package com.gc.materialdesign.views;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import m1.a;

/* JADX INFO: loaded from: classes.dex */
public class ProgressBarCircularIndeterminate extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f3714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f3715g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f3716i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f3717k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f3718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f3719p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f3720q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f3721r;

    public ProgressBarCircularIndeterminate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3713e = Color.parseColor("#1E88E5");
        this.f3714f = 0.0f;
        this.f3715g = 0.0f;
        this.f3716i = 0;
        this.f3717k = false;
        this.f3718o = 1;
        this.f3719p = 0;
        this.f3720q = 0.0f;
        this.f3721r = 0;
        setAttributes(attributeSet);
    }

    private void a(Canvas canvas) {
        if (this.f3714f < getWidth() / 2) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(c());
            this.f3714f = this.f3714f >= ((float) (getWidth() / 2)) ? getWidth() / 2.0f : 1.0f + this.f3714f;
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f3714f, paint);
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(c());
        canvas2.drawCircle(getWidth() / 2, getHeight() / 2, getHeight() / 2, paint2);
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(getResources().getColor(R.color.transparent));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        if (this.f3716i >= 50) {
            this.f3715g = this.f3715g >= ((float) (getWidth() / 2)) ? getWidth() / 2.0f : 1.0f + this.f3715g;
        } else {
            this.f3715g = this.f3715g >= ((float) ((getWidth() / 2) - a.a(4.0f, getResources()))) ? (getWidth() / 2.0f) - a.a(4.0f, getResources()) : 1.0f + this.f3715g;
        }
        canvas2.drawCircle(getWidth() / 2, getHeight() / 2, this.f3715g, paint3);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, new Paint());
        if (this.f3715g >= (getWidth() / 2) - a.a(4.0f, getResources())) {
            this.f3716i++;
        }
        if (this.f3715g >= getWidth() / 2) {
            this.f3717k = true;
        }
    }

    private void b(Canvas canvas) {
        int i11 = this.f3719p;
        int i12 = this.f3721r;
        if (i11 == i12) {
            this.f3718o += 6;
        }
        int i13 = this.f3718o;
        if (i13 >= 290 || i11 > i12) {
            this.f3719p = i11 + 6;
            this.f3718o = i13 - 6;
        }
        int i14 = this.f3719p;
        if (i14 > i12 + 290) {
            this.f3721r = i14;
            this.f3719p = i14;
            this.f3718o = 1;
        }
        float f11 = this.f3720q + 4.0f;
        this.f3720q = f11;
        canvas.rotate(f11, getWidth() / 2, getHeight() / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f3713e);
        canvas2.drawArc(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f3719p, this.f3718o, true, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R.color.transparent));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas2.drawCircle(getWidth() / 2, getHeight() / 2, (getWidth() / 2) - a.a(4.0f, getResources()), paint2);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, new Paint());
    }

    protected int c() {
        int i11 = this.f3713e;
        return Color.argb(128, (i11 >> 16) & 255, (i11 >> 8) & 255, (i11 >> 0) & 255);
    }

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3717k) {
            a(canvas);
        }
        if (this.f3716i > 0) {
            b(canvas);
        }
        invalidate();
    }

    protected void setAttributes(AttributeSet attributeSet) {
        setMinimumHeight(a.a(32.0f, getResources()));
        setMinimumWidth(a.a(32.0f, getResources()));
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue));
        } else {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
            if (attributeIntValue != -1) {
                setBackgroundColor(attributeIntValue);
            } else {
                setBackgroundColor(Color.parseColor("#1E88E5"));
            }
        }
        setMinimumHeight(a.a(3.0f, getResources()));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        super.setBackgroundColor(getResources().getColor(R.color.transparent));
        if (isEnabled()) {
            this.f3699b = this.f3713e;
        }
        this.f3713e = i11;
    }
}
