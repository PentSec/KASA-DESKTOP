package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.Arrays;
import java.util.List;
import og0.b;
import pg0.c;
import qg0.a;

/* JADX INFO: loaded from: classes8.dex */
public class BezierPagerIndicator extends View implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f83368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f83369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f83370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f83371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f83372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f83373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f83374g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f83375i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f83376k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Path f83377o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<Integer> f83378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Interpolator f83379q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Interpolator f83380r;

    public BezierPagerIndicator(Context context) {
        super(context);
        this.f83377o = new Path();
        this.f83379q = new AccelerateInterpolator();
        this.f83380r = new DecelerateInterpolator();
        c(context);
    }

    private void b(Canvas canvas) {
        this.f83377o.reset();
        float height = (getHeight() - this.f83373f) - this.f83374g;
        this.f83377o.moveTo(this.f83372e, height);
        this.f83377o.lineTo(this.f83372e, height - this.f83371d);
        Path path = this.f83377o;
        float f11 = this.f83372e;
        float f12 = this.f83370c;
        path.quadTo(f11 + ((f12 - f11) / 2.0f), height, f12, height - this.f83369b);
        this.f83377o.lineTo(this.f83370c, this.f83369b + height);
        Path path2 = this.f83377o;
        float f13 = this.f83372e;
        path2.quadTo(((this.f83370c - f13) / 2.0f) + f13, height, f13, this.f83371d + height);
        this.f83377o.close();
        canvas.drawPath(this.f83377o, this.f83376k);
    }

    private void c(Context context) {
        Paint paint = new Paint(1);
        this.f83376k = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f83374g = b.a(context, 3.5d);
        this.f83375i = b.a(context, 2.0d);
        this.f83373f = b.a(context, 1.5d);
    }

    @Override // pg0.c
    public void a(List<a> list) {
        this.f83368a = list;
    }

    public float getMaxCircleRadius() {
        return this.f83374g;
    }

    public float getMinCircleRadius() {
        return this.f83375i;
    }

    public float getYOffset() {
        return this.f83373f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f83370c, (getHeight() - this.f83373f) - this.f83374g, this.f83369b, this.f83376k);
        canvas.drawCircle(this.f83372e, (getHeight() - this.f83373f) - this.f83374g, this.f83371d, this.f83376k);
        b(canvas);
    }

    @Override // pg0.c
    public void onPageScrolled(int i11, float f11, int i12) {
        List<a> list = this.f83368a;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<Integer> list2 = this.f83378p;
        if (list2 != null && list2.size() > 0) {
            this.f83376k.setColor(og0.a.a(f11, this.f83378p.get(Math.abs(i11) % this.f83378p.size()).intValue(), this.f83378p.get(Math.abs(i11 + 1) % this.f83378p.size()).intValue()));
        }
        a aVarA = mg0.a.a(this.f83368a, i11);
        a aVarA2 = mg0.a.a(this.f83368a, i11 + 1);
        int i13 = aVarA.f87146a;
        float f12 = i13 + ((aVarA.f87148c - i13) / 2);
        int i14 = aVarA2.f87146a;
        float f13 = (i14 + ((aVarA2.f87148c - i14) / 2)) - f12;
        this.f83370c = (this.f83379q.getInterpolation(f11) * f13) + f12;
        this.f83372e = f12 + (f13 * this.f83380r.getInterpolation(f11));
        float f14 = this.f83374g;
        this.f83369b = f14 + ((this.f83375i - f14) * this.f83380r.getInterpolation(f11));
        float f15 = this.f83375i;
        this.f83371d = f15 + ((this.f83374g - f15) * this.f83379q.getInterpolation(f11));
        invalidate();
    }

    public void setColors(Integer... numArr) {
        this.f83378p = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f83380r = interpolator;
        if (interpolator == null) {
            this.f83380r = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f11) {
        this.f83374g = f11;
    }

    public void setMinCircleRadius(float f11) {
        this.f83375i = f11;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f83379q = interpolator;
        if (interpolator == null) {
            this.f83379q = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f11) {
        this.f83373f = f11;
    }

    @Override // pg0.c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // pg0.c
    public void onPageSelected(int i11) {
    }
}
