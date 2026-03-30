package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;
import java.util.List;
import og0.b;
import pg0.c;
import qg0.a;

/* JADX INFO: loaded from: classes8.dex */
public class LinePagerIndicator extends View implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Interpolator f83382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f83383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f83384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f83385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f83386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f83387g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f83388i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f83389k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<a> f83390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<Integer> f83391p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RectF f83392q;

    public LinePagerIndicator(Context context) {
        super(context);
        this.f83382b = new LinearInterpolator();
        this.f83383c = new LinearInterpolator();
        this.f83392q = new RectF();
        b(context);
    }

    private void b(Context context) {
        Paint paint = new Paint(1);
        this.f83389k = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f83385e = b.a(context, 3.0d);
        this.f83387g = b.a(context, 10.0d);
    }

    @Override // pg0.c
    public void a(List<a> list) {
        this.f83390o = list;
    }

    public List<Integer> getColors() {
        return this.f83391p;
    }

    public Interpolator getEndInterpolator() {
        return this.f83383c;
    }

    public float getLineHeight() {
        return this.f83385e;
    }

    public float getLineWidth() {
        return this.f83387g;
    }

    public int getMode() {
        return this.f83381a;
    }

    public Paint getPaint() {
        return this.f83389k;
    }

    public float getRoundRadius() {
        return this.f83388i;
    }

    public Interpolator getStartInterpolator() {
        return this.f83382b;
    }

    public float getXOffset() {
        return this.f83386f;
    }

    public float getYOffset() {
        return this.f83384d;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f83392q;
        float f11 = this.f83388i;
        canvas.drawRoundRect(rectF, f11, f11, this.f83389k);
    }

    @Override // pg0.c
    public void onPageScrolled(int i11, float f11, int i12) {
        float fB;
        float fB2;
        float fB3;
        float f12;
        float f13;
        int i13;
        List<a> list = this.f83390o;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<Integer> list2 = this.f83391p;
        if (list2 != null && list2.size() > 0) {
            this.f83389k.setColor(og0.a.a(f11, this.f83391p.get(Math.abs(i11) % this.f83391p.size()).intValue(), this.f83391p.get(Math.abs(i11 + 1) % this.f83391p.size()).intValue()));
        }
        a aVarA = mg0.a.a(this.f83390o, i11);
        a aVarA2 = mg0.a.a(this.f83390o, i11 + 1);
        int i14 = this.f83381a;
        if (i14 == 0) {
            float f14 = aVarA.f87146a;
            f13 = this.f83386f;
            fB = f14 + f13;
            f12 = aVarA2.f87146a + f13;
            fB2 = aVarA.f87148c - f13;
            i13 = aVarA2.f87148c;
        } else {
            if (i14 != 1) {
                fB = aVarA.f87146a + ((aVarA.b() - this.f83387g) / 2.0f);
                float fB4 = aVarA2.f87146a + ((aVarA2.b() - this.f83387g) / 2.0f);
                fB2 = ((aVarA.b() + this.f83387g) / 2.0f) + aVarA.f87146a;
                fB3 = ((aVarA2.b() + this.f83387g) / 2.0f) + aVarA2.f87146a;
                f12 = fB4;
                this.f83392q.left = fB + ((f12 - fB) * this.f83382b.getInterpolation(f11));
                this.f83392q.right = fB2 + ((fB3 - fB2) * this.f83383c.getInterpolation(f11));
                this.f83392q.top = (getHeight() - this.f83385e) - this.f83384d;
                this.f83392q.bottom = getHeight() - this.f83384d;
                invalidate();
            }
            float f15 = aVarA.f87150e;
            f13 = this.f83386f;
            fB = f15 + f13;
            f12 = aVarA2.f87150e + f13;
            fB2 = aVarA.f87152g - f13;
            i13 = aVarA2.f87152g;
        }
        fB3 = i13 - f13;
        this.f83392q.left = fB + ((f12 - fB) * this.f83382b.getInterpolation(f11));
        this.f83392q.right = fB2 + ((fB3 - fB2) * this.f83383c.getInterpolation(f11));
        this.f83392q.top = (getHeight() - this.f83385e) - this.f83384d;
        this.f83392q.bottom = getHeight() - this.f83384d;
        invalidate();
    }

    public void setColors(Integer... numArr) {
        this.f83391p = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f83383c = interpolator;
        if (interpolator == null) {
            this.f83383c = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f11) {
        this.f83385e = f11;
    }

    public void setLineWidth(float f11) {
        this.f83387g = f11;
    }

    public void setMode(int i11) {
        if (i11 == 2 || i11 == 0 || i11 == 1) {
            this.f83381a = i11;
            return;
        }
        throw new IllegalArgumentException("mode " + i11 + " not supported.");
    }

    public void setRoundRadius(float f11) {
        this.f83388i = f11;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f83382b = interpolator;
        if (interpolator == null) {
            this.f83382b = new LinearInterpolator();
        }
    }

    public void setXOffset(float f11) {
        this.f83386f = f11;
    }

    public void setYOffset(float f11) {
        this.f83384d = f11;
    }

    @Override // pg0.c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // pg0.c
    public void onPageSelected(int i11) {
    }
}
