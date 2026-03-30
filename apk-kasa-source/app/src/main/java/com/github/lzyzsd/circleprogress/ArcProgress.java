package com.github.lzyzsd.circleprogress;

import android.content.Context;
import android.content.res.TypedArray;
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
public class ArcProgress extends View {
    private final int A;
    private final float B;
    private final float H;
    private final float I;
    private final float L;
    private final String M;
    private final int P;
    private final float Q;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f3781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Paint f3782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f3783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f3785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f3787g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3788i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3789k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3791p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final int f3792p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3793q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3794r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f3795s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f3796v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f3797w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f3798x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f3799y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f3800z;

    public ArcProgress(Context context) {
        this(context, null);
    }

    protected void a(TypedArray typedArray) {
        this.f3793q = typedArray.getColor(a.ArcProgress_arc_finished_color, -1);
        this.f3794r = typedArray.getColor(a.ArcProgress_arc_unfinished_color, this.f3800z);
        this.f3789k = typedArray.getColor(a.ArcProgress_arc_text_color, this.A);
        this.f3788i = typedArray.getDimension(a.ArcProgress_arc_text_size, this.W);
        this.f3795s = typedArray.getFloat(a.ArcProgress_arc_angle, 288.0f);
        setMax(typedArray.getInt(a.ArcProgress_arc_max, 100));
        setProgress(typedArray.getInt(a.ArcProgress_arc_progress, 0));
        this.f3784d = typedArray.getDimension(a.ArcProgress_arc_stroke_width, this.L);
        this.f3785e = typedArray.getDimension(a.ArcProgress_arc_suffix_text_size, this.B);
        int i11 = a.ArcProgress_arc_suffix_text;
        this.f3796v = TextUtils.isEmpty(typedArray.getString(i11)) ? this.M : typedArray.getString(i11);
        this.f3797w = typedArray.getDimension(a.ArcProgress_arc_suffix_text_padding, this.H);
        this.f3786f = typedArray.getDimension(a.ArcProgress_arc_bottom_text_size, this.I);
        this.f3787g = typedArray.getString(a.ArcProgress_arc_bottom_text);
    }

    protected void b() {
        TextPaint textPaint = new TextPaint();
        this.f3782b = textPaint;
        textPaint.setColor(this.f3789k);
        this.f3782b.setTextSize(this.f3788i);
        this.f3782b.setAntiAlias(true);
        Paint paint = new Paint();
        this.f3781a = paint;
        paint.setColor(this.f3800z);
        this.f3781a.setAntiAlias(true);
        this.f3781a.setStrokeWidth(this.f3784d);
        this.f3781a.setStyle(Paint.Style.STROKE);
        this.f3781a.setStrokeCap(Paint.Cap.ROUND);
    }

    public float getArcAngle() {
        return this.f3795s;
    }

    public String getBottomText() {
        return this.f3787g;
    }

    public float getBottomTextSize() {
        return this.f3786f;
    }

    public int getFinishedStrokeColor() {
        return this.f3793q;
    }

    public int getMax() {
        return this.f3791p;
    }

    public int getProgress() {
        return this.f3790o;
    }

    public float getStrokeWidth() {
        return this.f3784d;
    }

    public String getSuffixText() {
        return this.f3796v;
    }

    public float getSuffixTextPadding() {
        return this.f3797w;
    }

    public float getSuffixTextSize() {
        return this.f3785e;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return this.f3792p0;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return this.f3792p0;
    }

    public int getTextColor() {
        return this.f3789k;
    }

    public float getTextSize() {
        return this.f3788i;
    }

    public int getUnfinishedStrokeColor() {
        return this.f3794r;
    }

