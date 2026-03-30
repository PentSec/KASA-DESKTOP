package com.tplink.iot.robot.widget.remotecontrol;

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

/* JADX INFO: loaded from: classes5.dex */
public class JoystickView extends View implements Runnable {
    public static int W;
    private int A;
    private float B;
    private long H;
    private Thread I;
    private final Handler L;
    private final Runnable M;
    private int P;
    private int Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f49216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f49217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f49218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f49219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f49220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f49221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f49222g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f49223i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f49224k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f49225o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f49226p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f49227q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f49228r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f49229s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f49230v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f49231w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f49232x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f49233y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f49234z;

    public interface a {
    }

    public interface b {
    }

    public JoystickView(Context context) {
        this(context, null);
    }

    private void c() {
        int width = getWidth() / 2;
        this.f49223i = width;
        this.f49225o = width;
        this.f49227q = width;
        int width2 = getWidth() / 2;
        this.f49224k = width2;
        this.f49226p = width2;
        this.f49228r = width2;
    }

    private int f(int i11) {
        if (View.MeasureSpec.getMode(i11) == 0) {
            return 200;
        }
        return View.MeasureSpec.getSize(i11);
    }

    private int getAngle() {
        int degrees = (int) Math.toDegrees(Math.atan2(this.f49226p - this.f49224k, this.f49223i - this.f49225o));
        return degrees < 0 ? degrees + 360 : degrees;
    }

    private int getStrength() {
        int i11 = this.f49223i;
        int i12 = this.f49225o;
        int i13 = (i11 - i12) * (i11 - i12);
        int i14 = this.f49224k;
        int i15 = this.f49226p;
        return (int) ((Math.sqrt(i13 + ((i14 - i15) * (i14 - i15))) * 100.0d) / ((double) this.f49234z));
    }

    public void g() {
        this.f49223i = this.f49225o;
        this.f49224k = this.f49226p;
    }

    public int getBorderAlpha() {
        return this.A;
    }

    public int getButtonDirection() {
        return this.Q;
    }

    public float getButtonSizeRatio() {
        return this.f49221f;
    }

    public int getNormalizedX() {
        if (getWidth() == 0) {
            return 50;
        }
        return Math.round(((this.f49223i - this.f49233y) * 100.0f) / (getWidth() - (this.f49233y * 2)));
    }

    public int getNormalizedY() {
        if (getHeight() == 0) {
            return 50;
        }
        return Math.round(((this.f49224k - this.f49233y) * 100.0f) / (getHeight() - (this.f49233y * 2)));
    }

