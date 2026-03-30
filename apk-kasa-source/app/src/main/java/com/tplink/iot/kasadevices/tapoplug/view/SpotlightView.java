package com.tplink.iot.kasadevices.tapoplug.view;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.util.a0;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class SpotlightView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f44909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f44910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f44911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f44914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f44915g;

    public SpotlightView(@NonNull Context context) {
        super(context);
        this.f44912d = 0;
        this.f44913e = 0;
        this.f44914f = 0.0f;
        this.f44915g = 0.0f;
        g(context, null, 0);
    }

    private void b(boolean z11, float f11, Animator.AnimatorListener animatorListener) {
        int iC = c();
        ViewPropertyAnimator viewPropertyAnimatorScaleX = animate().scaleX(z11 ? iC : f11);
        if (z11) {
            f11 = iC;
        }
        ViewPropertyAnimator duration = viewPropertyAnimatorScaleX.scaleY(f11).setInterpolator(new LinearInterpolator()).setDuration(500L);
        if (animatorListener != null) {
            duration.setListener(animatorListener);
        }
        duration.start();
    }

    private int c() {
        if (a0.f(getContext()) == null) {
            return 6;
        }
        Math.sqrt(Math.pow(r0.heightPixels, 2.0d) + Math.pow(r0.widthPixels, 2.0d));
        return (int) (r0.heightPixels / this.f44911c);
    }

    private void d(Canvas canvas) {
        canvas.drawCircle(this.f44914f, this.f44915g, this.f44911c, this.f44910b);
    }

    private void e(Canvas canvas) {
        canvas.drawPaint(this.f44909a);
    }

    private void f(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u7.r.SpotlightView, i11, 0);
        try {
            try {
                this.f44911c = a0.a(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 50), getContext());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void g(Context context, @Nullable AttributeSet attributeSet, int i11) {
        setLayerType(1, null);
        if (attributeSet != null) {
            f(context, attributeSet, i11);
        }
        Paint paint = new Paint(1);
        this.f44909a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f44909a.setColor(ContextCompat.getColor(getContext(), R.color.spotlight_view_overlay));
        Paint paint2 = new Paint(1);
        this.f44910b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f44910b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f44910b.setColor(ContextCompat.getColor(getContext(), R.color.spotlight_view_cutout));
    }

    public void a(boolean z11) {
        b(z11, 1.0f, null);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        setMeasuredDimension(size, size2);
        this.f44912d = (size - getPaddingLeft()) - getPaddingRight();
        this.f44913e = (size2 - getPaddingTop()) - getPaddingBottom();
    }

    public void setCenXY(float f11, float f12) {
        this.f44914f = f11;
        this.f44915g = f12;
        postInvalidate();
    }

    public void setFullScreenLight(boolean z11) {
        setFullScreenLight(z11, 1.0f);
    }

    public void setFullScreenLight(boolean z11, float f11) {
        int iC = c();
        setScaleX(z11 ? iC : f11);
        if (z11) {
            f11 = iC;
        }
        setScaleY(f11);
    }

    public SpotlightView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f44912d = 0;
        this.f44913e = 0;
        this.f44914f = 0.0f;
        this.f44915g = 0.0f;
        g(context, attributeSet, 0);
    }

    public SpotlightView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f44912d = 0;
        this.f44913e = 0;
        this.f44914f = 0.0f;
        this.f44915g = 0.0f;
        g(context, attributeSet, i11);
    }
}
