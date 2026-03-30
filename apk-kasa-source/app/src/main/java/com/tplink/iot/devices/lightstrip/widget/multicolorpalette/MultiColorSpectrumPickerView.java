package com.tplink.iot.devices.lightstrip.widget.multicolorpalette;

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
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kr.ColorCursor;
import kr.ColorSegment;
import oo.b;
import v00.HSB;
import v00.RGB;

/* JADX INFO: loaded from: classes4.dex */
public class MultiColorSpectrumPickerView extends View {
    private static final String W = "MultiColorSpectrumPickerView";
    private TreeMap<Float, ColorSegment> A;
    private boolean B;
    private int[] H;
    private float[] I;
    private Canvas L;
    private int M;
    private boolean P;
    private float[] Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f40685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorCursor f40686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<ColorCursor> f40687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f40688g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap f40689i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f40690k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f40691o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f40692p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f40693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40695s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40696v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f40697w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f40698x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f40699y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private a f40700z;

    public interface a {
        void a(float[] fArr, boolean z11, ColorCursor colorCursor);
    }

    public MultiColorSpectrumPickerView(Context context) {
        super(context);
        this.f40682a = 90;
        this.f40683b = Integer.MIN_VALUE;
        this.f40685d = new RectF();
        this.f40686e = new ColorCursor();
        this.f40687f = new ArrayList();
        this.Q = new float[]{0.0f, 0.0f, 1.0f};
        v(null);
    }

    private boolean A(float f11, float f12, Rect rect) {
        return rect.contains((int) f11, (int) f12);
    }

    private boolean B(float f11, float f12) {
        return Math.pow(t(f11, f12), 2.0d) < Math.pow((double) ((this.f40690k - this.f40698x) + ((float) this.f40694r)), 2.0d);
    }

    private void E() {
        if (this.f40692p != null) {
            int iHeight = (int) this.f40685d.height();
            int intrinsicHeight = this.f40692p.getIntrinsicHeight();
            int intrinsicWidth = this.f40692p.getIntrinsicWidth();
            this.f40695s = intrinsicHeight;
            this.f40694r = intrinsicWidth;
            if (iHeight < intrinsicHeight) {
                this.f40695s = iHeight;
                this.f40694r = (int) (intrinsicWidth * (iHeight / intrinsicHeight));
            }
            this.f40692p.setBounds(0, 0, this.f40694r, this.f40695s);
        }
        if (this.f40693q != null) {
            int iHeight2 = (int) this.f40685d.height();
            int intrinsicHeight2 = this.f40693q.getIntrinsicHeight();
            int intrinsicWidth2 = this.f40693q.getIntrinsicWidth();
            this.f40696v = intrinsicHeight2;
            this.f40697w = intrinsicWidth2;
            if (iHeight2 < intrinsicHeight2) {
                this.f40697w = iHeight2;
                this.f40696v = (int) (intrinsicWidth2 * (iHeight2 / intrinsicHeight2));
            }
            this.f40693q.setBounds(0, 0, this.f40696v, this.f40697w);
        }
    }

    private void F(Rect rect, int i11, int i12, int i13, int i14) {
        rect.set(i11, i12, i13, i14);
    }

    private boolean G(Rect rect, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = this.f40694r;
        boolean z11 = true;
        float f11 = i12 - (this.f40695s >> 1);
        RectF rectF = this.f40685d;
        float fMax = Math.max(rectF.left, Math.min(i11 - (i17 >> 1), rectF.right - i17));
        RectF rectF2 = this.f40685d;
        float fMax2 = Math.max(rectF2.top, Math.min(f11, rectF2.bottom - this.f40695s));
        float f12 = i11;
        float f13 = i12;
        if (z(f12, f13)) {
            int i18 = (int) fMax;
            int i19 = (int) fMax2;
            i14 = i18;
            i13 = this.f40694r + i18;
            i16 = i19;
            i15 = this.f40695s + i19;
        } else {
            float[] fArrS = s(f12, f13);
            float f14 = fArrS[0];
            int i21 = (int) (((int) f14) + (this.f40698x * 2.0f));
            int i22 = this.f40694r;
            float f15 = fArrS[1];
            i13 = (int) (f14 + i22);
            i14 = i21;
            i15 = (int) (f15 + (i22 / 2));
            i16 = (int) (f15 - (i22 / 2));
        }
        if (i15 == rect.bottom && i13 == rect.right) {
            z11 = false;
        }
        if (z11) {
            F(rect, i14, i16, i13, i15);
        }
        return z11;
    }

