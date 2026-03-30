package com.github.lzyzsd.circleprogress;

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

/* JADX INFO: loaded from: classes.dex */
public class DonutProgress extends View {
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
    private Paint f3818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f3819b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final int f3820b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f3821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f3822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f3823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RectF f3824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f3825g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3826i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final int f3827i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3828k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f3829o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3830p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final int f3831p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final int f3832p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3833q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f3834r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3835s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3836v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final int f3837v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f3838w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f3839x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final int f3840x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f3841y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final float f3842y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f3843z;

    public DonutProgress(Context context) {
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
        return (getProgress() / this.f3835s) * 360.0f;
    }

    protected void a(TypedArray typedArray) {
        this.f3836v = typedArray.getColor(a.DonutProgress_donut_finished_color, this.W);
        this.f3838w = typedArray.getColor(a.DonutProgress_donut_unfinished_color, this.f3831p0);
        this.f3828k = typedArray.getBoolean(a.DonutProgress_donut_show_text, true);
        this.f3826i = typedArray.getResourceId(a.DonutProgress_donut_inner_drawable, 0);
        setMax(typedArray.getInt(a.DonutProgress_donut_max, 100));
        setProgress(typedArray.getFloat(a.DonutProgress_donut_progress, 0.0f));
        this.f3841y = typedArray.getDimension(a.DonutProgress_donut_finished_stroke_width, this.Q);
        this.f3843z = typedArray.getDimension(a.DonutProgress_donut_unfinished_stroke_width, this.Q);
        if (this.f3828k) {
            int i11 = a.DonutProgress_donut_prefix_text;
            if (typedArray.getString(i11) != null) {
                this.B = typedArray.getString(i11);
            }
            int i12 = a.DonutProgress_donut_suffix_text;
            if (typedArray.getString(i12) != null) {
                this.H = typedArray.getString(i12);
            }
            int i13 = a.DonutProgress_donut_text;
            if (typedArray.getString(i13) != null) {
                this.I = typedArray.getString(i13);
            }
            this.f3830p = typedArray.getColor(a.DonutProgress_donut_text_color, this.f3820b1);
            this.f3829o = typedArray.getDimension(a.DonutProgress_donut_text_size, this.f3842y1);
            this.L = typedArray.getDimension(a.DonutProgress_donut_inner_bottom_text_size, this.M1);
            this.f3833q = typedArray.getColor(a.DonutProgress_donut_inner_bottom_text_color, this.f3827i1);
            this.M = typedArray.getString(a.DonutProgress_donut_inner_bottom_text);
        }
        this.L = typedArray.getDimension(a.DonutProgress_donut_inner_bottom_text_size, this.M1);
        this.f3833q = typedArray.getColor(a.DonutProgress_donut_inner_bottom_text_color, this.f3827i1);
        this.M = typedArray.getString(a.DonutProgress_donut_inner_bottom_text);
        this.f3839x = typedArray.getInt(a.DonutProgress_donut_circle_starting_degree, 0);
        this.A = typedArray.getColor(a.DonutProgress_donut_background_color, 0);
    }

    protected void b() {
        if (this.f3828k) {
            TextPaint textPaint = new TextPaint();
            this.f3822d = textPaint;
            textPaint.setColor(this.f3830p);
            this.f3822d.setTextSize(this.f3829o);
            this.f3822d.setAntiAlias(true);
            TextPaint textPaint2 = new TextPaint();
            this.f3823e = textPaint2;
            textPaint2.setColor(this.f3833q);
            this.f3823e.setTextSize(this.L);
            this.f3823e.setAntiAlias(true);
        }
        Paint paint = new Paint();
        this.f3818a = paint;
        paint.setColor(this.f3836v);
        this.f3818a.setStyle(Paint.Style.STROKE);
        this.f3818a.setAntiAlias(true);
        this.f3818a.setStrokeWidth(this.f3841y);
        Paint paint2 = new Paint();
        this.f3819b = paint2;
        paint2.setColor(this.f3838w);
        this.f3819b.setStyle(Paint.Style.STROKE);
        this.f3819b.setAntiAlias(true);
        this.f3819b.setStrokeWidth(this.f3843z);
        Paint paint3 = new Paint();
        this.f3821c = paint3;
        paint3.setColor(this.A);
        this.f3821c.setAntiAlias(true);
    }

    public int getAttributeResourceId() {
        return this.f3826i;
    }

    public int getFinishedStrokeColor() {
        return this.f3836v;
    }

    public float getFinishedStrokeWidth() {
        return this.f3841y;
    }

    public int getInnerBackgroundColor() {
        return this.A;
    }

    public String getInnerBottomText() {
        return this.M;
    }

    public int getInnerBottomTextColor() {
        return this.f3833q;
    }

    public float getInnerBottomTextSize() {
        return this.L;
    }

    public int getMax() {
        return this.f3835s;
    }

