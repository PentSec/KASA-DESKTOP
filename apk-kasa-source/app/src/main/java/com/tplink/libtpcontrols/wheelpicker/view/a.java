package com.tplink.libtpcontrols.wheelpicker.view;

import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.VelocityTracker;
import java.util.HashMap;

/* JADX INFO: compiled from: CrossHorImpl.java */
/* JADX INFO: loaded from: classes6.dex */
class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<Integer, Integer> f69474a = new HashMap<>();

    a() {
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void a() {
        this.f69474a.clear();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void b(Rect rect, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, int i22) {
        int i23 = (i14 + i11) / 2;
        rect.set(i16 - i23, 0, i16 + i23, i13);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void d(m60.b bVar, int i11, int i12) {
        bVar.b(i11, 0, i12, 0, 300);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int e(int i11, int i12, int i13) {
        return i12 + i11;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int f(int i11, int i12, int i13) {
        if (this.f69474a.containsKey(Integer.valueOf(i11))) {
            return this.f69474a.get(Integer.valueOf(i11)).intValue();
        }
        int degrees = (int) Math.toDegrees(Math.asin((((double) i11) * 1.0d) / ((double) i13)));
        this.f69474a.put(Integer.valueOf(i11), Integer.valueOf(degrees));
        return degrees;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int g(int i11, int i12, int i13, int i14) {
        return ((i11 / 2) + 1) * (i13 + i12);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int i(int i11, int i12, int i13, int i14) {
        return (i13 * i11) + ((i11 - 1) * i12);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void j(Matrix matrix, int i11, int i12, int i13) {
        matrix.preTranslate(-r4, -i13);
        matrix.postTranslate(i12 + i11, i13);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int l(int i11, int i12, int i13, int i14) {
        return (int) (((double) (((i11 + 1) * i13) + ((i11 - 1) * i12))) / 3.141592653589793d);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void n(Rect rect, Rect rect2, Rect rect3, int i11, int i12, int i13, int i14) {
        rect.set(rect3.left, 0, rect3.right, i12);
        int i15 = rect3.left;
        int i16 = rect3.bottom;
        rect2.set(i15, i16 - i14, rect3.right, i16);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int o(int i11, int i12, int i13) {
        return i11 * 2;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int p(int i11, int i12, int i13, int i14, int i15, int i16) {
        return (i11 * i12) + i13 + i15;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void q(m60.b bVar, VelocityTracker velocityTracker, int i11, int i12, int i13, int i14) {
        bVar.a(i11, 0, (int) velocityTracker.getXVelocity(), 0, i12, i13, 0, 0, i14, 0);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void r(Canvas canvas, TextPaint textPaint, String str, int i11, int i12, int i13) {
        canvas.drawText(str, i12 + i11, i13, textPaint);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void s(Camera camera, int i11) {
        camera.rotateY(i11);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public void t(Rect rect, int i11, int i12, int i13, int i14) {
        rect.set(rect.left, rect.top + i12, rect.right, rect.bottom - i14);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int u(m60.b bVar) {
        return bVar.e();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int h(int i11, int i12) {
        return i11;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int k(int i11, int i12) {
        return i11;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int m(int i11, int i12, int i13) {
        return i13;
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.c
    public int c(int i11, int i12, int i13, int i14) {
        return i14;
    }
}
