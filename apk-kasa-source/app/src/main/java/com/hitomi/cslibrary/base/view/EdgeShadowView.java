package com.hitomi.cslibrary.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class EdgeShadowView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f9616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f9617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f9618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f9619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f9620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9621f;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f9622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int[] f9623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f9624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f9625d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f9626e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9627f;

        public EdgeShadowView a() {
            EdgeShadowView edgeShadowView = new EdgeShadowView(this.f9622a);
            edgeShadowView.setShadowColor(this.f9623b);
            edgeShadowView.setShadowRadius(this.f9624c);
            edgeShadowView.setShadowSize(this.f9625d);
            edgeShadowView.setCornerRadius(this.f9626e);
            edgeShadowView.setDirection(this.f9627f);
            edgeShadowView.c();
            return edgeShadowView;
        }

        public b b(Context context) {
            this.f9622a = context;
            return this;
        }

        public b c(float f11) {
            this.f9626e = f11;
            return this;
        }

        public b d(int i11) {
            this.f9627f = i11;
            return this;
        }

        public b e(int[] iArr) {
            this.f9623b = iArr;
            return this;
        }

        public b f(float f11) {
            this.f9624c = f11;
            return this;
        }

        public b g(float f11) {
            this.f9625d = f11;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Paint paint = new Paint();
        this.f9616a = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f9616a;
        float f11 = this.f9620e;
        float f12 = this.f9618c;
        paint2.setShader(new LinearGradient(0.0f, (-f11) + f12, 0.0f, (-f11) - f12, this.f9617b, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShadowColor(int[] iArr) {
        this.f9617b = iArr;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        int i11 = this.f9621f;
        if (i11 == 1) {
            canvas.translate(this.f9620e + this.f9618c, this.f9619d);
            canvas.rotate(270.0f);
        } else if (i11 == 2) {
            canvas.translate(0.0f, this.f9620e + this.f9618c);
        } else if (i11 == 4) {
            canvas.translate(-this.f9620e, 0.0f);
            canvas.rotate(90.0f);
        } else if (i11 == 8) {
            canvas.translate(this.f9619d, -this.f9620e);
            canvas.rotate(180.0f);
        }
        float f11 = this.f9620e;
        canvas.drawRect(0.0f, (-f11) - this.f9618c, this.f9619d, -f11, this.f9616a);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iRound;
        int iRound2;
        int i13 = this.f9621f;
        if (i13 == 1 || i13 == 4) {
            iRound = Math.round(this.f9618c);
            iRound2 = Math.round(this.f9619d);
        } else {
            iRound = Math.round(this.f9619d);
            iRound2 = Math.round(this.f9618c);
        }
        setMeasuredDimension(iRound, iRound2);
    }

    public void setCornerRadius(float f11) {
        this.f9620e = f11;
    }

    public void setDirection(int i11) {
        this.f9621f = i11;
    }

    public void setShadowColors(int[] iArr) {
        this.f9617b = iArr;
        c();
        invalidate();
    }

    public void setShadowRadius(float f11) {
        this.f9618c = f11;
    }

    public void setShadowSize(float f11) {
        this.f9619d = f11;
    }

    private EdgeShadowView(Context context) {
        super(context);
    }
}
