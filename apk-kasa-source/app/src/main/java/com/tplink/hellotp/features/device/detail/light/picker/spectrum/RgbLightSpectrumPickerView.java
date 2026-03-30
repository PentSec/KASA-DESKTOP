package com.tplink.hellotp.features.device.detail.light.picker.spectrum;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.util.r;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class RgbLightSpectrumPickerView extends View {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f14276v = "RgbLightSpectrumPickerView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f14280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect f14281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f14282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f14283g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14284i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f14285k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f14286o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f14287p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f14288q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float[] f14289r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float[] f14290s;

    public interface a {
        void a(float[] fArr, boolean z11);
    }

    public RgbLightSpectrumPickerView(Context context) {
        super(context);
        this.f14277a = 90;
        this.f14278b = Integer.MIN_VALUE;
        this.f14280d = new RectF();
        this.f14281e = new Rect(0, 0, 0, 0);
        this.f14290s = new float[]{0.0f, 0.0f, 1.0f};
        f();
    }

    private Double a(Double d11, Double d12, boolean z11) {
        return Double.valueOf(Math.abs(d12.doubleValue() / Math.cos(Double.valueOf(Math.toRadians(Double.valueOf(z11 ? d11.doubleValue() : Math.abs(90.0d - d11.doubleValue())).doubleValue())).doubleValue())));
    }

    private float[] b(Rect rect) {
        int iRound = Math.round(rect.exactCenterX());
        int iRound2 = Math.round(rect.exactCenterY());
        double width = getWidth() >> 1;
        double height = getHeight() >> 1;
        int i11 = (int) (((double) iRound) - width);
        int i12 = (int) (((double) iRound2) - height);
        double dSqrt = Math.sqrt((i11 * i11) + (i12 * i12));
        Double dValueOf = Double.valueOf(Math.toDegrees(Double.valueOf(Math.atan2(i12, i11)).doubleValue()));
        Double dValueOf2 = Double.valueOf(dValueOf.doubleValue() < 0.0d ? dValueOf.doubleValue() + 360.0d : dValueOf.doubleValue());
        Double dValueOf3 = Double.valueOf(dValueOf.doubleValue() + 90.0d);
        Double dValueOf4 = Double.valueOf(dValueOf3.doubleValue() < 0.0d ? dValueOf3.doubleValue() + 360.0d : dValueOf3.doubleValue());
        this.f14290s[0] = dValueOf4.floatValue() / 360.0f;
        int i13 = this.f14286o / 2;
        Double dValueOf5 = Double.valueOf(Math.toDegrees(Math.atan2(height, width)));
        boolean zM = m(dValueOf5, dValueOf2);
        double d11 = zM ? width : height;
        double dDoubleValue = a(dValueOf2, Double.valueOf(d11), zM).doubleValue();
        this.f14290s[1] = Math.max(0.0f, Math.min(1.0f, (float) (dSqrt / (dDoubleValue - ((double) i13)))));
        this.f14290s[2] = 1.0f;
        String str = f14276v;
        r.a(str, "calculateMappedValue: angleNoOffset = " + dValueOf2);
        r.a(str, "calculateMappedValue: normalizedAngle = " + dValueOf4);
        r.a(str, "calculateMappedValue: rawAngle = " + dValueOf);
        r.a(str, "calculateMappedValue: centerAngle = " + dValueOf5);
        r.a(str, "calculateMappedValue: halfWidth = " + width);
        r.a(str, "calculateMappedValue: halfHeight = " + height);
        r.a(str, "calculateMappedValue: distance = " + dSqrt);
        r.a(str, "calculateMappedValue: adjacentSide = " + d11);
        r.a(str, "calculateMappedValue: screenHypotenuse = " + dDoubleValue);
        r.a(str, "calculateMappedValue: colorWheelRadius = " + this.f14284i);
        r.a(str, "calculateMappedValue: exactCenterX = " + iRound);
        r.a(str, "calculateMappedValue: exactCenterY = " + iRound2);
        r.a(str, "calculateMappedValue: saturation = " + this.f14290s[1]);
        r.a(str, "calculateMappedValue: tx = " + i11);
        r.a(str, "calculateMappedValue: ty = " + i12);
        return this.f14290s;
    }

    private Bitmap c(int i11, int i12) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        int[] iArr = new int[13];
        float[] fArr = {0.0f, 1.0f, 1.0f};
        for (int i13 = 0; i13 < 13; i13++) {
            fArr[0] = ((i13 * 30) + 90) % 360;
            iArr[i13] = Color.HSVToColor(fArr);
        }
        iArr[12] = iArr[0];
        float f11 = i11 / 2;
        float f12 = i12 / 2;
        this.f14282f.setShader(new ComposeShader(new SweepGradient(f11, f12, iArr, (float[]) null), new RadialGradient(f11, f12, this.f14284i, -1, 16777215, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER));
        new Canvas(bitmapCreateBitmap).drawRect(this.f14280d, this.f14282f);
        return bitmapCreateBitmap;
    }

    private void d(Canvas canvas) {
        int i11 = 1;
        int i12 = this.f14286o >> 1;
        int i13 = this.f14287p >> 1;
        if (!h()) {
            int i14 = this.f14278b;
            if (i14 == Integer.MIN_VALUE) {
                return;
            } else {
                n(i14, this.f14279c);
            }
        }
        float fRound = Math.round(this.f14281e.exactCenterX());
        float fRound2 = Math.round(this.f14281e.exactCenterY());
        float f11 = i12;
        int i15 = (int) (fRound - f11);
        int i16 = (int) (fRound + f11);
        if (i15 < 0) {
            i16 += i16;
            i15 = 1;
        } else {
            float f12 = i16;
            float f13 = this.f14280d.right;
            if (f12 > f13) {
                i16 = (int) f13;
                i15 = i16 - this.f14286o;
            }
        }
        float f14 = i13;
        int i17 = (int) (fRound2 - f14);
        int i18 = (int) (fRound2 + f14);
        if (i17 < 0) {
            i18 += i18;
        } else {
            float f15 = i18;
            float f16 = this.f14280d.bottom;
            if (f15 > f16) {
                i18 = (int) f16;
                i11 = i18 - this.f14287p;
            } else {
                i11 = i17;
            }
        }
        j();
        this.f14285k.setBounds(i15, i11, i16, i18);
        this.f14285k.draw(canvas);
    }

    private void e(Canvas canvas) {
        canvas.drawBitmap(this.f14283g, 0.0f, 0.0f, (Paint) null);
    }

    private void f() {
        Drawable drawable = ContextCompat.getDrawable(getContext(), h.circular_picker_cursor);
        this.f14285k = drawable;
        drawable.mutate();
        Paint paint = new Paint();
        this.f14282f = paint;
        paint.setAntiAlias(true);
        this.f14282f.setDither(true);
        setLayerType(1, isInEditMode() ? null : this.f14282f);
    }

    private void g(float[] fArr) {
        double width = getWidth() >> 1;
        double height = getHeight() >> 1;
        Float fValueOf = Float.valueOf(fArr[0] * 360.0f);
        Float fValueOf2 = Float.valueOf(fValueOf.floatValue() - 90.0f);
        float fFloatValue = fValueOf2.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue2 += 360.0f;
        }
        Float fValueOf3 = Float.valueOf(fFloatValue2);
        Double dValueOf = Double.valueOf(Math.toRadians(fValueOf3.doubleValue()));
        float f11 = fArr[1];
        int i11 = this.f14286o / 2;
        Double dValueOf2 = Double.valueOf(Math.toDegrees(Math.atan(height / width)));
        boolean zM = m(dValueOf2, Double.valueOf(fValueOf3.doubleValue()));
        double d11 = zM ? width : height;
        double dDoubleValue = a(Double.valueOf(fValueOf3.doubleValue()), Double.valueOf(d11), zM).doubleValue();
        double d12 = d11;
        float f12 = (float) (((double) f11) * (dDoubleValue - ((double) i11)));
        double d13 = f12;
        Double dValueOf3 = Double.valueOf(Math.cos(dValueOf.doubleValue()) * d13);
        Double dValueOf4 = Double.valueOf(dValueOf3.doubleValue() + width);
        Double dValueOf5 = Double.valueOf(d13 * Math.sin(dValueOf.doubleValue()));
        Double dValueOf6 = Double.valueOf(dValueOf5.doubleValue() + height);
        String str = f14276v;
        r.a(str, "setSelectedRect: hue = " + fValueOf);
        r.a(str, "setSelectedRect: normalizedAngle = " + fValueOf3);
        r.a(str, "setSelectedRect: saturation = " + f11);
        r.a(str, "setSelectedRect: screenHypotenuse = " + dDoubleValue);
        r.a(str, "setSelectedRect: centerAngle = " + dValueOf2);
        r.a(str, "setSelectedRect: distance = " + f12);
        r.a(str, "setSelectedRect: adjacentSide = " + d12);
        r.a(str, "setSelectedRect: halfWidth = " + width);
        r.a(str, "setSelectedRect: halfHeight = " + height);
        r.a(str, "setSelectedRect: normalizedX = " + dValueOf4);
        r.a(str, "setSelectedRect: normalizedY = " + dValueOf6);
        r.a(str, "setSelectedRect: x = " + dValueOf3);
        r.a(str, "setSelectedRect: y = " + dValueOf5);
        n(dValueOf4.intValue(), dValueOf6.intValue());
    }

    private boolean h() {
        Rect rect = this.f14281e;
        return (rect == null || (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == 0)) ? false : true;
    }

    private void i(Rect rect, boolean z11) {
        if (this.f14288q != null) {
            this.f14288q.a(b(rect), z11);
        }
    }

    private void j() {
        if (this.f14281e != null) {
            try {
                GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) this.f14285k).findDrawableByLayerId(i.fillShape);
                gradientDrawable.mutate();
                int pixel = this.f14283g.getPixel(Math.round(this.f14281e.exactCenterX()), Math.round(this.f14281e.exactCenterY()));
                GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getCurrent();
                gradientDrawable2.mutate();
                gradientDrawable2.setColor(pixel);
            } catch (ClassCastException unused) {
            }
        }
    }

    private void k() {
        if (this.f14285k != null) {
            int iHeight = (int) this.f14280d.height();
            int intrinsicHeight = this.f14285k.getIntrinsicHeight();
            int intrinsicWidth = this.f14285k.getIntrinsicWidth();
            this.f14287p = intrinsicHeight;
            this.f14286o = intrinsicWidth;
            if (iHeight < intrinsicHeight) {
                this.f14287p = iHeight;
                this.f14286o = (int) (intrinsicWidth * (iHeight / intrinsicHeight));
            }
            this.f14285k.setBounds(0, 0, this.f14286o, this.f14287p);
        }
    }

    private void l(int i11, int i12, int i13, int i14) {
        this.f14281e.set(i11, i12, i13, i14);
    }

    private boolean m(Double d11, Double d12) {
        return (d12.doubleValue() >= 0.0d && d12.doubleValue() <= d11.doubleValue()) || (d12.doubleValue() >= 180.0d - d11.doubleValue() && d12.doubleValue() <= d11.doubleValue() + 180.0d) || (d12.doubleValue() >= 360.0d - d11.doubleValue() && d12.doubleValue() <= 360.0d);
    }

    private boolean n(int i11, int i12) {
        int i13 = this.f14286o;
        boolean z11 = true;
        float f11 = i12 - (this.f14287p >> 1);
        RectF rectF = this.f14280d;
        float fMax = Math.max(rectF.left, Math.min(i11 - (i13 >> 1), rectF.right - i13));
        RectF rectF2 = this.f14280d;
        float fMax2 = Math.max(rectF2.top, Math.min(f11, rectF2.bottom - this.f14287p));
        int i14 = (int) fMax;
        int i15 = this.f14286o + i14;
        int i16 = (int) fMax2;
        int i17 = this.f14287p + i16;
        Rect rect = this.f14281e;
        if (i17 == rect.bottom && i15 == rect.right) {
            z11 = false;
        }
        if (z11) {
            l(i14, i16, i15, i17);
        }
        return z11;
    }

    public float[] getSelectedValue() {
        return this.f14290s;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        e(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f14280d.set(0.0f, 0.0f, i13 - i11, i14 - i12);
        k();
        float[] fArr = this.f14289r;
        if (fArr != null) {
            g(fArr);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        this.f14284i = i11 / 2;
        this.f14280d.set(0.0f, 0.0f, i11, i12);
        this.f14283g = c(i11, i12);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (motionEvent.getX() <= this.f14280d.right && motionEvent.getX() >= this.f14280d.left && motionEvent.getY() <= this.f14280d.bottom && motionEvent.getY() >= this.f14280d.top) {
                this.f14278b = (int) motionEvent.getX();
                int y11 = (int) motionEvent.getY();
                this.f14279c = y11;
                boolean zN = n(this.f14278b, y11);
                if (zN) {
                    invalidate();
                }
                int action = motionEvent.getAction();
                if (action == 0) {
                    if (zN) {
                        i(this.f14281e, false);
                    }
                    return true;
                }
                if (action == 1) {
                    i(this.f14281e, true);
                    return true;
                }
                if (action == 2) {
                    if (zN) {
                        i(this.f14281e, false);
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                i(this.f14281e, true);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setSelectedRect(float[] fArr) {
        this.f14289r = fArr;
        this.f14290s = fArr;
    }

    public void setSpectrumSelectionListener(a aVar) {
        this.f14288q = aVar;
    }

    public RgbLightSpectrumPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14277a = 90;
        this.f14278b = Integer.MIN_VALUE;
        this.f14280d = new RectF();
        this.f14281e = new Rect(0, 0, 0, 0);
        this.f14290s = new float[]{0.0f, 0.0f, 1.0f};
        f();
    }

    public RgbLightSpectrumPickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14277a = 90;
        this.f14278b = Integer.MIN_VALUE;
        this.f14280d = new RectF();
        this.f14281e = new Rect(0, 0, 0, 0);
        this.f14290s = new float[]{0.0f, 0.0f, 1.0f};
        f();
    }
}
