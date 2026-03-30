package com.tplink.hellotp.features.device.detail.light.picker.circle;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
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
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.h;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.common.color.HSB;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import u7.f;
import u7.i;
import u7.r;
import xc.ColorCursor;
import xc.ColorSegment;

/* JADX INFO: loaded from: classes3.dex */
public class ColorSpectrumPickerView extends View {
    private static final String I = "ColorSpectrumPickerView";
    private float[] A;
    private Canvas B;
    private float[] H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f13968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorCursor f13969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<ColorCursor> f13970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f13971g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap f13972i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f13973k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f13974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f13975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f13978s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f13979v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f13980w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TreeMap<Float, ColorSegment> f13981x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f13982y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int[] f13983z;

    public interface a {
        void A(float[] fArr, boolean z11, ColorCursor colorCursor);
    }

    public ColorSpectrumPickerView(Context context) {
        super(context);
        this.f13965a = 90;
        this.f13966b = Integer.MIN_VALUE;
        this.f13968d = new RectF();
        this.f13969e = new ColorCursor();
        this.f13970f = new ArrayList();
        this.H = new float[]{0.0f, 0.0f, 1.0f};
        u(null);
    }

    private boolean A(float f11, float f12) {
        return Math.pow(s(f11, f12), 2.0d) < Math.pow((double) ((this.f13973k - this.f13978s) + ((float) this.f13976q)), 2.0d);
    }

    private void B(ColorCursor colorCursor, boolean z11) {
        if (this.f13980w != null) {
            float[] fArrF = f(colorCursor.getCoordinates());
            float f11 = fArrF[0];
            Log.d(I, "notifySelectionChanged rawHue = " + (360.0f * f11));
            fArrF[0] = e(f11);
            try {
                this.f13980w.A(fArrF, z11, colorCursor);
            } catch (IllegalArgumentException e11) {
                Log.d(I, Log.getStackTraceString(e11));
            }
        }
    }

    private void D() {
        if (this.f13975p != null) {
            int iHeight = (int) this.f13968d.height();
            int intrinsicHeight = this.f13975p.getIntrinsicHeight();
            int intrinsicWidth = this.f13975p.getIntrinsicWidth();
            this.f13977r = intrinsicHeight;
            this.f13976q = intrinsicWidth;
            if (iHeight < intrinsicHeight) {
                this.f13977r = iHeight;
                this.f13976q = (int) (intrinsicWidth * (iHeight / intrinsicHeight));
            }
            this.f13975p.setBounds(0, 0, this.f13976q, this.f13977r);
        }
    }

    private void E(Rect rect, int i11, int i12, int i13, int i14) {
        rect.set(i11, i12, i13, i14);
    }

    private boolean F(Rect rect, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = this.f13976q;
        boolean z11 = true;
        float f11 = i12 - (this.f13977r >> 1);
        RectF rectF = this.f13968d;
        float fMax = Math.max(rectF.left, Math.min(i11 - (i17 >> 1), rectF.right - i17));
        RectF rectF2 = this.f13968d;
        float fMax2 = Math.max(rectF2.top, Math.min(f11, rectF2.bottom - this.f13977r));
        float f12 = i11;
        float f13 = i12;
        if (y(f12, f13)) {
            int i18 = (int) fMax;
            int i19 = (int) fMax2;
            i14 = i18;
            i13 = this.f13976q + i18;
            i16 = i19;
            i15 = this.f13977r + i19;
        } else {
            float[] fArrR = r(f12, f13);
            float f14 = fArrR[0];
            int i21 = (int) (((int) f14) + (this.f13978s * 2.0f));
            int i22 = this.f13976q;
            float f15 = fArrR[1];
            i13 = (int) (f14 + i22);
            i14 = i21;
            i15 = (int) (f15 + (i22 / 2));
            i16 = (int) (f15 - (i22 / 2));
        }
        if (i15 == rect.bottom && i13 == rect.right) {
            z11 = false;
        }
        if (z11) {
            E(rect, i14, i16, i13, i15);
        }
        return z11;
    }

