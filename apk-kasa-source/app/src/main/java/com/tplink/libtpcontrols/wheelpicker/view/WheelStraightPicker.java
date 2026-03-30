package com.tplink.libtpcontrols.wheelpicker.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes6.dex */
public class WheelStraightPicker extends WheelCrossPicker {
    public WheelStraightPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void b() {
        super.b();
        this.I = this.f69455b2.i(this.f69444r, this.f69446v, this.B, this.H);
        this.L = this.f69455b2.c(this.f69444r, this.f69446v, this.B, this.H);
        this.f69464y2 = this.f69455b2.e(this.f69446v, this.B, this.H);
        int iG = this.f69455b2.g(this.f69444r, this.f69446v, this.B, this.H);
        this.f69457m4 = -iG;
        this.f69458n4 = iG;
        int i11 = -this.f69464y2;
        int size = this.f69439o.size();
        int i12 = this.f69445s;
        this.f69460p3 = i11 * ((size - i12) - 1);
        this.f69462v3 = this.f69464y2 * i12;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void e(Canvas canvas) {
        int i11;
        int i12 = -this.f69445s;
        while (i12 < this.f69439o.size() - this.f69445s) {
            int iP = this.f69455b2.p(this.f69464y2, i12, this.f69442p1, this.f69447v1, this.f69430b1, this.f69437i1);
            if (iP > this.f69458n4 || iP < this.f69457m4) {
                i11 = i12;
            } else {
                canvas.save();
                canvas.clipRect(this.f69459p2, Region.Op.DIFFERENCE);
                this.f69431c.setColor(this.f69451y);
                this.f69431c.setAlpha(255 - ((Math.abs(iP) * 255) / this.f69458n4));
                i11 = i12;
                this.f69455b2.r(canvas, this.f69431c, this.f69439o.get(this.f69445s + i12), iP, this.M, this.Q);
                canvas.restore();
                canvas.save();
                canvas.clipRect(this.f69459p2);
                this.f69431c.setColor(this.A);
                this.f69455b2.r(canvas, this.f69431c, this.f69439o.get(i11 + this.f69445s), iP, this.M, this.Q);
                canvas.restore();
            }
            i12 = i11 + 1;
        }
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker, com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void k(MotionEvent motionEvent) {
        super.k(motionEvent);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker, com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void l(MotionEvent motionEvent) {
        this.V2 = this.f69455b2.k(this.f69442p1, this.f69447v1);
        super.l(motionEvent);
    }

    public WheelStraightPicker(Context context) {
        super(context);
    }
}
