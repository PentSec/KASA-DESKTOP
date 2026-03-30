package com.tplink.hellotp.ui;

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
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class SpotlightView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f22169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f22170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f22171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22173e;

    public SpotlightView(@NonNull Context context) {
        super(context);
        this.f22172d = 0;
        this.f22173e = 0;
        h(context, null, 0);
    }

    private void c(boolean z11, float f11, Animator.AnimatorListener animatorListener) {
        int iD = d();
        ViewPropertyAnimator viewPropertyAnimatorScaleX = animate().scaleX(z11 ? iD : f11);
        if (z11) {
            f11 = iD;
        }
        ViewPropertyAnimator duration = viewPropertyAnimatorScaleX.scaleY(f11).setInterpolator(new LinearInterpolator()).setDuration(300L);
        if (animatorListener != null) {
            duration.setListener(animatorListener);
        }
        duration.start();
    }

    private int d() {
        if (a0.f(getContext()) == null) {
            return 6;
        }
        return (int) Math.ceil((Math.sqrt(Math.pow(r0.heightPixels, 2.0d) + Math.pow(r0.widthPixels, 2.0d)) / ((double) (this.f22171c * 2.0f))) * 1.2d);
    }

    private void e(Canvas canvas) {
        canvas.drawCircle(this.f22172d / 2, this.f22173e / 2, this.f22171c, this.f22170b);
    }

    private void f(Canvas canvas) {
        canvas.drawPaint(this.f22169a);
    }

    private void g(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.SpotlightView, i11, 0);
        try {
            try {
                this.f22171c = a0.a(typedArrayObtainStyledAttributes.getDimensionPixelSize(r.SpotlightView_splv_cutout_radius, 55), getContext());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void h(Context context, @Nullable AttributeSet attributeSet, int i11) {
        setLayerType(1, null);
        if (attributeSet != null) {
            g(context, attributeSet, i11);
        }
        Paint paint = new Paint(1);
        this.f22169a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f22169a.setColor(ContextCompat.getColor(getContext(), u7.f.spotlight_view_overlay));
        Paint paint2 = new Paint(1);
        this.f22170b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f22170b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f22170b.setColor(ContextCompat.getColor(getContext(), u7.f.spotlight_view_cutout));
    }

    public void a(boolean z11) {
        c(z11, 1.0f, null);
    }

    public void b(boolean z11, float f11) {
        c(z11, f11, null);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        f(canvas);
        e(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        setMeasuredDimension(size, size2);
        this.f22172d = (size - getPaddingLeft()) - getPaddingRight();
        this.f22173e = (size2 - getPaddingTop()) - getPaddingBottom();
    }

    public void setFullScreenLight(boolean z11) {
        setFullScreenLight(z11, 1.0f);
    }

    public void setFullScreenLight(boolean z11, float f11) {
        int iD = d();
        setScaleX(z11 ? iD : f11);
        if (z11) {
            f11 = iD;
        }
        setScaleY(f11);
    }

    public SpotlightView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22172d = 0;
        this.f22173e = 0;
        h(context, attributeSet, 0);
    }

    public SpotlightView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22172d = 0;
        this.f22173e = 0;
        h(context, attributeSet, i11);
    }
}
