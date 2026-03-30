package com.tplink.iot.widget.trv;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.h0;

/* JADX INFO: loaded from: classes6.dex */
public class TempCircleSlidePicker extends View {
    private static final int A4;
    private static final int[] B4;
    private static final int C4;
    private static final int D4;
    private static final int E4;
    private static final int F4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private static final int f63732w4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private static final int f63733x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private static final int f63734y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private static final int f63735z4;
    private int A;
    private boolean B;
    private boolean H;
    private RectF I;
    private RectF L;
    private a M;
    private final RectF M1;
    private Bitmap P;
    private Bitmap Q;
    private final RectF V1;
    private float V2;
    private Bitmap W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f63736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f63737b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private Bitmap f63738b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final RectF f63739b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f63740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f63741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextPaint f63742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BitmapShader f63743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63744g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f63745i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Bitmap f63746i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private final Rect f63747i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f63748k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f63749m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f63750n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f63751o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f63752o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f63753p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Bitmap f63754p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Bitmap f63755p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final Rect f63756p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private String f63757p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f63758p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f63759q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private Bitmap f63760q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f63761r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private String f63762r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f63763s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private StaticLayout f63764s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int f63765t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private boolean f63766u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f63767v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private Bitmap f63768v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private float f63769v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private String f63770v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f63771v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f63772w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f63773x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Bitmap f63774x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private float f63775x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f63776y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final RectF f63777y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private float f63778y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f63779z;

    public interface a {
        void B();

        void Q3(float f11, boolean z11);

        void na(float f11, boolean z11);

        void r0();
    }

    static {
        int iRgb = Color.rgb(BR.moveListener, 242, BR.textWatcher);
        f63732w4 = iRgb;
        int iRgb2 = Color.rgb(120, 240, BR.tvEndTime);
        f63733x4 = iRgb2;
        int iRgb3 = Color.rgb(255, BR.timeChangedListener, 74);
        f63734y4 = iRgb3;
        int iRgb4 = Color.rgb(255, BR.videoPlayViewModel, 106);
        f63735z4 = iRgb4;
        A4 = Color.rgb(BR.settingEnabled, BR.videoResolution, 255);
        B4 = new int[]{iRgb, iRgb2, iRgb3, iRgb4};
        C4 = Color.rgb(51, 0, 0);
        D4 = Color.rgb(37, 37, 37);
        E4 = Color.rgb(BR.onLongClickListener, BR.onLongClickListener, BR.onLongClickListener);
        F4 = Color.rgb(79, 79, 79);
    }

    public TempCircleSlidePicker(Context context) {
        this(context, null);
    }

    private boolean A(float f11, float f12) {
        int edgeLength = getEdgeLength();
        int edgeLength2 = getEdgeLength();
        float f13 = edgeLength / 2.0f;
        float f14 = edgeLength2 / 2.0f;
        float fMin = (Math.min(edgeLength, edgeLength2) - ((int) ((r2 / 2.0f) + a(this.f63748k, getContext())))) / 2.0f;
        float fA = fMin - a(this.f63745i, getContext());
        float f15 = f11 - f13;
        float f16 = f12 - f14;
        float f17 = (f15 * f15) + (f16 * f16);
        if (f17 > fMin * fMin || f17 < fA * fA) {
            return false;
        }
        float degrees = (((float) Math.toDegrees(Math.atan2(f16, f15))) + 360.0f) % 360.0f;
        float f18 = this.f63753p % 360.0f;
        float f19 = (this.f63761r + f18) % 360.0f;
        float f21 = f18 - 15.0f;
        float f22 = f19 + 15.0f;
        return f21 < f22 ? degrees >= f21 && degrees <= f22 : degrees >= f21 || degrees <= f22;
    }

