package com.tplink.hellotp.ui.circularseekbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.library.baseAdapters.BR;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class CircularSeekBar extends View {
    private float A;
    private final RectF B;
    private int H;
    private int I;
    private int L;
    private int M;
    private float M1;
    private int P;
    private int Q;
    private boolean V1;
    private boolean V2;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f22362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f22363b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private float f22364b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f22365b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f22366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f22367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f22368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f22369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f22370g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f22371i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private float f22372i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private boolean f22373i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint.Cap f22374k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private float f22375m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private float f22376n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22377o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private float f22378o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f22379p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f22380p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Path f22381p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f22382p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private float f22383p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private float f22384p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f22385q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private float f22386q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f22387r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private boolean f22388r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22389s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private float f22390s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private float f22391t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private float f22392u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f22393v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private Path f22394v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f22395v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private float f22396v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private final float[] f22397v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f22398w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private a f22399w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f22400x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Path f22401x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f22402x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private boolean f22403x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f22404y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private float f22405y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f22406y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f22407z;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private static final int f22360y4 = Paint.Cap.ROUND.ordinal();

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private static final int f22361z4 = Color.argb(235, 74, BR.mapValid, 255);
    private static final int A4 = Color.argb(235, 74, BR.mapValid, 255);
    private static final int B4 = Color.argb(BR.mapName, 74, BR.mapValid, 255);
    private static final int C4 = Color.argb(BR.mapName, 74, BR.mapValid, 255);

    public interface a {
        void a(CircularSeekBar circularSeekBar);

        void b(CircularSeekBar circularSeekBar);

        void c(CircularSeekBar circularSeekBar, float f11, boolean z11);
    }

    public CircularSeekBar(Context context) {
        super(context);
        this.f22362a = getResources().getDisplayMetrics().density;
        this.f22363b = 48.0f;
        this.B = new RectF();
        this.H = A4;
        this.I = B4;
        this.L = C4;
        this.M = -12303292;
        this.P = 0;
        this.Q = f22361z4;
        this.W = BR.mapName;
        this.f22380p0 = 100;
        this.f22395v2 = true;
        this.f22402x2 = true;
        this.f22406y2 = false;
        this.V2 = false;
        this.f22397v4 = new float[2];
        e(null, 0);
    }

    private void a() {
        float f11 = (this.M1 / this.f22405y1) * this.f22364b1;
        float f12 = this.f22407z;
        if (this.f22377o) {
            f11 = -f11;
        }
        float f13 = f12 + f11;
        this.f22392u4 = f13;
        if (f13 < 0.0f) {
            f13 += 360.0f;
        }
        this.f22392u4 = f13 % 360.0f;
    }

    private void b() {
        PathMeasure pathMeasure = new PathMeasure(this.f22394v1, false);
        if (pathMeasure.getPosTan(pathMeasure.getLength(), this.f22397v4, null)) {
            return;
        }
        new PathMeasure(this.f22381p1, false).getPosTan(0.0f, this.f22397v4, null);
    }

    private void c() {
        float f11;
        float f12;
        if (this.f22377o) {
            f11 = this.f22407z;
            f12 = this.f22392u4;
        } else {
            f11 = this.f22392u4;
            f12 = this.f22407z;
        }
        float f13 = f11 - f12;
        this.f22372i1 = f13;
        if (f13 < 0.0f) {
            f13 += 360.0f;
        }
        this.f22372i1 = f13;
    }

    private void d() {
        float f11 = (360.0f - (this.f22407z - this.A)) % 360.0f;
        this.f22364b1 = f11;
        if (f11 <= 0.0f) {
            this.f22364b1 = 360.0f;
        }
    }

    private void e(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.cs_CircularSeekBar, i11, 0);
        f(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        g();
        h();
    }

    private void f(TypedArray typedArray) {
        this.f22385q = typedArray.getDimension(r.cs_CircularSeekBar_cs_circle_x_radius, 30.0f);
        this.f22387r = typedArray.getDimension(r.cs_CircularSeekBar_cs_circle_y_radius, 30.0f);
        this.f22393v = typedArray.getDimension(r.cs_CircularSeekBar_cs_pointer_stroke_width, 14.0f);
        this.f22398w = typedArray.getDimension(r.cs_CircularSeekBar_cs_pointer_halo_width, 6.0f);
        this.f22400x = typedArray.getDimension(r.cs_CircularSeekBar_cs_pointer_halo_border_width, 0.0f);
        this.f22379p = typedArray.getDimension(r.cs_CircularSeekBar_cs_circle_stroke_width, 5.0f);
        this.f22374k = Paint.Cap.values()[typedArray.getInt(r.cs_CircularSeekBar_cs_circle_style, f22360y4)];
        this.H = typedArray.getColor(r.cs_CircularSeekBar_cs_pointer_color, A4);
        this.I = typedArray.getColor(r.cs_CircularSeekBar_cs_pointer_halo_color, B4);
        this.L = typedArray.getColor(r.cs_CircularSeekBar_cs_pointer_halo_color_ontouch, C4);
        int i11 = r.cs_CircularSeekBar_cs_circle_color;
        this.M = typedArray.getColor(i11, -12303292);
        this.Q = typedArray.getColor(r.cs_CircularSeekBar_cs_circle_progress_color, f22361z4);
        this.P = typedArray.getColor(r.cs_CircularSeekBar_cs_circle_fill, 0);
        this.f22403x4 = typedArray.getBoolean(i11, false);
        this.W = Color.alpha(this.I);
        int i12 = typedArray.getInt(r.cs_CircularSeekBar_cs_pointer_alpha_ontouch, 100);
        this.f22380p0 = i12;
        if (i12 > 255 || i12 < 0) {
            this.f22380p0 = 100;
        }
        this.f22405y1 = typedArray.getInt(r.cs_CircularSeekBar_cs_max, 100);
        this.M1 = typedArray.getInt(r.cs_CircularSeekBar_cs_progress, 0);
        this.f22365b2 = typedArray.getBoolean(r.cs_CircularSeekBar_cs_use_custom_radii, false);
        this.f22373i2 = typedArray.getBoolean(r.cs_CircularSeekBar_cs_maintain_equal_circle, true);
        this.f22382p2 = typedArray.getBoolean(r.cs_CircularSeekBar_cs_move_outside_circle, false);
        this.f22395v2 = typedArray.getBoolean(r.cs_CircularSeekBar_cs_lock_enabled, true);
        this.f22389s = typedArray.getBoolean(r.cs_CircularSeekBar_cs_disable_pointer, false);
        this.V1 = typedArray.getBoolean(r.cs_CircularSeekBar_cs_negative_enabled, false);
        this.f22377o = false;
        this.f22407z = ((typedArray.getFloat(r.cs_CircularSeekBar_cs_start_angle, 270.0f) % 360.0f) + 360.0f) % 360.0f;
        float f11 = ((typedArray.getFloat(r.cs_CircularSeekBar_cs_end_angle, 270.0f) % 360.0f) + 360.0f) % 360.0f;
        this.A = f11;
        float f12 = this.f22407z;
        if (f12 != f11) {
            this.V1 = false;
        }
        if (f12 % 360.0f == f11 % 360.0f) {
            this.A = f11 - 0.1f;
        }
        float f13 = ((typedArray.getFloat(r.cs_CircularSeekBar_cs_pointer_angle, 0.0f) % 360.0f) + 360.0f) % 360.0f;
        this.f22404y = f13;
        if (f13 == 0.0f) {
            this.f22404y = 0.1f;
        }
        if (this.f22389s) {
            this.f22393v = 0.0f;
            this.f22398w = 0.0f;
            this.f22400x = 0.0f;
        }
    }

    private void g() {
        Paint paint = new Paint();
        this.f22366c = paint;
        paint.setAntiAlias(true);
        this.f22366c.setDither(true);
        this.f22366c.setColor(this.M);
        this.f22366c.setStrokeWidth(this.f22379p);
        this.f22366c.setStyle(Paint.Style.STROKE);
        this.f22366c.setStrokeJoin(Paint.Join.ROUND);
        this.f22366c.setStrokeCap(this.f22374k);
        Paint paint2 = new Paint();
        this.f22367d = paint2;
        paint2.setAntiAlias(true);
        this.f22367d.setDither(true);
        this.f22367d.setColor(this.P);
        this.f22367d.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f22368e = paint3;
        paint3.setAntiAlias(true);
        this.f22368e.setDither(true);
        this.f22368e.setColor(this.Q);
        this.f22368e.setStrokeWidth(this.f22379p);
        this.f22368e.setStyle(Paint.Style.STROKE);
        this.f22368e.setStrokeJoin(Paint.Join.ROUND);
        this.f22368e.setStrokeCap(this.f22374k);
        Paint paint4 = new Paint();
        this.f22369f = paint4;
        paint4.setAntiAlias(true);
        this.f22369f.setDither(true);
        this.f22369f.setColor(this.H);
        this.f22369f.setStrokeWidth(this.f22393v);
        this.f22369f.setStyle(Paint.Style.STROKE);
        this.f22369f.setStrokeJoin(Paint.Join.ROUND);
        this.f22369f.setStrokeCap(this.f22374k);
        Paint paint5 = new Paint();
        this.f22370g = paint5;
        paint5.set(this.f22369f);
        this.f22370g.setColor(this.I);
        this.f22370g.setAlpha(this.W);
        this.f22370g.setStrokeWidth(this.f22393v + (this.f22398w * 2.0f));
        Paint paint6 = new Paint();
        this.f22371i = paint6;
        paint6.set(this.f22369f);
        this.f22371i.setStrokeWidth(this.f22400x);
        this.f22371i.setStyle(Paint.Style.STROKE);
    }

    private void h() {
        this.f22381p1 = new Path();
        this.f22394v1 = new Path();
        this.f22401x1 = new Path();
    }

    private void i() {
        d();
        a();
        c();
        k();
        j();
        b();
    }

    private void j() {
        float f11;
        if (!this.f22377o) {
            this.f22381p1.reset();
            this.f22381p1.addArc(this.B, this.f22407z, this.f22364b1);
            float f12 = this.f22407z;
            float f13 = this.f22404y;
            float f14 = f12 - (f13 / 2.0f);
            float f15 = this.f22372i1 + f13;
            f11 = f15 < 360.0f ? f15 : 359.9f;
            this.f22394v1.reset();
            this.f22394v1.addArc(this.B, f14, f11);
            float f16 = this.f22392u4 - (this.f22404y / 2.0f);
            this.f22401x1.reset();
            this.f22401x1.addArc(this.B, f16, this.f22404y);
            return;
        }
        this.f22381p1.reset();
        Path path = this.f22381p1;
        RectF rectF = this.B;
        float f17 = this.f22407z;
        float f18 = this.f22364b1;
        path.addArc(rectF, f17 - f18, f18);
        float f19 = this.f22407z;
        float f21 = this.f22372i1;
        float f22 = this.f22404y;
        float f23 = (f19 - f21) - (f22 / 2.0f);
        float f24 = f21 + f22;
        f11 = f24 < 360.0f ? f24 : 359.9f;
        this.f22394v1.reset();
        this.f22394v1.addArc(this.B, f23, f11);
        float f25 = this.f22392u4 - (this.f22404y / 2.0f);
        this.f22401x1.reset();
        this.f22401x1.addArc(this.B, f25, this.f22404y);
    }

    private void k() {
        RectF rectF = this.B;
        float f11 = this.f22390s4;
        float f12 = this.f22391t4;
        rectF.set(-f11, -f12, f11, f12);
    }

    private void setProgressBasedOnAngle(float f11) {
        this.f22392u4 = f11;
        c();
        this.M1 = (this.f22405y1 * this.f22372i1) / this.f22364b1;
    }

    public int getCircleColor() {
        return this.M;
    }

    public int getCircleFillColor() {
        return this.P;
    }

    public int getCircleProgressColor() {
        return this.Q;
    }

    public float getCircleStrokeWidth() {
        return this.f22379p;
    }

    public Paint.Cap getCircleStyle() {
        return this.f22374k;
    }

    public float getEndAngle() {
        return this.A;
    }

    public synchronized float getMax() {
        return this.f22405y1;
    }

    public RectF getPathCircle() {
        return this.B;
    }

    public int getPointerAlpha() {
        return this.W;
    }

    public int getPointerAlphaOnTouch() {
        return this.f22380p0;
    }

    public float getPointerAngle() {
        return this.f22404y;
    }

    public int getPointerColor() {
        return this.H;
    }

    public int getPointerHaloColor() {
        return this.I;
    }

    public float getPointerStrokeWidth() {
        return this.f22393v;
    }

    public float getProgress() {
        float f11 = (this.f22405y1 * this.f22372i1) / this.f22364b1;
        return this.f22377o ? -f11 : f11;
    }

    public float getStartAngle() {
        return this.f22407z;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getWidth() / 2, getHeight() / 2);
        canvas.drawPath(this.f22381p1, this.f22366c);
        canvas.drawPath(this.f22394v1, this.f22368e);
        canvas.drawPath(this.f22381p1, this.f22367d);
        if (this.f22389s) {
            return;
        }
        if (this.V2) {
            canvas.drawPath(this.f22401x1, this.f22370g);
        }
        canvas.drawPath(this.f22401x1, this.f22369f);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), i12);
        int defaultSize2 = View.getDefaultSize(getSuggestedMinimumWidth(), i11);
        if (defaultSize == 0) {
            defaultSize = defaultSize2;
        }
        if (defaultSize2 == 0) {
            defaultSize2 = defaultSize;
        }
        if (this.f22373i2) {
            int iMin = Math.min(defaultSize2, defaultSize);
            setMeasuredDimension(iMin, iMin);
        } else {
            setMeasuredDimension(defaultSize2, defaultSize);
        }
        float fMax = Math.max(this.f22379p / 2.0f, (this.f22393v / 2.0f) + this.f22398w + this.f22400x);
        float f11 = (defaultSize / 2.0f) - fMax;
        this.f22391t4 = f11;
        float f12 = (defaultSize2 / 2.0f) - fMax;
        this.f22390s4 = f12;
        if (this.f22365b2) {
            float f13 = this.f22387r;
            if (f13 - fMax < f11) {
                this.f22391t4 = f13 - fMax;
            }
            float f14 = this.f22385q;
            if (f14 - fMax < f12) {
                this.f22390s4 = f14 - fMax;
            }
        }
        if (this.f22373i2) {
            float fMin = Math.min(this.f22391t4, this.f22390s4);
            this.f22391t4 = fMin;
            this.f22390s4 = fMin;
        }
        i();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("PARENT"));
        this.f22405y1 = bundle.getFloat("MAX");
        this.M1 = bundle.getFloat("PROGRESS");
        this.M = bundle.getInt("mCircleColor");
        this.Q = bundle.getInt("mCircleProgressColor");
        this.H = bundle.getInt("mPointerColor");
        this.I = bundle.getInt("mPointerHaloColor");
        this.L = bundle.getInt("mPointerHaloColorOnTouch");
        this.W = bundle.getInt("mPointerAlpha");
        this.f22380p0 = bundle.getInt("mPointerAlphaOnTouch");
        this.f22404y = bundle.getFloat("mPointerAngle");
        this.f22395v2 = bundle.getBoolean("lockEnabled");
        this.f22389s = bundle.getBoolean("mDisablePointer");
        this.V1 = bundle.getBoolean("negativeEnabled");
        this.f22377o = bundle.getBoolean("isInNegativeHalf");
        this.f22374k = Paint.Cap.values()[bundle.getInt("mCircleStyle")];
        g();
        i();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("PARENT", parcelableOnSaveInstanceState);
        bundle.putFloat("MAX", this.f22405y1);
        bundle.putFloat("PROGRESS", this.M1);
        bundle.putInt("mCircleColor", this.M);
        bundle.putInt("mCircleProgressColor", this.Q);
        bundle.putInt("mPointerColor", this.H);
        bundle.putInt("mPointerHaloColor", this.I);
        bundle.putInt("mPointerHaloColorOnTouch", this.L);
        bundle.putInt("mPointerAlpha", this.W);
        bundle.putInt("mPointerAlphaOnTouch", this.f22380p0);
        bundle.putFloat("mPointerAngle", this.f22404y);
        bundle.putBoolean("mDisablePointer", this.f22389s);
        bundle.putBoolean("lockEnabled", this.f22395v2);
        bundle.putBoolean("negativeEnabled", this.V1);
        bundle.putBoolean("isInNegativeHalf", this.f22377o);
        bundle.putInt("mCircleStyle", this.f22374k.ordinal());
        return bundle;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f11;
        boolean z11;
        if (!this.f22389s && isEnabled()) {
            float x11 = motionEvent.getX() - (getWidth() / 2);
            float y11 = motionEvent.getY() - (getHeight() / 2);
            float fSqrt = (float) Math.sqrt(Math.pow(this.B.centerX() - x11, 2.0d) + Math.pow(this.B.centerY() - y11, 2.0d));
            float f12 = this.f22362a * 48.0f;
            float f13 = this.f22379p;
            float f14 = f13 < f12 ? f12 / 2.0f : f13 / 2.0f;
            float fMax = Math.max(this.f22391t4, this.f22390s4) + f14;
            float fMin = Math.min(this.f22391t4, this.f22390s4) - f14;
            float fAtan2 = (float) (((Math.atan2(y11, x11) / 3.141592653589793d) * 180.0d) % 360.0d);
            if (fAtan2 < 0.0f) {
                fAtan2 += 360.0f;
            }
            float f15 = fAtan2 - this.f22407z;
            this.f22383p3 = f15;
            if (f15 < 0.0f) {
                f15 += 360.0f;
            }
            this.f22383p3 = f15;
            this.f22396v3 = 360.0f - f15;
            float f16 = fAtan2 - this.A;
            this.f22375m4 = f16;
            if (f16 < 0.0f) {
                f16 += 360.0f;
            }
            this.f22375m4 = f16;
            this.f22376n4 = 360.0f - f16;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    this.f22370g.setAlpha(this.W);
                    this.f22370g.setColor(this.I);
                    if (!this.V2) {
                        return false;
                    }
                    this.V2 = false;
                    invalidate();
                    a aVar = this.f22399w4;
                    if (aVar != null) {
                        aVar.b(this);
                    }
                } else if (action != 2) {
                    if (action == 3) {
                        this.f22370g.setAlpha(this.W);
                        this.f22370g.setColor(this.I);
                        this.V2 = false;
                        invalidate();
                    }
                } else {
                    if (!this.V2) {
                        return false;
                    }
                    float f17 = this.f22364b1;
                    float f18 = f17 / 3.0f;
                    float f19 = this.f22392u4 - this.f22407z;
                    if (f19 < 0.0f) {
                        f19 += 360.0f;
                    }
                    float f21 = this.f22383p3;
                    boolean z12 = f21 < f18;
                    boolean z13 = this.f22376n4 < f18;
                    boolean z14 = f19 < f18;
                    boolean z15 = f19 > f17 - f18;
                    float f22 = this.M1;
                    float f23 = this.f22405y1;
                    boolean z16 = f22 < f23 / 3.0f;
                    if (f22 > (f23 / 3.0f) * 2.0f) {
                        if (z14) {
                            if (z12) {
                                this.f22406y2 = false;
                            } else if (z13) {
                                this.f22406y2 = true;
                                this.f22402x2 = false;
                            }
                        } else if (z15) {
                            if (z13) {
                                this.f22406y2 = false;
                            } else if (z12) {
                                this.f22406y2 = true;
                                this.f22402x2 = false;
                            }
                        }
                    } else if (z16 && this.V1) {
                        if (z12) {
                            this.f22377o = false;
                        } else if (z13) {
                            this.f22377o = true;
                        }
                    } else if (z16 && !this.V1 && z14) {
                        if (z12) {
                            this.f22402x2 = false;
                        } else if (z13) {
                            this.f22402x2 = true;
                            this.f22406y2 = false;
                        }
                    }
                    if (this.f22402x2 && this.f22395v2) {
                        this.M1 = 0.0f;
                        i();
                        invalidate();
                        a aVar2 = this.f22399w4;
                        if (aVar2 != null) {
                            aVar2.c(this, getProgress(), true);
                        }
                    } else if (this.f22406y2 && this.f22395v2) {
                        this.M1 = f23;
                        i();
                        invalidate();
                        a aVar3 = this.f22399w4;
                        if (aVar3 != null) {
                            aVar3.c(this, getProgress(), true);
                        }
                    } else if (this.f22382p2 || fSqrt <= fMax) {
                        if (f21 <= f17) {
                            setProgressBasedOnAngle(fAtan2);
                        }
                        i();
                        invalidate();
                        a aVar4 = this.f22399w4;
                        if (aVar4 != null) {
                            aVar4.c(this, getProgress(), true);
                        }
                    }
                    this.f22378o4 = this.f22383p3;
                }
                z11 = true;
            } else {
                float fMax2 = Math.max((float) (((double) (this.f22393v * 180.0f)) / (((double) Math.max(this.f22391t4, this.f22390s4)) * 3.141592653589793d)), this.f22404y / 2.0f);
                float f24 = this.f22392u4;
                float f25 = fAtan2 - f24;
                this.f22384p4 = f25;
                if (f25 < 0.0f) {
                    f11 = 360.0f;
                    f25 += 360.0f;
                } else {
                    f11 = 360.0f;
                }
                this.f22384p4 = f25;
                float f26 = f11 - f25;
                this.f22386q4 = f26;
                if (fSqrt >= fMin && fSqrt <= fMax && (f25 <= fMax2 || f26 <= fMax2)) {
                    setProgressBasedOnAngle(f24);
                    this.f22378o4 = this.f22383p3;
                    this.f22388r4 = true;
                    this.f22370g.setAlpha(this.f22380p0);
                    this.f22370g.setColor(this.L);
                    i();
                    invalidate();
                    a aVar5 = this.f22399w4;
                    if (aVar5 != null) {
                        aVar5.a(this);
                    }
                    this.V2 = true;
                    this.f22406y2 = false;
                    this.f22402x2 = false;
                    z11 = true;
                } else {
                    if (this.f22383p3 > this.f22364b1) {
                        this.V2 = false;
                        return false;
                    }
                    if (fSqrt < fMin || fSqrt > fMax) {
                        this.V2 = false;
                    } else {
                        if (this.f22403x4) {
                            this.V2 = false;
                            return false;
                        }
                        setProgressBasedOnAngle(fAtan2);
                        this.f22378o4 = this.f22383p3;
                        this.f22388r4 = true;
                        this.f22370g.setAlpha(this.f22380p0);
                        this.f22370g.setColor(this.L);
                        i();
                        invalidate();
                        a aVar6 = this.f22399w4;
                        if (aVar6 != null) {
                            aVar6.a(this);
                            z11 = true;
                            this.f22399w4.c(this, getProgress(), true);
                        } else {
                            z11 = true;
                        }
                        this.V2 = z11;
                        this.f22406y2 = false;
                        this.f22402x2 = false;
                    }
                }
            }
            if (motionEvent.getAction() == 2 && getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(z11);
            }
            return z11;
        }
        return false;
    }

    public void setCircleColor(int i11) {
        this.M = i11;
        this.f22366c.setColor(i11);
        invalidate();
    }

    public void setCircleFillColor(int i11) {
        this.P = i11;
        this.f22367d.setColor(i11);
        invalidate();
    }

    public void setCircleProgressColor(int i11) {
        this.Q = i11;
        this.f22368e.setColor(i11);
        invalidate();
    }

    public void setCircleStrokeWidth(float f11) {
        this.f22379p = f11;
        g();
        i();
        invalidate();
    }

    public void setCircleStyle(Paint.Cap cap) {
        this.f22374k = cap;
        g();
        i();
        invalidate();
    }

    public void setEndAngle(float f11) {
        this.A = f11;
        if (this.f22407z % 360.0f == f11 % 360.0f) {
            this.A = f11 - 0.1f;
        }
        i();
        invalidate();
    }

    public void setLockEnabled(boolean z11) {
        this.f22395v2 = z11;
    }

    public void setMax(float f11) {
        if (f11 > 0.0f) {
            if (f11 <= this.M1) {
                this.M1 = 0.0f;
                a aVar = this.f22399w4;
                if (aVar != null) {
                    aVar.c(this, this.f22377o ? -0.0f : 0.0f, false);
                }
            }
            this.f22405y1 = f11;
            i();
            invalidate();
        }
    }

    public void setNegativeEnabled(boolean z11) {
        this.V1 = z11;
    }

    public void setOnSeekBarChangeListener(a aVar) {
        this.f22399w4 = aVar;
    }

    public void setPointerAlpha(int i11) {
        if (i11 < 0 || i11 > 255) {
            return;
        }
        this.W = i11;
        this.f22370g.setAlpha(i11);
        invalidate();
    }

    public void setPointerAlphaOnTouch(int i11) {
        if (i11 < 0 || i11 > 255) {
            return;
        }
        this.f22380p0 = i11;
    }

    public void setPointerAngle(float f11) {
        float f12 = ((f11 % 360.0f) + 360.0f) % 360.0f;
        if (f12 == 0.0f) {
            f12 = 0.1f;
        }
        if (f12 != this.f22404y) {
            this.f22404y = f12;
            i();
            invalidate();
        }
    }

    public void setPointerColor(int i11) {
        this.H = i11;
        this.f22369f.setColor(i11);
        invalidate();
    }

    public void setPointerHaloColor(int i11) {
        this.I = i11;
        this.f22370g.setColor(i11);
        invalidate();
    }

    public void setPointerStrokeWidth(float f11) {
        this.f22393v = f11;
        g();
        i();
        invalidate();
    }

    public void setProgress(float f11) {
        if (this.M1 != f11) {
            if (!this.V1) {
                this.M1 = f11;
            } else if (f11 < 0.0f) {
                this.M1 = -f11;
                this.f22377o = true;
            } else {
                this.M1 = f11;
                this.f22377o = false;
            }
            a aVar = this.f22399w4;
            if (aVar != null) {
                aVar.c(this, f11, false);
            }
            i();
            invalidate();
        }
    }

    public void setStartAngle(float f11) {
        this.f22407z = f11;
        float f12 = f11 % 360.0f;
        float f13 = this.A;
        if (f12 == f13 % 360.0f) {
            this.A = f13 - 0.1f;
        }
        i();
        invalidate();
    }

    public CircularSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22362a = getResources().getDisplayMetrics().density;
        this.f22363b = 48.0f;
        this.B = new RectF();
        this.H = A4;
        this.I = B4;
        this.L = C4;
        this.M = -12303292;
        this.P = 0;
        this.Q = f22361z4;
        this.W = BR.mapName;
        this.f22380p0 = 100;
        this.f22395v2 = true;
        this.f22402x2 = true;
        this.f22406y2 = false;
        this.V2 = false;
        this.f22397v4 = new float[2];
        e(attributeSet, 0);
    }

    public CircularSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22362a = getResources().getDisplayMetrics().density;
        this.f22363b = 48.0f;
        this.B = new RectF();
        this.H = A4;
        this.I = B4;
        this.L = C4;
        this.M = -12303292;
        this.P = 0;
        this.Q = f22361z4;
        this.W = BR.mapName;
        this.f22380p0 = 100;
        this.f22395v2 = true;
        this.f22402x2 = true;
        this.f22406y2 = false;
        this.V2 = false;
        this.f22397v4 = new float[2];
        e(attributeSet, i11);
    }
}
