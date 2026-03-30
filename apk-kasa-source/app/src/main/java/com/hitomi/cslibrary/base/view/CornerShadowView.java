package com.hitomi.cslibrary.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* JADX INFO: loaded from: classes2.dex */
public class CornerShadowView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f9605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f9606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f9608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f9609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f9610f;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f9611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int[] f9612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f9613c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f9614d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f9615e;

        public CornerShadowView a() {
            CornerShadowView cornerShadowView = new CornerShadowView(this.f9611a);
            cornerShadowView.setShadowColor(this.f9612b);
            cornerShadowView.setCornerRadius(this.f9613c);
            cornerShadowView.setShadowSize(this.f9614d);
            cornerShadowView.setDirection(this.f9615e);
            cornerShadowView.c();
            return cornerShadowView;
        }

        public b b(Context context) {
            this.f9611a = context;
            return this;
        }

        public b c(float f11) {
            this.f9613c = f11;
            return this;
        }

        public b d(int i11) {
            this.f9615e = i11;
            return this;
        }

        public b e(int[] iArr) {
            this.f9612b = iArr;
            return this;
        }

        public b f(float f11) {
            this.f9614d = f11;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        float f11 = this.f9609e;
        RectF rectF = new RectF(-f11, -f11, f11, f11);
        RectF rectF2 = new RectF(rectF);
        float f12 = this.f9610f;
        rectF2.inset(-f12, -f12);
        this.f9606b.reset();
        this.f9606b.setFillType(Path.FillType.EVEN_ODD);
        this.f9606b.moveTo(-this.f9609e, 0.0f);
        this.f9606b.rLineTo(-this.f9610f, 0.0f);
        this.f9606b.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f9606b.arcTo(rectF, 270.0f, -90.0f, false);
        this.f9606b.close();
        float f13 = this.f9609e;
        this.f9605a.setShader(new RadialGradient(0.0f, 0.0f, this.f9609e + this.f9610f, this.f9608d, new float[]{0.0f, f13 / (this.f9610f + f13), 1.0f}, Shader.TileMode.CLAMP));
    }

    private void d() {
        Paint paint = new Paint(4);
        this.f9605a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f9606b = new Path();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShadowColor(int[] iArr) {
        this.f9608d = iArr;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(getMeasuredWidth(), getMeasuredHeight());
        canvas.rotate(this.f9607c, (-getMeasuredWidth()) / 2.0f, (-getMeasuredHeight()) / 2.0f);
        canvas.drawPath(this.f9606b, this.f9605a);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13 = (int) (this.f9610f + this.f9609e);
        setMeasuredDimension(i13, i13);
    }

    public void setCornerRadius(float f11) {
        this.f9609e = f11;
    }

    public void setDirection(int i11) {
        if (i11 == 32) {
            this.f9607c = 90;
            return;
        }
        if (i11 == 64) {
            this.f9607c = 180;
        } else if (i11 != 128) {
            this.f9607c = 0;
        } else {
            this.f9607c = SubsamplingScaleImageView.ORIENTATION_270;
        }
    }

    public void setShadowColors(int[] iArr) {
        this.f9608d = iArr;
        c();
        invalidate();
    }

    public void setShadowSize(float f11) {
        this.f9610f = f11;
    }

    private CornerShadowView(Context context) {
        super(context);
        d();
    }
}
