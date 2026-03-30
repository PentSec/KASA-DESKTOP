package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.databinding.library.baseAdapters.BR;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class AppDonutProgress extends View {
    private int A;
    private String B;
    private String H;
    private String I;
    private float L;
    private String M;
    private final float M1;
    private float P;
    private final float Q;
    private final int V1;
    private final int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f21927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f21928b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final int f21929b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f21930b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f21931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f21932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f21933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RectF f21934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f21935g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21936i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final int f21937i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21938k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f21939o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21940p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final int f21941p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final int f21942p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21943q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f21944r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f21945s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21946v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final int f21947v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21948w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21949x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final int f21950x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f21951y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final float f21952y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f21953z;

    public AppDonutProgress(Context context) {
        this(context, null);
    }

    private int c(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            return size;
        }
        int i12 = this.V1;
        return mode == Integer.MIN_VALUE ? Math.min(i12, size) : i12;
    }

    private float getProgressAngle() {
        return (getProgress() / this.f21945s) * 360.0f;
    }

    protected void a(TypedArray typedArray) {
        this.f21946v = typedArray.getColor(r.DonutProgress_donut_finished_color, this.W);
        this.f21948w = typedArray.getColor(r.DonutProgress_donut_unfinished_color, this.f21941p0);
        this.f21938k = typedArray.getBoolean(r.DonutProgress_donut_show_text, true);
        this.f21936i = typedArray.getResourceId(r.DonutProgress_donut_inner_drawable, 0);
        setMax(typedArray.getInt(r.DonutProgress_donut_max, 100));
        setProgress(typedArray.getFloat(r.DonutProgress_donut_progress, 0.0f));
        this.f21951y = typedArray.getDimension(r.DonutProgress_donut_finished_stroke_width, this.Q);
        this.f21953z = typedArray.getDimension(r.DonutProgress_donut_unfinished_stroke_width, this.Q);
        this.f21930b2 = typedArray.getBoolean(r.AppDonutProgress_donut_clockWise, false);
        if (this.f21938k) {
            int i11 = r.DonutProgress_donut_prefix_text;
            if (typedArray.getString(i11) != null) {
                this.B = typedArray.getString(i11);
            }
            int i12 = r.DonutProgress_donut_suffix_text;
            if (typedArray.getString(i12) != null) {
                this.H = typedArray.getString(i12);
            }
            int i13 = r.DonutProgress_donut_text;
            if (typedArray.getString(i13) != null) {
                this.I = typedArray.getString(i13);
            }
            this.f21940p = typedArray.getColor(r.DonutProgress_donut_text_color, this.f21929b1);
            this.f21939o = typedArray.getDimension(r.DonutProgress_donut_text_size, this.f21952y1);
            this.L = typedArray.getDimension(r.DonutProgress_donut_inner_bottom_text_size, this.M1);
            this.f21943q = typedArray.getColor(r.DonutProgress_donut_inner_bottom_text_color, this.f21937i1);
            this.M = typedArray.getString(r.DonutProgress_donut_inner_bottom_text);
        }
        this.L = typedArray.getDimension(r.DonutProgress_donut_inner_bottom_text_size, this.M1);
        this.f21943q = typedArray.getColor(r.DonutProgress_donut_inner_bottom_text_color, this.f21937i1);
        this.M = typedArray.getString(r.DonutProgress_donut_inner_bottom_text);
        this.f21949x = typedArray.getInt(r.DonutProgress_donut_circle_starting_degree, 0);
        this.A = typedArray.getColor(r.DonutProgress_donut_background_color, 0);
    }

    protected void b() {
        if (this.f21938k) {
            TextPaint textPaint = new TextPaint();
            this.f21932d = textPaint;
            textPaint.setColor(this.f21940p);
            this.f21932d.setTextSize(this.f21939o);
            this.f21932d.setAntiAlias(true);
            TextPaint textPaint2 = new TextPaint();
            this.f21933e = textPaint2;
            textPaint2.setColor(this.f21943q);
            this.f21933e.setTextSize(this.L);
            this.f21933e.setAntiAlias(true);
        }
        Paint paint = new Paint();
        this.f21927a = paint;
        paint.setColor(this.f21946v);
        this.f21927a.setStyle(Paint.Style.STROKE);
        this.f21927a.setAntiAlias(true);
        this.f21927a.setStrokeWidth(this.f21951y);
        Paint paint2 = new Paint();
        this.f21928b = paint2;
        paint2.setColor(this.f21948w);
        this.f21928b.setStyle(Paint.Style.STROKE);
        this.f21928b.setAntiAlias(true);
        this.f21928b.setStrokeWidth(this.f21953z);
        Paint paint3 = new Paint();
        this.f21931c = paint3;
        paint3.setColor(this.A);
        this.f21931c.setAntiAlias(true);
    }

    public int getAttributeResourceId() {
        return this.f21936i;
    }

    public int getFinishedStrokeColor() {
        return this.f21946v;
    }

    public float getFinishedStrokeWidth() {
        return this.f21951y;
    }

    public int getInnerBackgroundColor() {
        return this.A;
    }

    public String getInnerBottomText() {
        return this.M;
    }

    public int getInnerBottomTextColor() {
        return this.f21943q;
    }

    public float getInnerBottomTextSize() {
        return this.L;
    }

    public int getMax() {
        return this.f21945s;
    }

    public String getPrefixText() {
        return this.B;
    }

    public float getProgress() {
        return this.f21944r;
    }

    public int getStartingDegree() {
        return this.f21949x;
    }

    public String getSuffixText() {
        return this.H;
    }

    public String getText() {
        return this.I;
    }

    public int getTextColor() {
        return this.f21940p;
    }

    public float getTextSize() {
        return this.f21939o;
    }

    public int getUnfinishedStrokeColor() {
        return this.f21948w;
    }

    public float getUnfinishedStrokeWidth() {
        return this.f21953z;
    }

    @Override // android.view.View
    public void invalidate() {
        b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float fMax = Math.max(this.f21951y, this.f21953z);
        this.f21934f.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        this.f21935g.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - Math.min(this.f21951y, this.f21953z)) + Math.abs(this.f21951y - this.f21953z)) / 2.0f, this.f21931c);
        if (this.f21930b2) {
            canvas.drawArc(this.f21934f, getStartingDegree(), getProgressAngle(), false, this.f21927a);
            canvas.drawArc(this.f21935g, getProgressAngle() + getStartingDegree(), 360.0f - getProgressAngle(), false, this.f21928b);
        } else {
            canvas.drawArc(this.f21934f, -(360.0f - getStartingDegree()), -getProgressAngle(), false, this.f21927a);
            canvas.drawArc(this.f21935g, (-(360.0f - getStartingDegree())) - getProgressAngle(), -(360.0f - getProgressAngle()), false, this.f21928b);
        }
        if (this.f21938k) {
            String str = this.I;
            if (str == null) {
                str = this.B + this.f21944r + this.H;
            }
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, (getWidth() - this.f21932d.measureText(str)) / 2.0f, (getWidth() - (this.f21932d.descent() + this.f21932d.ascent())) / 2.0f, this.f21932d);
            }
            if (!TextUtils.isEmpty(getInnerBottomText())) {
                this.f21933e.setTextSize(this.L);
                canvas.drawText(getInnerBottomText(), (getWidth() - this.f21933e.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.P) - ((this.f21932d.descent() + this.f21932d.ascent()) / 2.0f), this.f21933e);
            }
        }
        if (this.f21936i != 0) {
            canvas.drawBitmap(BitmapFactory.decodeResource(getResources(), this.f21936i), (getWidth() - r0.getWidth()) / 2.0f, (getHeight() - r0.getHeight()) / 2.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(c(i11), c(i12));
        this.P = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f21940p = bundle.getInt("text_color");
        this.f21939o = bundle.getFloat("text_size");
        this.L = bundle.getFloat("inner_bottom_text_size");
        this.M = bundle.getString("inner_bottom_text");
        this.f21943q = bundle.getInt("inner_bottom_text_color");
        this.f21946v = bundle.getInt("finished_stroke_color");
        this.f21948w = bundle.getInt("unfinished_stroke_color");
        this.f21951y = bundle.getFloat("finished_stroke_width");
        this.f21953z = bundle.getFloat("unfinished_stroke_width");
        this.A = bundle.getInt("inner_background_color");
        this.f21936i = bundle.getInt("inner_drawable");
        b();
        setMax(bundle.getInt("max"));
        setStartingDegree(bundle.getInt("starting_degree"));
        setProgress(bundle.getFloat(NotificationCompat.CATEGORY_PROGRESS));
        this.B = bundle.getString("prefix");
        this.H = bundle.getString("suffix");
        this.I = bundle.getString("text");
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedStrokeColor());
        bundle.putInt("max", getMax());
        bundle.putInt("starting_degree", getStartingDegree());
        bundle.putFloat(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putString("text", getText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putFloat("unfinished_stroke_width", getUnfinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        bundle.putInt("inner_drawable", getAttributeResourceId());
        return bundle;
    }

    public void setAttributeResourceId(int i11) {
        this.f21936i = i11;
    }

    public void setDonut_progress(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setProgress(Integer.parseInt(str));
    }

    public void setFinishedStrokeColor(int i11) {
        this.f21946v = i11;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f11) {
        this.f21951y = f11;
        invalidate();
    }

    public void setInnerBackgroundColor(int i11) {
        this.A = i11;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.M = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i11) {
        this.f21943q = i11;
        invalidate();
    }

    public void setInnerBottomTextSize(float f11) {
        this.L = f11;
        invalidate();
    }

    public void setMax(int i11) {
        if (i11 > 0) {
            this.f21945s = i11;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.B = str;
        invalidate();
    }

    public void setProgress(float f11) {
        this.f21944r = f11;
        if (f11 > getMax()) {
            this.f21944r %= getMax();
        }
        invalidate();
    }

    public void setShowText(boolean z11) {
        this.f21938k = z11;
    }

    public void setStartingDegree(int i11) {
        this.f21949x = i11;
        invalidate();
    }

    public void setSuffixText(String str) {
        this.H = str;
        invalidate();
    }

    public void setText(String str) {
        this.I = str;
        invalidate();
    }

    public void setTextColor(int i11) {
        this.f21940p = i11;
        invalidate();
    }

    public void setTextSize(float f11) {
        this.f21939o = f11;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i11) {
        this.f21948w = i11;
        invalidate();
    }

    public void setUnfinishedStrokeWidth(float f11) {
        this.f21953z = f11;
        invalidate();
    }

    public AppDonutProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppDonutProgress(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21934f = new RectF();
        this.f21935g = new RectF();
        this.f21936i = 0;
        this.f21944r = 0.0f;
        this.B = "";
        this.H = "%";
        this.I = null;
        this.W = Color.rgb(66, BR.moveListener, 241);
        this.f21941p0 = Color.rgb(BR.talkVM, BR.talkVM, BR.talkVM);
        this.f21929b1 = Color.rgb(66, BR.moveListener, 241);
        this.f21937i1 = Color.rgb(66, BR.moveListener, 241);
        this.f21942p1 = 0;
        this.f21947v1 = 100;
        this.f21950x1 = 0;
        this.f21952y1 = com.github.lzyzsd.circleprogress.b.b(getResources(), 18.0f);
        this.V1 = (int) com.github.lzyzsd.circleprogress.b.a(getResources(), 100.0f);
        this.Q = com.github.lzyzsd.circleprogress.b.a(getResources(), 10.0f);
        this.M1 = com.github.lzyzsd.circleprogress.b.b(getResources(), 18.0f);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r.DonutProgress, i11, 0);
        a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        b();
    }
}
