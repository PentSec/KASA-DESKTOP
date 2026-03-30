package com.tplink.iot.widget.gradientLoading;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class GradientLoadingView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearGradient f63328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Matrix f63329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f63330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f63331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f63332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RectF f63333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f63334g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f63335i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f63336k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f63337o;

    public GradientLoadingView(Context context) {
        super(context);
        this.f63328a = null;
        this.f63330c = null;
        this.f63336k = 0;
        this.f63337o = true;
        a(context);
    }

    private void a(Context context) {
        this.f63330c = new Paint();
        this.f63329b = new Matrix();
        int color = context.getResources().getColor(R.color.gradient_start_color);
        int color2 = context.getResources().getColor(R.color.gradient_end_color);
        this.f63334g = new int[]{color2, color, color2};
        this.f63335i = new float[]{0.0f, 0.5f, 1.0f};
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f63337o) {
            int i11 = this.f63336k + 20;
            this.f63336k = i11;
            if (i11 > this.f63332e * 2) {
                this.f63336k = 0;
            }
            this.f63329b.setTranslate(this.f63336k, 0.0f);
            this.f63328a.setLocalMatrix(this.f63329b);
            this.f63330c.setShader(this.f63328a);
            this.f63330c.setAntiAlias(true);
            float f11 = this.f63331d * 2;
            canvas.drawRoundRect(this.f63333f, f11, f11, this.f63330c);
            postInvalidateDelayed(10L);
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f63332e = i13 - i11;
        this.f63331d = i14 - i12;
        this.f63328a = new LinearGradient(-this.f63332e, 0.0f, 0.0f, 0.0f, this.f63334g, this.f63335i, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f63333f = new RectF(0.0f, 0.0f, i11, i12);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        this.f63337o = i11 == 0;
    }

    public GradientLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63328a = null;
        this.f63330c = null;
        this.f63336k = 0;
        this.f63337o = true;
        a(context);
    }

    public GradientLoadingView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63328a = null;
        this.f63330c = null;
        this.f63336k = 0;
        this.f63337o = true;
        a(context);
    }
}