    public String getPrefixText() {
        return this.B;
    }

    public float getProgress() {
        return this.f3834r;
    }

    public int getStartingDegree() {
        return this.f3839x;
    }

    public String getSuffixText() {
        return this.H;
    }

    public String getText() {
        return this.I;
    }

    public int getTextColor() {
        return this.f3830p;
    }

    public float getTextSize() {
        return this.f3829o;
    }

    public int getUnfinishedStrokeColor() {
        return this.f3838w;
    }

    public float getUnfinishedStrokeWidth() {
        return this.f3843z;
    }

    @Override // android.view.View
    public void invalidate() {
        b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float fMax = Math.max(this.f3841y, this.f3843z);
        this.f3824f.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        this.f3825g.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - Math.min(this.f3841y, this.f3843z)) + Math.abs(this.f3841y - this.f3843z)) / 2.0f, this.f3821c);
        canvas.drawArc(this.f3824f, getStartingDegree(), getProgressAngle(), false, this.f3818a);
        canvas.drawArc(this.f3825g, getProgressAngle() + getStartingDegree(), 360.0f - getProgressAngle(), false, this.f3819b);
        if (this.f3828k) {
            String str = this.I;
            if (str == null) {
                str = this.B + this.f3834r + this.H;
            }
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, (getWidth() - this.f3822d.measureText(str)) / 2.0f, (getWidth() - (this.f3822d.descent() + this.f3822d.ascent())) / 2.0f, this.f3822d);
            }
            if (!TextUtils.isEmpty(getInnerBottomText())) {
                this.f3823e.setTextSize(this.L);
                canvas.drawText(getInnerBottomText(), (getWidth() - this.f3823e.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.P) - ((this.f3822d.descent() + this.f3822d.ascent()) / 2.0f), this.f3823e);
            }
        }
        if (this.f3826i != 0) {
            canvas.drawBitmap(BitmapFactory.decodeResource(getResources(), this.f3826i), (getWidth() - r0.getWidth()) / 2.0f, (getHeight() - r0.getHeight()) / 2.0f, (Paint) null);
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
        this.f3830p = bundle.getInt("text_color");
        this.f3829o = bundle.getFloat("text_size");
        this.L = bundle.getFloat("inner_bottom_text_size");
        this.M = bundle.getString("inner_bottom_text");
        this.f3833q = bundle.getInt("inner_bottom_text_color");
        this.f3836v = bundle.getInt("finished_stroke_color");
        this.f3838w = bundle.getInt("unfinished_stroke_color");
        this.f3841y = bundle.getFloat("finished_stroke_width");
        this.f3843z = bundle.getFloat("unfinished_stroke_width");
        this.A = bundle.getInt("inner_background_color");
        this.f3826i = bundle.getInt("inner_drawable");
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
        this.f3826i = i11;
    }

    public void setDonut_progress(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setProgress(Integer.parseInt(str));
    }

    public void setFinishedStrokeColor(int i11) {
        this.f3836v = i11;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f11) {
        this.f3841y = f11;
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
        this.f3833q = i11;
        invalidate();
    }

    public void setInnerBottomTextSize(float f11) {
        this.L = f11;
        invalidate();
    }

    public void setMax(int i11) {
        if (i11 > 0) {
            this.f3835s = i11;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.B = str;
        invalidate();
    }

    public void setProgress(float f11) {
        this.f3834r = f11;
        if (f11 > getMax()) {
            this.f3834r %= getMax();
        }
        invalidate();
    }

    public void setShowText(boolean z11) {
        this.f3828k = z11;
    }

    public void setStartingDegree(int i11) {
        this.f3839x = i11;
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
        this.f3830p = i11;
        invalidate();
    }

    public void setTextSize(float f11) {
        this.f3829o = f11;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i11) {
        this.f3838w = i11;
        invalidate();
    }

    public void setUnfinishedStrokeWidth(float f11) {
        this.f3843z = f11;
        invalidate();
    }

    public DonutProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DonutProgress(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3824f = new RectF();
        this.f3825g = new RectF();
        this.f3826i = 0;
        this.f3834r = 0.0f;
        this.B = "";
        this.H = "%";
        this.I = null;
        this.W = Color.rgb(66, BR.moveListener, 241);
        this.f3831p0 = Color.rgb(BR.talkVM, BR.talkVM, BR.talkVM);
        this.f3820b1 = Color.rgb(66, BR.moveListener, 241);
        this.f3827i1 = Color.rgb(66, BR.moveListener, 241);
        this.f3832p1 = 0;
        this.f3837v1 = 100;
        this.f3840x1 = 0;
        this.f3842y1 = b.b(getResources(), 18.0f);
        this.V1 = (int) b.a(getResources(), 100.0f);
        this.Q = b.a(getResources(), 10.0f);
        this.M1 = b.b(getResources(), 18.0f);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.DonutProgress, i11, 0);
        a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        b();
    }
}
