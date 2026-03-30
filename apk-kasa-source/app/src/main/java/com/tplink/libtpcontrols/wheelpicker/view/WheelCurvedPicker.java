package com.tplink.libtpcontrols.wheelpicker.view;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class WheelCurvedPicker extends WheelCrossPicker {

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private final HashMap<Integer, Integer> f69465o4;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private final HashMap<Integer, Integer> f69466p4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private final Camera f69467q4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private final Matrix f69468r4;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private final Matrix f69469s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int f69470t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private int f69471u4;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private int f69472v4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private int f69473w4;

    public WheelCurvedPicker(Context context) {
        super(context);
        this.f69465o4 = new HashMap<>();
        this.f69466p4 = new HashMap<>();
        this.f69467q4 = new Camera();
        this.f69468r4 = new Matrix();
        this.f69469s4 = new Matrix();
    }

    private int u(int i11) {
        if (this.f69466p4.containsKey(Integer.valueOf(i11))) {
            return this.f69466p4.get(Integer.valueOf(i11)).intValue();
        }
        int iCos = (int) (((double) this.f69470t4) - (Math.cos(Math.toRadians(i11)) * ((double) this.f69470t4)));
        this.f69466p4.put(Integer.valueOf(i11), Integer.valueOf(iCos));
        return iCos;
    }

    private int v(int i11) {
        if (this.f69465o4.containsKey(Integer.valueOf(i11))) {
            return this.f69465o4.get(Integer.valueOf(i11)).intValue();
        }
        int iSin = (int) (Math.sin(Math.toRadians(i11)) * ((double) this.f69470t4));
        this.f69465o4.put(Integer.valueOf(i11), Integer.valueOf(iSin));
        return iSin;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void b() {
        super.b();
        int iL = this.f69455b2.l(this.f69444r, this.f69446v, this.B, this.H);
        this.f69470t4 = iL;
        this.f69464y2 = (int) (180.0f / (this.f69444r + 1));
        this.I = this.f69455b2.o(iL, this.B, this.H);
        this.L = this.f69455b2.m(this.f69470t4, this.B, this.H);
        this.f69457m4 = -90;
        this.f69458n4 = 90;
        int i11 = -this.f69464y2;
        int size = this.f69439o.size();
        int i12 = this.f69445s;
        this.f69460p3 = i11 * ((size - i12) - 1);
        this.f69462v3 = this.f69464y2 * i12;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void e(Canvas canvas) {
        for (int i11 = -this.f69445s; i11 < this.f69439o.size() - this.f69445s; i11++) {
            int i12 = (this.f69464y2 * i11) + this.V2 + this.f69471u4;
            if (i12 <= this.f69458n4 && i12 >= this.f69457m4) {
                int iV = v(i12);
                if (iV == 0) {
                    i12 = 1;
                }
                int iU = u(i12);
                this.f69467q4.save();
                this.f69455b2.s(this.f69467q4, i12);
                this.f69467q4.getMatrix(this.f69468r4);
                this.f69467q4.restore();
                this.f69455b2.j(this.f69468r4, iV, this.M, this.P);
                this.f69467q4.save();
                this.f69467q4.translate(0.0f, 0.0f, iU);
                this.f69467q4.getMatrix(this.f69469s4);
                this.f69467q4.restore();
                this.f69455b2.j(this.f69469s4, iV, this.M, this.P);
                this.f69468r4.postConcat(this.f69469s4);
                canvas.save();
                canvas.concat(this.f69468r4);
                canvas.clipRect(this.f69459p2, Region.Op.DIFFERENCE);
                this.f69431c.setColor(this.f69451y);
                this.f69431c.setAlpha(255 - ((Math.abs(i12) * 255) / this.f69458n4));
                this.f69455b2.r(canvas, this.f69431c, this.f69439o.get(this.f69445s + i11), iV, this.M, this.Q);
                canvas.restore();
                canvas.save();
                canvas.clipRect(this.f69459p2);
                this.f69431c.setColor(this.A);
                this.f69455b2.r(canvas, this.f69431c, this.f69439o.get(this.f69445s + i11), iV, this.M, this.Q);
                canvas.restore();
            }
        }
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker, com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void k(MotionEvent motionEvent) {
        this.f69473w4 = this.f69455b2.f(this.f69430b1, this.f69437i1, this.f69470t4);
        int iH = this.f69455b2.h(this.f69430b1, this.f69437i1);
        if (Math.abs(iH) >= this.f69470t4) {
            if (iH >= 0) {
                this.f69472v4++;
            } else {
                this.f69472v4--;
            }
            this.f69430b1 = 0;
            this.f69437i1 = 0;
            this.f69473w4 = 0;
        }
        this.f69471u4 = (this.f69472v4 * 80) + this.f69473w4;
        super.k(motionEvent);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker, com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    protected void l(MotionEvent motionEvent) {
        this.V2 += this.f69471u4;
        this.f69471u4 = 0;
        this.f69473w4 = 0;
        this.f69472v4 = 0;
        super.l(motionEvent);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker
    public void q() {
        this.f69465o4.clear();
        this.f69466p4.clear();
        this.f69455b2.a();
    }

    public WheelCurvedPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69465o4 = new HashMap<>();
        this.f69466p4 = new HashMap<>();
        this.f69467q4 = new Camera();
        this.f69468r4 = new Matrix();
        this.f69469s4 = new Matrix();
    }
}
