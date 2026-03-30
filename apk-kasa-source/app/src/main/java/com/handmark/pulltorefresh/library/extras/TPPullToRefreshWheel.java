package com.handmark.pulltorefresh.library.extras;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* JADX INFO: loaded from: classes2.dex */
public class TPPullToRefreshWheel extends View {
    private RectF A;
    private float B;
    private long H;
    private boolean I;
    private float L;
    private float M;
    private boolean P;
    private boolean Q;
    private boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9519g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9520i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double f9521k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private double f9522o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private double f9523p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f9524p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f9525q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f9526r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9527s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f9528v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9529w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f9530x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Paint f9531y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Paint f9532z;

    static class WheelSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<WheelSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f9533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f9534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f9535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f9536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f9538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9539g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f9540i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f9541k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f9542o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f9543p;

        static class a implements Parcelable.Creator<WheelSavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public WheelSavedState createFromParcel(Parcel parcel) {
                return new WheelSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public WheelSavedState[] newArray(int i11) {
                return new WheelSavedState[i11];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeFloat(this.f9533a);
            parcel.writeFloat(this.f9534b);
            parcel.writeByte(this.f9535c ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.f9536d);
            parcel.writeInt(this.f9537e);
            parcel.writeInt(this.f9538f);
            parcel.writeInt(this.f9539g);
            parcel.writeInt(this.f9540i);
            parcel.writeInt(this.f9541k);
            parcel.writeByte(this.f9542o ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f9543p ? (byte) 1 : (byte) 0);
        }

        WheelSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private WheelSavedState(Parcel parcel) {
            super(parcel);
            this.f9533a = parcel.readFloat();
            this.f9534b = parcel.readFloat();
            this.f9535c = parcel.readByte() != 0;
            this.f9536d = parcel.readFloat();
            this.f9537e = parcel.readInt();
            this.f9538f = parcel.readInt();
            this.f9539g = parcel.readInt();
            this.f9540i = parcel.readInt();
            this.f9541k = parcel.readInt();
            this.f9542o = parcel.readByte() != 0;
            this.f9543p = parcel.readByte() != 0;
        }
    }

    public interface b {
    }

