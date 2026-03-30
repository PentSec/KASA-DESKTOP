package com.tplink.libtpcontrols.wheelpicker.view;

import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.VelocityTracker;

/* JADX INFO: compiled from: ICrossOrientation.java */
/* JADX INFO: loaded from: classes6.dex */
interface c {
    void a();

    void b(Rect rect, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, int i22);

    int c(int i11, int i12, int i13, int i14);

    void d(m60.b bVar, int i11, int i12);

    int e(int i11, int i12, int i13);

    int f(int i11, int i12, int i13);

    int g(int i11, int i12, int i13, int i14);

    int h(int i11, int i12);

    int i(int i11, int i12, int i13, int i14);

    void j(Matrix matrix, int i11, int i12, int i13);

    int k(int i11, int i12);

    int l(int i11, int i12, int i13, int i14);

    int m(int i11, int i12, int i13);

    void n(Rect rect, Rect rect2, Rect rect3, int i11, int i12, int i13, int i14);

    int o(int i11, int i12, int i13);

    int p(int i11, int i12, int i13, int i14, int i15, int i16);

    void q(m60.b bVar, VelocityTracker velocityTracker, int i11, int i12, int i13, int i14);

    void r(Canvas canvas, TextPaint textPaint, String str, int i11, int i12, int i13);

    void s(Camera camera, int i11);

    void t(Rect rect, int i11, int i12, int i13, int i14);

    int u(m60.b bVar);
}
