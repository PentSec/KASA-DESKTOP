package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes6.dex */
public class TPRoundImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f68527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Matrix f68529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BitmapShader f68530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68531g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RectF f68532i;

    public TPRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68529e = new Matrix();
        Paint paint = new Paint();
        this.f68527c = paint;
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.RoundImageView);
        this.f68526b = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.RoundImageView_borderRadius, (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics()));
        this.f68525a = typedArrayObtainStyledAttributes.getInt(n.RoundImageView_type, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private Bitmap b(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private void c() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        Bitmap bitmapB = b(drawable);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f68530f = new BitmapShader(bitmapB, tileMode, tileMode);
        int i11 = this.f68525a;
        float fMax = 1.0f;
        if (i11 == 0) {
            fMax = (this.f68531g * 1.0f) / Math.min(bitmapB.getWidth(), bitmapB.getHeight());
        } else if (i11 == 1 && (bitmapB.getWidth() != getWidth() || bitmapB.getHeight() != getHeight())) {
            fMax = Math.max((getWidth() * 1.0f) / bitmapB.getWidth(), (getHeight() * 1.0f) / bitmapB.getHeight());
        }
        this.f68529e.setScale(fMax, fMax);
        this.f68530f.setLocalMatrix(this.f68529e);
        this.f68527c.setShader(this.f68530f);
    }

    public int a(int i11) {
        return (int) TypedValue.applyDimension(1, i11, getResources().getDisplayMetrics());
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getDrawable() == null) {
            return;
        }
        c();
        if (this.f68525a != 1) {
            int i11 = this.f68528d;
            canvas.drawCircle(i11, i11, i11, this.f68527c);
        } else {
            RectF rectF = this.f68532i;
            int i12 = this.f68526b;
            canvas.drawRoundRect(rectF, i12, i12, this.f68527c);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f68525a == 0) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.f68531g = iMin;
            this.f68528d = iMin / 2;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("state_instance"));
        this.f68525a = bundle.getInt("state_type");
        this.f68526b = bundle.getInt("state_border_radius");
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state_instance", super.onSaveInstanceState());
        bundle.putInt("state_type", this.f68525a);
        bundle.putInt("state_border_radius", this.f68526b);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (this.f68525a == 1) {
            this.f68532i = new RectF(0.0f, 0.0f, i11, i12);
        }
    }

    public void setBorderRadius(int i11) {
        int iA = a(i11);
        if (this.f68526b != iA) {
            this.f68526b = iA;
            invalidate();
        }
    }

    public void setType(int i11) {
        if (this.f68525a != i11) {
            this.f68525a = i11;
            if (i11 != 1 && i11 != 0) {
                this.f68525a = 0;
            }
            requestLayout();
        }
    }

    public TPRoundImageView(Context context) {
        this(context, null);
    }
}
