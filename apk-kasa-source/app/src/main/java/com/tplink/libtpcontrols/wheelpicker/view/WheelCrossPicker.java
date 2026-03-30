package com.tplink.libtpcontrols.wheelpicker.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WheelCrossPicker extends AbstractWheelPicker implements Runnable {
    protected int V2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    protected c f69455b2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    protected Rect f69456i2;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    protected int f69457m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    protected int f69458n4;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    protected Rect f69459p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    protected int f69460p3;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    protected Rect f69461v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    protected int f69462v3;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    protected Rect f69463x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    protected int f69464y2;

    public WheelCrossPicker(Context context) {
        super(context);
    }

    private void r() {
        if (this.f69443q != 0) {
            return;
        }
        int iMin = Math.min(this.f69439o.size() - 1, Math.max(0, this.f69445s - (this.V2 / this.f69464y2)));
        String str = this.f69439o.get(iMin);
        if (this.f69440p.equals(str)) {
            return;
        }
        this.f69440p = str;
        o(iMin, str);
    }

    private void s() {
        int iAbs = Math.abs(this.V2 % this.f69464y2);
        if (iAbs != 0) {
            float f11 = iAbs;
            int i11 = this.f69464y2;
            if (f11 >= i11 / 2.0f) {
                t(iAbs - i11, i11 - iAbs);
            } else {
                t(iAbs, -iAbs);
            }
            postInvalidate();
            this.f69435g.postDelayed(this, 16L);
        }
    }

    private void t(int i11, int i12) {
        int i13 = this.V2;
        if (i13 < 0) {
            this.f69455b2.d(this.f69429b, i13, i11);
        } else {
            this.f69455b2.d(this.f69429b, i13, i12);
        }
        m(2);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void c(Canvas canvas) {
        if (this.M1) {
            this.f69432d.setColor(this.f69453z);
            canvas.drawRect(this.f69459p2.left, (getHeight() / 2.0f) - (this.f69446v / 2.0f), this.f69459p2.right, ((getHeight() / 2.0f) - (this.f69446v / 2.0f)) + this.f69448w, this.f69432d);
            canvas.drawRect(this.f69459p2.left, ((getHeight() / 2.0f) + (this.f69446v / 2.0f)) - this.f69448w, this.f69459p2.right, (getHeight() / 2.0f) + (this.f69446v / 2.0f), this.f69432d);
        }
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void d(Canvas canvas) {
        if (this.f69438k != null) {
            canvas.save();
            canvas.clipRect(this.f69456i2);
            this.f69438k.a(canvas, this.f69461v2, this.f69463x2, this.f69432d);
            canvas.restore();
        }
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void g() {
        super.g();
        this.f69455b2 = new b();
        this.f69456i2 = new Rect();
        this.f69459p2 = new Rect();
        this.f69461v2 = new Rect();
        this.f69463x2 = new Rect();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void k(MotionEvent motionEvent) {
        m(1);
        n(this.f69442p1 + this.f69430b1, this.f69447v1 + this.f69437i1);
        invalidate();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void l(MotionEvent motionEvent) {
        this.f69455b2.q(this.f69429b, this.f69428a, this.V2, this.f69460p3, this.f69462v3, this.f69458n4);
        m(2);
        this.f69435g.post(this);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker, android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f69455b2.b(this.f69459p2, this.f69446v, i11, i12, this.B, this.H, this.M, this.P, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        this.f69455b2.n(this.f69461v2, this.f69463x2, this.f69459p2, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        this.f69456i2.set(this.f69459p2);
        if (this.f69450x1) {
            return;
        }
        this.f69455b2.t(this.f69456i2, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    public void p() {
        int i11 = this.V2;
        int i12 = this.f69462v3;
        if (i11 > i12) {
            this.f69455b2.d(this.f69429b, i11, i12 - i11);
        }
        int i13 = this.V2;
        int i14 = this.f69460p3;
        if (i13 < i14) {
            this.f69455b2.d(this.f69429b, i13, i14 - i13);
        }
        this.f69435g.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f69429b.isFinished()) {
            m(0);
            s();
            r();
        }
        if (this.f69429b.g()) {
            this.f69442p1 = this.f69429b.e();
            this.f69447v1 = this.f69429b.f();
            this.V2 = this.f69455b2.u(this.f69429b);
            n(this.f69442p1, this.f69447v1);
            postInvalidate();
            this.f69435g.postDelayed(this, 16L);
        }
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setCurrentTextColor(int i11) {
        super.setCurrentTextColor(i11);
        invalidate(this.f69459p2);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setData(List<String> list) {
        super.setData(list);
        q();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setItemCount(int i11) {
        super.setItemCount(i11);
        q();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setItemSpace(int i11) {
        super.setItemSpace(i11);
        q();
    }

    public void setOrientation(int i11) {
        this.f69455b2 = i11 == 0 ? new a() : new b();
        b();
        requestLayout();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setTextSize(int i11) {
        super.setTextSize(i11);
        q();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setWheelDecor(boolean z11, m60.a aVar) {
        super.setWheelDecor(z11, aVar);
        invalidate(this.f69459p2);
    }

    public WheelCrossPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void j(MotionEvent motionEvent) {
    }

    public void q() {
    }
}
