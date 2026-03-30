package com.tplink.libtpcontrols;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
public class ShSwitchView extends View {
    private float A;
    private float B;
    private boolean H;
    private boolean I;
    private boolean L;
    private RectF M;
    private boolean M1;
    private float P;
    private float Q;
    private boolean V1;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ObjectAnimator f68132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Property<ShSwitchView, Float> f68133b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f68134b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f68135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Property<ShSwitchView, Float> f68136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ObjectAnimator f68137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Property<ShSwitchView, Float> f68138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GestureDetector f68139g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private GestureDetector.SimpleOnGestureListener f68140i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f68141i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68142k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f68144p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f68145p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Paint f68146p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f68148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f68149s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f68150v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private RectF f68151v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f68152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RectF f68153x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Path f68154x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f68155y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private RectF f68156y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f68157z;

    class a extends Property<ShSwitchView, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ShSwitchView shSwitchView) {
            return Float.valueOf(shSwitchView.getInnerContentRate());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ShSwitchView shSwitchView, Float f11) {
            shSwitchView.setInnerContentRate(f11.floatValue());
        }
    }

    class b extends Property<ShSwitchView, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ShSwitchView shSwitchView) {
            return Float.valueOf(shSwitchView.getKnobExpandRate());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ShSwitchView shSwitchView, Float f11) {
            shSwitchView.setKnobExpandRate(f11.floatValue());
        }
    }

    class c extends Property<ShSwitchView, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ShSwitchView shSwitchView) {
            return Float.valueOf(shSwitchView.getKnobMoveRate());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ShSwitchView shSwitchView, Float f11) {
            shSwitchView.setKnobMoveRate(f11.floatValue());
        }
    }

    public interface e {
    }

    public ShSwitchView(Context context) {
        this(context, null);
    }

    private int a(float f11, int i11, int i12) {
        return ((((i11 >> 16) & 255) + ((int) ((((i12 >> 16) & 255) - r0) * f11))) << 16) | ViewCompat.MEASURED_STATE_MASK | ((((i11 >> 8) & 255) + ((int) ((((i12 >> 8) & 255) - r1) * f11))) << 8) | ((i11 & 255) + ((int) (((i12 & 255) - r6) * f11)));
    }

    static /* synthetic */ e o(ShSwitchView shSwitchView) {
        shSwitchView.getClass();
        return null;
    }

    private void p(float f11, float f12, float f13, float f14, float f15, Canvas canvas, Paint paint) {
        RectF rectF = this.f68156y1;
        rectF.left = f11;
        rectF.top = f12;
        rectF.right = f13;
        rectF.bottom = f14;
        canvas.drawRoundRect(rectF, f15, f15, paint);
    }

    float getInnerContentRate() {
        return this.P;
    }

    float getKnobExpandRate() {
        return this.A;
    }

    float getKnobMoveRate() {
        return this.B;
    }

    public e getOnSwitchStateChangeListener() {
        return null;
    }

    public int getTintColor() {
        return this.f68145p0;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V1 = true;
        if (this.M1) {
            boolean z11 = this.I;
            this.H = z11;
            if (z11) {
                this.f68137e.setFloatValues(this.B, 1.0f);
                this.f68137e.start();
                this.f68132a.setFloatValues(this.P, 0.0f);
            } else {
                this.f68137e.setFloatValues(this.B, 0.0f);
                this.f68137e.start();
                this.f68132a.setFloatValues(this.P, 1.0f);
            }
            this.f68132a.start();
            this.f68135c.setFloatValues(this.A, 0.0f);
            this.f68135c.start();
            this.M1 = false;
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V1 = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f11 = this.Q / 2.0f;
        float f12 = this.P;
        float f13 = f11 * f12;
        float f14 = (this.W / 2.0f) * f12;
        RectF rectF = this.M;
        int i11 = this.f68144p;
        rectF.left = i11 - f13;
        int i12 = this.f68147q;
        rectF.top = i12 - f14;
        rectF.right = i11 + f13;
        rectF.bottom = i12 + f14;
        float f15 = this.f68157z;
        float f16 = f15 + ((this.f68155y - f15) * this.A);
        RectF rectF2 = this.f68153x;
        if (rectF2.left + (rectF2.width() / 2.0f) > ((float) this.f68144p)) {
            RectF rectF3 = this.f68153x;
            rectF3.left = rectF3.right - f16;
        } else {
            RectF rectF4 = this.f68153x;
            rectF4.right = rectF4.left + f16;
        }
        float fWidth = this.f68153x.width();
        float f17 = this.B;
        float f18 = ((this.f68142k - fWidth) - ((this.f68149s + this.f68150v) * 2)) * f17;
        int iA = a(f17, -3355444, this.f68145p0);
        this.f68141i1 = iA;
        RectF rectF5 = this.f68153x;
        float f19 = this.f68149s + this.f68150v + f18;
        rectF5.left = f19;
        rectF5.right = f19 + fWidth;
        this.f68146p1.setColor(iA);
        this.f68146p1.setStyle(Paint.Style.FILL);
        int i13 = this.f68149s;
        p(i13, i13, this.f68142k - i13, this.f68143o - i13, this.f68148r, canvas, this.f68146p1);
        this.f68146p1.setColor(-1052689);
        RectF rectF6 = this.M;
        canvas.drawRoundRect(rectF6, rectF6.height() / 2.0f, this.M.height() / 2.0f, this.f68146p1);
        RectF rectF7 = this.f68153x;
        float f21 = this.f68148r;
        int i14 = this.f68150v;
        canvas.drawRoundRect(rectF7, f21 - i14, f21 - i14, this.f68146p1);
        this.f68146p1.setColor(-3355444);
        this.f68146p1.setStyle(Paint.Style.STROKE);
        this.f68146p1.setStrokeWidth(1.0f);
        RectF rectF8 = this.f68153x;
        float f22 = this.f68148r;
        int i15 = this.f68150v;
        canvas.drawRoundRect(rectF8, f22 - i15, f22 - i15, this.f68146p1);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f68142k = View.MeasureSpec.getSize(i11);
        int size = View.MeasureSpec.getSize(i12);
        this.f68143o = size;
        int i13 = this.f68142k;
        if (size / i13 < 0.33333f) {
            this.f68143o = (int) (i13 * 0.33333f);
            super.setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(i13, View.MeasureSpec.getMode(i11)), View.MeasureSpec.makeMeasureSpec(this.f68143o, View.MeasureSpec.getMode(i12)));
        }
        this.f68144p = this.f68142k / 2;
        this.f68147q = this.f68143o / 2;
        int i14 = this.f68149s;
        this.f68148r = r0 - i14;
        RectF rectF = this.M;
        int i15 = this.f68150v;
        rectF.left = i15 + i14;
        rectF.top = i15 + i14;
        rectF.right = (r5 - i15) - i14;
        rectF.bottom = (r6 - i15) - i14;
        this.Q = rectF.width();
        this.W = this.M.height();
        RectF rectF2 = this.f68153x;
        int i16 = this.f68150v;
        int i17 = this.f68149s;
        rectF2.left = i16 + i17;
        rectF2.top = i16 + i17;
        int i18 = this.f68143o;
        rectF2.right = (i18 - i16) - i17;
        rectF2.bottom = (i18 - i16) - i17;
        this.f68157z = rectF2.height();
        float f11 = this.f68142k * 0.7f;
        this.f68155y = f11;
        if (f11 > this.f68153x.width() * 1.25f) {
            this.f68155y = this.f68153x.width() * 1.25f;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            if (!this.H) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.f68133b, this.P, 1.0f);
                this.f68132a = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(300L);
                this.f68132a.setInterpolator(new DecelerateInterpolator());
                this.f68132a.start();
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, this.f68136d, this.A, 0.0f);
            this.f68135c = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(300L);
            this.f68135c.setInterpolator(new DecelerateInterpolator());
            this.f68135c.start();
            this.I = this.H;
        }
        return this.f68139g.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        if (z11) {
            this.f68145p0 = this.f68134b1;
        } else {
            this.f68145p0 = a(0.5f, this.f68134b1, -1);
        }
    }

    void setInnerContentRate(float f11) {
        this.P = f11;
        invalidate();
    }

    void setKnobExpandRate(float f11) {
        this.A = f11;
        invalidate();
    }

    void setKnobMoveRate(float f11) {
        this.B = f11;
        invalidate();
    }

    public void setOn(boolean z11) {
        setOn(z11, false);
    }

    public void setTintColor(int i11) {
        this.f68145p0 = i11;
        this.f68134b1 = i11;
    }

    public ShSwitchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setOn(boolean z11, boolean z12) {
        if (this.I == z11) {
            return;
        }
        if (!this.V1 && z12) {
            this.M1 = true;
            this.I = z11;
            return;
        }
        this.I = z11;
        this.H = z11;
        if (!z12) {
            if (z11) {
                setKnobMoveRate(1.0f);
                setInnerContentRate(0.0f);
            } else {
                setKnobMoveRate(0.0f);
                setInnerContentRate(1.0f);
            }
            setKnobExpandRate(0.0f);
            return;
        }
        if (z11) {
            this.f68137e.setFloatValues(this.B, 1.0f);
            this.f68137e.start();
            this.f68132a.setFloatValues(this.P, 0.0f);
        } else {
            this.f68137e.setFloatValues(this.B, 0.0f);
            this.f68137e.start();
            this.f68132a.setFloatValues(this.P, 1.0f);
        }
        this.f68132a.start();
        this.f68135c.setFloatValues(this.A, 0.0f);
        this.f68135c.start();
    }

    public ShSwitchView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68133b = new a(Float.class, "innerBound");
        this.f68136d = new b(Float.class, "knobExpand");
        this.f68138f = new c(Float.class, "knobMove");
        this.f68140i = new d();
        this.P = 1.0f;
        this.f68141i1 = -3355444;
        this.M1 = false;
        this.V1 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.ShSwitchView);
        int color = typedArrayObtainStyledAttributes.getColor(n.ShSwitchView_tintColor, -6493879);
        this.f68145p0 = color;
        this.f68134b1 = color;
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1.5f, context.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics());
        this.f68150v = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.ShSwitchView_outerStrokeWidth, iApplyDimension);
        this.f68149s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(n.ShSwitchView_shadowSpace, iApplyDimension2);
        typedArrayObtainStyledAttributes.recycle();
        this.f68153x = new RectF();
        this.M = new RectF();
        this.f68151v1 = new RectF();
        this.f68156y1 = new RectF();
        this.f68146p1 = new Paint(1);
        this.f68154x1 = new Path();
        GestureDetector gestureDetector = new GestureDetector(context, this.f68140i);
        this.f68139g = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        setLayerType(1, null);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.f68133b, this.P, 1.0f);
        this.f68132a = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(300L);
        this.f68132a.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, this.f68136d, this.A, 1.0f);
        this.f68135c = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setDuration(300L);
        this.f68135c.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, this.f68138f, this.B, 1.0f);
        this.f68137e = objectAnimatorOfFloat3;
        objectAnimatorOfFloat3.setDuration(300L);
        this.f68137e.setInterpolator(new DecelerateInterpolator());
        this.f68152w = context.getResources().getDrawable(h.shadow);
    }

    class d extends GestureDetector.SimpleOnGestureListener {
        d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (!ShSwitchView.this.isEnabled()) {
                return false;
            }
            ShSwitchView shSwitchView = ShSwitchView.this;
            shSwitchView.L = shSwitchView.I;
            ShSwitchView.this.f68132a.setFloatValues(ShSwitchView.this.P, 0.0f);
            ShSwitchView.this.f68132a.start();
            ShSwitchView.this.f68135c.setFloatValues(ShSwitchView.this.A, 1.0f);
            ShSwitchView.this.f68135c.start();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (motionEvent2.getX() > ShSwitchView.this.f68144p) {
                if (!ShSwitchView.this.H) {
                    ShSwitchView.this.H = true;
                    ShSwitchView.this.f68137e.setFloatValues(ShSwitchView.this.B, 1.0f);
                    ShSwitchView.this.f68137e.start();
                    ShSwitchView.this.f68132a.setFloatValues(ShSwitchView.this.P, 0.0f);
                    ShSwitchView.this.f68132a.start();
                }
            } else if (ShSwitchView.this.H) {
                ShSwitchView.this.H = false;
                ShSwitchView.this.f68137e.setFloatValues(ShSwitchView.this.B, 0.0f);
                ShSwitchView.this.f68137e.start();
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            ShSwitchView shSwitchView = ShSwitchView.this;
            shSwitchView.I = shSwitchView.H;
            if (ShSwitchView.this.L == ShSwitchView.this.I) {
                ShSwitchView.this.I = !r8.I;
                ShSwitchView.this.H = !r8.H;
            }
            if (ShSwitchView.this.H) {
                ShSwitchView.this.f68137e.setFloatValues(ShSwitchView.this.B, 1.0f);
                ShSwitchView.this.f68137e.start();
                ShSwitchView.this.f68132a.setFloatValues(ShSwitchView.this.P, 0.0f);
            } else {
                ShSwitchView.this.f68137e.setFloatValues(ShSwitchView.this.B, 0.0f);
                ShSwitchView.this.f68137e.start();
                ShSwitchView.this.f68132a.setFloatValues(ShSwitchView.this.P, 1.0f);
            }
            ShSwitchView.this.f68132a.start();
            ShSwitchView.this.f68135c.setFloatValues(ShSwitchView.this.A, 0.0f);
            ShSwitchView.this.f68135c.start();
            ShSwitchView.o(ShSwitchView.this);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }
    }

    public void setOnSwitchStateChangeListener(e eVar) {
    }
}
