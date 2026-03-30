package com.tplink.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.ViewCompat;
import u7.r;

/* JADX INFO: loaded from: classes4.dex */
public class JoystickView extends View implements Runnable {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static int f71972p0;
    private int A;
    private float B;
    private c H;
    private long I;
    private Thread L;
    private final Handler M;
    private Runnable P;
    private int Q;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f71973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f71974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f71975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f71976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f71977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f71978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f71979g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f71980i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f71981k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f71982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f71983p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f71984q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f71985r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f71986s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f71987v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f71988w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f71989x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f71990y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f71991z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JoystickView.a(JoystickView.this);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JoystickView.this.H != null) {
                JoystickView.this.H.onMove(JoystickView.this.getAngle(), JoystickView.this.getStrength());
            }
        }
    }

    public interface c {
        void onMove(int i11, int i12);
    }

    public interface d {
    }

    public JoystickView(Context context) {
        this(context, null);
    }

    static /* synthetic */ d a(JoystickView joystickView) {
        joystickView.getClass();
        return null;
    }

    private void e() {
        int width = getWidth() / 2;
        this.f71980i = width;
        this.f71982o = width;
        this.f71984q = width;
        int width2 = getWidth() / 2;
        this.f71981k = width2;
        this.f71983p = width2;
        this.f71985r = width2;
    }

    private int f(int i11) {
        if (View.MeasureSpec.getMode(i11) == 0) {
            return 200;
        }
        return View.MeasureSpec.getSize(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAngle() {
        int degrees = (int) Math.toDegrees(Math.atan2(this.f71983p - this.f71981k, this.f71980i - this.f71982o));
        return degrees < 0 ? degrees + 360 : degrees;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getStrength() {
        int i11 = this.f71980i;
        int i12 = this.f71982o;
        int i13 = (i11 - i12) * (i11 - i12);
        int i14 = this.f71981k;
        int i15 = this.f71983p;
        return (int) ((Math.sqrt(i13 + ((i14 - i15) * (i14 - i15))) * 100.0d) / ((double) this.f71991z));
    }

    public void g() {
        this.f71980i = this.f71982o;
        this.f71981k = this.f71983p;
    }

    public int getBorderAlpha() {
        return this.A;
    }

    public int getButtonDirection() {
        return this.W;
    }

    public float getButtonSizeRatio() {
        return this.f71978f;
    }

    public int getNormalizedX() {
        if (getWidth() == 0) {
            return 50;
        }
        return Math.round(((this.f71980i - this.f71990y) * 100.0f) / (getWidth() - (this.f71990y * 2)));
    }

    public int getNormalizedY() {
        if (getHeight() == 0) {
            return 50;
        }
        return Math.round(((this.f71981k - this.f71990y) * 100.0f) / (getHeight() - (this.f71990y * 2)));
    }

    public float getmBackgroundSizeRatio() {
        return this.f71979g;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.f71989x;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f71984q, this.f71985r, this.B, this.f71975c);
        canvas.drawCircle(this.f71984q, this.f71985r, this.f71991z, this.f71974b);
        Bitmap bitmap = this.f71977e;
        if (bitmap == null) {
            canvas.drawCircle((this.f71980i + this.f71984q) - this.f71982o, (this.f71981k + this.f71985r) - this.f71983p, this.f71990y, this.f71973a);
            return;
        }
        int i11 = (this.f71980i + this.f71984q) - this.f71982o;
        int i12 = this.f71990y;
        canvas.drawBitmap(bitmap, i11 - i12, ((this.f71981k + this.f71985r) - this.f71983p) - i12, this.f71976d);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(f(i11), f(i12));
        setMeasuredDimension(iMin, iMin);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        e();
        float fMin = Math.min(i11, i12) / 2;
        this.f71990y = (int) (this.f71978f * fMin);
        int i15 = (int) (fMin * this.f71979g);
        this.f71991z = i15;
        this.B = i15 - (this.f71974b.getStrokeWidth() / 2.0f);
        Bitmap bitmap = this.f71977e;
        if (bitmap != null) {
            try {
                int i16 = this.f71990y;
                this.f71977e = Bitmap.createScaledBitmap(bitmap, i16 * 2, i16 * 2, true);
            } catch (Exception unused) {
                Log.e("JoystickView", "IllegalArgumentException width <= 0 or height <= 0");
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c cVar;
        if (!this.f71989x) {
            return true;
        }
        this.f71981k = this.W < 0 ? this.f71983p : (int) motionEvent.getY();
        this.f71980i = this.W > 0 ? this.f71982o : (int) motionEvent.getX();
        if (motionEvent.getAction() == 1) {
            this.L.interrupt();
            if (this.f71987v) {
                g();
                c cVar2 = this.H;
                if (cVar2 != null) {
                    cVar2.onMove(getAngle(), getStrength());
                }
            }
        }
        if (motionEvent.getAction() == 0) {
            Thread thread = this.L;
            if (thread != null && thread.isAlive()) {
                this.L.interrupt();
            }
            Thread thread2 = new Thread(this);
            this.L = thread2;
            thread2.start();
            c cVar3 = this.H;
            if (cVar3 != null) {
                cVar3.onMove(getAngle(), getStrength());
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 2) {
                int i11 = this.Q - 1;
                this.Q = i11;
                if (i11 == 0) {
                    this.M.removeCallbacks(this.P);
                }
            } else if (actionMasked != 5) {
                if (actionMasked == 6 && motionEvent.getPointerCount() == 2) {
                    this.M.removeCallbacks(this.P);
                }
            } else if (motionEvent.getPointerCount() == 2) {
                this.M.postDelayed(this.P, ViewConfiguration.getLongPressTimeout() * 2);
                this.Q = 10;
            }
        } else if (!this.f71986s) {
            this.f71982o = this.f71980i;
            this.f71983p = this.f71981k;
        }
        int i12 = this.f71980i;
        int i13 = this.f71982o;
        int i14 = (i12 - i13) * (i12 - i13);
        int i15 = this.f71981k;
        int i16 = this.f71983p;
        double dSqrt = Math.sqrt(i14 + ((i15 - i16) * (i15 - i16)));
        int i17 = this.f71991z;
        if (dSqrt > i17 || (this.f71988w && dSqrt != 0.0d)) {
            int i18 = this.f71980i;
            int i19 = this.f71982o;
            this.f71980i = (int) ((((double) ((i18 - i19) * i17)) / dSqrt) + ((double) i19));
            int i21 = this.f71981k;
            int i22 = this.f71983p;
            this.f71981k = (int) ((((double) ((i21 - i22) * i17)) / dSqrt) + ((double) i22));
        }
        if (!this.f71987v && (cVar = this.H) != null) {
            cVar.onMove(getAngle(), getStrength());
        }
        invalidate();
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!Thread.interrupted()) {
            post(new b());
            try {
                Thread.sleep(this.I);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public void setAutoReCenterButton(boolean z11) {
        this.f71987v = z11;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f71975c.setColor(i11);
        invalidate();
    }

    public void setBackgroundSizeRatio(float f11) {
        if ((f11 > 0.0f) && (f11 <= 1.0f)) {
            this.f71979g = f11;
        }
    }

    public void setBorderAlpha(int i11) {
        this.A = i11;
        this.f71974b.setAlpha(i11);
        invalidate();
    }

    public void setBorderColor(int i11) {
        this.f71974b.setColor(i11);
        if (i11 != 0) {
            this.f71974b.setAlpha(this.A);
        }
        invalidate();
    }

    public void setBorderWidth(int i11) {
        float f11 = i11;
        this.f71974b.setStrokeWidth(f11);
        this.B = this.f71991z - (f11 / 2.0f);
        invalidate();
    }

    public void setButtonColor(int i11) {
        this.f71973a.setColor(i11);
        invalidate();
    }

    public void setButtonDirection(int i11) {
        this.W = i11;
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable == null || !(drawable instanceof BitmapDrawable)) {
            return;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        this.f71977e = bitmap;
        int i11 = this.f71990y;
        if (i11 != 0) {
            this.f71977e = Bitmap.createScaledBitmap(bitmap, i11 * 2, i11 * 2, true);
        }
        if (this.f71976d != null) {
            this.f71976d = new Paint();
        }
    }

    public void setButtonSizeRatio(float f11) {
        if ((f11 > 0.0f) && (f11 <= 1.0f)) {
            this.f71978f = f11;
        }
    }

    public void setButtonStickToBorder(boolean z11) {
        this.f71988w = z11;
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        this.f71989x = z11;
    }

    public void setFixedCenter(boolean z11) {
        if (z11) {
            e();
        }
        this.f71986s = z11;
        invalidate();
    }

    public void setOnMoveListener(c cVar) {
        setOnMoveListener(cVar, 50);
    }

    public JoystickView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet);
    }

    public void setOnMoveListener(c cVar, int i11) {
        this.H = cVar;
        this.I = i11;
    }

    public JoystickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f71980i = 0;
        this.f71981k = 0;
        this.f71982o = 0;
        this.f71983p = 0;
        this.f71984q = 0;
        this.f71985r = 0;
        this.I = 50L;
        this.L = new Thread(this);
        this.M = new Handler();
        this.W = 0;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r.JoystickView, 0, 0);
        try {
            int color = typedArrayObtainStyledAttributes.getColor(r.JoystickView_JV_buttonColor, ViewCompat.MEASURED_STATE_MASK);
            int color2 = typedArrayObtainStyledAttributes.getColor(r.JoystickView_JV_borderColor, 0);
            this.A = typedArrayObtainStyledAttributes.getInt(r.JoystickView_JV_borderAlpha, 255);
            int color3 = typedArrayObtainStyledAttributes.getColor(r.JoystickView_JV_backgroundColor, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.JoystickView_JV_borderWidth, 3);
            this.f71986s = typedArrayObtainStyledAttributes.getBoolean(r.JoystickView_JV_fixedCenter, true);
            this.f71987v = typedArrayObtainStyledAttributes.getBoolean(r.JoystickView_JV_autoReCenterButton, true);
            this.f71988w = typedArrayObtainStyledAttributes.getBoolean(r.JoystickView_JV_buttonStickToBorder, false);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(r.JoystickView_JV_buttonImage);
            this.f71989x = typedArrayObtainStyledAttributes.getBoolean(r.JoystickView_JV_enabled, true);
            this.f71978f = typedArrayObtainStyledAttributes.getFraction(r.JoystickView_JV_buttonSizeRatio, 1, 1, 0.25f);
            this.f71979g = typedArrayObtainStyledAttributes.getFraction(r.JoystickView_JV_backgroundSizeRatio, 1, 1, 0.75f);
            this.W = typedArrayObtainStyledAttributes.getInteger(r.JoystickView_JV_buttonDirection, f71972p0);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint();
            this.f71973a = paint;
            paint.setAntiAlias(true);
            this.f71973a.setColor(color);
            this.f71973a.setStyle(Paint.Style.FILL);
            if (drawable != null && (drawable instanceof BitmapDrawable)) {
                this.f71977e = ((BitmapDrawable) drawable).getBitmap();
                this.f71976d = new Paint();
            }
            Paint paint2 = new Paint();
            this.f71974b = paint2;
            paint2.setAntiAlias(true);
            this.f71974b.setColor(color2);
            this.f71974b.setStyle(Paint.Style.STROKE);
            this.f71974b.setStrokeWidth(dimensionPixelSize);
            if (color2 != 0) {
                this.f71974b.setAlpha(this.A);
            }
            Paint paint3 = new Paint();
            this.f71975c = paint3;
            paint3.setAntiAlias(true);
            this.f71975c.setColor(color3);
            this.f71975c.setStyle(Paint.Style.FILL);
            this.P = new a();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void setOnMultiLongPressListener(d dVar) {
    }
}
