package com.tplink.iot.widget.progress;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.tplink.iot.Utils.j;
import java.util.ArrayList;
import n00.a;

/* JADX INFO: loaded from: classes6.dex */
public class MultistageProgress extends View {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f63502p = {Color.parseColor("#1BCBFF"), Color.parseColor("#5A74ED"), Color.parseColor("#82E61F"), Color.parseColor("#FFAA00"), Color.parseColor("#C2C2C2"), Color.parseColor("#FFFFFF")};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Float[] f63503q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f63504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f63505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f63506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f63507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect[] f63508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Float[] f63509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f63510g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f63511i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f63512k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f63513o;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        f63503q = new Float[]{fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, Float.valueOf(25.0f)};
    }

    public MultistageProgress(Context context) {
        super(context);
        this.f63507d = new RectF();
        this.f63512k = 125.0f;
        this.f63513o = j.a(getContext(), 5.0f);
        c();
    }

    public void a(int i11) {
        this.f63505b.setColor(i11);
        invalidate();
    }

    public float b(float f11, float f12) {
        return getWidth() * (f11 / f12);
    }

    public void c() {
        Paint paint = new Paint(1);
        this.f63504a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f63504a.setColor(SupportMenu.CATEGORY_MASK);
        Paint paint2 = new Paint(1);
        this.f63505b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f63505b.setColor(Color.parseColor("#d9d9d9"));
        this.f63505b.setStrokeWidth(j.a(getContext(), 2.0f));
        Paint paint3 = new Paint(1);
        this.f63506c = paint3;
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f63506c.setColor(Color.parseColor("#e7eaf0"));
        this.f63506c.setStrokeWidth(2.0f);
        setColors(f63502p, f63503q);
    }

    public void d(ArrayList<Float> arrayList, boolean z11) {
        if (arrayList == null || arrayList.size() <= 1 || arrayList.size() > 6) {
            return;
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        int i11 = z11 ? 2 : 1;
        for (int i12 = 0; i12 < arrayList.size() - i11; i12++) {
            iArr[i12] = f63502p[i12];
        }
        if (z11) {
            int[] iArr2 = f63502p;
            iArr[size - 2] = iArr2[iArr2.length - 2];
        }
        int[] iArr3 = f63502p;
        iArr[size - 1] = iArr3[iArr3.length - 1];
        Float[] fArr = new Float[arrayList.size()];
        arrayList.toArray(fArr);
        setColors(iArr, fArr);
        invalidate();
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f63508e == null) {
            return;
        }
        if (this.f63512k <= 0.0f) {
            this.f63512k = getWidth();
        }
        float height = getHeight();
        int iB = (int) b(0.0f, this.f63512k);
        if (!a.d(getContext())) {
            float f11 = 0.0f;
            int i11 = 0;
            while (true) {
                int[] iArr = this.f63510g;
                if (i11 >= iArr.length) {
                    break;
                }
                Rect rect = this.f63508e[i11];
                this.f63504a.setColor(iArr[i11]);
                float fB = f11 + b(this.f63509f[i11].floatValue(), this.f63511i);
                canvas.drawRect(f11, 0.0f, fB, height, this.f63504a);
                rect.set(Math.round(f11), 0, Math.round(fB), Math.round(height));
                i11++;
                f11 = fB;
            }
        } else {
            float f12 = 0.0f;
            int length = this.f63510g.length - 1;
            while (length > -1) {
                Rect rect2 = this.f63508e[length];
                this.f63504a.setColor(this.f63510g[length]);
                float fB2 = f12 + b(this.f63509f[length].floatValue(), this.f63511i);
                canvas.drawRect(f12, 0.0f, fB2, height, this.f63504a);
                rect2.set(Math.round(f12), 0, Math.round(fB2), Math.round(height));
                length--;
                f12 = fB2;
            }
        }
        this.f63507d.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF rectF = this.f63507d;
        float f13 = this.f63513o;
        canvas.drawRoundRect(rectF, f13, f13, this.f63505b);
        int iB2 = 0;
        for (int i12 = 0; i12 < this.f63510g.length - 1; i12++) {
            iB2 += (int) b(this.f63509f[i12].floatValue(), this.f63511i);
            if (iB2 < iB) {
                float f14 = iB2;
                canvas.drawLine(f14, 0.0f, f14, getHeight(), this.f63506c);
            }
        }
    }

    public void setColors(int[] iArr, Float[] fArr) {
        if (iArr == null || fArr == null) {
            throw new NullPointerException("colors And weights must be not null");
        }
        if (iArr.length != fArr.length) {
            throw new IllegalArgumentException("colors And weights length must be same");
        }
        this.f63508e = new Rect[iArr.length];
        this.f63510g = iArr;
        this.f63509f = fArr;
        this.f63511i = 0.0f;
        for (int i11 = 0; i11 < fArr.length; i11++) {
            this.f63511i += fArr[i11].floatValue();
            this.f63508e[i11] = new Rect();
        }
        invalidate();
    }

    public MultistageProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63507d = new RectF();
        this.f63512k = 125.0f;
        this.f63513o = j.a(getContext(), 5.0f);
        c();
    }

    public MultistageProgress(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63507d = new RectF();
        this.f63512k = 125.0f;
        this.f63513o = j.a(getContext(), 5.0f);
        c();
    }
}