    private float b(float f11) {
        ArrayList arrayList = new ArrayList(this.A.values());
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
            String str = W;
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

    private float[] c(@ColorInt int i11) {
        return RGB.a(i11).c().h();
    }

    private float d(float f11) {
        ArrayList arrayList = new ArrayList(this.A.values());
        if (arrayList.isEmpty() || arrayList.size() <= 1) {
            return f11;
        }
        float size = (360.0f / arrayList.size()) / 360.0f;
        boolean z11 = ((ColorSegment) arrayList.get(0)).getHue() == 0.0f;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            ColorSegment colorSegment = (ColorSegment) arrayList.get(i11);
            int i12 = i11 + 1;
            ColorSegment colorSegment2 = (ColorSegment) arrayList.get(i12 >= arrayList.size() ? 0 : i12);
            boolean z12 = i11 == arrayList.size() - 1;
            if ((colorSegment.getColorWheelAngle() <= f11 && f11 <= colorSegment2.getColorWheelAngle()) || z12) {
                return (((f11 / size) - i11) * (((z11 && z12) ? 1.0f : colorSegment2.getHue()) - colorSegment.getHue())) + colorSegment.getHue();
            }
            i11 = i12;
        }
        return 0.0f;
    }

    private float[] e(Rect rect) {
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        double width = ((double) fExactCenterX) - ((double) (getWidth() >> 1));
        double height = ((double) fExactCenterY) - ((double) (getHeight() >> 1));
        double dSqrt = Math.sqrt((width * width) + (height * height));
        Double dValueOf = Double.valueOf(Math.toDegrees(Double.valueOf(Math.atan2(height, width)).doubleValue()));
        int i11 = (dValueOf.doubleValue() > 0.0d ? 1 : (dValueOf.doubleValue() == 0.0d ? 0 : -1));
        dValueOf.doubleValue();
        Double dValueOf2 = Double.valueOf(dValueOf.doubleValue() + 90.0d);
        this.Q[0] = Double.valueOf(dValueOf2.doubleValue() < 0.0d ? dValueOf2.doubleValue() + 360.0d : dValueOf2.doubleValue()).floatValue() / 360.0f;
        this.Q[1] = Math.max(0.0f, Math.min(1.0f, (float) (dSqrt / ((double) (this.f40690k - this.f40698x)))));
        float[] fArr = this.Q;
        fArr[2] = 1.0f;
        return fArr;
    }

    private int f(Rect rect) {
        return this.f40689i.getPixel(Math.round(Math.abs((rect.exactCenterX() - (this.f40694r / 2.0f)) - this.f40698x)), Math.round(rect.exactCenterY()));
    }

    private Bitmap g(int i11, int i12, int[] iArr, float[] fArr) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        float f11 = i11 / 2.0f;
        float f12 = i12 / 2.0f;
        SweepGradient sweepGradient = new SweepGradient(f11, f12, iArr, fArr);
        Matrix matrix = new Matrix();
        matrix.postRotate(-90.0f, f11, f12);
        sweepGradient.setLocalMatrix(matrix);
        this.f40688g.setShader(new ComposeShader(sweepGradient, new RadialGradient(f11, f12, this.f40690k, -1, 16777215, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER));
        this.L.setBitmap(bitmapCreateBitmap);
        this.L.drawCircle(f11, f12, this.f40690k, this.f40688g);
        h(this.L, i11, i12);
        return bitmapCreateBitmap;
    }

    private ColorCursor getSelectedCursor() {
        return this.f40686e;
    }

    private void h(Canvas canvas, int i11, int i12) {
        canvas.drawCircle(i11 / 2.0f, i12 / 2.0f, this.f40690k, this.f40691o);
    }

