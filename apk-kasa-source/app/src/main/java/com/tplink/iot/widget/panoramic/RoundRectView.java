package com.tplink.iot.widget.panoramic;

import a30.d;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class RoundRectView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f63367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f63370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f63371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f63372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63373g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f63374i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f63375k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @ColorInt
    private int f63376o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f63377p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f63378q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f63379r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f63380s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a f63381v;

    public interface a {
        void a(int i11);
    }

    public RoundRectView(Context context) {
        super(context);
        this.f63374i = true;
        this.f63379r = new Paint();
        this.f63380s = false;
        this.f63367a = context;
        c();
    }

    private void b(View view, int i11, int i12) {
        this.f63370d = view.getLeft() + i11;
        this.f63372f = view.getTop() + i12;
        this.f63371e = view.getRight() + i11;
        this.f63373g = view.getBottom() + i12;
        if (this.f63370d < 0) {
            this.f63370d = 0;
            this.f63371e = view.getWidth() + 0;
        }
        if (this.f63371e > ((ViewGroup) getParent()).getWidth()) {
            int width = ((ViewGroup) getParent()).getWidth();
            this.f63371e = width;
            this.f63370d = width - view.getWidth();
        }
        if (this.f63372f < 0) {
            this.f63372f = 0;
            this.f63373g = 0 + view.getHeight();
        }
        if (this.f63373g > ((ViewGroup) getParent()).getHeight()) {
            int height = ((ViewGroup) getParent()).getHeight();
            this.f63373g = height;
            this.f63372f = height - view.getHeight();
        }
        view.layout(this.f63370d, this.f63372f, this.f63371e, this.f63373g);
        invalidate();
    }

    private void c() {
        setWillNotDraw(false);
        setClickable(true);
        setBackgroundColor(getResources().getColor(R.color.transparent));
        Paint paint = new Paint(4);
        this.f63379r = paint;
        paint.setAntiAlias(true);
        this.f63377p = d.a(32, this.f63367a) / 2;
        this.f63376o = getResources().getColor(R.color.common_iot_main_blue);
        int iA = d.a(2, this.f63367a);
        this.f63375k = iA;
        this.f63379r.setStrokeWidth(iA);
        this.f63379r.setStyle(Paint.Style.STROKE);
        this.f63378q = d.a(6, this.f63367a);
    }

    protected void a(View view, MotionEvent motionEvent) {
        b(view, ((int) motionEvent.getRawX()) - this.f63368b, ((int) motionEvent.getRawY()) - this.f63369c);
        this.f63368b = (int) motionEvent.getRawX();
        this.f63369c = (int) motionEvent.getRawY();
    }

    public void d(MotionEvent motionEvent) {
        if (this.f63374i) {
            this.f63374i = false;
            f();
            this.f63368b = getWidth() / 2;
            this.f63369c = getHeight() / 2;
        }
        b(this, ((int) motionEvent.getRawX()) - this.f63368b, ((int) motionEvent.getRawY()) - this.f63369c);
        this.f63368b = (int) motionEvent.getRawX();
        this.f63369c = (int) motionEvent.getRawY();
        a aVar = this.f63381v;
        if (aVar != null) {
            aVar.a((this.f63371e + this.f63370d) / 2);
        }
        e();
        invalidate();
    }

    public void e() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i11 = this.f63370d;
        layoutParams.leftMargin = i11;
        int i12 = this.f63372f;
        layoutParams.topMargin = i12;
        layoutParams.width = this.f63371e - i11;
        layoutParams.height = this.f63373g - i12;
        setLayoutParams(layoutParams);
    }

    public void f() {
        this.f63370d = getLeft();
        this.f63371e = getRight();
        this.f63372f = getTop();
        this.f63373g = getBottom();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f63379r.setColor(this.f63376o);
        float f11 = this.f63378q;
        int i11 = this.f63375k;
        float f12 = f11 + (i11 / 2.0f);
        float f13 = this.f63377p - (i11 / 2.0f);
        float width = getWidth() - this.f63378q;
        int i12 = this.f63375k;
        canvas.drawLine(f12, f13, width - (i12 / 2.0f), this.f63377p - (i12 / 2.0f), this.f63379r);
        canvas.drawLine(this.f63378q + (this.f63375k / 2.0f), (getHeight() - this.f63377p) + (this.f63375k / 2.0f), (getWidth() - this.f63378q) - (this.f63375k / 2.0f), (getHeight() - this.f63377p) + (this.f63375k / 2.0f), this.f63379r);
        int i13 = this.f63375k;
        canvas.drawLine(i13 / 2.0f, (this.f63377p - i13) + this.f63378q, i13 / 2.0f, ((getHeight() - this.f63377p) + this.f63375k) - this.f63378q, this.f63379r);
        canvas.drawLine(getWidth() - (this.f63375k / 2.0f), (this.f63377p - r1) + this.f63378q, getWidth() - (this.f63375k / 2.0f), ((getHeight() - this.f63377p) + this.f63375k) - this.f63378q, this.f63379r);
        int i14 = this.f63375k;
        int i15 = this.f63377p;
        int i16 = this.f63378q;
        canvas.drawArc(i14 / 2.0f, i15 - (i14 / 2.0f), (i16 * 2.0f) + (i14 / 2.0f), (i15 - (i14 / 2.0f)) + (i16 * 2.0f), 180.0f, 90.0f, false, this.f63379r);
        float height = getHeight() - this.f63377p;
        int i17 = this.f63375k;
        int i18 = this.f63378q;
        canvas.drawArc(this.f63375k / 2.0f, (height + (i17 / 2.0f)) - (i18 * 2.0f), (i17 / 2.0f) + (i18 * 2.0f), (getHeight() - this.f63377p) + (this.f63375k / 2.0f), 90.0f, 90.0f, false, this.f63379r);
        float width2 = getWidth() - (this.f63378q * 2);
        int i19 = this.f63375k;
        float f14 = width2 - (i19 / 2.0f);
        float f15 = this.f63377p - (i19 / 2.0f);
        float width3 = getWidth();
        int i21 = this.f63375k;
        canvas.drawArc(f14, f15, width3 - (i21 / 2.0f), (this.f63377p - (i21 / 2.0f)) + (this.f63378q * 2.0f), 270.0f, 90.0f, false, this.f63379r);
        canvas.drawArc((getWidth() - (this.f63378q * 2)) - (this.f63375k / 2.0f), ((getHeight() - this.f63377p) + (this.f63375k / 2.0f)) - (this.f63378q * 2.0f), getWidth() - (this.f63375k / 2.0f), (getHeight() - this.f63377p) + (this.f63375k / 2.0f), 0.0f, 90.0f, false, this.f63379r);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.f63374i) {
                this.f63374i = false;
            }
            f();
            this.f63369c = (int) motionEvent.getRawY();
            this.f63368b = (int) motionEvent.getRawX();
        } else if (action != 1) {
            if (action == 2) {
                a(this, motionEvent);
                this.f63380s = true;
            }
        } else if (this.f63380s) {
            this.f63380s = false;
            a aVar = this.f63381v;
            if (aVar != null) {
                aVar.a((this.f63371e + this.f63370d) / 2);
            }
        }
        e();
        invalidate();
        return true;
    }

    public void setBorderColor(@ColorInt int i11) {
        this.f63376o = i11;
    }

    public void setOnMoveEventListener(a aVar) {
        this.f63381v = aVar;
    }

    public void setRadiusSize(int i11) {
        this.f63378q = i11;
    }

    public void setStatusInit(boolean z11) {
        this.f63374i = z11;
    }
}
