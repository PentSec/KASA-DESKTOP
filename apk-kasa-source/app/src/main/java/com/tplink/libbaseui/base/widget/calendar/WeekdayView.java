package com.tplink.libbaseui.base.widget.calendar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import rz.d;
import rz.i;
import rz.k;

/* JADX INFO: loaded from: classes6.dex */
public class WeekdayView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f64866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f64867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f64868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64872g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64873i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64874k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f64875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DisplayMetrics f64876p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f64878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f64879s;

    public WeekdayView(Context context) {
        super(context);
        this.f64867b = false;
        this.f64868c = false;
        this.f64869d = Color.parseColor("#5C5C5C");
        this.f64870e = Color.parseColor("#5C5C5C");
        Resources resources = getResources();
        int i11 = d.background_black;
        this.f64871f = resources.getColor(i11);
        this.f64872g = getResources().getColor(i11);
        this.f64873i = 1;
        this.f64874k = 13;
        this.f64877q = 40;
        this.f64878r = 40;
        this.f64879s = 0;
        a(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.f64876p = getResources().getDisplayMetrics();
        this.f64875o = new Paint(1);
        b(context, attributeSet);
    }

    private void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.WeekdayView);
        this.f64866a = new String[]{typedArrayObtainStyledAttributes.getString(k.WeekdayView_Sunday), typedArrayObtainStyledAttributes.getString(k.WeekdayView_Monday), typedArrayObtainStyledAttributes.getString(k.WeekdayView_Tuesday), typedArrayObtainStyledAttributes.getString(k.WeekdayView_Wednesday), typedArrayObtainStyledAttributes.getString(k.WeekdayView_Thursday), typedArrayObtainStyledAttributes.getString(k.WeekdayView_Friday), typedArrayObtainStyledAttributes.getString(k.WeekdayView_Saturday)};
        int i11 = k.WeekdayView_WeedayColor;
        Context context2 = getContext();
        int i12 = d.background_black;
        this.f64871f = typedArrayObtainStyledAttributes.getColor(i11, ContextCompat.getColor(context2, i12));
        this.f64872g = typedArrayObtainStyledAttributes.getColor(k.WeekdayView_WeekendColor, ContextCompat.getColor(getContext(), i12));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        String[] strArr;
        int width = (getWidth() - this.f64877q) - this.f64878r;
        int height = getHeight();
        this.f64875o.setStyle(Paint.Style.FILL);
        this.f64875o.setTypeface(Typeface.DEFAULT_BOLD);
        this.f64875o.setAntiAlias(true);
        this.f64875o.setTextSize(this.f64874k * this.f64876p.scaledDensity);
        this.f64879s = width / this.f64866a.length;
        int i11 = 0;
        while (true) {
            strArr = this.f64866a;
            if (i11 >= strArr.length) {
                break;
            }
            String str = strArr[i11];
            int iMeasureText = (int) this.f64875o.measureText(str);
            int i12 = this.f64877q;
            int i13 = this.f64879s;
            int length = i12 + (i13 * i11) + ((i13 - iMeasureText) / 2);
            if (n00.a.d(getContext())) {
                int i14 = this.f64877q;
                int i15 = this.f64879s;
                length = i14 + (((this.f64866a.length - i11) - 1) * i15) + ((i15 - iMeasureText) / 2);
            }
            int iAscent = (int) ((height / 2) - ((this.f64875o.ascent() + this.f64875o.descent()) / 2.0f));
            if (str.equals(getResources().getString(i.week_abbreviation_saturday)) || str.equals(getResources().getString(i.week_abbreviation_sunday))) {
                this.f64875o.setColor(this.f64872g);
            } else {
                this.f64875o.setColor(this.f64871f);
            }
            canvas.drawText(str, length, iAscent, this.f64875o);
            i11++;
        }
        int iMeasureText2 = this.f64877q + ((this.f64879s - ((int) this.f64875o.measureText(strArr[0]))) / 2);
        this.f64875o.setStyle(Paint.Style.STROKE);
        this.f64875o.setStrokeWidth(this.f64873i);
        if (this.f64867b) {
            this.f64875o.setColor(this.f64869d);
            canvas.drawLine(iMeasureText2, 0.0f, this.f64877q + width + this.f64878r, 0.0f, this.f64875o);
        }
        if (this.f64868c) {
            this.f64875o.setColor(this.f64870e);
            float f11 = height;
            canvas.drawLine(iMeasureText2, f11, width, f11, this.f64875o);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        View.MeasureSpec.getSize(i12);
        setMeasuredDimension(size, ((int) (View.MeasureSpec.getMode(i12) == Integer.MIN_VALUE ? this.f64876p.density : this.f64876p.density)) * 30);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setWeedayColor(int i11) {
        this.f64871f = i11;
        invalidate();
    }

    public void setWeekendColor(int i11) {
        this.f64872g = i11;
        invalidate();
    }

    public WeekdayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64867b = false;
        this.f64868c = false;
        this.f64869d = Color.parseColor("#5C5C5C");
        this.f64870e = Color.parseColor("#5C5C5C");
        Resources resources = getResources();
        int i11 = d.background_black;
        this.f64871f = resources.getColor(i11);
        this.f64872g = getResources().getColor(i11);
        this.f64873i = 1;
        this.f64874k = 13;
        this.f64877q = 40;
        this.f64878r = 40;
        this.f64879s = 0;
        a(context, attributeSet);
    }

    public WeekdayView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64867b = false;
        this.f64868c = false;
        this.f64869d = Color.parseColor("#5C5C5C");
        this.f64870e = Color.parseColor("#5C5C5C");
        Resources resources = getResources();
        int i12 = d.background_black;
        this.f64871f = resources.getColor(i12);
        this.f64872g = getResources().getColor(i12);
        this.f64873i = 1;
        this.f64874k = 13;
        this.f64877q = 40;
        this.f64878r = 40;
        this.f64879s = 0;
        a(context, attributeSet);
    }
}
