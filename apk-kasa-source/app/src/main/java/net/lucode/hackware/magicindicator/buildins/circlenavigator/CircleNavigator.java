package net.lucode.hackware.magicindicator.buildins.circlenavigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
import og0.b;

/* JADX INFO: loaded from: classes8.dex */
public class CircleNavigator extends View implements ng0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f83338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f83339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Interpolator f83340g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f83341i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<PointF> f83342k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f83343o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f83344p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f83345q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f83346r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f83347s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f83348v;

    public interface a {
    }

    public CircleNavigator(Context context) {
        super(context);
        this.f83340g = new LinearInterpolator();
        this.f83341i = new Paint(1);
        this.f83342k = new ArrayList();
        this.f83348v = true;
        c(context);
    }

    private void a(Canvas canvas) {
        this.f83341i.setStyle(Paint.Style.STROKE);
        this.f83341i.setStrokeWidth(this.f83336c);
        int size = this.f83342k.size();
        for (int i11 = 0; i11 < size; i11++) {
            PointF pointF = this.f83342k.get(i11);
            canvas.drawCircle(pointF.x, pointF.y, this.f83334a, this.f83341i);
        }
    }

    private void b(Canvas canvas) {
        this.f83341i.setStyle(Paint.Style.FILL);
        if (this.f83342k.size() > 0) {
            canvas.drawCircle(this.f83343o, (int) ((getHeight() / 2.0f) + 0.5f), this.f83334a, this.f83341i);
        }
    }

    private void c(Context context) {
        this.f83347s = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f83334a = b.a(context, 3.0d);
        this.f83337d = b.a(context, 8.0d);
        this.f83336c = b.a(context, 1.0d);
    }

    private int d(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f83334a * 2) + (this.f83336c * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    private int g(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i12 = this.f83339f;
            return (this.f83336c * 2) + (this.f83334a * i12 * 2) + ((i12 - 1) * this.f83337d) + getPaddingLeft() + getPaddingRight();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    private void h() {
        this.f83342k.clear();
        if (this.f83339f > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i11 = this.f83334a;
            int i12 = (i11 * 2) + this.f83337d;
            int paddingLeft = i11 + ((int) ((this.f83336c / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i13 = 0; i13 < this.f83339f; i13++) {
                this.f83342k.add(new PointF(paddingLeft, height));
                paddingLeft += i12;
            }
            this.f83343o = this.f83342k.get(this.f83338e).x;
        }
    }

    public a getCircleClickListener() {
        return null;
    }

    public int getCircleColor() {
        return this.f83335b;
    }

    public int getCircleCount() {
        return this.f83339f;
    }

    public int getCircleSpacing() {
        return this.f83337d;
    }

    public int getRadius() {
        return this.f83334a;
    }

    public Interpolator getStartInterpolator() {
        return this.f83340g;
    }

    public int getStrokeWidth() {
        return this.f83336c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f83341i.setColor(this.f83335b);
        a(canvas);
        b(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        h();
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(g(i11), d(i12));
    }

    @Override // ng0.a
    public void onPageScrolled(int i11, float f11, int i12) {
        if (!this.f83348v || this.f83342k.isEmpty()) {
            return;
        }
        int iMin = Math.min(this.f83342k.size() - 1, i11);
        int iMin2 = Math.min(this.f83342k.size() - 1, i11 + 1);
        PointF pointF = this.f83342k.get(iMin);
        PointF pointF2 = this.f83342k.get(iMin2);
        float f12 = pointF.x;
        this.f83343o = f12 + ((pointF2.x - f12) * this.f83340g.getInterpolation(f11));
        invalidate();
    }

    @Override // ng0.a
    public void onPageSelected(int i11) {
        this.f83338e = i11;
        if (this.f83348v) {
            return;
        }
        this.f83343o = this.f83342k.get(i11).x;
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        if (motionEvent.getAction() != 0 || !this.f83344p) {
            return super.onTouchEvent(motionEvent);
        }
        this.f83345q = x11;
        this.f83346r = y11;
        return true;
    }

    public void setCircleClickListener(a aVar) {
        if (this.f83344p) {
            return;
        }
        this.f83344p = true;
    }

    public void setCircleColor(int i11) {
        this.f83335b = i11;
        invalidate();
    }

    public void setCircleCount(int i11) {
        this.f83339f = i11;
    }

    public void setCircleSpacing(int i11) {
        this.f83337d = i11;
        h();
        invalidate();
    }

    public void setFollowTouch(boolean z11) {
        this.f83348v = z11;
    }

    public void setRadius(int i11) {
        this.f83334a = i11;
        h();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f83340g = interpolator;
        if (interpolator == null) {
            this.f83340g = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i11) {
        this.f83336c = i11;
        invalidate();
    }

    public void setTouchable(boolean z11) {
        this.f83344p = z11;
    }

    @Override // ng0.a
    public void e() {
    }

    @Override // ng0.a
    public void f() {
    }

    @Override // ng0.a
    public void onPageScrollStateChanged(int i11) {
    }
}
