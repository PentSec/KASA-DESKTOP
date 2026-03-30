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
public class CircleProgress extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f3801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f3802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3807g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3808i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f3809k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f3810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f3811p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f3812q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f3813r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f3814s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final float f3815v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f3816w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Paint f3817x;

    public CircleProgress(Context context) {
        this(context, null);
    }

    protected void a(TypedArray typedArray) {
        this.f3807g = typedArray.getColor(a.CircleProgress_circle_finished_color, this.f3811p);
        this.f3808i = typedArray.getColor(a.CircleProgress_circle_unfinished_color, this.f3812q);
        this.f3804d = typedArray.getColor(a.CircleProgress_circle_text_color, -1);
        this.f3803c = typedArray.getDimension(a.CircleProgress_circle_text_size, this.f3815v);
        setMax(typedArray.getInt(a.CircleProgress_circle_max, 100));
        setProgress(typedArray.getInt(a.CircleProgress_circle_progress, 0));
        int i11 = a.CircleProgress_circle_prefix_text;
        if (typedArray.getString(i11) != null) {
            setPrefixText(typedArray.getString(i11));
        }
        int i12 = a.CircleProgress_circle_suffix_text;
        if (typedArray.getString(i12) != null) {
            setSuffixText(typedArray.getString(i12));
        }
    }

    protected void b() {
        TextPaint textPaint = new TextPaint();
        this.f3801a = textPaint;
        textPaint.setColor(this.f3804d);
        this.f3801a.setTextSize(this.f3803c);
        this.f3801a.setAntiAlias(true);
        this.f3817x.setAntiAlias(true);
    }

    public String getDrawText() {
        return getPrefixText() + getProgress() + getSuffixText();
    }

    public int getFinishedColor() {
        return this.f3807g;
    }

    public int getMax() {
        return this.f3806f;
    }

    public String getPrefixText() {
        return this.f3809k;
    }

    public int getProgress() {
        return this.f3805e;
    }

    public float getProgressPercentage() {
        return getProgress() / getMax();
    }

    public String getSuffixText() {
        return this.f3810o;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return this.f3816w;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return this.f3816w;
    }

    public int getTextColor() {
        return this.f3804d;
    }

    public float getTextSize() {
        return this.f3803c;
    }

    public int getUnfinishedColor() {
        return this.f3808i;
    }

    @Override // android.view.View
    public void invalidate() {
        b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float progress = (getProgress() / getMax()) * getHeight();
        float width = getWidth() / 2.0f;
        float fAcos = (float) ((Math.acos((width - progress) / width) * 180.0d) / 3.141592653589793d);
        float f11 = fAcos * 2.0f;
        this.f3817x.setColor(getUnfinishedColor());
        canvas.drawArc(this.f3802b, fAcos + 90.0f, 360.0f - f11, false, this.f3817x);
        canvas.save();
        canvas.rotate(180.0f, getWidth() / 2, getHeight() / 2);
        this.f3817x.setColor(getFinishedColor());
        canvas.drawArc(this.f3802b, 270.0f - fAcos, f11, false, this.f3817x);
        canvas.restore();
        String drawText = getDrawText();
        if (TextUtils.isEmpty(drawText)) {
            return;
        }
        canvas.drawText(drawText, (getWidth() - this.f3801a.measureText(drawText)) / 2.0f, (getWidth() - (this.f3801a.descent() + this.f3801a.ascent())) / 2.0f, this.f3801a);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        this.f3802b.set(0.0f, 0.0f, View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        setMeasuredDimension(i11, i12);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f3804d = bundle.getInt("text_color");
        this.f3803c = bundle.getFloat("text_size");
        this.f3807g = bundle.getInt("finished_stroke_color");
        this.f3808i = bundle.getInt("unfinished_stroke_color");
        b();
        setMax(bundle.getInt("max"));
        setProgress(bundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
        this.f3809k = bundle.getString("prefix");
        this.f3810o = bundle.getString("suffix");
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putInt("finished_stroke_color", getFinishedColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedColor());
        bundle.putInt("max", getMax());
        bundle.putInt(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        return bundle;
    }

    public void setFinishedColor(int i11) {
        this.f3807g = i11;
        invalidate();
    }

    public void setMax(int i11) {
        if (i11 > 0) {
            this.f3806f = i11;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.f3809k = str;
        invalidate();
    }

    public void setProgress(int i11) {
        this.f3805e = i11;
        if (i11 > getMax()) {
            this.f3805e %= getMax();
        }
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f3810o = str;
        invalidate();
    }

    public void setTextColor(int i11) {
        this.f3804d = i11;
        invalidate();
    }

    public void setTextSize(float f11) {
        this.f3803c = f11;
        invalidate();
    }

    public void setUnfinishedColor(int i11) {
        this.f3808i = i11;
        invalidate();
    }

    public CircleProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgress(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3802b = new RectF();
        this.f3805e = 0;
        this.f3809k = "";
        this.f3810o = "%";
        this.f3811p = Color.rgb(66, BR.moveListener, 241);
        this.f3812q = Color.rgb(BR.talkVM, BR.talkVM, BR.talkVM);
        this.f3813r = -1;
        this.f3814s = 100;
        this.f3817x = new Paint();
        this.f3815v = b.b(getResources(), 18.0f);
        this.f3816w = (int) b.a(getResources(), 100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.CircleProgress, i11, 0);
        a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        b();
    }
}