    private float c(float f11) {
        ArrayList arrayList = new ArrayList(this.f13981x.values());
        if (arrayList.isEmpty() || arrayList.size() <= 1 || Math.floor(((ColorSegment) arrayList.get(0)).getHue() * 360.0f) == Math.floor(f11 * 360.0f)) {
            return 0.0f;
        }
        float size = (360.0f / arrayList.size()) / 360.0f;
        boolean z11 = ((ColorSegment) arrayList.get(0)).getHue() == 0.0f;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            ColorSegment colorSegment = (ColorSegment) arrayList.get(i11);
            int i12 = i11 + 1;
            ColorSegment colorSegment2 = (ColorSegment) arrayList.get(i12 >= arrayList.size() ? 0 : i12);
            boolean z12 = i11 == arrayList.size() - 1;
            String str = I;
            Log.d(str, "calculateColorWheelAngle start = " + colorSegment.toString() + " end = " + colorSegment2.toString());
            if ((colorSegment.getHue() <= f11 && f11 <= colorSegment2.getHue()) || z12) {
                float hue = ((((colorSegment.getHue() >= f11 ? f11 + 1.0f : f11) - colorSegment.getHue()) / (((z11 && z12) ? 1.0f : colorSegment2.getHue()) - colorSegment.getHue())) + i11) * size;
                Log.d(str, "calculateColorWheelAngle = " + (360.0f * hue));
                return hue;
            }
            i11 = i12;
        }
        return 0.0f;
    }

    private float[] d(@ColorInt int i11) {
        return ColorUtils.e(ColorUtils.b(h.e(i11)));
    }

    private float e(float f11) {
        ArrayList arrayList = new ArrayList(this.f13981x.values());
        if (!arrayList.isEmpty()) {
            int i11 = 1;
            if (arrayList.size() > 1) {
                float size = (360.0f / arrayList.size()) / 360.0f;
                String str = I;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("calculateHueValue colorWheelAngle = ");
                float f12 = f11 * 360.0f;
                sb2.append(f12);
                Log.d(str, sb2.toString());
                boolean z11 = ((ColorSegment) arrayList.get(0)).getHue() == 0.0f;
                int i12 = 0;
                while (i12 < arrayList.size()) {
                    ColorSegment colorSegment = (ColorSegment) arrayList.get(i12);
                    int i13 = i12 + 1;
                    ColorSegment colorSegment2 = (ColorSegment) arrayList.get(i13 >= arrayList.size() ? 0 : i13);
                    int i14 = i12 == arrayList.size() - i11 ? i11 : 0;
                    String str2 = I;
                    Log.d(str2, "calculateHueValue i = " + i12 + " start = " + colorSegment.toString() + " end = " + colorSegment2.toString() + " colorWheelAngle = " + f12);
                    if ((colorSegment.getColorWheelAngle() <= f11 && f11 <= colorSegment2.getColorWheelAngle()) || i14 != 0) {
                        float hue = (((f11 / size) - i12) * (((!z11 || i14 == 0) ? colorSegment2.getHue() : 1.0f) - colorSegment.getHue())) + colorSegment.getHue();
                        Log.d(str2, "calculateHueValue = " + (360.0f * hue));
                        return hue;
                    }
                    i12 = i13;
                    i11 = 1;
                }
                return 0.0f;
            }
        }
        return f11;
    }

    private float[] f(Rect rect) {
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        double width = getWidth() >> 1;
        double height = getHeight() >> 1;
        double d11 = ((double) fExactCenterX) - width;
        double d12 = ((double) fExactCenterY) - height;
        double dSqrt = Math.sqrt((d11 * d11) + (d12 * d12));
        Double dValueOf = Double.valueOf(Math.toDegrees(Double.valueOf(Math.atan2(d12, d11)).doubleValue()));
        Double dValueOf2 = Double.valueOf(dValueOf.doubleValue() < 0.0d ? dValueOf.doubleValue() + 360.0d : dValueOf.doubleValue());
        Double dValueOf3 = Double.valueOf(dValueOf.doubleValue() + 90.0d);
        Double dValueOf4 = Double.valueOf(dValueOf3.doubleValue() < 0.0d ? dValueOf3.doubleValue() + 360.0d : dValueOf3.doubleValue());
        this.H[0] = dValueOf4.floatValue() / 360.0f;
        this.H[1] = Math.max(0.0f, Math.min(1.0f, (float) (dSqrt / ((double) (this.f13973k - this.f13978s)))));
        this.H[2] = 1.0f;
        String str = I;
        Log.d(str, "calculateMappedValue: angleNoOffset = " + dValueOf2);
        Log.d(str, "calculateMappedValue: normalizedAngle = " + dValueOf4);
        Log.d(str, "calculateMappedValue: rawAngle = " + dValueOf);
        Log.d(str, "calculateMappedValue: halfWidth = " + width);
        Log.d(str, "calculateMappedValue: halfHeight = " + height);
        Log.d(str, "calculateMappedValue: distance = " + dSqrt);
        Log.d(str, "calculateMappedValue: colorWheelRadius = " + this.f13973k);
        Log.d(str, "calculateMappedValue: exactCenterX = " + fExactCenterX);
        Log.d(str, "calculateMappedValue: exactCenterY = " + fExactCenterY);
        Log.d(str, "calculateMappedValue: saturation = " + this.H[1]);
        Log.d(str, "calculateMappedValue: tx = " + d11);
        Log.d(str, "calculateMappedValue: ty = " + d12);
        return this.H;
    }

    private int g(Rect rect) {
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        int iRound = Math.round(Math.abs((fExactCenterX - (this.f13976q / 2.0f)) - this.f13978s));
        int iRound2 = Math.round(fExactCenterY);
        int pixel = this.f13972i.getPixel(iRound, iRound2);
        int[] iArrF = ColorUtils.f(ColorUtils.a(h.e(pixel)));
        Log.d(I, "calculatePixelColor - x2 = " + iRound + " y2 = " + iRound2 + " pixelColor Hue = " + iArrF[0]);
        return pixel;
    }

    private ColorCursor getSelectedCursor() {
        return this.f13969e;
    }

    private Bitmap h(int i11, int i12, int[] iArr, float[] fArr) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        float f11 = i11 / 2.0f;
        float f12 = i12 / 2.0f;
        SweepGradient sweepGradient = new SweepGradient(f11, f12, iArr, fArr);
        Matrix matrix = new Matrix();
        matrix.postRotate(-90.0f, f11, f12);
        sweepGradient.setLocalMatrix(matrix);
        this.f13971g.setShader(new ComposeShader(sweepGradient, new RadialGradient(f11, f12, this.f13973k, -1, 16777215, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER));
        this.B.setBitmap(bitmapCreateBitmap);
        this.B.drawCircle(f11, f12, this.f13973k, this.f13971g);
        i(this.B, i11, i12);
        return bitmapCreateBitmap;
    }

    private void i(Canvas canvas, int i11, int i12) {
        canvas.drawCircle(i11 / 2.0f, i12 / 2.0f, this.f13973k, this.f13974o);
    }

    private void j(Rect rect, Canvas canvas) {
        int i11 = 1;
        int i12 = this.f13976q >> 1;
        int i13 = this.f13977r >> 1;
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        float f11 = i12;
        int i14 = (int) (fExactCenterX - f11);
        int i15 = (int) (fExactCenterX + f11);
        if (i14 < 0) {
            i15 = this.f13976q;
            i14 = 1;
        } else {
            float f12 = i15;
            float f13 = this.f13968d.right;
            if (f12 > f13) {
                i15 = (int) f13;
                i14 = i15 - this.f13976q;
            }
        }
        float f14 = i13;
        int i16 = (int) (fExactCenterY - f14);
        int i17 = (int) (fExactCenterY + f14);
        if (i16 < 0) {
            i17 = this.f13977r;
        } else {
            float f15 = i17;
            float f16 = this.f13968d.bottom;
            if (f15 > f16) {
                i17 = (int) f16;
                i11 = i17 - this.f13977r;
            } else {
                i11 = i16;
            }
        }
        setCircularDrawableColor(rect);
        this.f13975p.setBounds(i14, i11, i15, i17);
        this.f13975p.draw(canvas);
    }

    private void k(List<ColorCursor> list, Canvas canvas) {
        if (list == null) {
            return;
        }
        for (ColorCursor colorCursor : list) {
            if (!colorCursor.getCoordinates().equals(this.f13969e.getCoordinates())) {
                j(colorCursor.getCoordinates(), canvas);
            }
        }
        j(this.f13969e.getCoordinates(), canvas);
    }

    private void l(Canvas canvas) {
        canvas.drawBitmap(this.f13972i, this.f13976q / 2.0f, 0.0f, (Paint) null);
    }

    private int[] m() {
        return o();
    }

    @NonNull
    private TreeMap<Float, ColorSegment> n(int[] iArr) {
        TreeMap<Float, ColorSegment> treeMap = new TreeMap<>();
        float length = (360.0f / iArr.length) / 360.0f;
        float f11 = 0.0f;
        for (int i11 : iArr) {
            float f12 = d(i11)[0];
            ColorSegment colorSegment = new ColorSegment(f12, f11);
            treeMap.put(Float.valueOf(f12), colorSegment);
            Log.d(I, "generateColorSegmentMap colorSegment = hue - " + f12 + " at angle = " + f11 + SSLClient.WHITE_SPACE + colorSegment.toString());
            f11 += length;
        }
        return treeMap;
    }

    private int[] o() {
        int[] iArr = new int[13];
        float[] fArr = {0.0f, 1.0f, 1.0f};
        for (int i11 = 0; i11 < 13; i11++) {
            fArr[0] = (i11 * 30) % 360;
            iArr[i11] = Color.HSVToColor(fArr);
        }
        iArr[12] = iArr[0];
        return iArr;
    }

    private float[] p(int i11) {
        int i12 = i11 - 1;
        float f11 = 1.0f / i12;
        float[] fArr = new float[i11];
        float f12 = 0.0f;
        for (int i13 = 0; i13 < i12; i13++) {
            fArr[i13] = f12;
            f12 += f11;
        }
        fArr[i12] = 1.0f;
        return fArr;
    }

    @Nullable
    private float[] q(float[] fArr) {
        float f11 = this.f13973k;
        if (f11 <= 0.0f) {
            return null;
        }
        float f12 = this.f13978s;
        if (f12 <= 0.0f) {
            return null;
        }
        float f13 = f11 - f12;
        float width = getWidth() >> 1;
        float height = getHeight() >> 1;
        double dMin = Math.min(fArr[1] * f13, f13);
        double d11 = 180.0f - (fArr[0] * 360.0f);
        return new float[]{(float) (((double) width) + (Math.sin(Math.toRadians(d11)) * dMin)), (float) (((double) height) + (dMin * Math.cos(Math.toRadians(d11))))};
    }

    private float[] r(float f11, float f12) {
        float[] fArr = new float[2];
        float f13 = this.f13973k - this.f13978s;
        float width = this.f13972i.getWidth() / 2.0f;
        double width2 = getWidth() >> 1;
        double height = getHeight() >> 1;
        double dS = s(f11, f12);
        double d11 = ((double) f11) - width2;
        double dAbs = Math.abs(d11);
        double d12 = ((double) f12) - height;
        double dAbs2 = Math.abs(d12);
        Double dValueOf = Double.valueOf(Double.valueOf(Math.toDegrees(Double.valueOf(Math.atan2(d12, d11)).doubleValue())).doubleValue() + 90.0d);
        Double dValueOf2 = Double.valueOf(dValueOf.doubleValue() < 0.0d ? dValueOf.doubleValue() + 360.0d : dValueOf.doubleValue());
        if (dValueOf2.doubleValue() >= 0.0d && dValueOf2.doubleValue() <= 90.0d) {
            double d13 = f13;
            fArr[0] = (float) (((double) width) + ((dAbs * d13) / dS));
            fArr[1] = (float) Math.abs(((dAbs2 * d13) / dS) - height);
        } else if (dValueOf2.doubleValue() > 90.0d && dValueOf2.doubleValue() <= 180.0d) {
            double d14 = f13;
            fArr[0] = (float) (((double) width) + ((dAbs * d14) / dS));
            fArr[1] = (float) (((dAbs2 * d14) / dS) + height);
        } else if (dValueOf2.doubleValue() <= 180.0d || dValueOf2.doubleValue() > 270.0d) {
            double d15 = f13;
            fArr[0] = (float) Math.abs(((double) width) - ((dAbs * d15) / dS));
            fArr[1] = (float) Math.abs(((dAbs2 * d15) / dS) - height);
        } else {
            double d16 = f13;
            fArr[0] = (float) Math.abs(((double) width) - ((dAbs * d16) / dS));
            fArr[1] = (float) (((dAbs2 * d16) / dS) + height);
        }
        return fArr;
    }

    private double s(float f11, float f12) {
        double width = ((double) f11) - ((double) (getWidth() >> 1));
        double height = ((double) f12) - ((double) (getHeight() >> 1));
        return Math.sqrt((width * width) + (height * height));
    }

    private void setCircularDrawableColor(Rect rect) {
        if (rect != null) {
            try {
                GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) this.f13975p).findDrawableByLayerId(i.fillShape);
                gradientDrawable.mutate();
                int iG = g(rect);
                GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getCurrent();
                gradientDrawable2.mutate();
                gradientDrawable2.setColor(iG);
            } catch (ClassCastException | IllegalArgumentException unused) {
                Log.d(I, "setCircularDrawableColor: throws exception.");
            }
        }
    }

    private void setSelectedCursor(ColorCursor colorCursor) {
        this.f13969e = colorCursor;
    }

    @Nullable
    private ColorCursor t(MotionEvent motionEvent) {
        for (int size = this.f13970f.size() - 1; size >= 0; size--) {
            ColorCursor colorCursor = this.f13970f.get(size);
            if (z(motionEvent.getX(), motionEvent.getY(), colorCursor.getCoordinates())) {
                return colorCursor;
            }
        }
        return null;
    }

    private void u(@Nullable AttributeSet attributeSet) {
        v(attributeSet);
        setActivated(true);
        this.f13975p.mutate();
        this.B = new Canvas();
        int[] iArrM = m();
        this.f13983z = iArrM;
        this.f13981x = n(Arrays.copyOf(iArrM, iArrM.length - 1));
        this.A = p(this.f13983z.length);
        Paint paint = new Paint();
        this.f13971g = paint;
        paint.setAntiAlias(true);
        this.f13971g.setDither(true);
        Paint paint2 = new Paint();
        this.f13974o = paint2;
        paint2.setAntiAlias(true);
        this.f13974o.setDither(true);
        this.f13974o.setStrokeWidth(this.f13978s);
        this.f13974o.setStyle(Paint.Style.STROKE);
        this.f13974o.setColor(this.f13979v);
        setLayerType(1, isInEditMode() ? null : this.f13971g);
        a();
    }

    private void v(@Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.ColorSpectrumPickerView);
        try {
            try {
                if (attributeSet != null) {
                    this.f13978s = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ColorSpectrumPickerView_csp_border_stroke_width, a0.e(1));
                    this.f13979v = typedArrayObtainStyledAttributes.getColor(r.ColorSpectrumPickerView_csp_border_stroke_color, ContextCompat.getColor(getContext(), f.light_picker_circle_border));
                    this.f13982y = typedArrayObtainStyledAttributes.getBoolean(r.ColorSpectrumPickerView_csp_cursor_follows_touch, true);
                    Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(r.ColorSpectrumPickerView_csp_cursor_drawable);
                    this.f13975p = drawable;
                    if (drawable == null) {
                        this.f13975p = ContextCompat.getDrawable(getContext(), u7.h.circular_picker_cursor);
                    }
                } else {
                    this.f13978s = a0.e(1);
                    this.f13979v = getResources().getColor(f.light_picker_circle_border);
                    this.f13982y = true;
                    this.f13975p = ContextCompat.getDrawable(getContext(), u7.h.circular_picker_cursor);
                }
            } catch (Exception e11) {
                Log.e(I, Log.getStackTraceString(e11));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private boolean w(Rect rect) {
        if (rect == null) {
            return true;
        }
        return rect.left == 0 && rect.right == 0 && rect.top == 0 && rect.bottom == 0;
    }

    private boolean x(List<ColorCursor> list) {
        Iterator<ColorCursor> it = list.iterator();
        while (it.hasNext()) {
            if (w(it.next().getCoordinates())) {
                return true;
            }
        }
        return false;
    }

    private boolean y(float f11, float f12) {
        return Math.pow(s(f11, f12), 2.0d) < Math.pow((double) (this.f13973k - this.f13978s), 2.0d);
    }

    private boolean z(float f11, float f12, Rect rect) {
        return rect.contains((int) f11, (int) f12);
    }

    public void C() {
        ColorCursor colorCursor = this.f13969e;
        if (colorCursor == null) {
            return;
        }
        E(colorCursor.getCoordinates(), 0, 0, 0, 0);
    }

    public void a() {
        b(new float[]{0.0f, 0.5f, 1.0f});
    }

    public void b(float[] fArr) {
        int i11 = this.f13976q / 2;
        int iCenterX = (int) this.f13968d.centerX();
        int iCenterY = (int) this.f13968d.centerY();
        Rect rect = new Rect(iCenterX - i11, iCenterY - i11, iCenterX + i11, iCenterY + i11);
        float[] fArrQ = q(fArr);
        if (fArrQ != null) {
            F(rect, Math.round(fArrQ[0]), Math.round(fArrQ[1]));
        }
        ColorCursor colorCursor = new ColorCursor(this.f13970f.size(), rect);
        setSelectedCursor(colorCursor);
        this.f13970f.add(colorCursor);
    }

    @VisibleForTesting
    public float getColorWheelRadius() {
        return this.f13973k;
    }

    public int getNumCursors() {
        return this.f13970f.size();
    }

    public float[] getSelectedValue() {
        return f(this.f13969e.getCoordinates());
    }

    public List<float[]> getSelectedValues() {
        ArrayList arrayList = new ArrayList();
        Iterator<ColorCursor> it = this.f13970f.iterator();
        while (it.hasNext()) {
            arrayList.add((float[]) f(it.next().getCoordinates()).clone());
        }
        return arrayList;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        l(canvas);
        if (x(this.f13970f) || !isActivated()) {
            return;
        }
        k(this.f13970f, canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        this.f13968d.set(0.0f, 0.0f, i15, i16);
        D();
        int i17 = i15 - this.f13976q;
        this.f13973k = (i17 / 2.0f) - this.f13978s;
        if (z11) {
            this.f13972i = h(i17, i16, this.f13983z, this.A);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        setMeasuredDimension(iMin, iMin);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (r5 != 2) goto L38;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isActivated()
            if (r0 == 0) goto L8d
            int r0 = androidx.core.view.MotionEventCompat.getActionMasked(r8)
            boolean r1 = r7.f13982y
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L13
            if (r0 == r2) goto L2f
        L13:
            r5 = 3
            if (r0 == r5) goto L2f
            if (r0 != r4) goto L19
            goto L2f
        L19:
            if (r1 == 0) goto L24
            java.util.List<xc.a> r0 = r7.f13970f
            java.lang.Object r0 = r0.get(r3)
            xc.a r0 = (xc.ColorCursor) r0
            goto L2b
        L24:
            xc.a r0 = r7.t(r8)
            if (r0 != 0) goto L2b
            return r3
        L2b:
            r7.setSelectedCursor(r0)
            goto L33
        L2f:
            xc.a r0 = r7.getSelectedCursor()
        L33:
            float r1 = r8.getX()
            float r5 = r8.getY()
            boolean r1 = r7.A(r1, r5)
            if (r1 == 0) goto L83
            float r1 = r8.getX()
            int r1 = (int) r1
            r7.f13966b = r1
            float r1 = r8.getY()
            int r1 = (int) r1
            r7.f13967c = r1
            android.graphics.Rect r1 = r0.getCoordinates()
            int r5 = r7.f13966b
            int r6 = r7.f13967c
            boolean r1 = r7.F(r1, r5, r6)
            if (r1 == 0) goto L60
            r7.invalidate()
        L60:
            int r5 = r8.getAction()
            if (r5 == 0) goto L76
            if (r5 == r4) goto L6b
            if (r5 == r2) goto L76
            goto L8d
        L6b:
            android.view.ViewParent r8 = r7.getParent()
            r8.requestDisallowInterceptTouchEvent(r3)
            r7.B(r0, r4)
            return r4
        L76:
            android.view.ViewParent r8 = r7.getParent()
            r8.requestDisallowInterceptTouchEvent(r4)
            if (r1 == 0) goto L82
            r7.B(r0, r3)
        L82:
            return r4
        L83:
            int r1 = r8.getAction()
            if (r1 != r4) goto L8d
            r7.B(r0, r4)
            return r4
        L8d:
            boolean r8 = super.onTouchEvent(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.light.picker.circle.ColorSpectrumPickerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCursors(List<HSB> list) {
        if (!list.isEmpty()) {
            this.f13970f.clear();
        }
        for (HSB hsb : list) {
            b(new float[]{hsb.getHue().floatValue() / 360.0f, hsb.getSaturation().floatValue() / 100.0f, 1.0f});
        }
    }

    public void setSelectedColor(Integer num, Integer num2) {
        float[] fArr = {num.floatValue() / 360.0f, num2.floatValue() / 100.0f, 1.0f};
        fArr[0] = c(fArr[0]);
        setSelectedCursor(fArr);
    }

    public void setSpectrumSelectionListener(a aVar) {
        this.f13980w = aVar;
    }

    public void setSelectedCursor(float[] fArr) {
        ColorCursor selectedCursor = getSelectedCursor();
        setSelectedCursor(selectedCursor != null ? selectedCursor.getIndex() : 0, fArr);
    }

    public void setSelectedCursor(int i11, float[] fArr) {
        float[] fArrQ = q(fArr);
        if (fArrQ == null) {
            return;
        }
        Rect coordinates = null;
        try {
            ColorCursor colorCursor = this.f13970f.get(i11);
            if (colorCursor != null) {
                coordinates = colorCursor.getCoordinates();
            }
        } catch (IndexOutOfBoundsException e11) {
            e11.printStackTrace();
        }
        if (coordinates == null) {
            return;
        }
        F(coordinates, Math.round(fArrQ[0]), Math.round(fArrQ[1]));
        invalidate();
    }

    public ColorSpectrumPickerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13965a = 90;
        this.f13966b = Integer.MIN_VALUE;
        this.f13968d = new RectF();
        this.f13969e = new ColorCursor();
        this.f13970f = new ArrayList();
        this.H = new float[]{0.0f, 0.0f, 1.0f};
        u(attributeSet);
    }

    public ColorSpectrumPickerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13965a = 90;
        this.f13966b = Integer.MIN_VALUE;
        this.f13968d = new RectF();
        this.f13969e = new ColorCursor();
        this.f13970f = new ArrayList();
        this.H = new float[]{0.0f, 0.0f, 1.0f};
        u(attributeSet);
    }
}
