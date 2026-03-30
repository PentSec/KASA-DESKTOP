package com.tplink.libtpcontrols.wheelpicker.core;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpcontrols.d;
import com.tplink.libtpcontrols.g;
import com.tplink.libtpcontrols.n;
import java.util.Arrays;
import java.util.List;
import m60.b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractWheelPicker extends View {
    protected int A;
    protected int B;
    protected int H;
    protected int I;
    protected int L;
    protected int M;
    protected boolean M1;
    protected int P;
    protected int Q;
    protected Context V1;
    protected int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected VelocityTracker f69428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b f69429b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected int f69430b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected TextPaint f69431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f69432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Rect f69433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Rect f69434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Handler f69435g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected a f69436i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected int f69437i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected m60.a f69438k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected List<String> f69439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f69440p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected int f69441p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    protected int f69442p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f69443q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f69444r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f69445s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int f69446v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    protected int f69447v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f69448w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f69449x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    protected boolean f69450x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f69451y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    protected boolean f69452y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f69453z;

    public interface a {
        void a(float f11, float f12);

        void b(int i11);

        void c(int i11, String str);
    }

    public AbstractWheelPicker(Context context) {
        super(context);
        this.f69443q = 0;
        this.V1 = context;
        f(null);
    }

    private void f(AttributeSet attributeSet) {
        i(attributeSet);
        g();
        a();
        b();
    }

    private int h(int i11, int i12, int i13) {
        return i11 == 1073741824 ? i12 : i11 == Integer.MIN_VALUE ? Math.min(i13, i12) : i13;
    }

    protected void a() {
        this.f69440p = "";
    }

    protected void b() {
        this.f69442p1 = 0;
        this.f69447v1 = 0;
        this.B = 0;
        this.H = 0;
        if (this.f69452y1) {
            String str = this.f69439o.get(0);
            this.f69431c.getTextBounds(str, 0, str.length(), this.f69433e);
            this.B = Math.max(this.B, this.f69433e.width());
            this.H = Math.max(this.H, this.f69433e.height());
            return;
        }
        for (String str2 : this.f69439o) {
            this.f69431c.getTextBounds(str2, 0, str2.length(), this.f69433e);
            this.B = Math.max(this.B, this.f69433e.width());
            this.H = Math.max(this.H, this.f69433e.height());
        }
    }

    protected abstract void c(Canvas canvas);

    protected abstract void d(Canvas canvas);

    protected abstract void e(Canvas canvas);

    protected void g() {
        TextPaint textPaint = new TextPaint(69);
        this.f69431c = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.f69431c.setTextSize(this.f69449x);
        this.f69432d = new Paint(5);
        this.f69433e = new Rect();
        this.f69434f = new Rect();
        this.f69435g = new Handler();
        com.tplink.libtpcontrols.wheelpicker.core.a aVar = new com.tplink.libtpcontrols.wheelpicker.core.a(getContext(), new DecelerateInterpolator());
        this.f69429b = aVar;
        aVar.c(ViewConfiguration.getScrollFriction() / 25.0f);
    }

    protected void i(AttributeSet attributeSet) {
        int i11 = d.WheelArrayDefault;
        int dimensionPixelSize = getResources().getDimensionPixelSize(g.WheelItemSpace);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(g.WheelTextSize);
        if (attributeSet == null) {
            this.f69439o = Arrays.asList(getContext().getResources().getStringArray(i11));
            this.f69445s = 0;
            this.f69444r = 7;
            this.f69446v = dimensionPixelSize;
            this.f69449x = dimensionPixelSize2;
            this.A = ViewCompat.MEASURED_STATE_MASK;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, n.AbstractWheelPicker);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.AbstractWheelPicker_wheel_data, 0);
        if (resourceId != 0) {
            i11 = resourceId;
        }
        this.f69439o = Arrays.asList(getContext().getResources().getStringArray(i11));
        this.f69445s = typedArrayObtainStyledAttributes.getInt(n.AbstractWheelPicker_wheel_item_index, 0);
        this.f69444r = typedArrayObtainStyledAttributes.getInt(n.AbstractWheelPicker_wheel_item_count, 7);
        this.f69446v = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.AbstractWheelPicker_wheel_item_space, dimensionPixelSize);
        this.f69448w = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.AbstractWheelPicker_wheel_divider_height, 1);
        this.f69449x = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.AbstractWheelPicker_wheel_text_size, dimensionPixelSize2);
        this.f69451y = typedArrayObtainStyledAttributes.getColor(n.AbstractWheelPicker_wheel_text_color, ViewCompat.MEASURED_STATE_MASK);
        this.f69453z = typedArrayObtainStyledAttributes.getColor(n.AbstractWheelPicker_wheel_divider_color, -5789268);
        this.A = typedArrayObtainStyledAttributes.getColor(n.AbstractWheelPicker_wheel_text_color_current, ViewCompat.MEASURED_STATE_MASK);
        this.f69452y1 = typedArrayObtainStyledAttributes.getBoolean(n.AbstractWheelPicker_wheel_item_same_size, false);
        this.M1 = typedArrayObtainStyledAttributes.getBoolean(n.AbstractWheelPicker_wheel_has_divider, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    protected abstract void j(MotionEvent motionEvent);

    protected abstract void k(MotionEvent motionEvent);

    protected abstract void l(MotionEvent motionEvent);

    protected void m(int i11) {
        if (this.f69443q != i11) {
            this.f69443q = i11;
            a aVar = this.f69436i;
            if (aVar != null) {
                aVar.b(i11);
            }
        }
    }

    protected void n(float f11, float f12) {
        a aVar = this.f69436i;
        if (aVar != null) {
            aVar.a(f11, f12);
        }
    }

    protected void o(int i11, String str) {
        a aVar = this.f69436i;
        if (aVar != null) {
            aVar.c(i11, str);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        c(canvas);
        canvas.save();
        canvas.clipRect(this.f69434f);
        e(canvas);
        canvas.restore();
        d(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int i13 = this.I;
        int i14 = this.L;
        setMeasuredDimension(h(mode, size, i13 + getPaddingLeft() + getPaddingRight()), h(mode2, size2, i14 + getPaddingTop() + getPaddingBottom()));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        int i15 = this.f69445s;
        o(i15, this.f69439o.get(i15));
        this.f69434f.set(getPaddingLeft(), getPaddingTop(), i11 - getPaddingRight(), i12 - getPaddingBottom());
        this.M = this.f69434f.centerX();
        int iCenterY = this.f69434f.centerY();
        this.P = iCenterY;
        this.Q = (int) (iCenterY - ((this.f69431c.ascent() + this.f69431c.descent()) / 2.0f));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f69428a == null) {
            this.f69428a = VelocityTracker.obtain();
        }
        this.f69428a.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            if (!this.f69429b.isFinished()) {
                this.f69429b.d();
            }
            this.W = (int) motionEvent.getX();
            this.f69441p0 = (int) motionEvent.getY();
            j(motionEvent);
        } else if (action == 1) {
            this.f69442p1 += this.f69430b1;
            this.f69447v1 += this.f69437i1;
            this.f69430b1 = 0;
            this.f69437i1 = 0;
            this.f69428a.computeCurrentVelocity(BR.onBoardingViewModel);
            l(motionEvent);
            getParent().requestDisallowInterceptTouchEvent(false);
            this.f69428a.recycle();
            this.f69428a = null;
        } else if (action == 2) {
            this.f69430b1 = (int) (this.f69430b1 + (motionEvent.getX() - this.W));
            this.f69437i1 = (int) (this.f69437i1 + (motionEvent.getY() - this.f69441p0));
            this.W = (int) motionEvent.getX();
            this.f69441p0 = (int) motionEvent.getY();
            k(motionEvent);
        } else if (action == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.f69429b.d();
            this.f69428a.recycle();
            this.f69428a = null;
        }
        return true;
    }

    public void setCurrentTextColor(int i11) {
        this.A = i11;
    }

    public void setData(List<String> list) {
        this.f69439o = list;
        b();
        requestLayout();
    }

    public void setItemCount(int i11) {
        this.f69444r = i11;
        b();
        requestLayout();
    }

    public void setItemIndex(int i11) {
        this.f69445s = i11;
        b();
        requestLayout();
    }

    public void setItemSpace(int i11) {
        this.f69446v = i11;
        b();
        requestLayout();
    }

    public void setOnWheelChangeListener(a aVar) {
        this.f69436i = aVar;
    }

    public void setTextColor(int i11) {
        this.f69451y = i11;
        invalidate();
    }

    public void setTextSize(int i11) {
        this.f69449x = i11;
        this.f69431c.setTextSize(i11);
        b();
        requestLayout();
    }

    public void setWheelDecor(boolean z11, m60.a aVar) {
        this.f69450x1 = z11;
        this.f69438k = aVar;
    }

    public AbstractWheelPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69443q = 0;
        this.V1 = context;
        f(attributeSet);
    }
}