    private boolean C(MotionEvent motionEvent) {
        a aVar;
        if (!this.f63739b2.contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        if (motionEvent.getAction() == 1 && (aVar = this.M) != null) {
            aVar.r0();
        }
        return true;
    }

    private boolean D(MotionEvent motionEvent) {
        double dN = n(this.L.centerX(), this.L.centerY());
        if (dN > 90.0d && dN < 180.0d) {
            double dN2 = n(motionEvent.getX(), motionEvent.getY());
            if (dN2 > 0.0d && dN2 < 90.0d) {
                return true;
            }
            if (dN2 > 270.0d && dN2 < 360.0d) {
                return true;
            }
        }
        if (dN <= 0.0d || dN >= 90.0d) {
            return false;
        }
        double dN3 = n(motionEvent.getX(), motionEvent.getY());
        return dN3 > 90.0d && dN3 < 270.0d;
    }

    private void E(MotionEvent motionEvent) {
        this.f63771v4 = true;
        F(motionEvent.getX(), motionEvent.getY(), false);
        getParent().requestDisallowInterceptTouchEvent(true);
    }

    private void F(float f11, float f12, boolean z11) {
        double dN = n(f11, f12);
        setSelectRectPosition(dN);
        float fQ = q(dN);
        if (Math.round(this.f63778y2) != Math.round(fQ)) {
            h0.a(getContext(), 30L);
        }
        this.f63778y2 = fQ;
        a aVar = this.M;
        if (aVar != null) {
            aVar.Q3(fQ, z11);
        }
        invalidate();
    }

    private void G(float f11, boolean z11) {
        setSelectRectPosition(m(f11));
        h0.a(getContext(), 30L);
        a aVar = this.M;
        if (aVar != null) {
            aVar.na(f11, z11);
        }
        invalidate();
    }

    private float a(float f11, Context context) {
        return com.tplink.hellotp.util.a0.a(f11, context);
    }

    private Bitmap b(int i11, int i12) {
        return Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
    }

    private void c(Canvas canvas) {
        if (this.B) {
            float edgeLength = getEdgeLength() / 2;
            float fA = a(62.0f, getContext());
            float fA2 = a(12.0f, getContext());
            float f11 = 2.0f * fA2;
            float f12 = edgeLength - fA2;
            if (this.H) {
                f12 -= fA2 + 3.0f;
            }
            float f13 = this.f63752o4 ? edgeLength + fA : edgeLength - fA;
            RectF rectF = this.V1;
            rectF.left = f12;
            rectF.top = f13;
            rectF.right = f12 + f11;
            rectF.bottom = f13 + f11;
            canvas.drawBitmap(this.f63768v1, (Rect) null, rectF, this.f63736a);
        }
    }

    private void d(Canvas canvas) {
        canvas.drawArc(this.L, 0.0f, 360.0f, false, this.f63741d);
    }

    private void e(Canvas canvas) {
        int edgeLength = getEdgeLength();
        int edgeLength2 = getEdgeLength();
        float fA = a(this.f63745i, getContext());
        RectF rectF = new RectF();
        float fA2 = (int) ((fA / 2.0f) + a(this.f63748k, getContext()));
        rectF.set(fA2, fA2, edgeLength - r3, edgeLength2 - r3);
        Paint paint = new Paint();
        paint.setColor(A4);
        paint.setShader(null);
        paint.setStrokeWidth(fA);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        canvas.drawArc(rectF, this.f63753p, this.f63761r, false, paint);
    }

    private void f(Canvas canvas) {
        float edgeLength = getEdgeLength() / 2.0f;
        canvas.drawBitmap(this.f63760q4, edgeLength - a(30.0f, getContext()), edgeLength - a(53.0f, getContext()), this.f63736a);
    }

    private void g(Canvas canvas) {
        Context context = getContext();
        float edgeLength = getEdgeLength() / 2.0f;
        float fA = a(19.0f, context);
        int iSqrt = (int) (edgeLength - a((this.f63745i + this.f63748k) + 2, getContext()) > fA ? Math.sqrt((r3 * r3) - (fA * fA)) * 2.0d : 0.0d);
        this.f63742e.setTextSize(a(this.A, context));
        this.f63742e.setTextAlign(Paint.Align.CENTER);
        this.f63742e.setColor(F4);
        if (this.f63764s4 == null || this.f63765t4 != iSqrt) {
            this.f63764s4 = new StaticLayout(this.f63762r4, this.f63742e, iSqrt, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.f63765t4 = iSqrt;
        }
        canvas.save();
        canvas.translate(edgeLength, fA + edgeLength);
        this.f63764s4.draw(canvas);
        canvas.restore();
    }

    private Bitmap getArcBackground() {
        Bitmap bitmapB = b(getEdgeLength(), getEdgeLength());
        Canvas canvas = new Canvas(bitmapB);
        Paint paint = new Paint();
        if (this.f63743f == null) {
            Bitmap bitmap = this.P;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.f63743f = new BitmapShader(bitmap, tileMode, tileMode);
        }
        paint.setShader(this.f63743f);
        float fA = a(this.f63745i, getContext());
        paint.setStrokeWidth(fA);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        RectF rectF = new RectF();
        float fA2 = (int) ((fA / 2.0f) + a(this.f63748k, getContext()));
        rectF.set(fA2, fA2, r0 - r4, r1 - r4);
        canvas.drawArc(rectF, this.f63753p, this.f63761r, false, paint);
        return bitmapB;
    }

    private int getArcRadius() {
        return ((getEdgeLength() / 2) - ((int) (a(this.f63744g, getContext()) / 2.0f))) - getPickerBoundOffset();
    }

    private Bitmap getBorderBitmap() {
        Bitmap bitmapB = b(getEdgeLength(), getEdgeLength());
        Canvas canvas = new Canvas(bitmapB);
        Paint paint = new Paint();
        paint.setColor(C4);
        paint.setShader(null);
        float fA = a(this.f63745i, getContext()) + a(this.f63751o, getContext());
        paint.setStrokeWidth(fA);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        RectF rectF = new RectF();
        float fA2 = (int) ((fA / 2.0f) + a(this.f63748k, getContext()));
        rectF.set(fA2, fA2, r0 - r3, r1 - r3);
        canvas.drawArc(rectF, this.f63753p, this.f63761r, false, paint);
        paint.setStrokeWidth(a(this.f63745i, getContext()));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawArc(rectF, this.f63753p, this.f63761r, false, paint);
        return bitmapB;
    }

    private int getEdgeLength() {
        return Math.min((int) this.I.width(), (int) this.I.height());
    }

    private Bitmap getGradientBackground() {
        int edgeLength = getEdgeLength();
        int edgeLength2 = getEdgeLength();
        Bitmap bitmapB = b(edgeLength, edgeLength2);
        Canvas canvas = new Canvas(bitmapB);
        float f11 = edgeLength / 2;
        float f12 = edgeLength2 / 2;
        SweepGradient sweepGradient = new SweepGradient(f11, f12, B4, (float[]) null);
        Paint paint = new Paint();
        paint.setShader(sweepGradient);
        canvas.rotate(90.0f, f11, f12);
        canvas.drawRect(0.0f, 0.0f, edgeLength, edgeLength2, paint);
        return bitmapB;
    }

    private int getPickerBoundOffset() {
        return (int) a(this.f63748k + this.f63751o + 2.0f, getContext());
    }

    private void h(Canvas canvas) {
        float edgeLength = getEdgeLength() / 2;
        float fA = a(14.0f, getContext());
        float f11 = 2.0f * fA;
        float fA2 = a(60.0f, getContext());
        float f12 = edgeLength - fA;
        float f13 = fA + edgeLength;
        float f14 = (edgeLength - fA2) - f11;
        float f15 = edgeLength + fA2;
        RectF rectF = this.M1;
        rectF.left = f14;
        rectF.top = f12;
        rectF.right = f14 + f11;
        rectF.bottom = f13;
        RectF rectF2 = this.f63777y1;
        rectF2.left = f15;
        rectF2.top = f12;
        rectF2.right = f15 + f11;
        rectF2.bottom = f13;
        if (this.f63766u4) {
            canvas.drawBitmap(this.f63738b1, (Rect) null, rectF, this.f63736a);
            canvas.drawBitmap(this.f63754p0, (Rect) null, this.f63777y1, this.f63736a);
        } else {
            canvas.drawBitmap(this.f63755p1, (Rect) null, rectF, this.f63736a);
            canvas.drawBitmap(this.f63746i1, (Rect) null, this.f63777y1, this.f63736a);
        }
    }

    private void i(Canvas canvas) {
        float edgeLength = getEdgeLength() / 2;
        float fA = edgeLength - a((this.f63745i + this.f63748k) + 2, getContext());
        canvas.drawCircle(edgeLength, edgeLength, fA, this.f63737b);
        canvas.drawCircle(edgeLength, edgeLength, fA, this.f63740c);
    }

    private void j(Canvas canvas) {
        float edgeLength = getEdgeLength() / 2;
        Context context = getContext();
        this.f63742e.setColor(D4);
        this.f63742e.setTextAlign(Paint.Align.LEFT);
        this.f63742e.setTextSize(a(this.f63772w, context));
        float f11 = this.f63778y2;
        String str = "--";
        String strValueOf = f11 == -200.0f ? "--" : String.valueOf(Math.round(f11));
        this.f63742e.getTextBounds(strValueOf, 0, strValueOf.length(), this.f63747i2);
        Rect rect = this.f63747i2;
        float f12 = rect.bottom - rect.top;
        float fMeasureText = this.f63742e.measureText(strValueOf);
        this.f63742e.setTextSize(a(this.f63773x, context));
        float fMeasureText2 = edgeLength - ((this.f63742e.measureText("°C") + fMeasureText) / 2.0f);
        float f13 = (f12 / 2.0f) + edgeLength;
        this.f63742e.setTextSize(a(this.f63772w, context));
        this.f63742e.setFakeBoldText(true);
        if (strValueOf.equals("--")) {
            canvas.drawText(strValueOf, edgeLength - (fMeasureText / 2.0f), (a(14.0f, getContext()) / 2.0f) + edgeLength + f12, this.f63742e);
        } else {
            canvas.drawText(strValueOf, fMeasureText2, f13, this.f63742e);
            this.f63742e.setTextSize(a(this.f63773x, context));
            canvas.drawText("°C", fMeasureText2 + fMeasureText, f13, this.f63742e);
        }
        if (this.f63750n4) {
            this.f63742e.setTextAlign(Paint.Align.CENTER);
            this.f63742e.setTextSize(a(this.f63776y, context));
            this.f63742e.setColor(E4);
            this.f63742e.setFakeBoldText(false);
            canvas.drawText(this.f63757p3, edgeLength, edgeLength - a(34.0f, context), this.f63742e);
        }
        if (this.f63749m4) {
            String strReplace = String.format(this.f63770v3, Float.valueOf(this.V2));
            String str2 = String.format("%.1f", Float.valueOf(this.V2));
            if (strReplace.contains("-200.0")) {
                strReplace = strReplace.replace("-200.0", "--");
            } else {
                str = str2;
            }
            float fA = a(38.0f, context);
            this.f63742e.setTextSize(a(this.f63779z, context));
            this.f63742e.getTextBounds(strReplace, 0, strReplace.length(), this.f63756p2);
            float fWidth = this.f63756p2.width();
            float fHeight = this.f63756p2.height();
            double dSqrt = edgeLength - a((this.f63745i + this.f63748k) + 2, getContext()) > fA ? Math.sqrt((r8 * r8) - (fA * fA)) * 2.0d : 0.0d;
            if (dSqrt <= 0.0d || fWidth <= dSqrt * 0.8d) {
                canvas.drawText(strReplace, edgeLength, fA + edgeLength, this.f63742e);
                return;
            }
            int iIndexOf = strReplace.indexOf(str);
            if (iIndexOf == -1) {
                canvas.drawText(strReplace, edgeLength, fA + edgeLength, this.f63742e);
                return;
            }
            String strSubstring = strReplace.substring(iIndexOf);
            float f14 = fA + edgeLength;
            canvas.drawText(strReplace.substring(0, iIndexOf), edgeLength, f14, this.f63742e);
            canvas.drawText(strSubstring, edgeLength, f14 + fHeight + a(this.f63767v - 4, getContext()), this.f63742e);
        }
    }

    private void k(Canvas canvas) {
        if (this.H) {
            float edgeLength = getEdgeLength() / 2;
            float fA = a(62.0f, getContext());
            float fA2 = a(12.0f, getContext());
            float f11 = 2.0f * fA2;
            float f12 = edgeLength - fA2;
            if (this.B) {
                f12 += fA2 + 3.0f;
            }
            float f13 = edgeLength + fA;
            RectF rectF = this.f63739b2;
            rectF.left = f12;
            rectF.top = f13;
            rectF.right = f12 + f11;
            rectF.bottom = f13 + f11;
            canvas.drawBitmap(this.f63774x1, (Rect) null, rectF, this.f63736a);
        }
    }

    private void l(MotionEvent motionEvent) {
        this.f63771v4 = false;
        if (D(motionEvent)) {
            F(this.L.centerX(), this.L.centerY(), true);
        } else {
            F(motionEvent.getX(), motionEvent.getY(), true);
        }
        getParent().requestDisallowInterceptTouchEvent(false);
    }

    private float m(float f11) {
        float f12 = this.f63769v2;
        if (f11 <= f12) {
            return this.f63753p;
        }
        float f13 = this.f63775x2;
        if (f11 >= f13) {
            return this.f63759q;
        }
        float f14 = this.f63753p + (((f11 - f12) / (f13 - f12)) * this.f63761r);
        return f14 > 360.0f ? f14 - 360.0f : f14;
    }

    private double n(float f11, float f12) {
        double degrees = Math.toDegrees(Math.atan2(f12 - (getEdgeLength() / 2), f11 - (getEdgeLength() / 2)));
        return degrees > 0.0d ? degrees : degrees + 360.0d;
    }

    private Bitmap o(int i11) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private Bitmap p(int i11, float f11) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.setAlpha((int) (f11 * 255.0f));
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float q(double r7) {
        /*
            r6 = this;
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 <= 0) goto L12
            float r2 = r6.f63753p
            double r3 = (double) r2
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 >= 0) goto L12
            double r2 = (double) r2
            goto L13
        L12:
            r2 = r7
        L13:
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1f
            float r0 = r6.f63759q
            double r4 = (double) r0
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 <= 0) goto L1f
            double r2 = (double) r0
        L1f:
            float r7 = r6.f63753p
            double r7 = (double) r7
            double r2 = r2 - r7
            r7 = 0
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 >= 0) goto L2f
            r7 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r2 = r2 + r7
        L2f:
            float r7 = r6.f63775x2
            float r8 = r6.f63769v2
            float r7 = r7 - r8
            float r0 = r6.f63761r
            float r1 = r0 / r7
            double r4 = (double) r1
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 >= 0) goto L3e
            goto L43
        L3e:
            float r0 = r0 / r7
            double r0 = (double) r0
            double r2 = r2 / r0
            float r7 = (float) r2
            float r8 = r8 + r7
        L43:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.trv.TempCircleSlidePicker.q(double):float");
    }

    private boolean r(MotionEvent motionEvent) {
        if (z(motionEvent)) {
            return true;
        }
        if (x() && y(motionEvent)) {
            return true;
        }
        return B() && C(motionEvent);
    }

    private void s() {
        t();
        u();
    }

    private void setSelectRectPosition(double d11) {
        int iA = (int) (a(this.f63744g, getContext()) / 2.0f);
        int edgeLength = getEdgeLength();
        int edgeLength2 = getEdgeLength();
        int arcRadius = getArcRadius();
        if (d11 > 90.0d) {
            float f11 = this.f63753p;
            if (d11 < f11) {
                d11 = f11;
            }
        }
        if (d11 < 90.0d) {
            float f12 = this.f63759q;
            if (d11 > f12) {
                d11 = f12;
            }
        }
        double radians = Math.toRadians(d11);
        double d12 = arcRadius;
        int iSin = ((int) (Math.sin(radians) * d12)) + (edgeLength / 2);
        int iCos = ((int) (d12 * Math.cos(radians))) + (edgeLength2 / 2);
        int pickerBoundOffset = getPickerBoundOffset();
        int iMax = Math.max(iCos - iA, pickerBoundOffset);
        this.L.set(iMax, Math.max(iSin - iA, pickerBoundOffset), (int) Math.min(r11 + r0, edgeLength - pickerBoundOffset), (int) Math.min(r0 + r1, edgeLength2 - pickerBoundOffset));
    }

    private void t() {
        Paint paint = new Paint();
        this.f63736a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f63737b = paint2;
        paint2.setAntiAlias(true);
        this.f63737b.setStyle(Paint.Style.FILL);
        this.f63737b.setColor(-1);
        this.f63740c = new Paint();
        this.f63737b.setAntiAlias(true);
        this.f63740c.setStrokeWidth(a(this.f63767v, getContext()));
        this.f63740c.setStyle(Paint.Style.STROKE);
        this.f63740c.setColor(ContextCompat.getColor(getContext(), R.color.color_F5F5F5));
        Paint paint3 = new Paint();
        this.f63741d = paint3;
        paint3.setStrokeWidth(a(this.f63763s, getContext()));
        this.f63741d.setStyle(Paint.Style.STROKE);
        this.f63741d.setStrokeCap(Paint.Cap.ROUND);
        this.f63741d.setColor(-1);
        TextPaint textPaint = new TextPaint();
        this.f63742e = textPaint;
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f63742e.setColor(D4);
        this.f63742e.setAntiAlias(true);
        this.f63742e.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Light.ttf"));
    }

    private void u() {
        this.f63754p0 = o(R.drawable.ic_trv_increase);
        this.f63738b1 = o(R.drawable.ic_trv_decrease);
        this.f63746i1 = p(R.drawable.ic_trv_increase_disable, 0.5f);
        this.f63755p1 = p(R.drawable.ic_trv_decrease_disable, 0.5f);
        this.f63768v1 = o(R.drawable.ic_child_protection);
        this.f63774x1 = o(R.drawable.ic_open_window);
        this.f63760q4 = o(R.drawable.ic_freeze_protection);
        this.f63757p3 = getContext().getString(R.string.smart_action_heating_to_v2);
        this.f63770v3 = getContext().getString(R.string.trv_current_temp_up_case_v2);
        this.f63762r4 = getContext().getString(R.string.frost_protection_Str);
    }

    private void v() {
        setSelectRectPosition(this.f63778y2 == -200.0f ? 270.0d : m(r0));
    }

    private void w(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.TempCircleSlidePicker, i11, 0);
        this.f63749m4 = typedArrayObtainStyledAttributes.getBoolean(1, true);
        this.f63750n4 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f63752o4 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private boolean y(MotionEvent motionEvent) {
        a aVar;
        if (!this.V1.contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        if (motionEvent.getAction() == 1 && (aVar = this.M) != null) {
            aVar.B();
        }
        return true;
    }

    private boolean z(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        if (this.f63777y1.contains(x11, y11)) {
            if (motionEvent.getAction() == 1) {
                if (this.f63778y2 == -200.0f) {
                    this.f63778y2 = 25.0f;
                    G(25.0f, true);
                } else if (Math.round(r8 + 1.0f) <= this.f63775x2) {
                    float f11 = this.f63778y2 + 1.0f;
                    this.f63778y2 = f11;
                    G(f11, true);
                }
            }
            return true;
        }
        if (!this.M1.contains(x11, y11)) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            if (this.f63778y2 == -200.0f) {
                this.f63778y2 = 25.0f;
                G(25.0f, true);
            } else if (Math.round(r8 - 1.0f) >= this.f63769v2) {
                float f12 = this.f63778y2 - 1.0f;
                this.f63778y2 = f12;
                G(f12, true);
            }
        }
        return true;
    }

    public boolean B() {
        return this.H;
    }

    @VisibleForTesting
    public int getArcRadiusForTest() {
        return getArcRadius();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        i(canvas);
        if (this.f63758p4) {
            e(canvas);
            f(canvas);
            g(canvas);
            return;
        }
        if (this.P == null) {
            this.P = getGradientBackground();
            this.Q = getArcBackground();
            this.W = getBorderBitmap();
        }
        canvas.save();
        canvas.drawBitmap(this.Q, 0.0f, 0.0f, this.f63736a);
        canvas.restore();
        if (isEnabled()) {
            d(canvas);
        }
        canvas.drawBitmap(this.W, 0.0f, 0.0f, this.f63736a);
        j(canvas);
        h(canvas);
        c(canvas);
        k(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.I.set(0.0f, 0.0f, i13 - i11, i14 - i12);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int iMin = Math.min(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        setMeasuredDimension(iMin, iMin);
        v();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.I.set(0.0f, 0.0f, i11, i12);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f63758p4 && this.f63766u4) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (!this.f63771v4) {
                            return false;
                        }
                        if (!D(motionEvent)) {
                            F(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        return true;
                    }
                    if (action != 3) {
                        return super.onTouchEvent(motionEvent);
                    }
                }
                if (this.f63771v4) {
                    l(motionEvent);
                } else {
                    r(motionEvent);
                }
                return true;
            }
            if (r(motionEvent)) {
                return true;
            }
            if (A(motionEvent.getX(), motionEvent.getY())) {
                E(motionEvent);
                return true;
            }
        }
        return false;
    }

    public void setChildProtectionEnabled(boolean z11) {
        this.B = z11;
        invalidate();
    }

    public void setFrostProtectionState(boolean z11) {
        if (this.f63758p4 == z11) {
            return;
        }
        this.f63758p4 = z11;
        invalidate();
    }

    public void setShowCurrentTempText(boolean z11) {
        this.f63749m4 = z11;
        invalidate();
    }

    public void setTemp(float f11, float f12, float f13, float f14) {
        this.f63778y2 = f11;
        this.V2 = f12;
        this.f63769v2 = f13;
        this.f63775x2 = f14;
        setSelectRectPosition(m(f11));
        invalidate();
    }

    public void setTempChangeListener(a aVar) {
        this.M = aVar;
    }

    public void setTempPickerEnabled(boolean z11) {
        if (this.f63766u4 == z11) {
            return;
        }
        this.f63766u4 = z11;
        invalidate();
    }

    public void setWindowOpenEnabled(boolean z11) {
        if (this.H == z11) {
            return;
        }
        this.H = z11;
        invalidate();
    }

    public boolean x() {
        return this.B;
    }

    public TempCircleSlidePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TempCircleSlidePicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63744g = 36;
        this.f63745i = 36 + 4;
        this.f63748k = 2;
        this.f63751o = 0.2f;
        this.f63753p = 120.0f;
        this.f63759q = 60.0f;
        this.f63761r = 300.0f;
        this.f63763s = 3;
        this.f63767v = 10;
        this.f63772w = 40;
        this.f63773x = 20;
        this.f63776y = 12;
        this.f63779z = 14;
        this.A = 16;
        this.B = false;
        this.H = false;
        this.I = new RectF();
        this.L = new RectF();
        this.P = null;
        this.Q = null;
        this.W = null;
        this.f63754p0 = null;
        this.f63738b1 = null;
        this.f63746i1 = null;
        this.f63755p1 = null;
        this.f63768v1 = null;
        this.f63774x1 = null;
        this.f63777y1 = new RectF();
        this.M1 = new RectF();
        this.V1 = new RectF();
        this.f63739b2 = new RectF();
        this.f63747i2 = new Rect();
        this.f63756p2 = new Rect();
        this.f63769v2 = 5.0f;
        this.f63775x2 = 30.0f;
        this.f63778y2 = -200.0f;
        this.V2 = -200.0f;
        this.f63749m4 = true;
        this.f63750n4 = true;
        this.f63752o4 = true;
        this.f63758p4 = false;
        this.f63760q4 = null;
        this.f63766u4 = true;
        this.f63771v4 = false;
        s();
        w(context, attributeSet, i11);
    }

    public void setTemp(float f11, float f12, float f13) {
        this.f63778y2 = f11;
        this.f63769v2 = f12;
        this.f63775x2 = f13;
        setSelectRectPosition(m(f11));
        invalidate();
    }

    public void setTemp(float f11, float f12) {
        this.f63769v2 = f11;
        this.f63775x2 = f12;
        setSelectRectPosition(m(this.f63778y2));
        invalidate();
    }
}
