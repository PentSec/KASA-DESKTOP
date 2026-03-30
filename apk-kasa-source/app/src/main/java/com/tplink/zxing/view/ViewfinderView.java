package com.tplink.zxing.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import pe0.a;
import pe0.b;
import pe0.g;
import re0.c;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewfinderView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f72050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f72051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f72052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f72053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f72054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f72055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f72056g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f72057i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f72058k;

    public ViewfinderView(Context context) {
        this(context, null);
    }

    private void a(Canvas canvas, Rect rect) {
        this.f72050a.setColor(this.f72056g);
        this.f72050a.setStyle(Paint.Style.STROKE);
        canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, this.f72050a);
        this.f72050a.setColor(this.f72056g);
        this.f72050a.setStyle(Paint.Style.FILL);
        int i11 = this.f72058k;
        int i12 = this.f72057i;
        canvas.drawRect(rect.left, rect.top, r2 + i11, r3 + i12, this.f72050a);
        canvas.drawRect(rect.left, rect.top, r2 + i12, r3 + i11, this.f72050a);
        int i13 = rect.right;
        canvas.drawRect(i13 - i11, rect.top, i13, r3 + i12, this.f72050a);
        int i14 = rect.right;
        canvas.drawRect(i14 - i12, rect.top, i14, r3 + i11, this.f72050a);
        canvas.drawRect(rect.left, r3 - i12, r2 + i11, rect.bottom, this.f72050a);
        canvas.drawRect(rect.left, r3 - i11, r2 + i12, rect.bottom, this.f72050a);
        canvas.drawRect(r2 - i11, r3 - i12, rect.right, rect.bottom, this.f72050a);
        canvas.drawRect(r2 - i12, r12 - i11, rect.right, rect.bottom, this.f72050a);
    }

    private void b(Canvas canvas, Rect rect) {
        if (this.f72053d == 0) {
            this.f72053d = rect.top;
        }
        int i11 = this.f72053d;
        if (i11 >= rect.bottom - 30) {
            this.f72053d = rect.top;
        } else {
            this.f72053d = i11 + this.f72054e;
        }
        int i12 = rect.left;
        int i13 = this.f72053d;
        canvas.drawBitmap(this.f72055f, (Rect) null, new Rect(i12, i13, rect.right, i13 + 30), this.f72050a);
    }

    private void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.ViewfinderView);
        float dimension = typedArrayObtainStyledAttributes.getDimension(g.ViewfinderView_inner_margintop, -1.0f);
        if (dimension != -1.0f) {
            c.f88028m = (int) dimension;
        }
        c.f88026k = (int) typedArrayObtainStyledAttributes.getDimension(g.ViewfinderView_inner_width, a.f86501a / 2);
        c.f88027l = (int) typedArrayObtainStyledAttributes.getDimension(g.ViewfinderView_inner_height, a.f86501a / 2);
        this.f72056g = typedArrayObtainStyledAttributes.getColor(g.ViewfinderView_inner_corner_color, Color.parseColor("#45DDDD"));
        this.f72057i = (int) typedArrayObtainStyledAttributes.getDimension(g.ViewfinderView_inner_corner_length, 65.0f);
        this.f72058k = (int) typedArrayObtainStyledAttributes.getDimension(g.ViewfinderView_inner_corner_width, 15.0f);
        this.f72055f = BitmapFactory.decodeResource(getResources(), typedArrayObtainStyledAttributes.getResourceId(g.ViewfinderView_inner_scan_bitmap, pe0.c.scan_light));
        this.f72054e = typedArrayObtainStyledAttributes.getInt(g.ViewfinderView_inner_scan_speed, 5);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void c() {
        this.f72051b = null;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect rectF = c.c().f();
        if (rectF == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.f72050a.setColor(this.f72052c);
        float f11 = width;
        canvas.drawRect(0.0f, 0.0f, f11, rectF.top, this.f72050a);
        canvas.drawRect(0.0f, rectF.top, rectF.left, rectF.bottom + 1, this.f72050a);
        canvas.drawRect(rectF.right + 1, rectF.top, f11, rectF.bottom + 1, this.f72050a);
        canvas.drawRect(0.0f, rectF.bottom + 1, f11, height, this.f72050a);
        if (this.f72051b != null) {
            this.f72050a.setAlpha(255);
            canvas.drawBitmap(this.f72051b, rectF.left, rectF.top, this.f72050a);
        } else {
            a(canvas, rectF);
            b(canvas, rectF);
            postInvalidateDelayed(10L, rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public ViewfinderView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f72050a = new Paint();
        Resources resources = getResources();
        this.f72052c = resources.getColor(b.viewfinder_mask);
        this.f72055f = BitmapFactory.decodeResource(resources, pe0.c.scan_light);
        d(context, attributeSet);
    }
}
