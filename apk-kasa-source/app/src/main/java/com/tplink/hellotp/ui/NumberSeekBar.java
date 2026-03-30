package com.tplink.hellotp.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import com.tplink.hellotp.util.a0;

/* JADX INFO: loaded from: classes3.dex */
public class NumberSeekBar extends SeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f22087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22088g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f22089i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f22090k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f22091o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22092p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22093q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22094r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f22095s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f22096v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22097w;

    public NumberSeekBar(Context context) {
        super(context);
        this.f22086e = true;
        this.f22092p = 14;
        this.f22097w = false;
        b();
    }

    private void b() {
        c();
        d();
    }

    private void c() {
        if (isInEditMode()) {
            return;
        }
        Paint paint = new Paint(1);
        this.f22091o = paint;
        paint.setTypeface(Typeface.DEFAULT);
        this.f22091o.setTextSize(TypedValue.applyDimension(1, 14.0f, getResources().getDisplayMetrics()));
        this.f22091o.setColor(getResources().getColor(u7.f.dark_gray));
    }

    private void d() {
        int iA = (int) a0.a(6.0f, getContext());
        Drawable thumb = getThumb();
        if (thumb != null && thumb.getIntrinsicWidth() / 2 > iA) {
            iA = thumb.getIntrinsicWidth();
        }
        boolean z11 = this.f22097w;
        int i11 = this.f22082a;
        int i12 = z11 ? i11 + 50 : i11 + iA;
        int i13 = this.f22083b;
        int i14 = z11 ? i13 + 50 : i13 + iA;
        int i15 = z11 ? this.f22084c + 50 : this.f22084c + iA;
        int i16 = this.f22085d + iA;
        this.f22086e = true;
        setPadding(i14, i12, i15, i16);
        this.f22086e = false;
    }

    private float getTextHei() {
        Paint.FontMetrics fontMetrics = this.f22091o.getFontMetrics();
        return ((float) Math.ceil(fontMetrics.descent - fontMetrics.top)) + 2.0f;
    }

    public int a(int i11) {
        double d11 = ((((double) i11) * 99.0d) / 100.0d) + 1.0d;
        this.f22089i = d11;
        return (int) Math.round(d11);
    }

    public void e(boolean z11) {
        this.f22097w = z11;
    }

    public int getNumber() {
        double progress = ((((double) getProgress()) * 99.0d) / 100.0d) + 1.0d;
        this.f22089i = progress;
        return (int) Math.round(progress);
    }

    public int getTextpaddingleft() {
        return this.f22093q;
    }

    public int getTextpaddingtop() {
        return this.f22094r;
    }

    public int getTextsize() {
        return this.f22092p;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (this.f22097w) {
            String str = getNumber() + "";
            this.f22087f = str;
            this.f22090k = this.f22091o.measureText(str);
            Rect bounds = getProgressDrawable().getBounds();
            setThumbOffset(getThumb().getIntrinsicWidth() / 2);
            float f11 = this.f22082a;
            float fWidth = ((((bounds.width() * getProgress()) / getMax()) + 50) - (this.f22090k / 2.0f)) + this.f22093q + this.f22083b;
            float textHei = f11 + this.f22094r + 30.0f + (getTextHei() / 4.0f);
            this.f22091o.setColor(getResources().getColor(u7.f.dark_gray));
            canvas.drawText(this.f22087f, fWidth, textHei, this.f22091o);
        }
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isActivated()) {
            return super.onTouchEvent(motionEvent);
        }
        View.OnClickListener onClickListener = this.f22096v;
        if (onClickListener == null) {
            return false;
        }
        onClickListener.onClick(this);
        return false;
    }

    @Override // android.view.View
    public void setActivated(boolean z11) {
        super.setActivated(z11);
        setAlpha(z11 ? 1.0f : 0.3f);
        setOnSeekBarChangeListener(z11 ? this.f22095s : null);
    }

    public void setMyPadding(int i11, int i12, int i13, int i14) {
        this.f22082a = i12;
        this.f22083b = i11;
        this.f22084c = i13;
        this.f22085d = i14;
        this.f22086e = true;
        int i15 = i11 + 25;
        if (this.f22097w) {
            i12 += 50;
        }
        setPadding(i15, i12, i13 + 25, i14);
        this.f22086e = false;
    }

    public void setNumber(int i11) {
        this.f22088g = i11;
        double d11 = ((((double) i11) - 1.0d) * 100.0d) / 99.0d;
        this.f22089i = d11;
        setProgress((int) Math.round(d11));
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f22096v = onClickListener;
        super.setOnClickListener(onClickListener);
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (onSeekBarChangeListener != null) {
            this.f22095s = onSeekBarChangeListener;
        }
        super.setOnSeekBarChangeListener(onSeekBarChangeListener);
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        if (this.f22086e) {
            super.setPadding(i11, i12, i13, i14);
        }
    }

    public void setTextColor(int i11) {
        this.f22091o.setColor(i11);
    }

    public void setTextPadding(int i11, int i12) {
        this.f22093q = i12;
        this.f22094r = i11;
    }

    public void setTextSize(int i11) {
        this.f22092p = i11;
        this.f22091o.setTextSize(i11);
    }

    public NumberSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22086e = true;
        this.f22092p = 14;
        this.f22097w = false;
        b();
    }

    public NumberSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22086e = true;
        this.f22092p = 14;
        this.f22097w = false;
        b();
    }
}