    public float getmBackgroundSizeRatio() {
        return this.f49222g;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.f49232x;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f49227q, this.f49228r, this.B, this.f49218c);
        canvas.drawCircle(this.f49227q, this.f49228r, this.f49234z, this.f49217b);
        Bitmap bitmap = this.f49220e;
        if (bitmap == null) {
            canvas.drawCircle((this.f49223i + this.f49227q) - this.f49225o, (this.f49224k + this.f49228r) - this.f49226p, this.f49233y, this.f49216a);
            return;
        }
        int i11 = (this.f49223i + this.f49227q) - this.f49225o;
        int i12 = this.f49233y;
        canvas.drawBitmap(bitmap, i11 - i12, ((this.f49224k + this.f49228r) - this.f49226p) - i12, this.f49219d);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(f(i11), f(i12));
        setMeasuredDimension(iMin, iMin);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        c();
        float fMin = Math.min(i11, i12) / 2;
        this.f49233y = (int) (this.f49221f * fMin);
        int i15 = (int) (fMin * this.f49222g);
        this.f49234z = i15;
        this.B = i15 - (this.f49217b.getStrokeWidth() / 2.0f);
        Bitmap bitmap = this.f49220e;
        if (bitmap != null) {
            try {
                int i16 = this.f49233y;
                this.f49220e = Bitmap.createScaledBitmap(bitmap, i16 * 2, i16 * 2, true);
            } catch (Exception unused) {
                Log.e("JoystickView", "IllegalArgumentException width <= 0 or height <= 0");
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f49232x) {
            return true;
        }
        this.f49224k = this.Q < 0 ? this.f49226p : (int) motionEvent.getY();
        this.f49223i = this.Q > 0 ? this.f49225o : (int) motionEvent.getX();
        if (motionEvent.getAction() == 1) {
            this.I.interrupt();
            if (this.f49230v) {
                g();
            }
        }
        if (motionEvent.getAction() == 0) {
            Thread thread = this.I;
            if (thread != null && thread.isAlive()) {
                this.I.interrupt();
            }
            Thread thread2 = new Thread(this);
            this.I = thread2;
            thread2.start();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 2) {
                int i11 = this.P - 1;
                this.P = i11;
                if (i11 == 0) {
                    this.L.removeCallbacks(this.M);
                }
            } else if (actionMasked != 5) {
                if (actionMasked == 6 && motionEvent.getPointerCount() == 2) {
                    this.L.removeCallbacks(this.M);
                }
            } else if (motionEvent.getPointerCount() == 2) {
                this.L.postDelayed(this.M, ViewConfiguration.getLongPressTimeout() * 2);
                this.P = 10;
            }
        } else if (!this.f49229s) {
            this.f49225o = this.f49223i;
            this.f49226p = this.f49224k;
        }
        int i12 = this.f49223i;
        int i13 = this.f49225o;
        int i14 = (i12 - i13) * (i12 - i13);
        int i15 = this.f49224k;
        int i16 = this.f49226p;
        double dSqrt = Math.sqrt(i14 + ((i15 - i16) * (i15 - i16)));
        int i17 = this.f49234z;
        if (dSqrt > i17 || (this.f49231w && dSqrt != 0.0d)) {
            int i18 = this.f49223i;
            int i19 = this.f49225o;
            this.f49223i = (int) ((((double) ((i18 - i19) * i17)) / dSqrt) + ((double) i19));
            int i21 = this.f49224k;
            int i22 = this.f49226p;
            this.f49224k = (int) ((((double) ((i21 - i22) * i17)) / dSqrt) + ((double) i22));
        }
        boolean z11 = this.f49230v;
        invalidate();
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!Thread.interrupted()) {
            post(new Runnable() { // from class: ru.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88445a.e();
                }
            });
            try {
                Thread.sleep(this.H);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public void setAutoReCenterButton(boolean z11) {
        this.f49230v = z11;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f49218c.setColor(i11);
        invalidate();
    }

    public void setBackgroundSizeRatio(float f11) {
        if ((f11 > 0.0f) && (f11 <= 1.0f)) {
            this.f49222g = f11;
        }
    }

    public void setBorderAlpha(int i11) {
        this.A = i11;
        this.f49217b.setAlpha(i11);
        invalidate();
    }

    public void setBorderColor(int i11) {
        this.f49217b.setColor(i11);
        if (i11 != 0) {
            this.f49217b.setAlpha(this.A);
        }
        invalidate();
    }

    public void setBorderWidth(int i11) {
        float f11 = i11;
        this.f49217b.setStrokeWidth(f11);
        this.B = this.f49234z - (f11 / 2.0f);
        invalidate();
    }

    public void setButtonColor(int i11) {
        this.f49216a.setColor(i11);
        invalidate();
    }

    public void setButtonDirection(int i11) {
        this.Q = i11;
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable == null || !(drawable instanceof BitmapDrawable)) {
            return;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        this.f49220e = bitmap;
        int i11 = this.f49233y;
        if (i11 != 0) {
            this.f49220e = Bitmap.createScaledBitmap(bitmap, i11 * 2, i11 * 2, true);
        }
        if (this.f49219d != null) {
            this.f49219d = new Paint();
        }
    }

    public void setButtonSizeRatio(float f11) {
        if ((f11 > 0.0f) && (f11 <= 1.0f)) {
            this.f49221f = f11;
        }
    }

    public void setButtonStickToBorder(boolean z11) {
        this.f49231w = z11;
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        this.f49232x = z11;
    }

    public void setFixedCenter(boolean z11) {
        if (z11) {
            c();
        }
        this.f49229s = z11;
        invalidate();
    }

    public void setOnMoveListener(a aVar) {
        setOnMoveListener(aVar, 50);
    }

    public JoystickView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet);
    }

    public void setOnMoveListener(a aVar, int i11) {
        this.H = i11;
    }

    public JoystickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49223i = 0;
        this.f49224k = 0;
        this.f49225o = 0;
        this.f49226p = 0;
        this.f49227q = 0;
        this.f49228r = 0;
        this.H = 50L;
        this.I = new Thread(this);
        this.L = new Handler();
        this.Q = 0;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, oo.b.JoystickView, 0, 0);
        try {
            int color = typedArrayObtainStyledAttributes.getColor(6, ViewCompat.MEASURED_STATE_MASK);
            int color2 = typedArrayObtainStyledAttributes.getColor(4, 0);
            this.A = typedArrayObtainStyledAttributes.getInt(3, 255);
            int color3 = typedArrayObtainStyledAttributes.getColor(1, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 3);
            this.f49229s = typedArrayObtainStyledAttributes.getBoolean(12, true);
            this.f49230v = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.f49231w = typedArrayObtainStyledAttributes.getBoolean(10, false);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(8);
            this.f49232x = typedArrayObtainStyledAttributes.getBoolean(11, true);
            this.f49221f = typedArrayObtainStyledAttributes.getFraction(9, 1, 1, 0.25f);
            this.f49222g = typedArrayObtainStyledAttributes.getFraction(2, 1, 1, 0.75f);
            this.Q = typedArrayObtainStyledAttributes.getInteger(7, W);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint();
            this.f49216a = paint;
            paint.setAntiAlias(true);
            paint.setColor(color);
            paint.setStyle(Paint.Style.FILL);
            if (drawable != null && (drawable instanceof BitmapDrawable)) {
                this.f49220e = ((BitmapDrawable) drawable).getBitmap();
                this.f49219d = new Paint();
            }
            Paint paint2 = new Paint();
            this.f49217b = paint2;
            paint2.setAntiAlias(true);
            paint2.setColor(color2);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(dimensionPixelSize);
            if (color2 != 0) {
                paint2.setAlpha(this.A);
            }
            Paint paint3 = new Paint();
            this.f49218c = paint3;
            paint3.setAntiAlias(true);
            paint3.setColor(color3);
            paint3.setStyle(Paint.Style.FILL);
            this.M = new Runnable() { // from class: ru.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88446a.d();
                }
            };
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void setOnMultiLongPressListener(b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
    }
}
