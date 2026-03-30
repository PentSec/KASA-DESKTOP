package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.text.TextUtilsCompat;

/* JADX INFO: loaded from: classes6.dex */
public class CustomSeekBar extends AppCompatSeekBar implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f68086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f68087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f68088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f68089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68090g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f68091i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f68092k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f68093o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Paint f68094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f68095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f68097s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f68098v;

    public interface a {
    }

    public CustomSeekBar(Context context) {
        super(context);
        this.f68096r = 1;
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.CustomSeekBar);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == n.CustomSeekBar_text_size) {
                this.f68085b = typedArrayObtainStyledAttributes.getDimension(index, 14.0f);
            } else if (index == n.CustomSeekBar_text_color) {
                this.f68084a = typedArrayObtainStyledAttributes.getColor(index, getResources().getColor(f.common_tplink_green));
            } else if (index == n.CustomSeekBar_text_start) {
                this.f68087d = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == n.CustomSeekBar_text_mid) {
                this.f68088e = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == n.CustomSeekBar_text_end) {
                this.f68089f = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == n.CustomSeekBar_text_margin) {
                this.f68090g = typedArrayObtainStyledAttributes.getDimension(index, 10.0f);
            } else if (index == n.CustomSeekBar_text_holder_width) {
                this.f68091i = typedArrayObtainStyledAttributes.getDimension(index, 30.0f);
            } else if (index == n.CustomSeekBar_text_holder_height) {
                this.f68092k = typedArrayObtainStyledAttributes.getDimension(index, 20.0f);
            } else if (index == n.CustomSeekBar_text_offset) {
                this.f68093o = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
            } else if (index == n.CustomSeekBar_text_family) {
                this.f68098v = typedArrayObtainStyledAttributes.getString(index);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f68094p = paint;
        paint.setAntiAlias(true);
        this.f68094p.setTextSize(this.f68085b);
        this.f68094p.setColor(this.f68084a);
        if (TextUtils.isEmpty(this.f68098v)) {
            this.f68098v = "sans-serif";
        }
        Typeface typefaceCreate = Typeface.create(this.f68098v, 0);
        if (typefaceCreate != null) {
            this.f68094p.setTypeface(typefaceCreate);
        }
        setPadding(((int) Math.ceil(this.f68091i)) / 2, ((int) Math.ceil(this.f68092k)) + 10, ((int) Math.ceil(this.f68091i)) / 2, ((int) Math.ceil(this.f68092k)) + 10);
        if (getProgress() < getMax() / 4) {
            this.f68086c = this.f68087d;
            setProgress(0);
        } else if (getProgress() > (getMax() * 3) / 4) {
            this.f68086c = this.f68089f;
            setProgress(getMax());
        } else {
            this.f68086c = this.f68088e;
            setProgress(getMax() / 2);
        }
        setOnSeekBarChangeListener(this);
    }

    private void c() {
        Paint.FontMetrics fontMetrics = this.f68094p.getFontMetrics();
        this.f68095q = this.f68094p.measureText(this.f68086c);
        float f11 = this.f68092k / 2.0f;
        float f12 = fontMetrics.descent;
        this.f68097s = (f11 - f12) + ((f12 - fontMetrics.ascent) / 2.0f);
    }

    protected boolean b() {
        return TextUtilsCompat.getLayoutDirectionFromLocale(getContext().getResources().getConfiguration().locale) == 1;
    }

    public String getTitleText() {
        return this.f68086c;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        float fWidth;
        float f11;
        float f12;
        float f13;
        float f14;
        super.onDraw(canvas);
        c();
        Rect bounds = getProgressDrawable().getBounds();
        if (b()) {
            fWidth = (bounds.width() * (getMax() - getProgress())) / getMax();
            f11 = this.f68091i;
            f12 = this.f68095q;
        } else {
            fWidth = (bounds.width() * getProgress()) / getMax();
            f11 = this.f68091i;
            f12 = this.f68095q;
        }
        float f15 = fWidth + ((f11 - f12) / 2.0f);
        int i11 = this.f68096r;
        if (i11 == 1) {
            if (b()) {
                f13 = this.f68093o;
                f15 -= f13;
            } else {
                f14 = this.f68093o;
                f15 += f14;
            }
        } else if (i11 != 3) {
            this.f68086c = this.f68088e;
        } else if (b()) {
            f14 = this.f68093o;
            f15 += f14;
        } else {
            f13 = this.f68093o;
            f15 -= f13;
        }
        canvas.drawText(this.f68086c, f15, ((float) (((double) (bounds.height() + this.f68097s)) + ((((double) this.f68092k) * 0.16d) / 2.0d))) - this.f68090g, this.f68094p);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        invalidate();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar.getProgress() < seekBar.getMax() / 4) {
            seekBar.setProgress(0);
            this.f68096r = 1;
            setTitleText(this.f68087d);
        } else if (seekBar.getProgress() >= (seekBar.getMax() * 3) / 4) {
            seekBar.setProgress(seekBar.getMax());
            this.f68096r = 3;
            setTitleText(this.f68089f);
        } else {
            seekBar.setProgress(seekBar.getMax() / 2);
            this.f68096r = 2;
            setTitleText(this.f68088e);
        }
        invalidate();
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            setTitleText("");
        } else if (motionEvent.getAction() == 1) {
            if (getProgress() < getMax() / 4) {
                setTitleText(this.f68087d);
                this.f68096r = 1;
            } else if (getProgress() < getMax() / 4 || getProgress() >= (getMax() * 3) / 4) {
                setTitleText(this.f68089f);
                this.f68096r = 3;
            } else {
                setTitleText(this.f68088e);
                this.f68096r = 2;
            }
        }
        invalidate();
        return super.onTouchEvent(motionEvent);
    }

    public void setSeekBarProgress(int i11) {
        setProgress(i11);
        if (i11 < getMax() / 4) {
            setProgress(0);
            this.f68096r = 1;
            setTitleText(this.f68087d);
        } else if (i11 >= (getMax() * 3) / 4) {
            setProgress(getMax());
            this.f68096r = 3;
            setTitleText(this.f68089f);
        } else {
            setProgress(getMax() / 2);
            this.f68096r = 2;
            setTitleText(this.f68088e);
        }
        invalidate();
    }

    public void setTitleText(String str) {
        this.f68086c = str;
    }

    public CustomSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68096r = 1;
        a(context, attributeSet);
    }

    public CustomSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68096r = 1;
        a(context, attributeSet);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    public void setOnCustomSeekBarChangeListener(a aVar) {
    }
}