    public TPPullToRefreshWheel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9513a = 16;
        this.f9514b = SubsamplingScaleImageView.ORIENTATION_270;
        this.f9515c = 200L;
        this.f9516d = 360;
        this.f9517e = 25;
        this.f9518f = 2;
        this.f9519g = 2;
        this.f9520i = false;
        this.f9521k = 0.0d;
        this.f9522o = 460.0d;
        this.f9523p = 0.0d;
        this.f9525q = 0.0f;
        this.f9526r = 0.0f;
        this.f9527s = true;
        this.f9528v = 0L;
        this.f9529w = -11809834;
        this.f9530x = 16777215;
        this.f9531y = new Paint();
        this.f9532z = new Paint();
        this.A = new RectF();
        this.B = 230.0f;
        this.H = 0L;
        this.L = 0.0f;
        this.M = 0.0f;
        this.P = false;
        this.W = false;
        this.f9524p0 = false;
        b();
        f();
    }

    private void a(long j11) {
        if (this.f9523p == 0.0d) {
            this.f9523p = this.f9521k;
        }
        double d11 = this.f9523p + j11;
        this.f9523p = d11;
        double d12 = this.f9522o;
        if (d11 >= d12) {
            this.f9523p = d12;
        }
        this.f9526r = ((((float) Math.cos(((this.f9523p / d12) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f) * 344.0f;
    }

    private void b() {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f9518f = (int) TypedValue.applyDimension(1, this.f9518f, displayMetrics);
        this.f9519g = (int) TypedValue.applyDimension(1, this.f9519g, displayMetrics);
        this.f9517e = (int) TypedValue.applyDimension(1, this.f9517e, displayMetrics);
    }

    @TargetApi(17)
    private void f() {
        this.Q = Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    private void g(int i11, int i12) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (this.f9520i) {
            int i13 = this.f9518f;
            this.A = new RectF(paddingLeft + i13, paddingTop + i13, (i11 - paddingRight) - i13, (i12 - paddingBottom) - i13);
            return;
        }
        int i14 = (i11 - paddingLeft) - paddingRight;
        int iMin = Math.min(Math.min(i14, (i12 - paddingBottom) - paddingTop), (this.f9517e * 2) - (this.f9518f * 2));
        int i15 = ((i14 - iMin) / 2) + paddingLeft;
        int i16 = ((((i12 - paddingTop) - paddingBottom) - iMin) / 2) + paddingTop;
        int i17 = this.f9518f;
        this.A = new RectF(i15 + i17, i16 + i17, (i15 + iMin) - i17, (i16 + iMin) - i17);
    }

    private void h() {
        this.f9531y.setColor(this.f9529w);
        this.f9531y.setAntiAlias(true);
        this.f9531y.setStyle(Paint.Style.STROKE);
        this.f9531y.setStrokeWidth(this.f9518f);
        this.f9532z.setColor(this.f9530x);
        this.f9532z.setAntiAlias(true);
        this.f9532z.setStyle(Paint.Style.STROKE);
        this.f9532z.setStrokeWidth(this.f9519g);
    }

    private void k(long j11) {
        long j12 = this.f9528v;
        if (j12 < 200) {
            this.f9528v = j12 + j11;
            return;
        }
        double d11 = this.f9521k + j11;
        this.f9521k = d11;
        double d12 = this.f9522o;
        if (d11 > d12) {
            this.f9521k = d11 - d12;
            this.f9528v = 0L;
            this.f9527s = !this.f9527s;
        }
        float fCos = (((float) Math.cos(((this.f9521k / d12) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
        if (this.f9527s) {
            this.f9525q = fCos * 254.0f;
            return;
        }
        float f11 = (1.0f - fCos) * 254.0f;
        this.L += this.f9525q - f11;
        this.f9525q = f11;
    }

    public int getBarColor() {
        return this.f9529w;
    }

    public int getBarWidth() {
        return this.f9518f;
    }

    public int getCircleRadius() {
        return this.f9517e;
    }

    public float getProgress() {
        if (this.P) {
            return -1.0f;
        }
        return this.L / 360.0f;
    }

    public int getRimColor() {
        return this.f9530x;
    }

    public int getRimWidth() {
        return this.f9519g;
    }

    public float getSpinSpeed() {
        return this.B / 360.0f;
    }

    public void i() {
        this.H = SystemClock.uptimeMillis();
        this.P = true;
        invalidate();
    }

    public void j() {
        this.P = false;
        this.W = false;
        this.L = 0.0f;
        this.M = 0.0f;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f11;
        super.onDraw(canvas);
        if (this.W) {
            canvas.drawArc(this.A, 360.0f, 360.0f, false, this.f9531y);
            return;
        }
        canvas.drawArc(this.A, 360.0f, 360.0f, false, this.f9532z);
        if (this.Q) {
            boolean z11 = true;
            if (this.P) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.H;
                float f12 = (jUptimeMillis * this.B) / 1000.0f;
                k(jUptimeMillis);
                float f13 = this.L + f12;
                this.L = f13;
                if (f13 > 360.0f) {
                    this.L = f13 - 360.0f;
                    d(-1.0f);
                }
                this.H = SystemClock.uptimeMillis();
                float f14 = this.L - 90.0f;
                float f15 = this.f9525q + 16.0f;
                if (isInEditMode()) {
                    f14 = 0.0f;
                    f15 = 135.0f;
                }
                canvas.drawArc(this.A, f14, f15, false, this.f9531y);
            } else if (this.f9524p0) {
                long jUptimeMillis2 = SystemClock.uptimeMillis() - this.H;
                float f16 = this.L + ((jUptimeMillis2 * this.B) / 1000.0f);
                this.L = f16;
                if (f16 > 360.0f) {
                    this.L = f16 - 360.0f;
                }
                float f17 = this.f9525q + 16.0f;
                a(jUptimeMillis2);
                float f18 = f17 + this.f9526r;
                if (isInEditMode()) {
                    f18 = 360.0f;
                }
                if (f18 >= 360.0f) {
                    f11 = 360.0f;
                    z11 = false;
                } else {
                    f11 = f18;
                }
                e(f11);
                this.H = SystemClock.uptimeMillis();
                canvas.drawArc(this.A, this.L - 90.0f, f11, false, this.f9531y);
            } else {
                float f19 = this.L;
                if (f19 != this.M) {
                    this.L = Math.min(this.L + (((SystemClock.uptimeMillis() - this.H) / 1000.0f) * this.B), this.M);
                } else {
                    z11 = false;
                }
                if (f19 != this.L) {
                    c();
                }
                canvas.drawArc(this.A, -90.0f, isInEditMode() ? 360.0f : this.L, false, this.f9531y);
            }
            if (z11) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int paddingLeft = this.f9517e + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f9517e + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode == 1073741824) {
            paddingLeft = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingLeft = Math.min(paddingLeft, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingTop = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingTop = Math.min(paddingTop, size2);
        }
        setMeasuredDimension(paddingLeft, paddingTop);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof WheelSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        WheelSavedState wheelSavedState = (WheelSavedState) parcelable;
        super.onRestoreInstanceState(wheelSavedState.getSuperState());
        this.L = wheelSavedState.f9533a;
        this.M = wheelSavedState.f9534b;
        this.P = wheelSavedState.f9535c;
        this.B = wheelSavedState.f9536d;
        this.f9518f = wheelSavedState.f9537e;
        this.f9529w = wheelSavedState.f9538f;
        this.f9519g = wheelSavedState.f9539g;
        this.f9530x = wheelSavedState.f9540i;
        this.f9517e = wheelSavedState.f9541k;
        this.I = wheelSavedState.f9542o;
        this.f9520i = wheelSavedState.f9543p;
        this.H = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        WheelSavedState wheelSavedState = new WheelSavedState(super.onSaveInstanceState());
        wheelSavedState.f9533a = this.L;
        wheelSavedState.f9534b = this.M;
        wheelSavedState.f9535c = this.P;
        wheelSavedState.f9536d = this.B;
        wheelSavedState.f9537e = this.f9518f;
        wheelSavedState.f9538f = this.f9529w;
        wheelSavedState.f9539g = this.f9519g;
        wheelSavedState.f9540i = this.f9530x;
        wheelSavedState.f9541k = this.f9517e;
        wheelSavedState.f9542o = this.I;
        wheelSavedState.f9543p = this.f9520i;
        return wheelSavedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        g(i11, i12);
        h();
        invalidate();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (i11 == 0) {
            this.H = SystemClock.uptimeMillis();
        }
    }

    public void setBarColor(int i11) {
        this.f9529w = i11;
        h();
        if (this.P) {
            return;
        }
        invalidate();
    }

    public void setBarColorAfter(int i11) {
        this.f9529w = i11;
        h();
        this.W = true;
        if (this.P) {
            return;
        }
        invalidate();
    }

    public void setBarWidth(int i11) {
        this.f9518f = i11;
        if (this.P) {
            return;
        }
        invalidate();
    }

    public void setCallback(b bVar) {
        if (this.P) {
            return;
        }
        c();
    }

    public void setCircleRadius(int i11) {
        this.f9517e = i11;
        if (this.P) {
            return;
        }
        invalidate();
    }

    public void setInstantProgress(float f11) {
        if (this.P) {
            this.L = 0.0f;
            this.P = false;
        }
        if (f11 > 1.0f) {
            f11 -= 1.0f;
        } else if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f11 == this.M) {
            return;
        }
        float fMin = Math.min(f11 * 360.0f, 360.0f);
        this.M = fMin;
        this.L = fMin;
        this.H = SystemClock.uptimeMillis();
        invalidate();
    }

    public void setLinearProgress(boolean z11) {
        this.I = z11;
        if (this.P) {
            return;
        }
        invalidate();
    }

    public void setProgress(float f11) {
        if (this.P) {
            this.P = false;
            c();
        }
        if (f11 > 1.0f) {
            f11 -= 1.0f;
        } else if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        float f12 = this.M;
        if (f11 == f12) {
            return;
        }
        if (this.L == f12) {
            this.H = SystemClock.uptimeMillis();
        }
        this.M = Math.min(f11 * 360.0f, 360.0f);
        invalidate();
    }

    public void setRimColor(int i11) {
        this.f9530x = i11;
        h();
        if (this.P) {
            return;
        }
        invalidate();
    }

    public void setRimWidth(int i11) {
        this.f9519g = i11;
        if (this.P) {
            return;
        }
        invalidate();
    }

    public void setSlowAll() {
        if (this.P) {
            this.P = false;
        }
        this.f9524p0 = true;
        invalidate();
    }

    public void setSpinSpeed(float f11) {
        this.B = f11 * 360.0f;
    }

    private void c() {
    }

    private void d(float f11) {
    }

    private void e(float f11) {
    }

    public TPPullToRefreshWheel(Context context) {
        super(context);
        this.f9513a = 16;
        this.f9514b = SubsamplingScaleImageView.ORIENTATION_270;
        this.f9515c = 200L;
        this.f9516d = 360;
        this.f9517e = 25;
        this.f9518f = 2;
        this.f9519g = 2;
        this.f9520i = false;
        this.f9521k = 0.0d;
        this.f9522o = 460.0d;
        this.f9523p = 0.0d;
        this.f9525q = 0.0f;
        this.f9526r = 0.0f;
        this.f9527s = true;
        this.f9528v = 0L;
        this.f9529w = -11809834;
        this.f9530x = 16777215;
        this.f9531y = new Paint();
        this.f9532z = new Paint();
        this.A = new RectF();
        this.B = 230.0f;
        this.H = 0L;
        this.L = 0.0f;
        this.M = 0.0f;
        this.P = false;
        this.W = false;
        this.f9524p0 = false;
        f();
    }
}