    private int i(int i11) {
        return (int) TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private void j(Rect rect, Canvas canvas) {
        int i11 = 1;
        int i12 = this.f40694r >> 1;
        int i13 = this.f40695s >> 1;
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        float f11 = i12;
        int i14 = (int) (fExactCenterX - f11);
        int i15 = (int) (fExactCenterX + f11);
        if (i14 < 0) {
            i15 = this.f40694r;
            i14 = 1;
        } else {
            float f12 = i15;
            float f13 = this.f40685d.right;
            if (f12 > f13) {
                i15 = (int) f13;
                i14 = i15 - this.f40694r;
            }
        }
        float f14 = i13;
        int i16 = (int) (fExactCenterY - f14);
        int i17 = (int) (fExactCenterY + f14);
        if (i16 < 0) {
            i17 = this.f40695s;
        } else {
            float f15 = i17;
            float f16 = this.f40685d.bottom;
            if (f15 > f16) {
                i17 = (int) f16;
                i11 = i17 - this.f40695s;
            } else {
                i11 = i16;
            }
        }
        setCircularDrawableColor(rect);
        this.f40692p.setBounds(i14, i11, i15, i17);
        this.f40692p.draw(canvas);
    }

    private void k(List<ColorCursor> list, Canvas canvas) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ColorCursor colorCursor : list) {
            if (!colorCursor.getCoordinates().equals(this.f40686e.getCoordinates())) {
                j(colorCursor.getCoordinates(), canvas);
            }
        }
        if (this.P) {
            m(this.f40686e.getCoordinates(), canvas);
        } else {
            j(this.f40686e.getCoordinates(), canvas);
        }
    }

    private void l(Canvas canvas) {
        canvas.drawBitmap(this.f40689i, this.f40694r / 2.0f, 0.0f, (Paint) null);
    }

    private void m(Rect rect, Canvas canvas) {
        int i11 = 1;
        int i12 = this.f40696v >> 1;
        int i13 = this.f40697w >> 1;
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterY = rect.exactCenterY();
        float f11 = i12;
        int i14 = (int) (fExactCenterX - f11);
        int i15 = (int) (fExactCenterX + f11);
        if (i14 < 0) {
            i15 = this.f40696v;
            i14 = 1;
        } else {
            float f12 = i15;
            float f13 = this.f40685d.right;
            if (f12 > f13) {
                i15 = (int) f13;
                i14 = i15 - this.f40696v;
            }
        }
        float f14 = i13;
        int i16 = (int) (fExactCenterY - f14);
        int i17 = (int) (fExactCenterY + f14);
        if (i16 < 0) {
            i17 = this.f40697w;
        } else {
            float f15 = i17;
            float f16 = this.f40685d.bottom;
            if (f15 > f16) {
                i17 = (int) f16;
                i11 = i17 - this.f40697w;
            } else {
                i11 = i16;
            }
        }
        setSelectedCircularDrawableColor(rect);
        this.f40693q.setBounds(i14, i11, i15, i17);
        this.f40693q.draw(canvas);
    }

    private int[] n() {
        return p();
    }

    @NonNull
    private TreeMap<Float, ColorSegment> o(int[] iArr) {
        TreeMap<Float, ColorSegment> treeMap = new TreeMap<>();
        float length = (360.0f / iArr.length) / 360.0f;
        float f11 = 0.0f;
        for (int i11 : iArr) {
            float f12 = c(i11)[0];
            treeMap.put(Float.valueOf(f12), new ColorSegment(f12, f11));
            f11 += length;
        }
        return treeMap;
    }

    private int[] p() {
        int[] iArr = new int[13];
        float[] fArr = {0.0f, 1.0f, 1.0f};
        for (int i11 = 0; i11 < 13; i11++) {
            fArr[0] = (i11 * 30) % 360;
            iArr[i11] = Color.HSVToColor(fArr);
        }
        iArr[12] = iArr[0];
        return iArr;
    }

    private float[] q(int i11) {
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
    private float[] r(float[] fArr) {
        float f11 = this.f40690k;
        if (f11 <= 0.0f) {
            return null;
        }
        float f12 = this.f40698x;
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

    private float[] s(float f11, float f12) {
        float[] fArr = new float[2];
        float f13 = this.f40690k - this.f40698x;
        float width = this.f40689i.getWidth() / 2.0f;
        double width2 = getWidth() >> 1;
        double height = getHeight() >> 1;
        double dT = t(f11, f12);
        double d11 = ((double) f11) - width2;
        double dAbs = Math.abs(d11);
        double d12 = ((double) f12) - height;
        double dAbs2 = Math.abs(d12);
        Double dValueOf = Double.valueOf(Double.valueOf(Math.toDegrees(Double.valueOf(Math.atan2(d12, d11)).doubleValue())).doubleValue() + 90.0d);
        Double dValueOf2 = Double.valueOf(dValueOf.doubleValue() < 0.0d ? dValueOf.doubleValue() + 360.0d : dValueOf.doubleValue());
        if (dValueOf2.doubleValue() >= 0.0d && dValueOf2.doubleValue() <= 90.0d) {
            double d13 = f13;
            fArr[0] = (float) (((double) width) + ((dAbs * d13) / dT));
            fArr[1] = (float) Math.abs(((dAbs2 * d13) / dT) - height);
        } else if (dValueOf2.doubleValue() > 90.0d && dValueOf2.doubleValue() <= 180.0d) {
            double d14 = f13;
            fArr[0] = (float) (((double) width) + ((dAbs * d14) / dT));
            fArr[1] = (float) (((dAbs2 * d14) / dT) + height);
        } else if (dValueOf2.doubleValue() <= 180.0d || dValueOf2.doubleValue() > 270.0d) {
            double d15 = f13;
            fArr[0] = (float) Math.abs(((double) width) - ((dAbs * d15) / dT));
            fArr[1] = (float) Math.abs(((dAbs2 * d15) / dT) - height);
        } else {
            double d16 = f13;
            fArr[0] = (float) Math.abs(((double) width) - ((dAbs * d16) / dT));
            fArr[1] = (float) (((dAbs2 * d16) / dT) + height);
        }
        return fArr;
    }

    private void setCircularDrawableColor(Rect rect) {
        if (rect != null) {
            try {
                GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) this.f40692p).findDrawableByLayerId(R.id.fillShape);
                gradientDrawable.mutate();
                int iF = f(rect);
                GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getCurrent();
                gradientDrawable2.mutate();
                gradientDrawable2.setColor(iF);
            } catch (ClassCastException | IllegalArgumentException unused) {
                Log.d(W, "setCircularDrawableColor: throws exception.");
            }
        }
    }

    private void setSelectedCircularDrawableColor(Rect rect) {
        if (rect != null) {
            try {
                GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) this.f40693q).findDrawableByLayerId(R.id.cursorStroke);
                gradientDrawable.mutate();
                int iF = f(rect);
                GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getCurrent();
                gradientDrawable2.mutate();
                gradientDrawable2.setStroke(this.M, iF);
            } catch (ClassCastException | IllegalArgumentException unused) {
                Log.d(W, "setCircularDrawableColor: throws exception.");
            }
        }
    }

    private void setSelectedCursor(ColorCursor colorCursor) {
        this.f40686e = colorCursor;
    }

    private double t(float f11, float f12) {
        double width = ((double) f11) - ((double) (getWidth() >> 1));
        double height = ((double) f12) - ((double) (getHeight() >> 1));
        return Math.sqrt((width * width) + (height * height));
    }

    @Nullable
    private ColorCursor u(MotionEvent motionEvent) {
        for (int size = this.f40687f.size() - 1; size >= 0; size--) {
            ColorCursor colorCursor = this.f40687f.get(size);
            if (A(motionEvent.getX(), motionEvent.getY(), colorCursor.getCoordinates())) {
                return colorCursor;
            }
        }
        return null;
    }

    private void v(@Nullable AttributeSet attributeSet) {
        w(attributeSet);
        setActivated(true);
        this.f40692p.mutate();
        this.f40693q.mutate();
        this.L = new Canvas();
        int[] iArrN = n();
        this.H = iArrN;
        this.A = o(Arrays.copyOf(iArrN, iArrN.length - 1));
        this.I = q(this.H.length);
        this.M = i(20);
        Paint paint = new Paint();
        this.f40688g = paint;
        paint.setAntiAlias(true);
        this.f40688g.setDither(true);
        Paint paint2 = new Paint();
        this.f40691o = paint2;
        paint2.setAntiAlias(true);
        this.f40691o.setDither(true);
        this.f40691o.setStrokeWidth(this.f40698x);
        this.f40691o.setStyle(Paint.Style.STROKE);
        this.f40691o.setColor(this.f40699y);
        setLayerType(1, isInEditMode() ? null : this.f40688g);
    }

    private void w(@Nullable AttributeSet attributeSet) {
        this.f40693q = ContextCompat.getDrawable(getContext(), R.drawable.circular_select_picker_cursor);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.MultiColorSpectrumPickerView);
        try {
            try {
                if (attributeSet != null) {
                    this.f40698x = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, i(1));
                    this.f40699y = typedArrayObtainStyledAttributes.getColor(0, ContextCompat.getColor(getContext(), R.color.m6_network_list_status_bar_color));
                    this.B = typedArrayObtainStyledAttributes.getBoolean(3, true);
                    Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
                    this.f40692p = drawable;
                    if (drawable == null) {
                        this.f40692p = ContextCompat.getDrawable(getContext(), R.drawable.circular_picker_cursor);
                    }
                } else {
                    this.f40698x = i(1);
                    this.f40699y = getResources().getColor(R.color.m6_network_list_status_bar_color);
                    this.B = true;
                    this.f40692p = ContextCompat.getDrawable(getContext(), R.drawable.circular_picker_cursor);
                }
            } catch (Exception e11) {
                Log.e(W, Log.getStackTraceString(e11));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private boolean x(Rect rect) {
        if (rect == null) {
            return true;
        }
        return rect.left == 0 && rect.right == 0 && rect.top == 0 && rect.bottom == 0;
    }

    private boolean y(List<ColorCursor> list) {
        Iterator<ColorCursor> it = list.iterator();
        while (it.hasNext()) {
            if (x(it.next().getCoordinates())) {
                return true;
            }
        }
        return false;
    }

    private boolean z(float f11, float f12) {
        return Math.pow(t(f11, f12), 2.0d) < Math.pow((double) (this.f40690k - this.f40698x), 2.0d);
    }

    protected void C(ColorCursor colorCursor, boolean z11) {
        if (this.f40700z != null) {
            float[] fArrE = e(colorCursor.getCoordinates());
            float f11 = fArrE[0];
            Log.d(W, "notifySelectionChanged rawHue = " + (360.0f * f11));
            fArrE[0] = d(f11);
            try {
                this.f40700z.a(fArrE, z11, colorCursor);
            } catch (IllegalArgumentException e11) {
                Log.d(W, Log.getStackTraceString(e11));
            }
        }
    }

    public void D() {
        if (this.f40687f.isEmpty()) {
            return;
        }
        this.f40687f.remove(r0.size() - 1);
        if (this.f40687f.isEmpty()) {
            return;
        }
        setSelectedCursor(this.f40687f.get(r0.size() - 1));
    }

    public void a(float[] fArr) {
        int i11 = this.f40694r / 2;
        int iCenterX = (int) this.f40685d.centerX();
        int iCenterY = (int) this.f40685d.centerY();
        Rect rect = new Rect(iCenterX - i11, iCenterY - i11, iCenterX + i11, iCenterY + i11);
        float[] fArrR = r(fArr);
        if (fArrR != null) {
            G(rect, Math.round(fArrR[0]), Math.round(fArrR[1]));
        }
        ColorCursor colorCursor = new ColorCursor(this.f40687f.size(), rect);
        setSelectedCursor(colorCursor);
        this.f40687f.add(colorCursor);
    }

    @VisibleForTesting
    public float getColorWheelRadius() {
        return this.f40690k;
    }

    public int getNumCursors() {
        return this.f40687f.size();
    }

    public float[] getSelectedValue() {
        return e(this.f40686e.getCoordinates());
    }

    public List<float[]> getSelectedValues() {
        ArrayList arrayList = new ArrayList();
        Iterator<ColorCursor> it = this.f40687f.iterator();
        while (it.hasNext()) {
            arrayList.add((float[]) e(it.next().getCoordinates()).clone());
        }
        return arrayList;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        l(canvas);
        if (y(this.f40687f) || !isActivated()) {
            return;
        }
        k(this.f40687f, canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        this.f40685d.set(0.0f, 0.0f, i15, i16);
        E();
        int i17 = i15 - this.f40694r;
        this.f40690k = (i17 / 2.0f) - this.f40698x;
        if (z11) {
            this.f40689i = g(i17, i16, this.H, this.I);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        setMeasuredDimension(iMin, iMin);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (r5 != 2) goto L40;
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
            r1 = 0
            if (r0 == 0) goto L9b
            int r0 = androidx.core.view.MotionEventCompat.getActionMasked(r8)
            boolean r2 = r7.B
            r3 = 2
            r4 = 1
            if (r2 != 0) goto L13
            if (r0 == r3) goto L31
        L13:
            r5 = 3
            if (r0 == r5) goto L31
            if (r0 != r4) goto L19
            goto L31
        L19:
            if (r2 == 0) goto L24
            java.util.List<kr.a> r0 = r7.f40687f
            java.lang.Object r0 = r0.get(r1)
            kr.a r0 = (kr.ColorCursor) r0
            goto L2d
        L24:
            kr.a r0 = r7.u(r8)
            if (r0 != 0) goto L2d
            r7.P = r1
            return r1
        L2d:
            r7.setSelectedCursor(r0)
            goto L35
        L31:
            kr.a r0 = r7.getSelectedCursor()
        L35:
            float r2 = r8.getX()
            float r5 = r8.getY()
            boolean r2 = r7.B(r2, r5)
            if (r2 == 0) goto L8c
            float r2 = r8.getX()
            int r2 = (int) r2
            r7.f40683b = r2
            float r2 = r8.getY()
            int r2 = (int) r2
            r7.f40684c = r2
            android.graphics.Rect r2 = r0.getCoordinates()
            int r5 = r7.f40683b
            int r6 = r7.f40684c
            boolean r2 = r7.G(r2, r5, r6)
            if (r2 == 0) goto L62
            r7.invalidate()
        L62:
            int r5 = r8.getAction()
            if (r5 == 0) goto L7d
            if (r5 == r4) goto L6d
            if (r5 == r3) goto L7d
            goto L9b
        L6d:
            android.view.ViewParent r8 = r7.getParent()
            r8.requestDisallowInterceptTouchEvent(r1)
            r7.C(r0, r4)
            r7.P = r1
            r7.invalidate()
            return r4
        L7d:
            android.view.ViewParent r8 = r7.getParent()
            r8.requestDisallowInterceptTouchEvent(r4)
            if (r2 == 0) goto L89
            r7.C(r0, r1)
        L89:
            r7.P = r4
            return r4
        L8c:
            int r2 = r8.getAction()
            if (r2 != r4) goto L9b
            r7.C(r0, r4)
            r7.P = r1
            r7.invalidate()
            return r4
        L9b:
            r7.P = r1
            boolean r8 = super.onTouchEvent(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.lightstrip.widget.multicolorpalette.MultiColorSpectrumPickerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCursors(List<HSB> list) {
        if (!list.isEmpty()) {
            this.f40687f.clear();
        }
        for (HSB hsb : list) {
            a(new float[]{hsb.getHue() / 360.0f, hsb.getSaturation() / 100.0f, 1.0f});
        }
    }

    public void setSelectedColor(Integer num, Integer num2) {
        float[] fArr = {num.floatValue() / 360.0f, num2.floatValue() / 100.0f, 1.0f};
        fArr[0] = b(fArr[0]);
        setSelectedCursor(fArr);
    }

    public void setSpectrumSelectionListener(a aVar) {
        this.f40700z = aVar;
    }

    public void setSelectedCursor(float[] fArr) {
        ColorCursor selectedCursor = getSelectedCursor();
        setSelectedCursor(selectedCursor != null ? selectedCursor.getIndex() : 0, fArr);
    }

    public void setSelectedCursor(int i11, float[] fArr) {
        float[] fArrR = r(fArr);
        if (fArrR == null) {
            return;
        }
        Rect coordinates = null;
        try {
            ColorCursor colorCursor = this.f40687f.get(i11);
            if (colorCursor != null) {
                coordinates = colorCursor.getCoordinates();
            }
        } catch (IndexOutOfBoundsException e11) {
            e11.printStackTrace();
        }
        if (coordinates == null) {
            return;
        }
        G(coordinates, Math.round(fArrR[0]), Math.round(fArrR[1]));
        invalidate();
    }

    public MultiColorSpectrumPickerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40682a = 90;
        this.f40683b = Integer.MIN_VALUE;
        this.f40685d = new RectF();
        this.f40686e = new ColorCursor();
        this.f40687f = new ArrayList();
        this.Q = new float[]{0.0f, 0.0f, 1.0f};
        v(attributeSet);
    }

    public MultiColorSpectrumPickerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f40682a = 90;
        this.f40683b = Integer.MIN_VALUE;
        this.f40685d = new RectF();
        this.f40686e = new ColorCursor();
        this.f40687f = new ArrayList();
        this.Q = new float[]{0.0f, 0.0f, 1.0f};
        v(attributeSet);
    }
}
