package com.tplink.iot.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.tplink.libbaseui.base.core.m;

/* JADX INFO: loaded from: classes6.dex */
public class RippleCardView extends CardView {
    private int A;
    private int B;
    private final Drawable H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ObjectAnimator f62726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f62727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f62728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f62729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f62730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f62731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f62732g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f62733i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuffXfermode f62734k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f62735o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private RectF f62736p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62737q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62738r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f62739s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f62740v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f62741w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f62742x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f62743y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f62744z;

    public RippleCardView(@NonNull Context context) {
        this(context, null);
    }

    private void b(Canvas canvas) {
        this.f62736p.set(0.0f, 0.0f, this.f62741w, this.f62742x);
        this.f62735o.setColor(-1);
        canvas.drawRoundRect(this.f62736p, 20.0f, 20.0f, this.f62735o);
        int iSaveLayer = canvas.saveLayer(this.f62736p, this.f62735o, 31);
        canvas.drawRoundRect(this.f62736p, 20.0f, 20.0f, this.f62735o);
        this.f62735o.setXfermode(this.f62734k);
        this.f62735o.setColor(this.f62737q);
        canvas.drawCircle(this.f62731f, this.f62733i, this.f62730e, this.f62735o);
        this.f62735o.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    private void c(View view) {
        this.A = view.getLeft();
        this.B = view.getTop();
        for (ViewGroup viewGroup = (ViewGroup) view.getParent(); viewGroup != null && viewGroup != this; viewGroup = (ViewGroup) viewGroup.getParent()) {
            this.A += viewGroup.getLeft();
            this.B += viewGroup.getTop();
        }
    }

    private void d() {
        this.f62734k = new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
        Paint paint = new Paint(1);
        this.f62735o = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f62736p = new RectF();
        int color = Color.parseColor(m.i() ? "#00ccb4" : "#FF1BCBFF");
        this.f62738r = Color.red(color);
        this.f62739s = Color.green(color);
        this.f62740v = Color.blue(color);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "animValue", 0.0f, 1.0f);
        this.f62726a = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f62726a.addListener(new a());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f62727b) {
            b(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public void e(boolean z11) {
        this.f62728c = z11;
        if (this.f62727b) {
            this.f62726a.cancel();
        }
        this.f62726a.setDuration(500L);
        this.f62726a.start();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        View viewFindViewById;
        super.onLayout(z11, i11, i12, i13, i14);
        this.f62741w = getWidth();
        int height = getHeight();
        this.f62742x = height;
        this.f62736p.set(0.0f, 0.0f, this.f62741w, height);
        int i15 = this.f62741w;
        int i16 = this.f62742x;
        this.f62729d = (float) Math.sqrt((i15 * i15) + (i16 * i16));
        int i17 = this.f62744z;
        if (i17 != 0 && (viewFindViewById = findViewById(i17)) != null) {
            c(viewFindViewById);
            int i18 = this.A;
            if (i18 != 0 && this.B != 0) {
                this.f62731f = (float) (((double) i18) + (((double) viewFindViewById.getMeasuredWidth()) / 2.0d));
                this.f62732g = (float) (((double) this.B) + (((double) viewFindViewById.getMeasuredHeight()) / 2.0d));
            }
        }
        this.f62743y = (float) ((((double) this.f62742x) / 2.0d) - ((double) this.f62732g));
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @Keep
    public void setAnimValue(float f11) {
        float f12 = this.f62729d;
        boolean z11 = this.f62728c;
        this.f62730e = f12 * (z11 ? f11 : 1.0f - f11);
        this.f62737q = Color.argb((int) ((z11 ? f11 : 1.0f - f11) * 255.0f), this.f62738r, this.f62739s, this.f62740v);
        this.f62733i = this.f62732g + (this.f62728c ? f11 * this.f62743y : 0.0f);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@ColorInt int i11) {
        Drawable background = getBackground();
        Drawable drawable = this.H;
        if (background != drawable) {
            setBackground(drawable);
        }
        super.setCardBackgroundColor(i11);
    }

    public RippleCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RippleCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.H = getBackground();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, oo.b.RippleCardView, i11, 0);
        this.f62744z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        d();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        Drawable background = getBackground();
        Drawable drawable = this.H;
        if (background != drawable) {
            setBackground(drawable);
        }
        super.setCardBackgroundColor(colorStateList);
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            RippleCardView.this.f62727b = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RippleCardView.this.f62727b = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            RippleCardView.this.f62727b = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
