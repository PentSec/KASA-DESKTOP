package com.tplink.hellotp.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.tplink.hellotp.util.a0;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class PulsingView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f22127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AnimatorSet f22131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22132f;

    public PulsingView(@NonNull Context context) {
        super(context);
        this.f22129c = 0;
        this.f22130d = 0;
        f(context, null, 0);
    }

    private void a(boolean z11, Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            this.f22131e.addListener(animatorListener);
        }
        if (z11) {
            this.f22131e.start();
        } else {
            this.f22131e.cancel();
        }
    }

    private int b() {
        if (a0.f(getContext()) == null) {
            return 5;
        }
        float f11 = this.f22128b;
        return (int) Math.ceil(Math.sqrt(Math.pow(f11, 2.0d) + Math.pow(r0.widthPixels, 2.0d)) / ((double) (2.0f * f11)));
    }

    private AnimatorSet c() {
        float fB = b();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", fB);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", fB);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, AppEnvironment.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        objectAnimatorOfFloat3.setRepeatMode(1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(this.f22132f);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        return animatorSet;
    }

    private void d(Canvas canvas) {
        canvas.drawCircle(this.f22129c / 2, this.f22130d / 2, this.f22128b, this.f22127a);
    }

    private void e(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.PulsingView, i11, 0);
        try {
            try {
                this.f22127a.setColor(typedArrayObtainStyledAttributes.getColor(r.PulsingView_pv_color, SupportMenu.CATEGORY_MASK));
                this.f22128b = a0.a(typedArrayObtainStyledAttributes.getDimension(r.PulsingView_pv_initial_size_radius, 55.0f), getContext());
                this.f22132f = typedArrayObtainStyledAttributes.getInt(r.PulsingView_pv_animator_duration, 1250);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void f(Context context, @Nullable AttributeSet attributeSet, int i11) {
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f22127a = paint;
        paint.setStyle(Paint.Style.FILL);
        if (attributeSet != null) {
            e(context, attributeSet, i11);
        }
        this.f22131e = c();
    }

    public void g(boolean z11) {
        h(z11, null);
    }

    public void h(boolean z11, Animator.AnimatorListener animatorListener) {
        a(z11, animatorListener);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        setMeasuredDimension(size, size2);
        this.f22129c = (size - getPaddingLeft()) - getPaddingRight();
        this.f22130d = (size2 - getPaddingTop()) - getPaddingBottom();
    }

    public PulsingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22129c = 0;
        this.f22130d = 0;
        f(context, attributeSet, 0);
    }

    public PulsingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22129c = 0;
        this.f22130d = 0;
        f(context, attributeSet, i11);
    }
}
