package com.tplink.hellotp.features.device.detail.light.picker.grid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.a0;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import u7.f;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ColorGridPickerView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f14220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f14221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f14222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f14223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f14224g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<Point, RectF> f14225i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f14226k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f14227o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f14228p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14229q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f14230r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f14231s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Point f14232v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private PointF f14233w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String[][] f14234x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private a f14235y;

    public interface a {
        void a(Point point, boolean z11);
    }

    public ColorGridPickerView(Context context) {
        super(context);
        this.f14220c = new RectF();
        this.f14223f = new Paint();
        this.f14224g = new Paint();
        this.f14230r = Integer.MIN_VALUE;
        i(null);
    }

    private void a() {
        if (this.f14218a < 1 || this.f14219b < 1) {
            return;
        }
        this.f14221d = getWidth() / this.f14218a;
        this.f14222e = getHeight() / this.f14219b;
        this.f14225i = h();
        invalidate();
    }

    private void b(Canvas canvas, int i11, int i12) {
        try {
            String[][] strArr = this.f14234x;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            this.f14223f.setColor(Color.parseColor(strArr[i11][i12]));
            float f11 = this.f14221d;
            float f12 = this.f14222e;
            canvas.drawRect(i12 * f11, i11 * f12, (i12 + 1) * f11, (i11 + 1) * f12, this.f14223f);
        } catch (IndexOutOfBoundsException e11) {
            System.out.println(e11.getMessage());
        }
    }

    private void c(Canvas canvas) {
        PointF pointF = this.f14233w;
        if (pointF != null) {
            int i11 = this.f14228p >> 1;
            int i12 = this.f14229q >> 1;
            float f11 = pointF.x;
            float f12 = pointF.y;
            float f13 = i11;
            float f14 = i12;
            k();
            this.f14227o.setBounds((int) (f11 - f13), (int) (f12 - f14), (int) (f11 + f13), (int) (f12 + f14));
            this.f14227o.draw(canvas);
        }
    }

    private void d(Canvas canvas) {
        Map.Entry<Point, RectF> next;
        if (this.f14226k != null) {
            Point point = this.f14232v;
            if (point == null) {
                point = null;
            }
            if (point != null) {
                RectF value = this.f14225i.get(point);
                if (value == null && (next = this.f14225i.entrySet().iterator().next()) != null) {
                    value = next.getValue();
                }
                if (value != null) {
                    float fA = (int) a0.a(6.0f, getContext());
                    this.f14226k.setBounds((int) (value.left - fA), (int) (value.top - fA), (int) (value.right + fA), (int) (value.bottom + fA));
                }
            }
            this.f14226k.draw(canvas);
        }
    }

    private void e(Canvas canvas) {
        canvas.drawRect(this.f14220c, this.f14224g);
    }

    @Nullable
    private Point f(int i11, int i12) {
        for (Map.Entry<Point, RectF> entry : this.f14225i.entrySet()) {
            if (entry.getValue().contains(i11, i12)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private Map<Point, RectF> h() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i11 = 0; i11 < this.f14218a; i11++) {
            int i12 = 0;
            while (i12 < this.f14219b) {
                float f11 = this.f14221d;
                float f12 = this.f14222e;
                float f13 = (i11 + 1) * f11;
                int i13 = i12 + 1;
                linkedHashMap.put(new Point(i12, i11), new RectF(i11 * f11, i12 * f12, f13, i13 * f12));
                i12 = i13;
            }
        }
        return linkedHashMap;
    }

    private void i(AttributeSet attributeSet) {
        this.f14223f.setStyle(Paint.Style.FILL);
        setLayerType(1, isInEditMode() ? null : this.f14223f);
        Drawable drawable = ContextCompat.getDrawable(getContext(), h.color_picker_cursor);
        this.f14226k = drawable;
        drawable.mutate();
        this.f14225i = Collections.emptyMap();
        Drawable drawable2 = ContextCompat.getDrawable(getContext(), h.circular_picker_cursor);
        this.f14227o = drawable2;
        drawable2.mutate();
        this.f14224g.setStyle(Paint.Style.FILL);
        this.f14224g.setColor(getResources().getColor(f.off_white));
        this.f14224g.setAlpha(BR.speedTagLiveData);
    }

    private void j(Point point, boolean z11) {
        a aVar = this.f14235y;
        if (aVar != null) {
            aVar.a(point, z11);
        }
    }

    private void k() {
        if (this.f14232v != null) {
            try {
                GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) this.f14227o).findDrawableByLayerId(i.fillShape);
                gradientDrawable.mutate();
                String[][] strArr = this.f14234x;
                Point point = this.f14232v;
                int color = Color.parseColor(strArr[point.x][point.y]);
                GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getCurrent();
                gradientDrawable2.mutate();
                gradientDrawable2.setColor(color);
            } catch (ClassCastException unused) {
            }
        }
    }

    private void l() {
        if (this.f14227o != null) {
            int iHeight = (int) this.f14220c.height();
            int intrinsicHeight = this.f14227o.getIntrinsicHeight();
            int intrinsicWidth = this.f14227o.getIntrinsicWidth();
            this.f14229q = intrinsicHeight;
            this.f14228p = intrinsicWidth;
            if (iHeight < intrinsicHeight) {
                this.f14229q = iHeight;
                this.f14228p = (int) (intrinsicWidth * (iHeight / intrinsicHeight));
            }
            this.f14227o.setBounds(0, 0, this.f14228p, this.f14229q);
        }
    }

    private boolean m(int i11, int i12) {
        Map.Entry<Point, RectF> next;
        Point pointF = f(i11, i12);
        if (pointF == null && (next = this.f14225i.entrySet().iterator().next()) != null) {
            pointF = next.getKey();
        }
        boolean z11 = pointF != this.f14232v;
        if (z11) {
            setSelectedCell(pointF);
        }
        return z11;
    }

    public RectF g(Point point) {
        Map<Point, RectF> map = this.f14225i;
        if (map == null) {
            return null;
        }
        for (Map.Entry<Point, RectF> entry : map.entrySet()) {
            if (entry.getKey().equals(point)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public int getNumColumns() {
        return this.f14218a;
    }

    public int getNumRows() {
        return this.f14219b;
    }

    @Nullable
    public Point getSelectedCell() {
        return this.f14232v;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f14218a == 0 || this.f14219b == 0) {
            return;
        }
        for (int i11 = 0; i11 < this.f14218a; i11++) {
            for (int i12 = 0; i12 < this.f14219b; i12++) {
                b(canvas, i12, i11);
            }
        }
        if (!isActivated()) {
            e(canvas);
        } else if (this.f14233w != null) {
            c(canvas);
        } else {
            d(canvas);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f14220c.set(0.0f, 0.0f, i13 - i11, i14 - i12);
        l();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        a();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            this.f14233w = null;
            if (motionEvent.getX() <= this.f14220c.right && motionEvent.getX() >= this.f14220c.left && motionEvent.getY() <= this.f14220c.bottom && motionEvent.getY() >= this.f14220c.top) {
                this.f14230r = (int) motionEvent.getX();
                int y11 = (int) motionEvent.getY();
                this.f14231s = y11;
                boolean zM = m(this.f14230r, y11);
                if (zM) {
                    invalidate();
                }
                int action = motionEvent.getAction();
                if (action == 0) {
                    if (zM) {
                        j(this.f14232v, false);
                    }
                    return true;
                }
                if (action == 1) {
                    j(this.f14232v, true);
                    return true;
                }
                if (action == 2) {
                    if (zM) {
                        j(this.f14232v, false);
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                j(this.f14232v, true);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCellColors(String[][] strArr) {
        this.f14234x = strArr;
    }

    public void setGridEnabled(boolean z11) {
        setActivated(z11);
        invalidate();
    }

    public void setGridSelectionListener(a aVar) {
        this.f14235y = aVar;
    }

    public void setIsWhite(boolean z11) {
        if (z11) {
            this.f14226k = ContextCompat.getDrawable(getContext(), h.pill_picker_cursor);
        } else {
            this.f14226k = ContextCompat.getDrawable(getContext(), h.color_picker_cursor);
        }
        this.f14226k.mutate();
        invalidate();
    }

    public void setNumColumns(int i11) {
        this.f14218a = i11;
        a();
    }

    public void setNumRows(int i11) {
        this.f14219b = i11;
        a();
    }

    public void setPreciseSelection(PointF pointF) {
        this.f14233w = pointF;
    }

    public void setSelectedCell(Point point) {
        this.f14232v = point;
    }

    public ColorGridPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14220c = new RectF();
        this.f14223f = new Paint();
        this.f14224g = new Paint();
        this.f14230r = Integer.MIN_VALUE;
        i(attributeSet);
    }

    public ColorGridPickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14220c = new RectF();
        this.f14223f = new Paint();
        this.f14224g = new Paint();
        this.f14230r = Integer.MIN_VALUE;
        i(attributeSet);
    }
}
