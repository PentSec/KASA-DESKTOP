package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import og0.b;
import pg0.c;
import qg0.a;

/* JADX INFO: loaded from: classes8.dex */
public class TriangularPagerIndicator extends View implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f83399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f83400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f83403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f83404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f83405g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f83406i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Path f83407k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Interpolator f83408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f83409p;

    public TriangularPagerIndicator(Context context) {
        super(context);
        this.f83407k = new Path();
        this.f83408o = new LinearInterpolator();
        b(context);
    }

    private void b(Context context) {
        Paint paint = new Paint(1);
        this.f83400b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f83401c = b.a(context, 3.0d);
        this.f83404f = b.a(context, 14.0d);
        this.f83403e = b.a(context, 8.0d);
    }

    @Override // pg0.c
    public void a(List<a> list) {
        this.f83399a = list;
    }

    public int getLineColor() {
        return this.f83402d;
    }

    public int getLineHeight() {
        return this.f83401c;
    }

    public Interpolator getStartInterpolator() {
        return this.f83408o;
    }

    public int getTriangleHeight() {
        return this.f83403e;
    }

    public int getTriangleWidth() {
        return this.f83404f;
    }

    public float getYOffset() {
        return this.f83406i;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f83400b.setColor(this.f83402d);
        if (this.f83405g) {
            canvas.drawRect(0.0f, (getHeight() - this.f83406i) - this.f83403e, getWidth(), ((getHeight() - this.f83406i) - this.f83403e) + this.f83401c, this.f83400b);
        } else {
            canvas.drawRect(0.0f, (getHeight() - this.f83401c) - this.f83406i, getWidth(), getHeight() - this.f83406i, this.f83400b);
        }
        this.f83407k.reset();
        if (this.f83405g) {
            this.f83407k.moveTo(this.f83409p - (this.f83404f / 2), (getHeight() - this.f83406i) - this.f83403e);
            this.f83407k.lineTo(this.f83409p, getHeight() - this.f83406i);
            this.f83407k.lineTo(this.f83409p + (this.f83404f / 2), (getHeight() - this.f83406i) - this.f83403e);
        } else {
            this.f83407k.moveTo(this.f83409p - (this.f83404f / 2), getHeight() - this.f83406i);
            this.f83407k.lineTo(this.f83409p, (getHeight() - this.f83403e) - this.f83406i);
            this.f83407k.lineTo(this.f83409p + (this.f83404f / 2), getHeight() - this.f83406i);
        }
        this.f83407k.close();
        canvas.drawPath(this.f83407k, this.f83400b);
    }

    @Override // pg0.c
    public void onPageScrolled(int i11, float f11, int i12) {
        List<a> list = this.f83399a;
        if (list == null || list.isEmpty()) {
            return;
        }
        a aVarA = mg0.a.a(this.f83399a, i11);
        a aVarA2 = mg0.a.a(this.f83399a, i11 + 1);
        int i13 = aVarA.f87146a;
        float f12 = i13 + ((aVarA.f87148c - i13) / 2);
        int i14 = aVarA2.f87146a;
        this.f83409p = f12 + (((i14 + ((aVarA2.f87148c - i14) / 2)) - f12) * this.f83408o.getInterpolation(f11));
        invalidate();
    }

    public void setLineColor(int i11) {
        this.f83402d = i11;
    }

    public void setLineHeight(int i11) {
        this.f83401c = i11;
    }

    public void setReverse(boolean z11) {
        this.f83405g = z11;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f83408o = interpolator;
        if (interpolator == null) {
            this.f83408o = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i11) {
        this.f83403e = i11;
    }

    public void setTriangleWidth(int i11) {
        this.f83404f = i11;
    }

    public void setYOffset(float f11) {
        this.f83406i = f11;
    }

    @Override // pg0.c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // pg0.c
    public void onPageSelected(int i11) {
    }
}
