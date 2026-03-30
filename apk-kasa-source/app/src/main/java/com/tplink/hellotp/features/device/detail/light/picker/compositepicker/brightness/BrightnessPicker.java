package com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness;

import android.content.Context;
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
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.talkback.CustomViewTouchHelper;
import com.tplink.hellotp.util.a0;
import dn.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class BrightnessPicker extends View {
    private static final int Q;
    private static final int W;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final int[] f14081b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final int f14082i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f14083p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f14084p1;
    private a A;
    Bitmap B;
    Bitmap H;
    Bitmap I;
    Integer L;
    protected CustomViewTouchHelper M;
    private final List<b> P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f14085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f14086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextPaint f14087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BitmapShader f14088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14091g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f14092i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f14093k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f14094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f14095p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f14097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f14098s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f14099v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14100w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14101x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private RectF f14102y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RectF f14103z;

    public interface a {
        void p(int i11, boolean z11);
    }

    static {
        int iRgb = Color.rgb(BR.viewChangeEventSubject, BR.viewChangeEventSubject, BR.viewChangeEventSubject);
        Q = iRgb;
        int iRgb2 = Color.rgb(238, BR.visibleSmartHqLq, BR.recordDuration);
        W = iRgb2;
        int iRgb3 = Color.rgb(255, 232, BR.markPointName);
        f14083p0 = iRgb3;
        f14081b1 = new int[]{iRgb, iRgb2, iRgb3};
        f14082i1 = Color.rgb(51, 0, 0);
        f14084p1 = Color.rgb(BR.sendClickListener, BR.sendClickListener, BR.sendClickListener);
    }

    public BrightnessPicker(Context context) {
        super(context);
        this.f14089e = 38;
        this.f14090f = 38 + 4;
        this.f14091g = 2;
        this.f14092i = 0.2f;
        this.f14093k = 120;
        this.f14094o = 60;
        this.f14095p = 300;
        this.f14096q = 3;
        this.f14097r = 40;
        this.f14098s = 18;
        this.f14099v = 200;
        this.f14100w = false;
        this.f14101x = true;
        this.f14102y = new RectF();
        this.f14103z = new RectF();
        this.B = null;
        this.H = null;
        this.I = null;
        this.L = null;
        this.M = null;
        this.P = new ArrayList();
        n();
    }

    private void a(Rect rect, int i11, String str) {
        b bVar = new b(i11, rect, String.format("%s, %s", str, getContext().getString(p.talkback_double_tap_drag_tip)));
        if (dn.a.b(this.P, bVar)) {
            return;
        }
        Iterator<b> it = this.P.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b next = it.next();
            if (next.c() == i11) {
                this.P.remove(next);
                break;
            }
        }
        this.P.add(bVar);
        this.M.e(this.P);
    }

    private float b(float f11, Context context) {
        return a0.a(f11, context);
    }

    private float c(float f11) {
        return a0.n((int) f11);
    }

    private Bitmap d(int i11, int i12) {
        return Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
    }

    private void e(Canvas canvas) {
        canvas.drawArc(this.f14103z, 0.0f, 360.0f, false, this.f14086b);
        RectF rectF = this.f14103z;
        a(new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom), 0, String.format("%s: %s", getContext().getString(p.group_details_tab_brightness), Integer.valueOf(getBrightness())) + "%");
    }

    private void f(Canvas canvas) {
        StaticLayout staticLayoutK;
        if (getEnableText()) {
            if (isEnabled()) {
                this.f14087c.setTextSize(c(this.f14097r));
                String str = getBrightness() + "%";
                TextPaint textPaint = this.f14087c;
                staticLayoutK = k(str, textPaint, (int) l(str, textPaint));
            } else {
                this.f14087c.setTextSize(c(this.f14098s));
                String string = getResources().getString(p.group_brightness_tap_to_set);
                TextPaint textPaint2 = this.f14087c;
                staticLayoutK = k(string, textPaint2, (int) l(string, textPaint2));
            }
            float edgeLength = (getEdgeLength() / 2) - (staticLayoutK.getWidth() / 2);
            float edgeLength2 = (getEdgeLength() / 2) - (staticLayoutK.getHeight() / 2);
            canvas.save();
            canvas.translate(edgeLength, edgeLength2);
            staticLayoutK.draw(canvas);
            canvas.restore();
        }
    }

    private int g(int i11) {
        if (i11 <= 1) {
            return this.f14093k;
        }
        if (i11 >= 100) {
            return this.f14094o;
        }
        int i12 = this.f14093k + ((i11 * this.f14095p) / 100);
        return i12 > 360 ? i12 - 360 : i12;
    }

    private Bitmap getArcBackground() {
        Bitmap bitmapD = d(getEdgeLength(), getEdgeLength());
        Canvas canvas = new Canvas(bitmapD);
        Paint paint = new Paint();
        if (this.f14088d == null) {
            Bitmap bitmap = this.B;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.f14088d = new BitmapShader(bitmap, tileMode, tileMode);
        }
        paint.setShader(this.f14088d);
        float fB = b(this.f14090f, getContext());
        paint.setStrokeWidth(fB);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        RectF rectF = new RectF();
        float fB2 = (int) ((fB / 2.0f) + b(this.f14091g, getContext()));
        rectF.set(fB2, fB2, r0 - r4, r1 - r4);
        canvas.drawArc(rectF, this.f14093k, this.f14095p, false, paint);
        return bitmapD;
    }

    private int getArcRadius() {
        return ((getEdgeLength() / 2) - ((int) (b(this.f14089e, getContext()) / 2.0f))) - getPickerBoundOffset();
    }

    private Bitmap getBorderBitmap() {
        Bitmap bitmapD = d(getEdgeLength(), getEdgeLength());
        Canvas canvas = new Canvas(bitmapD);
        Paint paint = new Paint();
        paint.setColor(f14082i1);
        paint.setShader(null);
        float fB = b(this.f14090f, getContext()) + b(this.f14092i, getContext());
        paint.setStrokeWidth(fB);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        RectF rectF = new RectF();
        float fB2 = (int) ((fB / 2.0f) + b(this.f14091g, getContext()));
        rectF.set(fB2, fB2, r0 - r3, r1 - r3);
        canvas.drawArc(rectF, this.f14093k, this.f14095p, false, paint);
        paint.setStrokeWidth(b(this.f14090f, getContext()));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawArc(rectF, this.f14093k, this.f14095p, false, paint);
        return bitmapD;
    }

    private int getEdgeLength() {
        return Math.min((int) this.f14102y.width(), (int) this.f14102y.height());
    }

    private Bitmap getGradientBackground() {
        int edgeLength = getEdgeLength();
        int edgeLength2 = getEdgeLength();
        Bitmap bitmapD = d(edgeLength, edgeLength2);
        Canvas canvas = new Canvas(bitmapD);
        float f11 = edgeLength / 2;
        float f12 = edgeLength2 / 2;
        SweepGradient sweepGradient = new SweepGradient(f11, f12, f14081b1, (float[]) null);
        Paint paint = new Paint();
        paint.setShader(sweepGradient);
        canvas.rotate(90.0f, f11, f12);
        canvas.drawRect(0.0f, 0.0f, edgeLength, edgeLength2, paint);
        return bitmapD;
    }

    private int getPickerBoundOffset() {
        return (int) b(this.f14091g + this.f14092i + 2.0f, getContext());
    }

    private double h(float f11, float f12) {
        double degrees = Math.toDegrees(Math.atan2(f12 - (getEdgeLength() / 2), f11 - (getEdgeLength() / 2)));
        return degrees > 0.0d ? degrees : degrees + 360.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int i(double r7) {
        /*
            r6 = this;
            r0 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 <= 0) goto L12
            int r2 = r6.f14093k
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
            int r0 = r6.f14094o
            double r4 = (double) r0
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 <= 0) goto L1f
            double r2 = (double) r0
        L1f:
            int r7 = r6.f14093k
            double r7 = (double) r7
            double r2 = r2 - r7
            r7 = 0
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 >= 0) goto L2f
            r7 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r2 = r2 + r7
        L2f:
            int r7 = r6.f14095p
            int r8 = r7 / 100
            double r0 = (double) r8
            int r8 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r8 >= 0) goto L3a
            r7 = 1
            goto L43
        L3a:
            int r7 = r7 / 100
            double r7 = (double) r7
            double r2 = r2 / r7
            long r7 = java.lang.Math.round(r2)
            int r7 = (int) r7
        L43:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker.i(double):int");
    }

    private double j(float f11, float f12) {
        return Math.sqrt(Math.pow(f11 - (getEdgeLength() / 2), 2.0d) + Math.pow(f12 - (getEdgeLength() / 2), 2.0d));
    }

    private StaticLayout k(String str, TextPaint textPaint, int i11) {
        return new StaticLayout(str, textPaint, i11, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    private float l(String str, TextPaint textPaint) {
        float fMeasureText = textPaint.measureText(str);
        return b((float) this.f14099v, getContext()) < fMeasureText ? b(this.f14099v, getContext()) : fMeasureText;
    }

    private void m(float f11, float f12) {
        b bVarA = this.M.a(f11, f12);
        if (bVarA == null) {
            bVarA = this.M.b(this.M.getAccessibilityFocusedVirtualViewId());
        }
        if (bVarA != null) {
            this.M.c(this, bVarA, 1);
            this.M.invalidateVirtualView(bVarA.c());
            if (dn.a.a(getContext())) {
                getRootView().announceForAccessibility(bVarA.d());
            }
        }
    }

    private void n() {
        o();
    }

    private void o() {
        this.f14085a = new Paint();
        Paint paint = new Paint();
        this.f14086b = paint;
        paint.setStrokeWidth(b(this.f14096q, getContext()));
        this.f14086b.setStyle(Paint.Style.STROKE);
        this.f14086b.setStrokeCap(Paint.Cap.ROUND);
        this.f14086b.setColor(-1);
        TextPaint textPaint = new TextPaint();
        this.f14087c = textPaint;
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f14087c.setColor(f14084p1);
        this.f14087c.setAntiAlias(true);
        this.f14087c.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Light.ttf"));
    }

    private void p() {
        setSelectRectPosition(this.L == null ? 270.0d : g(r0.intValue()));
    }

    private boolean q(float f11, float f12) {
        double dH = h(f11, f12);
        return (dH <= ((double) (this.f14094o + 10)) || dH >= ((double) (this.f14093k + (-10)))) && j(f11, f12) < ((double) ((int) (((float) (getEdgeLength() / 2)) - b((float) this.f14091g, getContext()))));
    }

    private boolean r(MotionEvent motionEvent) {
        double dH = h(this.f14103z.centerX(), this.f14103z.centerY());
        if (dH > 90.0d && dH < 180.0d) {
            double dH2 = h(motionEvent.getX(), motionEvent.getY());
            if (dH2 > 0.0d && dH2 < 90.0d) {
                return true;
            }
            if (dH2 > 270.0d && dH2 < 360.0d) {
                return true;
            }
        }
        if (dH <= 0.0d || dH >= 90.0d) {
            return false;
        }
        double dH3 = h(motionEvent.getX(), motionEvent.getY());
        return dH3 > 90.0d && dH3 < 270.0d;
    }

    private void s(float f11, float f12, boolean z11) {
        setSelectRectPosition(h(f11, f12));
        a aVar = this.A;
        if (aVar != null) {
            aVar.p(getBrightness(), z11);
        }
        invalidate();
    }

    private void setSelectRectPosition(double d11) {
        int iB = (int) (b(this.f14089e, getContext()) / 2.0f);
        int edgeLength = getEdgeLength();
        int edgeLength2 = getEdgeLength();
        int arcRadius = getArcRadius();
        if (d11 > 90.0d) {
            int i11 = this.f14093k;
            if (d11 < i11) {
                d11 = i11;
            }
        }
        if (d11 < 90.0d) {
            int i12 = this.f14094o;
            if (d11 > i12) {
                d11 = i12;
            }
        }
        double radians = Math.toRadians(d11);
        double d12 = arcRadius;
        int iSin = ((int) (Math.sin(radians) * d12)) + (edgeLength / 2);
        int iCos = ((int) (d12 * Math.cos(radians))) + (edgeLength2 / 2);
        int pickerBoundOffset = getPickerBoundOffset();
        int iMax = Math.max(iCos - iB, pickerBoundOffset);
        this.f14103z.set(iMax, Math.max(iSin - iB, pickerBoundOffset), (int) Math.min(r11 + r0, edgeLength - pickerBoundOffset), (int) Math.min(r0 + r1, edgeLength2 - pickerBoundOffset));
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        CustomViewTouchHelper customViewTouchHelper;
        if (dn.a.a(getContext()) && (customViewTouchHelper = this.M) != null && customViewTouchHelper.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @VisibleForTesting
    public int getArcRadiusForTest() {
        return getArcRadius();
    }

    public int getBrightness() {
        Integer numValueOf = Integer.valueOf(i(h(this.f14103z.centerX(), this.f14103z.centerY())));
        this.L = numValueOf;
        return numValueOf.intValue();
    }

    public boolean getEnableText() {
        return this.f14101x;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.f14100w;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.B == null) {
            this.B = getGradientBackground();
            this.H = getArcBackground();
            this.I = getBorderBitmap();
        }
        canvas.save();
        canvas.drawBitmap(this.H, 0.0f, 0.0f, this.f14085a);
        canvas.restore();
        if (isEnabled()) {
            e(canvas);
        }
        canvas.drawBitmap(this.I, 0.0f, 0.0f, this.f14085a);
        f(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f14102y.set(0.0f, 0.0f, i13 - i11, i14 - i12);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.M == null) {
            CustomViewTouchHelper customViewTouchHelper = new CustomViewTouchHelper(this);
            this.M = customViewTouchHelper;
            ViewCompat.setAccessibilityDelegate(this, customViewTouchHelper);
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        int iMin = Math.min(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        setMeasuredDimension(iMin, iMin);
        p();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f14102y.set(0.0f, 0.0f, i11, i12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r0 != 3) goto L31;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBrightness(int i11) {
        this.L = Integer.valueOf(i11);
        this.P.clear();
        setSelectRectPosition(g(i11));
        invalidate();
    }

    public void setBrightnessChangeListener(a aVar) {
        this.A = aVar;
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        this.f14100w = z11;
        invalidate();
    }

    public void setEnabledText(boolean z11) {
        this.f14101x = z11;
    }

    public BrightnessPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14089e = 38;
        this.f14090f = 38 + 4;
        this.f14091g = 2;
        this.f14092i = 0.2f;
        this.f14093k = 120;
        this.f14094o = 60;
        this.f14095p = 300;
        this.f14096q = 3;
        this.f14097r = 40;
        this.f14098s = 18;
        this.f14099v = 200;
        this.f14100w = false;
        this.f14101x = true;
        this.f14102y = new RectF();
        this.f14103z = new RectF();
        this.B = null;
        this.H = null;
        this.I = null;
        this.L = null;
        this.M = null;
        this.P = new ArrayList();
        n();
    }

    public BrightnessPicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14089e = 38;
        this.f14090f = 38 + 4;
        this.f14091g = 2;
        this.f14092i = 0.2f;
        this.f14093k = 120;
        this.f14094o = 60;
        this.f14095p = 300;
        this.f14096q = 3;
        this.f14097r = 40;
        this.f14098s = 18;
        this.f14099v = 200;
        this.f14100w = false;
        this.f14101x = true;
        this.f14102y = new RectF();
        this.f14103z = new RectF();
        this.B = null;
        this.H = null;
        this.I = null;
        this.L = null;
        this.M = null;
        this.P = new ArrayList();
        n();
    }
}
