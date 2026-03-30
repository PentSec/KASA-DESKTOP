package com.tplink.libbaseui.base.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes6.dex */
public class CirclePercentBar extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f64426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f64427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f64428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64432g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64433i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RectF f64434k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f64435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f64436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f64438r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f64439s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ValueAnimator f64440v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TimeInterpolator f64441w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f64442x;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CirclePercentBar.this.f64442x != null) {
                CirclePercentBar.this.f64442x.g7();
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            CirclePercentBar.this.f64435o = iIntValue;
            if (iIntValue < 100) {
                CirclePercentBar.this.f64427b.setVisibility(0);
                CirclePercentBar.this.f64428c.setVisibility(8);
            } else {
                CirclePercentBar.this.f64427b.setVisibility(8);
                CirclePercentBar circlePercentBar = CirclePercentBar.this;
                circlePercentBar.setBackgroundResource(circlePercentBar.f64433i);
                CirclePercentBar circlePercentBar2 = CirclePercentBar.this;
                circlePercentBar2.f64431f = circlePercentBar2.f64432g / 2;
                CirclePercentBar.this.requestLayout();
            }
            CirclePercentBar.this.invalidate();
        }
    }

    public interface c {
        void g7();
    }

    public CirclePercentBar(Context context) {
        this(context, null);
    }

    private void h() {
        Paint paint = new Paint(1);
        this.f64439s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f64439s.setStrokeWidth(this.f64430e);
        this.f64439s.setColor(this.f64429d);
        this.f64439s.setStrokeCap(Paint.Cap.BUTT);
        this.f64439s.setStrokeJoin(Paint.Join.ROUND);
        Paint paint2 = new Paint(1);
        this.f64438r = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f64438r.setStrokeWidth(this.f64430e);
        this.f64438r.setStrokeCap(Paint.Cap.BUTT);
        this.f64438r.setStrokeJoin(Paint.Join.ROUND);
        this.f64434k = new RectF();
    }

    private void i(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.CirclePercentBar, i11, 0);
        this.f64429d = typedArrayObtainStyledAttributes.getColor(rz.k.CirclePercentBar_background_color, -1);
        this.f64430e = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.CirclePercentBar_circle_width, 3);
        int color = typedArrayObtainStyledAttributes.getColor(rz.k.CirclePercentBar_process_text_color, 3355443);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.CirclePercentBar_process_text_size, 16);
        this.f64431f = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.CirclePercentBar_circle_radius, 27);
        int i12 = rz.k.CirclePercentBar_arc_start_color;
        Context context2 = this.f64426a;
        int i13 = rz.d.common_iot_main_blue;
        this.f64436p = typedArrayObtainStyledAttributes.getColor(i12, ContextCompat.getColor(context2, i13));
        this.f64437q = typedArrayObtainStyledAttributes.getColor(rz.k.CirclePercentBar_arc_end_color, ContextCompat.getColor(this.f64426a, i13));
        this.f64433i = typedArrayObtainStyledAttributes.getResourceId(rz.k.CirclePercentBar_finish_icon, rz.h.download_success);
        this.f64432g = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.CirclePercentBar_finish_icon_size, 54);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(rz.g.view_percent, (ViewGroup) this, true);
        TextView textView = (TextView) viewInflate.findViewById(rz.f.tv_process);
        this.f64427b = textView;
        textView.setTextColor(color);
        this.f64427b.setTextSize(0, dimensionPixelSize);
        ImageView imageView = (ImageView) viewInflate.findViewById(rz.f.iv_retry_download);
        this.f64428c = imageView;
        imageView.setOnClickListener(new a());
    }

    private int j(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            return size;
        }
        int i12 = this.f64431f * 2;
        return mode == Integer.MIN_VALUE ? Math.min(i12, size) : i12;
    }

    private void l() {
        ValueAnimator valueAnimator = this.f64440v;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f64440v.cancel();
    }

    public void k() {
        this.f64427b.setVisibility(0);
        this.f64428c.setVisibility(8);
        this.f64435o = 0;
        Resources resources = getResources();
        int i11 = rz.d.common_iot_main_blue;
        this.f64436p = resources.getColor(i11);
        this.f64437q = getResources().getColor(i11);
    }

    public void m() {
        this.f64427b.setVisibility(8);
        this.f64428c.setVisibility(0);
        Resources resources = getResources();
        int i11 = rz.d.common_iot_red;
        this.f64436p = resources.getColor(i11);
        this.f64437q = getResources().getColor(i11);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f64435o < 100) {
            canvas.rotate(-90.0f, getWidth() / 2, getHeight() / 2);
            RectF rectF = this.f64434k;
            int i11 = this.f64430e;
            rectF.set(i11 / 2, i11 / 2, getWidth() - (this.f64430e / 2), getHeight() - (this.f64430e / 2));
            if (this.f64429d != -1) {
                canvas.drawArc(this.f64434k, 0.0f, 360.0f, false, this.f64439s);
            }
            Paint paint = this.f64438r;
            float width = getWidth() / 2;
            float height = getHeight() / 2;
            int i12 = this.f64436p;
            paint.setShader(new SweepGradient(width, height, new int[]{i12, this.f64437q, i12}, (float[]) null));
            canvas.drawArc(this.f64434k, 0.0f, (this.f64435o * 360) / 100, false, this.f64438r);
            canvas.rotate(90.0f, getWidth() / 2, getHeight() / 2);
            this.f64427b.setText(getResources().getString(rz.i.process, Integer.valueOf(this.f64435o)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(j(i11), j(i12));
    }

    public void setFinishState() {
        this.f64435o = 100;
        this.f64427b.setVisibility(8);
        setBackgroundResource(this.f64433i);
        this.f64431f = this.f64432g / 2;
        requestLayout();
        invalidate();
    }

    public void setListener(c cVar) {
        this.f64442x = cVar;
    }

    public void setPercentData(int i11) {
        int i12 = this.f64435o;
        if (i12 == i11) {
            return;
        }
        this.f64440v = ValueAnimator.ofInt(i12, i11);
        long jAbs = ((long) Math.abs(this.f64435o - i11)) * 40;
        if (jAbs > 200) {
            jAbs = 200;
        }
        this.f64440v.setDuration(jAbs);
        this.f64440v.addUpdateListener(new b());
        this.f64440v.setInterpolator(this.f64441w);
        this.f64440v.start();
    }

    public void setmInterpolator(TimeInterpolator timeInterpolator) {
        this.f64441w = timeInterpolator;
    }

    public CirclePercentBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CirclePercentBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64435o = 0;
        this.f64426a = context;
        this.f64441w = new DecelerateInterpolator();
        i(context, attributeSet, i11);
        setWillNotDraw(false);
        h();
    }
}
