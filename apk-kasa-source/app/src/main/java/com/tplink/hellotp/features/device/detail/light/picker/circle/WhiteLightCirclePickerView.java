package com.tplink.hellotp.features.device.detail.light.picker.circle;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.detail.light.picker.circle.a;
import com.tplink.hellotp.util.a0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import u7.f;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class WhiteLightCirclePickerView extends View {
    private static final String Q = "WhiteLightCirclePickerView";
    private Map<Integer, Rect> A;
    private int[] B;
    private int[] H;
    private NavigableMap<Integer, Integer> I;
    private NavigableMap<Integer, Integer> L;
    private a M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f13984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f13986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f13989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f13990g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f13991i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f13992k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextPaint f13993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Shader f13994p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13995q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RectF f13996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Rect f13997s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Rect f13998v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Integer f13999w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f14000x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f14001y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f14002z;

    public interface a {
        void a(Integer num, boolean z11);
    }

    public WhiteLightCirclePickerView(Context context) {
        super(context);
        this.f13984a = new StringBuilder();
        this.f13996r = new RectF();
        this.f13997s = new Rect();
        this.f13998v = new Rect();
        this.B = new int[2];
        this.H = new int[2];
        this.I = new TreeMap();
        this.P = true;
        n();
    }

    private void A(int i11, int i12) {
        int[] iArr = this.H;
        iArr[0] = i11;
        iArr[1] = i12;
    }

    private boolean B(int i11) {
        int i12 = this.f14002z >> 1;
        float fCenterX = this.f13996r.centerX() - (this.f14001y >> 1);
        Rect rect = this.A.get(0);
        Map<Integer, Rect> map = this.A;
        float fMax = Math.max(rect.bottom - i12, Math.min(i11 - i12, map.get(Integer.valueOf(map.size() - 1)).bottom - i12));
        int i13 = (int) fCenterX;
        int i14 = this.f14001y + i13;
        int i15 = (int) fMax;
        int i16 = this.f14002z + i15;
        boolean z11 = i16 != this.f13997s.bottom;
        if (z11) {
            z(i13, i15, i14, i16);
        }
        return z11;
    }

    private void a() {
        if (this.f13986c != null) {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.f13996r.bottom, this.f13986c, (float[]) null, Shader.TileMode.MIRROR);
            this.f13994p = linearGradient;
            this.f13989f.setShader(linearGradient);
        }
    }

    private void b() {
        int i11 = this.f13985b;
        if (i11 < 1) {
            return;
        }
        this.f13987d = getHeight() / (i11 + 1);
        this.f13988e = this.f14001y + ((int) a0.a(4.0f, getContext()));
        this.A = j();
    }

    private int c(Rect rect) {
        int iRound = Math.round(rect.exactCenterY());
        boolean z11 = iRound == this.B[1];
        int iCenterY = rect.centerY();
        if (!z11) {
            iRound = iCenterY;
        }
        Integer numM = m(this.L, Integer.valueOf(iRound));
        return numM == null ? this.H[0] : numM.intValue();
    }

    private Bitmap d(int i11, int i12) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawCircle(this.f13996r.centerX(), this.f13996r.centerY(), this.f13996r.width() / 2.0f, this.f13989f);
        return bitmapCreateBitmap;
    }

    private void e(Canvas canvas) {
        canvas.drawCircle(this.f13996r.centerX(), this.f13996r.centerY(), (this.f13996r.width() / 2.0f) - a0.a(1.0f, getContext()), this.f13990g);
    }

    private void f(Canvas canvas) {
        if (this.f14000x != null && t()) {
            Rect rect = this.f13997s;
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = rect.top;
            int i14 = rect.bottom;
            x();
            this.f14000x.setBounds(i11, i13, i12, i14);
            this.f14000x.draw(canvas);
        }
    }

    private void g(Canvas canvas) {
        Integer selectedValue = getSelectedValue();
        if (selectedValue == null) {
            return;
        }
        this.f13984a.setLength(0);
        this.f13984a.append(selectedValue);
        this.f13984a.append("K");
        String string = this.f13984a.toString();
        this.f13993o.setColor(selectedValue.intValue() > 5000 ? -5524276 : -1530276);
        this.f13993o.getTextBounds(string, 0, string.length(), this.f13998v);
        int iHeight = this.f13998v.height() >> 1;
        int iA = (int) a0.a(30.0f, getContext());
        canvas.drawText(string, r3.right + iA, this.f13997s.exactCenterY() + iHeight, this.f13993o);
    }

    @Nullable
    private Integer getSelectedValue() {
        return this.f13999w;
    }

    private void h(Canvas canvas) {
        Bitmap bitmap = this.f13992k;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    private void i(Canvas canvas, int i11) {
        try {
            Rect rect = this.A.get(Integer.valueOf(i11));
            if (rect == null) {
                return;
            }
            float f11 = rect.left;
            int i12 = rect.bottom;
            canvas.drawLine(f11, i12, rect.right, i12, this.f13991i);
        } catch (IndexOutOfBoundsException e11) {
            System.out.println(e11.getMessage());
        }
    }

    private Map<Integer, Rect> j() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int width = getWidth() / 2;
        int i11 = this.f13988e;
        int i12 = width - (i11 / 2);
        int i13 = i11 + i12;
        int i14 = 0;
        while (i14 < this.f13985b) {
            int i15 = this.f13987d;
            int i16 = i14 + 1;
            linkedHashMap.put(Integer.valueOf(i14), new Rect(i12, i14 * i15, i13, i15 * i16));
            i14 = i16;
        }
        return linkedHashMap;
    }

    private NavigableMap<Integer, Integer> k() {
        TreeMap treeMap = new TreeMap();
        NavigableMap<Integer, Integer> navigableMap = this.I;
        if (navigableMap != null && !navigableMap.isEmpty()) {
            for (Map.Entry<Integer, Integer> entry : this.I.entrySet()) {
                treeMap.put(Integer.valueOf(entry.getValue().intValue()), Integer.valueOf(entry.getKey().intValue()));
            }
            int[] iArr = this.B;
            int i11 = iArr[0];
            int i12 = iArr[1];
            int[] iArr2 = this.H;
            int i13 = iArr2[0];
            int i14 = iArr2[1];
            treeMap.put(Integer.valueOf(i11), Integer.valueOf(i13));
            treeMap.put(Integer.valueOf(i12), Integer.valueOf(i14));
        }
        return treeMap;
    }

    private NavigableMap<Integer, Integer> l() {
        TreeMap treeMap = new TreeMap();
        int[] iArr = this.H;
        int i11 = iArr[1];
        if (i11 <= 0) {
            return treeMap;
        }
        int i12 = iArr[0];
        for (int i13 = i12; i13 < i11; i13++) {
            int iW = w(i13, 5);
            treeMap.put(Integer.valueOf(iW), Integer.valueOf(q(this.H, this.B, iW)));
        }
        int[] iArr2 = this.B;
        int i14 = iArr2[0];
        int i15 = iArr2[1];
        treeMap.put(Integer.valueOf(i12), Integer.valueOf(i14));
        treeMap.put(Integer.valueOf(i11), Integer.valueOf(i15));
        return treeMap;
    }

    private Integer m(NavigableMap<Integer, Integer> navigableMap, Integer num) {
        Integer num2;
        Integer numCeilingKey = navigableMap.ceilingKey(num);
        Integer numFloorKey = navigableMap.floorKey(num);
        if (numCeilingKey == null || numFloorKey == null) {
            num2 = null;
        } else {
            Integer numValueOf = Integer.valueOf(Math.abs(num.intValue() - numCeilingKey.intValue()));
            Integer numValueOf2 = Integer.valueOf(Math.abs(num.intValue() - numFloorKey.intValue()));
            num2 = Integer.valueOf(Math.min(numValueOf.intValue(), numValueOf2.intValue())).equals(numValueOf2) ? numFloorKey : numCeilingKey;
        }
        if (num2 != null || numCeilingKey == null) {
            if (num2 == null && numFloorKey != null) {
                numCeilingKey = numFloorKey;
            } else {
                if (num2 == null) {
                    return 0;
                }
                numCeilingKey = num2;
            }
        }
        return navigableMap.get(numCeilingKey);
    }

    private void n() {
        TextPaint textPaint = new TextPaint();
        this.f13993o = textPaint;
        textPaint.setAntiAlias(true);
        this.f13993o.setTextSize(a0.a(10.0f, getContext()));
        this.f13993o.setTextAlign(Paint.Align.CENTER);
        Paint paint = new Paint(3);
        this.f13989f = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f13990g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f13990g.setStrokeWidth(a0.a(1.0f, getContext()));
        this.f13990g.setColor(ContextCompat.getColor(getContext(), f.light_picker_circle_border));
        Paint paint3 = new Paint(1);
        this.f13991i = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f13991i.setStrokeWidth(a0.a(1.0f, getContext()));
        this.f13991i.setColor(ContextCompat.getColor(getContext(), f.light_picker_circle_marker));
        Drawable drawable = ContextCompat.getDrawable(getContext(), h.circular_picker_cursor);
        this.f14000x = drawable;
        drawable.mutate();
        setLayerType(1, isInEditMode() ? null : this.f13989f);
    }

    private void p() {
        Map<Integer, Rect> map = this.A;
        if (map == null || map.isEmpty()) {
            return;
        }
        Rect rect = this.A.get(0);
        Map<Integer, Rect> map2 = this.A;
        Rect rect2 = map2.get(Integer.valueOf(map2.size() - 1));
        int[] iArr = this.B;
        iArr[0] = rect.bottom;
        iArr[1] = rect2.bottom;
        this.I = l();
        this.L = k();
    }

    private int q(int[] iArr, int[] iArr2, int i11) {
        int i12 = iArr[0];
        int i13 = iArr2[1];
        int i14 = iArr2[0];
        return Math.round((((i11 - i12) * (i13 - i14)) / (iArr[1] - i12)) + i14);
    }

    private boolean s(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        double dCenterX = ((double) x11) - ((double) this.f13996r.centerX());
        double dCenterY = ((double) y11) - ((double) this.f13996r.centerY());
        double dWidth = this.f13996r.width() / 2.0f;
        return (dCenterX * dCenterX) + (dCenterY * dCenterY) <= dWidth * dWidth;
    }

    private void setGradientColors(int[] iArr) {
        this.f13986c = iArr;
    }

    private void setNumMarkers(int i11) {
        this.f13985b = i11;
        b();
    }

    private void setSelectedValue(int i11) {
        this.f13999w = Integer.valueOf(i11);
    }

    private boolean t() {
        Rect rect = this.f13997s;
        return (rect == null || rect.left == 0 || rect.top == 0 || rect.right == 0 || rect.bottom == 0) ? false : true;
    }

    private void u(Rect rect, boolean z11) {
        int iC = c(rect);
        setSelectedValue(iC);
        a aVar = this.M;
        if (aVar != null) {
            aVar.a(Integer.valueOf(iC), z11);
        }
    }

    private int w(int i11, int i12) {
        int i13 = i11 % i12;
        return i11 + (i13 < i12 / 2 ? -i13 : i12 - i13);
    }

    private void x() {
        if (this.f13997s != null) {
            try {
                GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) this.f14000x).findDrawableByLayerId(i.fillShape);
                gradientDrawable.mutate();
                int pixel = this.f13992k.getPixel(Math.round(this.f13997s.exactCenterX()), Math.round(this.f13997s.exactCenterY()));
                GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getCurrent();
                gradientDrawable2.mutate();
                gradientDrawable2.setColor(pixel);
            } catch (ClassCastException | IndexOutOfBoundsException e11) {
                Log.e(Q, Log.getStackTraceString(e11));
            }
        }
    }

    private void y() {
        if (this.f14000x != null) {
            int iHeight = (int) this.f13996r.height();
            int intrinsicHeight = this.f14000x.getIntrinsicHeight();
            int intrinsicWidth = this.f14000x.getIntrinsicWidth();
            this.f14002z = intrinsicHeight;
            this.f14001y = intrinsicWidth;
            if (iHeight < intrinsicHeight) {
                this.f14002z = iHeight;
                this.f14001y = (int) (intrinsicWidth * (iHeight / intrinsicHeight));
            }
            this.f14000x.setBounds(0, 0, this.f14001y, this.f14002z);
        }
    }

    private void z(int i11, int i12, int i13, int i14) {
        this.f13997s.set(i11, i12, i13, i14);
    }

    @VisibleForTesting
    public NavigableMap getWhiteLightMap() {
        return this.I;
    }

    public void o(a.b<Integer> bVar) {
        setGradientColors(bVar.getGradientColors());
        setNumMarkers(7);
        Integer[] numArrA = bVar.a();
        A(numArrA[0].intValue(), numArrA[1].intValue());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        h(canvas);
        e(canvas);
        for (int i11 = 0; i11 < this.f13985b; i11++) {
            i(canvas, i11);
        }
        f(canvas);
        if (this.P) {
            g(canvas);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        this.f13996r.set(0.0f, 0.0f, i15, i16);
        y();
        b();
        p();
        a();
        this.f13992k = d(i15, i16);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin = Math.min(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        setMeasuredDimension(iMin, iMin);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (s(motionEvent)) {
                int y11 = (int) motionEvent.getY();
                this.f13995q = y11;
                boolean zB = B(y11);
                if (zB) {
                    invalidate();
                }
                int action = motionEvent.getAction();
                if (action == 0) {
                    if (zB) {
                        u(this.f13997s, false);
                    }
                    return true;
                }
                if (action == 1) {
                    u(this.f13997s, true);
                    return true;
                }
                if (action == 2) {
                    if (zB) {
                        u(this.f13997s, false);
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                u(this.f13997s, true);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean r() {
        return (this.f13986c == null || this.H == null) ? false : true;
    }

    public void setSelectedRect(int i11) {
        if (this.I == null) {
            return;
        }
        setSelectedValue(i11);
        Integer numM = m(this.I, Integer.valueOf(i11));
        if (numM == null) {
            B(this.B[0]);
            return;
        }
        int iCenterX = (int) (this.f13996r.centerX() - (this.f14001y >> 1));
        int i12 = this.f14001y + iCenterX;
        int i13 = this.f14002z >> 1;
        z(iCenterX, numM.intValue() - i13, i12, numM.intValue() + i13);
    }

    public void setSelectionListener(a aVar) {
        this.M = aVar;
    }

    public void setShowText(Boolean bool) {
        this.P = bool.booleanValue();
    }

    public void v() {
        if (this.f13997s == null) {
            return;
        }
        z(0, 0, 0, 0);
        this.f13999w = null;
    }

    public WhiteLightCirclePickerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13984a = new StringBuilder();
        this.f13996r = new RectF();
        this.f13997s = new Rect();
        this.f13998v = new Rect();
        this.B = new int[2];
        this.H = new int[2];
        this.I = new TreeMap();
        this.P = true;
        n();
    }

    public WhiteLightCirclePickerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13984a = new StringBuilder();
        this.f13996r = new RectF();
        this.f13997s = new Rect();
        this.f13998v = new Rect();
        this.B = new int[2];
        this.H = new int[2];
        this.I = new TreeMap();
        this.P = true;
        n();
    }
}
