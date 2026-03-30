package com.andexert.library;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.ScaleAnimation;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import androidx.annotation.ColorRes;
import com.tplink.libtpcontrols.f;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes.dex */
public class RippleView extends RelativeLayout {
    private Paint A;
    private Bitmap B;
    private int H;
    private int I;
    private GestureDetector L;
    private final Runnable M;
    private b P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f2563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2564g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2565i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2566k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2567o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2568p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f2569q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f2570r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2571s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f2572v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ScaleAnimation f2573w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Boolean f2574x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Boolean f2575y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Integer f2576z;

    public enum RippleType {
        SIMPLE(0),
        DOUBLE(1),
        RECTANGLE(2);

        int type;

        RippleType(int i11) {
            this.type = i11;
        }
    }

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            RippleView.this.b(motionEvent);
            RippleView.this.f(Boolean.TRUE);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }
    }

    public interface b {
        void Kb(RippleView rippleView);
    }

    public RippleView(Context context) {
        super(context);
        this.f2560c = 10;
        this.f2561d = 400;
        this.f2562e = 90;
        this.f2564g = 0.0f;
        this.f2565i = false;
        this.f2566k = 0;
        this.f2567o = 0;
        this.f2568p = -1;
        this.f2569q = -1.0f;
        this.f2570r = -1.0f;
        this.M = new Runnable() { // from class: com.andexert.library.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f2578a.invalidate();
            }
        };
    }

    private void c(float f11, float f12) {
        if (!isEnabled() || this.f2565i) {
            return;
        }
        if (this.f2574x.booleanValue()) {
            startAnimation(this.f2573w);
        }
        this.f2564g = Math.max(this.f2558a, this.f2559b);
        if (this.f2576z.intValue() != 2) {
            this.f2564g /= 2.0f;
        }
        this.f2564g -= this.I;
        if (this.f2575y.booleanValue() || this.f2576z.intValue() == 1) {
            this.f2569q = getMeasuredWidth() / 2.0f;
            this.f2570r = getMeasuredHeight() / 2.0f;
        } else {
            this.f2569q = f11;
            this.f2570r = f12;
        }
        this.f2565i = true;
        if (this.f2576z.intValue() == 1 && this.B == null) {
            this.B = getDrawingCache(true);
        }
        invalidate();
    }

    private Bitmap d(int i11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.B.getWidth(), this.B.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        float f11 = this.f2569q;
        float f12 = i11;
        float f13 = this.f2570r;
        Rect rect = new Rect((int) (f11 - f12), (int) (f13 - f12), (int) (f11 + f12), (int) (f13 + f12));
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawCircle(this.f2569q, this.f2570r, f12, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(this.B, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    private void e(Context context, AttributeSet attributeSet) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.RippleView);
        this.H = typedArrayObtainStyledAttributes.getColor(n.RippleView_rv_color, getResources().getColor(f.rippelColor));
        this.f2576z = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(n.RippleView_rv_type, 0));
        this.f2574x = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(n.RippleView_rv_zoom, false));
        this.f2575y = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(n.RippleView_rv_centered, false));
        this.f2561d = typedArrayObtainStyledAttributes.getInteger(n.RippleView_rv_rippleDuration, this.f2561d);
        this.f2560c = typedArrayObtainStyledAttributes.getInteger(n.RippleView_rv_framerate, this.f2560c);
        this.f2562e = typedArrayObtainStyledAttributes.getInteger(n.RippleView_rv_alpha, this.f2562e);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.RippleView_rv_ripplePadding, 0);
        this.f2563f = new Handler();
        this.f2572v = typedArrayObtainStyledAttributes.getFloat(n.RippleView_rv_zoomScale, 1.03f);
        this.f2571s = typedArrayObtainStyledAttributes.getInt(n.RippleView_rv_zoomDuration, 200);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.A = paint;
        paint.setAntiAlias(true);
        this.A.setStyle(Paint.Style.FILL);
        this.A.setColor(this.H);
        this.A.setAlpha(this.f2562e);
        setWillNotDraw(false);
        this.L = new GestureDetector(context, new a());
        setDrawingCacheEnabled(true);
        setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Boolean bool) {
        if (getParent() instanceof AdapterView) {
            AdapterView<?> adapterView = (AdapterView) getParent();
            int positionForView = adapterView.getPositionForView(this);
            long itemIdAtPosition = adapterView.getItemIdAtPosition(positionForView);
            if (bool.booleanValue()) {
                if (adapterView.getOnItemLongClickListener() != null) {
                    adapterView.getOnItemLongClickListener().onItemLongClick(adapterView, this, positionForView, itemIdAtPosition);
                }
            } else if (adapterView.getOnItemClickListener() != null) {
                adapterView.getOnItemClickListener().onItemClick(adapterView, this, positionForView, itemIdAtPosition);
            }
        }
    }

    public void b(MotionEvent motionEvent) {
        c(motionEvent.getX(), motionEvent.getY());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f2565i) {
            canvas.save();
            int i11 = this.f2561d;
            int i12 = this.f2566k;
            int i13 = this.f2560c;
            if (i11 <= i12 * i13) {
                this.f2565i = false;
                this.f2566k = 0;
                this.f2568p = -1;
                this.f2567o = 0;
                canvas.restore();
                invalidate();
                b bVar = this.P;
                if (bVar != null) {
                    bVar.Kb(this);
                    return;
                }
                return;
            }
            this.f2563f.postDelayed(this.M, i13);
            if (this.f2566k == 0) {
                canvas.save();
            }
            canvas.drawCircle(this.f2569q, this.f2570r, this.f2564g * ((this.f2566k * this.f2560c) / this.f2561d), this.A);
            this.A.setColor(Color.parseColor("#ffff4444"));
            if (this.f2576z.intValue() == 1 && this.B != null) {
                int i14 = this.f2566k;
                int i15 = this.f2560c;
                float f11 = i14 * i15;
                int i16 = this.f2561d;
                if (f11 / i16 > 0.4f) {
                    if (this.f2568p == -1) {
                        this.f2568p = i16 - (i14 * i15);
                    }
                    int i17 = this.f2567o + 1;
                    this.f2567o = i17;
                    Bitmap bitmapD = d((int) (this.f2564g * ((i17 * i15) / this.f2568p)));
                    canvas.drawBitmap(bitmapD, 0.0f, 0.0f, this.A);
                    bitmapD.recycle();
                }
            }
            this.A.setColor(this.H);
            if (this.f2576z.intValue() == 1) {
                float f12 = this.f2566k;
                int i18 = this.f2560c;
                if ((f12 * i18) / this.f2561d > 0.6f) {
                    Paint paint = this.A;
                    int i19 = this.f2562e;
                    paint.setAlpha((int) (i19 - (i19 * ((this.f2567o * i18) / this.f2568p))));
                } else {
                    this.A.setAlpha(this.f2562e);
                }
            } else {
                Paint paint2 = this.A;
                int i21 = this.f2562e;
                paint2.setAlpha((int) (i21 - (i21 * ((this.f2566k * this.f2560c) / this.f2561d))));
            }
            this.f2566k++;
        }
    }

    public int getFrameRate() {
        return this.f2560c;
    }

    public int getRippleAlpha() {
        return this.f2562e;
    }

    public int getRippleColor() {
        return this.H;
    }

    public int getRippleDuration() {
        return this.f2561d;
    }

    public int getRipplePadding() {
        return this.I;
    }

    public RippleType getRippleType() {
        return RippleType.values()[this.f2576z.intValue()];
    }

    public int getZoomDuration() {
        return this.f2571s;
    }

    public float getZoomScale() {
        return this.f2572v;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        onTouchEvent(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f2558a = i11;
        this.f2559b = i12;
        float f11 = this.f2572v;
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f11, 1.0f, f11, i11 / 2.0f, i12 / 2.0f);
        this.f2573w = scaleAnimation;
        scaleAnimation.setDuration(this.f2571s);
        this.f2573w.setRepeatMode(2);
        this.f2573w.setRepeatCount(1);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.L.onTouchEvent(motionEvent)) {
            b(motionEvent);
            f(Boolean.FALSE);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCentered(Boolean bool) {
        this.f2575y = bool;
    }

    public void setFrameRate(int i11) {
        this.f2560c = i11;
    }

    public void setOnRippleCompleteListener(b bVar) {
        this.P = bVar;
    }

    public void setRippleAlpha(int i11) {
        this.f2562e = i11;
    }

    public void setRippleColor(@ColorRes int i11) {
        this.H = getResources().getColor(i11);
    }

    public void setRippleDuration(int i11) {
        this.f2561d = i11;
    }

    public void setRipplePadding(int i11) {
        this.I = i11;
    }

    public void setRippleType(RippleType rippleType) {
        this.f2576z = Integer.valueOf(rippleType.ordinal());
    }

    public void setZoomDuration(int i11) {
        this.f2571s = i11;
    }

    public void setZoomScale(float f11) {
        this.f2572v = f11;
    }

    public void setZooming(Boolean bool) {
        this.f2574x = bool;
    }

    public RippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2560c = 10;
        this.f2561d = 400;
        this.f2562e = 90;
        this.f2564g = 0.0f;
        this.f2565i = false;
        this.f2566k = 0;
        this.f2567o = 0;
        this.f2568p = -1;
        this.f2569q = -1.0f;
        this.f2570r = -1.0f;
        this.M = new Runnable() { // from class: com.andexert.library.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f2578a.invalidate();
            }
        };
        e(context, attributeSet);
    }

    public RippleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2560c = 10;
        this.f2561d = 400;
        this.f2562e = 90;
        this.f2564g = 0.0f;
        this.f2565i = false;
        this.f2566k = 0;
        this.f2567o = 0;
        this.f2568p = -1;
        this.f2569q = -1.0f;
        this.f2570r = -1.0f;
        this.M = new Runnable() { // from class: com.andexert.library.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f2578a.invalidate();
            }
        };
        e(context, attributeSet);
    }
}
