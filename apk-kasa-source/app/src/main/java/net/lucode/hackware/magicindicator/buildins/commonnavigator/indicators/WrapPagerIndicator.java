package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import og0.b;
import pg0.c;
import qg0.a;

/* JADX INFO: loaded from: classes8.dex */
public class WrapPagerIndicator extends View implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f83413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Interpolator f83414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Interpolator f83415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<a> f83416g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f83417i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RectF f83418k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f83419o;

    public WrapPagerIndicator(Context context) {
        super(context);
        this.f83414e = new LinearInterpolator();
        this.f83415f = new LinearInterpolator();
        this.f83418k = new RectF();
        b(context);
    }

    private void b(Context context) {
        Paint paint = new Paint(1);
        this.f83417i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f83410a = b.a(context, 6.0d);
        this.f83411b = b.a(context, 10.0d);
    }

    @Override // pg0.c
    public void a(List<a> list) {
        this.f83416g = list;
    }

    public Interpolator getEndInterpolator() {
        return this.f83415f;
    }

    public int getFillColor() {
        return this.f83412c;
    }

    public int getHorizontalPadding() {
        return this.f83411b;
    }

    public Paint getPaint() {
        return this.f83417i;
    }

    public float getRoundRadius() {
        return this.f83413d;
    }

    public Interpolator getStartInterpolator() {
        return this.f83414e;
    }

    public int getVerticalPadding() {
        return this.f83410a;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f83417i.setColor(this.f83412c);
        RectF rectF = this.f83418k;
        float f11 = this.f83413d;
        canvas.drawRoundRect(rectF, f11, f11, this.f83417i);
    }

    @Override // pg0.c
    public void onPageScrolled(int i11, float f11, int i12) {
        List<a> list = this.f83416g;
        if (list == null || list.isEmpty()) {
            return;
        }
        a aVarA = mg0.a.a(this.f83416g, i11);
        a aVarA2 = mg0.a.a(this.f83416g, i11 + 1);
        RectF rectF = this.f83418k;
        int i13 = aVarA.f87150e;
        rectF.left = (i13 - this.f83411b) + ((aVarA2.f87150e - i13) * this.f83415f.getInterpolation(f11));
        RectF rectF2 = this.f83418k;
        rectF2.top = aVarA.f87151f - this.f83410a;
        int i14 = aVarA.f87152g;
        rectF2.right = this.f83411b + i14 + ((aVarA2.f87152g - i14) * this.f83414e.getInterpolation(f11));
        RectF rectF3 = this.f83418k;
        rectF3.bottom = aVarA.f87153h + this.f83410a;
        if (!this.f83419o) {
            this.f83413d = rectF3.height() / 2.0f;
        }
        invalidate();
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f83415f = interpolator;
        if (interpolator == null) {
            this.f83415f = new LinearInterpolator();
        }
    }

    public void setFillColor(int i11) {
        this.f83412c = i11;
    }

    public void setHorizontalPadding(int i11) {
        this.f83411b = i11;
    }

    public void setRoundRadius(float f11) {
        this.f83413d = f11;
        this.f83419o = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f83414e = interpolator;
        if (interpolator == null) {
            this.f83414e = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i11) {
        this.f83410a = i11;
    }

    @Override // pg0.c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // pg0.c
    public void onPageSelected(int i11) {
    }
}
