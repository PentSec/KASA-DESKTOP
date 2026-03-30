package com.tplink.hellotp.features.device.detail.light.picker.grid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry;
import com.tplink.hellotp.util.a0;

/* JADX INFO: loaded from: classes3.dex */
public class WhiteLightGridCellTextDisplayView extends View {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a[][] f14236k = {new a[]{new a("2700K", "#e8a65c")}, new a[]{new a("3000K", "#e8a65c")}, new a[]{new a("4000K", "#e8a65c")}, new a[]{new a("5000K", "#e8a65c")}, new a[]{new a("5500K", "#acb4cc")}, new a[]{new a("6000K", "#acb4cc")}, new a[]{new a("6500K", "#acb4cc")}};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a[][] f14237o = {new a[]{new a("2500K", "#e8a65c")}, new a[]{new a("2700K", "#e8a65c")}, new a[]{new a("4000K", "#e8a65c")}, new a[]{new a("5000K", "#e8a65c")}, new a[]{new a("5500K", "#abb4cc")}, new a[]{new a("6500K", "#abb4cc")}, new a[]{new a("7700K", "#abb4cc")}, new a[]{new a("9000K", "#abb4cc")}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f14240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f14241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f14242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextPaint f14243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14244g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a[][] f14245i;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f14247b;

        public a(String str, String str2) {
            this.f14246a = str;
            this.f14247b = str2;
        }
    }

    public WhiteLightGridCellTextDisplayView(Context context) {
        super(context);
        this.f14240c = new Rect();
        this.f14243f = new TextPaint();
        e(null);
    }

    private float a(int i11, float f11) {
        int i12;
        return (!this.f14244g || (i12 = this.f14239b) > 4) ? f11 : i11 == 0 ? f11 / 2.0f : i11 == i12 + (-1) ? f11 + (this.f14242e / 4.0f) : f11;
    }

    private void b() {
        if (this.f14238a < 1 || this.f14239b < 1) {
            return;
        }
        this.f14241d = getWidth() / this.f14238a;
        this.f14242e = getHeight() / this.f14239b;
        invalidate();
    }

    private void d(Canvas canvas, int i11, int i12) {
        try {
            a[][] aVarArr = this.f14245i;
            if (aVarArr == null || aVarArr.length <= 0) {
                return;
            }
            a aVar = aVarArr[i11][i12];
            String str = aVar.f14246a;
            this.f14243f.setColor(Color.parseColor(aVar.f14247b));
            float f11 = this.f14241d / 2.0f;
            float f12 = this.f14242e / 2.0f;
            this.f14243f.getTextBounds(str, 0, str.length(), this.f14240c);
            canvas.drawText(str, (i12 * this.f14241d) + f11, a(i11, (((i11 + 1) * this.f14242e) - f12) + (this.f14240c.height() >> 1)), this.f14243f);
        } catch (IndexOutOfBoundsException e11) {
            System.out.println(e11.getMessage());
        }
    }

    private void e(AttributeSet attributeSet) {
        this.f14243f.setAntiAlias(true);
        this.f14243f.setTextSize(a0.a(14.0f, getContext()));
        this.f14243f.setTextAlign(Paint.Align.CENTER);
        setLayerType(1, isInEditMode() ? null : this.f14243f);
    }

    public void c(boolean z11) {
        this.f14244g = z11;
        invalidate();
    }

    public void f(ColorGridPickerRegistry.Type type, int i11) {
        if (type == null) {
            this.f14245i = f14236k;
        }
        if (type == ColorGridPickerRegistry.Type.WHITE_LIGHT_LINEAR_EXPANDED) {
            this.f14245i = f14237o;
        } else {
            this.f14245i = f14236k;
        }
        this.f14238a = 1;
        this.f14239b = i11;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f14238a == 0 || this.f14239b == 0) {
            return;
        }
        if (this.f14244g) {
            d(canvas, 0, 0);
            d(canvas, this.f14239b - 1, 0);
            return;
        }
        for (int i11 = 0; i11 < this.f14238a; i11++) {
            for (int i12 = 0; i12 < this.f14239b; i12++) {
                d(canvas, i12, i11);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        b();
    }

    public WhiteLightGridCellTextDisplayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14240c = new Rect();
        this.f14243f = new TextPaint();
        e(attributeSet);
    }

    public WhiteLightGridCellTextDisplayView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14240c = new Rect();
        this.f14243f = new TextPaint();
        e(attributeSet);
    }
}