    @Override // android.view.View
    public void invalidate() {
        b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f11 = 270.0f - (this.f3795s / 2.0f);
        float max = (this.f3790o / getMax()) * this.f3795s;
        float f12 = this.f3790o == 0 ? 0.01f : f11;
        this.f3781a.setColor(this.f3794r);
        canvas.drawArc(this.f3783c, f11, this.f3795s, false, this.f3781a);
        this.f3781a.setColor(this.f3793q);
        canvas.drawArc(this.f3783c, f12, max, false, this.f3781a);
        String strValueOf = String.valueOf(getProgress());
        if (!TextUtils.isEmpty(strValueOf)) {
            this.f3782b.setColor(this.f3789k);
            this.f3782b.setTextSize(this.f3788i);
            float fDescent = this.f3782b.descent() + this.f3782b.ascent();
            float height = (getHeight() - fDescent) / 2.0f;
            canvas.drawText(strValueOf, (getWidth() - this.f3782b.measureText(strValueOf)) / 2.0f, height, this.f3782b);
            this.f3782b.setTextSize(this.f3785e);
            canvas.drawText(this.f3796v, (getWidth() / 2.0f) + this.f3782b.measureText(strValueOf) + this.f3797w, (height + fDescent) - (this.f3782b.descent() + this.f3782b.ascent()), this.f3782b);
        }
        if (this.f3798x == 0.0f) {
            this.f3798x = (getWidth() / 2.0f) * ((float) (1.0d - Math.cos(((double) (((360.0f - this.f3795s) / 2.0f) / 180.0f)) * 3.141592653589793d)));
        }
        if (TextUtils.isEmpty(getBottomText())) {
            return;
        }
        this.f3782b.setTextSize(this.f3786f);
        canvas.drawText(getBottomText(), (getWidth() - this.f3782b.measureText(getBottomText())) / 2.0f, (getHeight() - this.f3798x) - ((this.f3782b.descent() + this.f3782b.ascent()) / 2.0f), this.f3782b);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        RectF rectF = this.f3783c;
        float f11 = this.f3784d;
        float f12 = size;
        rectF.set(f11 / 2.0f, f11 / 2.0f, f12 - (f11 / 2.0f), View.MeasureSpec.getSize(i12) - (this.f3784d / 2.0f));
        this.f3798x = (f12 / 2.0f) * ((float) (1.0d - Math.cos(((double) (((360.0f - this.f3795s) / 2.0f) / 180.0f)) * 3.141592653589793d)));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f3784d = bundle.getFloat("stroke_width");
        this.f3785e = bundle.getFloat("suffix_text_size");
        this.f3797w = bundle.getFloat("suffix_text_padding");
        this.f3786f = bundle.getFloat("bottom_text_size");
        this.f3787g = bundle.getString("bottom_text");
        this.f3788i = bundle.getFloat("text_size");
        this.f3789k = bundle.getInt("text_color");
        setMax(bundle.getInt("max"));
        setProgress(bundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
        this.f3793q = bundle.getInt("finished_stroke_color");
        this.f3794r = bundle.getInt("unfinished_stroke_color");
        this.f3796v = bundle.getString("suffix");
        b();
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putFloat("stroke_width", getStrokeWidth());
        bundle.putFloat("suffix_text_size", getSuffixTextSize());
        bundle.putFloat("suffix_text_padding", getSuffixTextPadding());
        bundle.putFloat("bottom_text_size", getBottomTextSize());
        bundle.putString("bottom_text", getBottomText());
        bundle.putFloat("text_size", getTextSize());
        bundle.putInt("text_color", getTextColor());
        bundle.putInt(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putInt("max", getMax());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedStrokeColor());
        bundle.putFloat("arc_angle", getArcAngle());
        bundle.putString("suffix", getSuffixText());
        return bundle;
    }

    public void setArcAngle(float f11) {
        this.f3795s = f11;
        invalidate();
    }

    public void setBottomText(String str) {
        this.f3787g = str;
        invalidate();
    }

    public void setBottomTextSize(float f11) {
        this.f3786f = f11;
        invalidate();
    }

    public void setFinishedStrokeColor(int i11) {
        this.f3793q = i11;
        invalidate();
    }

    public void setMax(int i11) {
        if (i11 > 0) {
            this.f3791p = i11;
            invalidate();
        }
    }

    public void setProgress(int i11) {
        this.f3790o = i11;
        if (i11 > getMax()) {
            this.f3790o %= getMax();
        }
        invalidate();
    }

    public void setStrokeWidth(float f11) {
        this.f3784d = f11;
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f3796v = str;
        invalidate();
    }

    public void setSuffixTextPadding(float f11) {
        this.f3797w = f11;
        invalidate();
    }

    public void setSuffixTextSize(float f11) {
        this.f3785e = f11;
        invalidate();
    }

    public void setTextColor(int i11) {
        this.f3789k = i11;
        invalidate();
    }

    public void setTextSize(float f11) {
        this.f3788i = f11;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i11) {
        this.f3794r = i11;
        invalidate();
    }

    public ArcProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArcProgress(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3783c = new RectF();
        this.f3790o = 0;
        this.f3796v = "%";
        this.f3799y = -1;
        this.f3800z = Color.rgb(72, 106, BR.robotSetupViewModel);
        this.A = Color.rgb(66, BR.moveListener, 241);
        this.P = 100;
        this.Q = 288.0f;
        this.W = b.b(getResources(), 18.0f);
        this.f3792p0 = (int) b.a(getResources(), 100.0f);
        this.W = b.b(getResources(), 40.0f);
        this.B = b.b(getResources(), 15.0f);
        this.H = b.a(getResources(), 4.0f);
        this.M = "%";
        this.I = b.b(getResources(), 10.0f);
        this.L = b.a(getResources(), 4.0f);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.ArcProgress, i11, 0);
        a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        b();
    }
}
