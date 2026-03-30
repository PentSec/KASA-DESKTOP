package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes6.dex */
public class TPLoadingView extends View {
    private a A;
    private a B;
    private a H;
    private a I;
    private a L;
    private int M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f68450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f68453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f68454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f68455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f68456g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f68457i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f68458k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68459o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68460p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68461q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f68462r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f68463s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a f68464v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f68465w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f68466x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private a f68467y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private a f68468z;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f68469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f68470b;

        public a(float f11, float f12) {
            this.f68469a = f11;
            this.f68470b = f12;
        }
    }

    public TPLoadingView(Context context) {
        this(context, null);
    }

    private void c() {
        this.f68455f = 91.0d;
        this.f68456g = 20L;
        this.f68457i = 2.2d;
        this.f68458k = 3.2f;
        this.f68454e = 10.0f;
        this.f68450a = getPaddingLeft() + (getWidth() / 2.0f);
        this.f68451b = getPaddingTop() + (getHeight() / 2.0f);
        float f11 = this.f68450a;
        this.f68452c = 0.4f * f11;
        this.f68453d = 0.88f * f11;
        this.f68454e = f11 * 0.1f;
        f();
    }

    private void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPLoadingView);
        this.M = typedArrayObtainStyledAttributes.getColor(n.TPLoadingView_load_color, ContextCompat.getColor(context, f.common_tplink_teal));
        typedArrayObtainStyledAttributes.recycle();
    }

    private int g(int i11, boolean z11) {
        int paddingTop;
        int paddingBottom;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (z11) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i12 = paddingTop + paddingBottom;
        if (mode == 1073741824) {
            return size;
        }
        int suggestedMinimumWidth = (z11 ? getSuggestedMinimumWidth() : getSuggestedMinimumHeight()) + i12;
        return mode == Integer.MIN_VALUE ? z11 ? Math.max(suggestedMinimumWidth, size) : Math.min(suggestedMinimumWidth, size) : suggestedMinimumWidth;
    }

    private void h() {
        float fSin = (float) (((double) this.f68453d) * Math.sin(Math.toRadians(this.f68455f / 2.0d)));
        float fCos = (float) (((double) this.f68453d) * Math.cos(Math.toRadians(this.f68455f / 2.0d)));
        float fSin2 = (float) (((double) this.f68452c) * Math.sin(Math.toRadians(this.f68455f / 2.0d)));
        float fCos2 = (float) (((double) this.f68452c) * Math.cos(Math.toRadians(this.f68455f / 2.0d)));
        float fSin3 = (float) (((double) this.f68454e) * Math.sin(Math.toRadians(this.f68455f / 2.0d)));
        float fCos3 = (float) (((double) this.f68454e) * Math.cos(Math.toRadians(this.f68455f / 2.0d)));
        a aVar = this.f68464v;
        a aVar2 = this.f68463s;
        aVar.f68469a = aVar2.f68469a - fSin;
        aVar.f68470b = aVar2.f68470b + fCos;
        a aVar3 = this.f68465w;
        aVar3.f68469a = (aVar2.f68469a - fSin) + fCos2;
        aVar3.f68470b = aVar2.f68470b + fCos + fSin2;
        a aVar4 = this.f68466x;
        aVar4.f68469a = ((aVar2.f68469a - fSin) + fCos2) - fCos3;
        aVar4.f68470b = ((aVar2.f68470b + fCos) + fSin2) - fSin3;
        a aVar5 = this.f68467y;
        aVar5.f68469a = (aVar2.f68469a - fSin) + fCos2 + fSin3;
        aVar5.f68470b = ((aVar2.f68470b + fCos) + fSin2) - fCos3;
        a aVar6 = this.f68468z;
        aVar6.f68469a = aVar2.f68469a + fCos2;
        aVar6.f68470b = aVar2.f68470b + fSin2;
        a aVar7 = this.A;
        aVar7.f68469a = aVar2.f68469a - fCos2;
        aVar7.f68470b = aVar2.f68470b + fSin2;
        a aVar8 = this.B;
        aVar8.f68469a = (aVar2.f68469a + fSin) - fCos2;
        aVar8.f68470b = aVar2.f68470b + fCos + fSin2;
        a aVar9 = this.H;
        aVar9.f68469a = ((aVar2.f68469a + fSin) - fCos2) - fSin3;
        aVar9.f68470b = ((aVar2.f68470b + fCos) + fSin2) - fCos3;
        a aVar10 = this.I;
        aVar10.f68469a = ((aVar2.f68469a + fSin) - fCos2) + fCos3;
        aVar10.f68470b = ((aVar2.f68470b + fCos) + fSin2) - fSin3;
        a aVar11 = this.L;
        aVar11.f68469a = aVar2.f68469a + fSin;
        aVar11.f68470b = aVar2.f68470b + fCos;
    }

    public void a() {
        int i11 = this.f68461q;
        if (i11 < 10) {
            if (i11 < 5) {
                this.f68455f += this.f68457i;
                this.f68463s.f68470b += this.f68458k;
            } else {
                this.f68455f -= this.f68457i;
                this.f68463s.f68470b -= this.f68458k;
            }
            h();
            this.f68461q++;
        } else {
            this.f68461q = 0;
        }
        postInvalidateDelayed(this.f68456g);
    }

    protected void b(Canvas canvas) {
        Path path = new Path();
        if (this.f68463s == null) {
            f();
        }
        a aVar = this.f68463s;
        path.moveTo(aVar.f68469a, aVar.f68470b);
        a aVar2 = this.f68464v;
        path.lineTo(aVar2.f68469a, aVar2.f68470b);
        a aVar3 = this.f68466x;
        path.lineTo(aVar3.f68469a, aVar3.f68470b);
        a aVar4 = this.f68466x;
        float f11 = aVar4.f68469a;
        a aVar5 = this.f68467y;
        float f12 = aVar5.f68469a;
        a aVar6 = this.f68465w;
        float f13 = (((f11 + f12) / 2.0f) + aVar6.f68469a) / 2.0f;
        float f14 = aVar4.f68470b;
        float f15 = aVar5.f68470b;
        path.quadTo(f13, (((f14 + f15) / 2.0f) + aVar6.f68470b) / 2.0f, f12, f15);
        a aVar7 = this.f68468z;
        path.lineTo(aVar7.f68469a, aVar7.f68470b);
        path.close();
        canvas.drawPath(path, this.f68462r);
        Path path2 = new Path();
        a aVar8 = this.f68463s;
        path2.moveTo(aVar8.f68469a, aVar8.f68470b);
        a aVar9 = this.A;
        path2.lineTo(aVar9.f68469a, aVar9.f68470b);
        a aVar10 = this.H;
        path2.lineTo(aVar10.f68469a, aVar10.f68470b);
        a aVar11 = this.H;
        float f16 = aVar11.f68469a;
        a aVar12 = this.I;
        float f17 = aVar12.f68469a;
        a aVar13 = this.B;
        float f18 = (((f16 + f17) / 2.0f) + aVar13.f68469a) / 2.0f;
        float f19 = aVar11.f68470b;
        float f21 = aVar12.f68470b;
        path2.quadTo(f18, (((f19 + f21) / 2.0f) + aVar13.f68470b) / 2.0f, f17, f21);
        a aVar14 = this.L;
        path2.lineTo(aVar14.f68469a, aVar14.f68470b);
        path2.close();
        canvas.drawPath(path2, this.f68462r);
    }

    protected void e() {
        Paint paint = new Paint();
        this.f68462r = paint;
        paint.setAntiAlias(true);
        this.f68462r.setStyle(Paint.Style.FILL);
        this.f68462r.setColor(this.M);
    }

    protected void f() {
        float fSin = (float) (((double) this.f68453d) * Math.sin(Math.toRadians(this.f68455f / 2.0d)));
        float fCos = (float) (((double) this.f68453d) * Math.cos(Math.toRadians(this.f68455f / 2.0d)));
        float fSin2 = (float) (((double) this.f68452c) * Math.sin(Math.toRadians(this.f68455f / 2.0d)));
        float fCos2 = (float) (((double) this.f68452c) * Math.cos(Math.toRadians(this.f68455f / 2.0d)));
        float fSin3 = (float) (((double) this.f68454e) * Math.sin(Math.toRadians(this.f68455f / 2.0d)));
        float fCos3 = (float) (((double) this.f68454e) * Math.cos(Math.toRadians(this.f68455f / 2.0d)));
        a aVar = new a(this.f68450a, this.f68451b * 0.4f);
        this.f68463s = aVar;
        this.f68464v = new a(aVar.f68469a - fSin, aVar.f68470b + fCos);
        a aVar2 = this.f68463s;
        this.f68465w = new a((aVar2.f68469a - fSin) + fCos2, aVar2.f68470b + fCos + fSin2);
        a aVar3 = this.f68463s;
        this.f68466x = new a(((aVar3.f68469a - fSin) + fCos2) - fCos3, ((aVar3.f68470b + fCos) + fSin2) - fSin3);
        a aVar4 = this.f68463s;
        this.f68467y = new a((aVar4.f68469a - fSin) + fCos2 + fSin3, ((aVar4.f68470b + fCos) + fSin2) - fCos3);
        a aVar5 = this.f68463s;
        this.f68468z = new a(aVar5.f68469a + fCos2, aVar5.f68470b + fSin2);
        a aVar6 = this.f68463s;
        this.A = new a(aVar6.f68469a - fCos2, aVar6.f68470b + fSin2);
        a aVar7 = this.f68463s;
        this.B = new a((aVar7.f68469a + fSin) - fCos2, aVar7.f68470b + fCos + fSin2);
        a aVar8 = this.f68463s;
        this.H = new a(((aVar8.f68469a + fSin) - fCos2) - fSin3, ((aVar8.f68470b + fCos) + fSin2) - fCos3);
        a aVar9 = this.f68463s;
        this.I = new a(((aVar9.f68469a + fSin) - fCos2) + fCos3, ((aVar9.f68470b + fCos) + fSin2) - fSin3);
        a aVar10 = this.f68463s;
        this.L = new a(aVar10.f68469a + fSin, aVar10.f68470b + fCos);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f68459o) {
            this.f68459o = false;
            c();
        }
        b(canvas);
        if (this.f68460p) {
            a();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(g(i11, true), g(i12, false));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f68450a = bundle.getFloat("x");
        this.f68451b = bundle.getFloat("y");
        this.f68452c = bundle.getFloat("rect_radius_width");
        this.f68453d = bundle.getFloat("rect_radius_height");
        this.f68454e = bundle.getFloat("small_rect_height");
        this.f68455f = bundle.getDouble("angle");
        this.f68459o = bundle.getBoolean("is_first");
        this.f68460p = bundle.getBoolean("is_animating");
        this.f68461q = bundle.getInt("count");
        super.onRestoreInstanceState(bundle.getParcelable("instance_state"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instance_state", super.onSaveInstanceState());
        bundle.putFloat("x", this.f68450a);
        bundle.putFloat("y", this.f68451b);
        bundle.putFloat("rect_radius_width", this.f68452c);
        bundle.putFloat("rect_radius_height", this.f68453d);
        bundle.putFloat("small_rect_height", this.f68454e);
        bundle.putDouble("angle", this.f68455f);
        bundle.putBoolean("is_first", this.f68459o);
        bundle.putBoolean("is_animating", this.f68460p);
        bundle.putInt("count", this.f68461q);
        return bundle;
    }

    public TPLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPLoadingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68450a = 550.0f;
        this.f68451b = 550.0f;
        this.f68452c = 50.0f;
        this.f68453d = 110.0f;
        this.f68454e = 10.0f;
        this.f68459o = true;
        this.f68460p = false;
        this.f68461q = 0;
        this.M = -1;
        d(context, attributeSet);
        e();
    }
}
