package com.tplink.libtpcontrols;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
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

/* JADX INFO: loaded from: classes6.dex */
public class TPProgressWheel extends View {
    private boolean A;
    private float B;
    private float H;
    private boolean I;
    private boolean L;
    private boolean M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f68472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f68476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f68477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f68478g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f68479i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f68480k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f68481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f68483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68484r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f68485s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f68486v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Paint f68487w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RectF f68488x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f68489y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f68490z;

    static class WheelSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<WheelSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f68491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f68492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f68493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f68494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f68495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f68496f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f68497g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f68498i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f68499k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f68500o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f68501p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f68502q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f68503r;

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
            parcel.writeFloat(this.f68491a);
            parcel.writeFloat(this.f68492b);
            parcel.writeByte(this.f68493c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f68494d ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f68495e ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.f68496f);
            parcel.writeInt(this.f68497g);
            parcel.writeInt(this.f68498i);
            parcel.writeInt(this.f68499k);
            parcel.writeInt(this.f68500o);
            parcel.writeInt(this.f68501p);
            parcel.writeByte(this.f68502q ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f68503r ? (byte) 1 : (byte) 0);
        }

        WheelSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private WheelSavedState(Parcel parcel) {
            super(parcel);
            this.f68491a = parcel.readFloat();
            this.f68492b = parcel.readFloat();
            this.f68493c = parcel.readByte() != 0;
            this.f68494d = parcel.readByte() != 0;
            this.f68495e = parcel.readByte() != 0;
            this.f68496f = parcel.readFloat();
            this.f68497g = parcel.readInt();
            this.f68498i = parcel.readInt();
            this.f68499k = parcel.readInt();
            this.f68500o = parcel.readInt();
            this.f68501p = parcel.readInt();
            this.f68502q = parcel.readByte() != 0;
            this.f68503r = parcel.readByte() != 0;
        }
    }

    public interface b {
    }

    public TPProgressWheel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68472a = 16;
        this.f68473b = 28;
        this.f68474c = 4;
        this.f68475d = 4;
        this.f68476e = false;
        this.f68477f = 0.0d;
        this.f68478g = 360.0d;
        this.f68479i = 0.0d;
        this.f68480k = 0.0f;
        this.f68481o = 0.0f;
        this.f68482p = true;
        this.f68483q = 0L;
        this.f68484r = -1426063361;
        this.f68485s = 0;
        this.f68486v = new Paint();
        this.f68487w = new Paint();
        this.f68488x = new RectF();
        this.f68489y = 480.0f;
        this.f68490z = 0L;
        this.B = 0.0f;
        this.H = 0.0f;
        this.I = false;
        this.M = false;
        this.P = false;
        b(context.obtainStyledAttributes(attributeSet, n.TPProgressWheel));
        f();
    }

    private void a(long j11) {
        if (this.f68479i == 0.0d) {
            this.f68479i = this.f68477f;
        }
        double d11 = this.f68479i + j11;
        this.f68479i = d11;
        double d12 = this.f68478g;
        if (d11 >= d12) {
            this.f68479i = d12;
        }
        this.f68480k = ((((float) Math.cos(((this.f68479i / d12) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f) * 344.0f;
    }

    private void b(TypedArray typedArray) {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f68474c = (int) TypedValue.applyDimension(1, this.f68474c, displayMetrics);
        this.f68475d = (int) TypedValue.applyDimension(1, this.f68475d, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.f68473b, displayMetrics);
        this.f68473b = iApplyDimension;
        this.f68473b = (int) typedArray.getDimension(n.TPProgressWheel_matProg_circleRadius, iApplyDimension);
        this.f68476e = typedArray.getBoolean(n.TPProgressWheel_matProg_fillRadius, false);
        this.f68474c = (int) typedArray.getDimension(n.TPProgressWheel_matProg_barWidth, this.f68474c);
        this.f68475d = (int) typedArray.getDimension(n.TPProgressWheel_matProg_rimWidth, this.f68475d);
        this.f68489y = typedArray.getFloat(n.TPProgressWheel_matProg_spinSpeed, this.f68489y / 360.0f) * 360.0f;
        this.f68478g = typedArray.getInt(n.TPProgressWheel_matProg_barSpinCycleTime, (int) this.f68478g);
        this.f68484r = typedArray.getColor(n.TPProgressWheel_matProg_barColor, this.f68484r);
        this.f68485s = typedArray.getColor(n.TPProgressWheel_matProg_rimColor, this.f68485s);
        this.A = typedArray.getBoolean(n.TPProgressWheel_matProg_linearProgress, false);
        if (typedArray.getBoolean(n.TPProgressWheel_matProg_progressIndeterminate, false)) {
            i();
        }
        typedArray.recycle();
    }

    @TargetApi(17)
    private void f() {
        this.L = Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    private void g(int i11, int i12) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (this.f68476e) {
            int i13 = this.f68474c;
            this.f68488x = new RectF(paddingLeft + i13, paddingTop + i13, (i11 - paddingRight) - i13, (i12 - paddingBottom) - i13);
            return;
        }
        int i14 = (i11 - paddingLeft) - paddingRight;
        int iMin = Math.min(Math.min(i14, (i12 - paddingBottom) - paddingTop), (this.f68473b * 2) - (this.f68474c * 2));
        int i15 = ((i14 - iMin) / 2) + paddingLeft;
        int i16 = ((((i12 - paddingTop) - paddingBottom) - iMin) / 2) + paddingTop;
        int i17 = this.f68474c;
        this.f68488x = new RectF(i15 + i17, i16 + i17, (i15 + iMin) - i17, (i16 + iMin) - i17);
    }

    private void h() {
        this.f68486v.setColor(this.f68484r);
        this.f68486v.setAntiAlias(true);
        this.f68486v.setStyle(Paint.Style.STROKE);
        this.f68486v.setStrokeWidth(this.f68474c);
        this.f68487w.setColor(this.f68485s);
        this.f68487w.setAntiAlias(true);
        this.f68487w.setStyle(Paint.Style.STROKE);
        this.f68487w.setStrokeWidth(this.f68475d);
    }

    private void j(long j11) {
        long j12 = this.f68483q;
        if (j12 < 120) {
            this.f68483q = j12 + j11;
            return;
        }
        double d11 = this.f68477f + j11;
        this.f68477f = d11;
        double d12 = this.f68478g;
        if (d11 > d12) {
            this.f68477f = d11 - d12;
            this.f68483q = 0L;
            this.f68482p = !this.f68482p;
        }
        float fCos = (((float) Math.cos(((this.f68477f / d12) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
        if (this.f68482p) {
            this.f68481o = fCos * 254.0f;
            return;
        }
        float f11 = (1.0f - fCos) * 254.0f;
        this.B += this.f68481o - f11;
        this.f68481o = f11;
    }

    public int getBarColor() {
        return this.f68484r;
    }

    public int getBarWidth() {
        return this.f68474c;
    }

    public int getCircleRadius() {
        return this.f68473b;
    }

    public float getProgress() {
        if (this.I) {
            return -1.0f;
        }
        return this.B / 360.0f;
    }

    public int getRimColor() {
        return this.f68485s;
    }

    public int getRimWidth() {
        return this.f68475d;
    }

    public float getSpinSpeed() {
        return this.f68489y / 360.0f;
    }

    public void i() {
        this.f68490z = SystemClock.uptimeMillis();
        this.I = true;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f11;
        float f12;
        super.onDraw(canvas);
        if (this.M) {
            canvas.drawArc(this.f68488x, 360.0f, 360.0f, false, this.f68486v);
            return;
        }
        canvas.drawArc(this.f68488x, 360.0f, 360.0f, false, this.f68487w);
        if (this.L) {
            float fPow = 0.0f;
            boolean z11 = true;
            if (this.I) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f68490z;
                float f13 = (jUptimeMillis * this.f68489y) / 1000.0f;
                j(jUptimeMillis);
                float f14 = this.B + f13;
                this.B = f14;
                if (f14 > 360.0f) {
                    this.B = f14 - 360.0f;
                    d(-1.0f);
                }
                this.f68490z = SystemClock.uptimeMillis();
                float f15 = this.B - 90.0f;
                float f16 = this.f68481o + 16.0f;
                if (isInEditMode()) {
                    f16 = 135.0f;
                    f12 = 0.0f;
                } else {
                    f12 = f15;
                }
                canvas.drawArc(this.f68488x, f12, f16, false, this.f68486v);
            } else if (this.P) {
                long jUptimeMillis2 = SystemClock.uptimeMillis() - this.f68490z;
                float f17 = this.B + ((jUptimeMillis2 * this.f68489y) / 1000.0f);
                this.B = f17;
                if (f17 > 360.0f) {
                    this.B = f17 - 360.0f;
                }
                float f18 = this.f68481o + 16.0f;
                a(jUptimeMillis2);
                float f19 = f18 + this.f68480k;
                if (isInEditMode()) {
                    f19 = 360.0f;
                }
                if (f19 >= 360.0f) {
                    f11 = 360.0f;
                    z11 = false;
                } else {
                    f11 = f19;
                }
                e(f11);
                this.f68490z = SystemClock.uptimeMillis();
                canvas.drawArc(this.f68488x, this.B - 90.0f, f11, false, this.f68486v);
            } else {
                float f21 = this.B;
                if (f21 != this.H) {
                    this.B = Math.min(this.B + (((SystemClock.uptimeMillis() - this.f68490z) / 1000.0f) * this.f68489y), this.H);
                } else {
                    z11 = false;
                }
                if (f21 != this.B) {
                    c();
                }
                float fPow2 = this.B;
                if (!this.A) {
                    fPow = ((float) (1.0d - Math.pow(1.0f - (fPow2 / 360.0f), 4.0f))) * 360.0f;
                    fPow2 = ((float) (1.0d - Math.pow(1.0f - (this.B / 360.0f), 2.0f))) * 360.0f;
                }
                canvas.drawArc(this.f68488x, fPow - 90.0f, isInEditMode() ? 360.0f : fPow2, false, this.f68486v);
            }
            if (z11) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int paddingLeft = this.f68473b + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f68473b + getPaddingTop() + getPaddingBottom();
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
        this.B = wheelSavedState.f68491a;
        this.H = wheelSavedState.f68492b;
        this.I = wheelSavedState.f68493c;
        this.M = wheelSavedState.f68494d;
        this.P = wheelSavedState.f68495e;
        this.f68489y = wheelSavedState.f68496f;
        this.f68474c = wheelSavedState.f68497g;
        this.f68484r = wheelSavedState.f68498i;
        this.f68475d = wheelSavedState.f68499k;
        this.f68485s = wheelSavedState.f68500o;
        this.f68473b = wheelSavedState.f68501p;
        this.A = wheelSavedState.f68502q;
        this.f68476e = wheelSavedState.f68503r;
        this.f68490z = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        WheelSavedState wheelSavedState = new WheelSavedState(super.onSaveInstanceState());
        wheelSavedState.f68491a = this.B;
        wheelSavedState.f68492b = this.H;
        wheelSavedState.f68493c = this.I;
        wheelSavedState.f68494d = this.M;
        wheelSavedState.f68495e = this.P;
        wheelSavedState.f68496f = this.f68489y;
        wheelSavedState.f68497g = this.f68474c;
        wheelSavedState.f68498i = this.f68484r;
        wheelSavedState.f68499k = this.f68475d;
        wheelSavedState.f68500o = this.f68485s;
        wheelSavedState.f68501p = this.f68473b;
        wheelSavedState.f68502q = this.A;
        wheelSavedState.f68503r = this.f68476e;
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
            this.f68490z = SystemClock.uptimeMillis();
        }
    }

    public void setBarColor(int i11) {
        this.f68484r = i11;
        h();
        if (this.I) {
            return;
        }
        invalidate();
    }

    public void setBarColorAfter(int i11) {
        this.f68484r = i11;
        h();
        this.M = true;
        if (this.I) {
            return;
        }
        invalidate();
    }

    public void setBarWidth(int i11) {
        this.f68474c = i11;
        if (this.I) {
            return;
        }
        invalidate();
    }

    public void setCallback(b bVar) {
        if (this.I) {
            return;
        }
        c();
    }

    public void setCircleRadius(int i11) {
        this.f68473b = i11;
        if (this.I) {
            return;
        }
        requestLayout();
    }

    public void setInstantProgress(float f11) {
        if (this.I) {
            this.B = 0.0f;
            this.I = false;
        }
        if (f11 > 1.0f) {
            f11 -= 1.0f;
        } else if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f11 == this.H) {
            return;
        }
        float fMin = Math.min(f11 * 360.0f, 360.0f);
        this.H = fMin;
        this.B = fMin;
        this.f68490z = SystemClock.uptimeMillis();
        invalidate();
    }

    public void setLinearProgress(boolean z11) {
        this.A = z11;
        if (this.I) {
            return;
        }
        invalidate();
    }

    public void setProgress(float f11) {
        if (this.I) {
            this.I = false;
            c();
        }
        if (f11 > 1.0f) {
            f11 -= 1.0f;
        } else if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        float f12 = this.H;
        if (f11 == f12) {
            return;
        }
        if (this.B == f12) {
            this.f68490z = SystemClock.uptimeMillis();
        }
        this.H = Math.min(f11 * 360.0f, 360.0f);
        invalidate();
    }

    public void setRimColor(int i11) {
        this.f68485s = i11;
        h();
        if (this.I) {
            return;
        }
        invalidate();
    }

    public void setRimWidth(int i11) {
        this.f68475d = i11;
        if (this.I) {
            return;
        }
        invalidate();
    }

    public void setSlowAll() {
        if (this.I) {
            this.I = false;
        }
        this.P = true;
        invalidate();
    }

    public void setSpinSpeed(float f11) {
        this.f68489y = f11 * 360.0f;
    }

    private void d(float f11) {
    }

    private void e(float f11) {
    }

    private void c() {
    }

    public TPProgressWheel(Context context) {
        super(context);
        this.f68472a = 16;
        this.f68473b = 28;
        this.f68474c = 4;
        this.f68475d = 4;
        this.f68476e = false;
        this.f68477f = 0.0d;
        this.f68478g = 360.0d;
        this.f68479i = 0.0d;
        this.f68480k = 0.0f;
        this.f68481o = 0.0f;
        this.f68482p = true;
        this.f68483q = 0L;
        this.f68484r = -1426063361;
        this.f68485s = 0;
        this.f68486v = new Paint();
        this.f68487w = new Paint();
        this.f68488x = new RectF();
        this.f68489y = 480.0f;
        this.f68490z = 0L;
        this.B = 0.0f;
        this.H = 0.0f;
        this.I = false;
        this.M = false;
        this.P = false;
        f();
    }
}
