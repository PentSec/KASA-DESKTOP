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
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class NumberSeekBarPlus extends SeekBar {
    private a A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f22103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22104g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f22105i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f22106k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22111s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f22112v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f22113w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f22114x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f22116z;

    public interface a {
        String a(int i11);
    }

    public NumberSeekBarPlus(Context context) {
        super(context);
        this.f22102e = true;
        this.f22107o = 14;
        this.f22114x = false;
        this.f22116z = -1;
        a();
    }

    private void a() {
        this.f22109q = (int) a0.a(16.0f, getContext());
        this.f22110r = (int) a0.a(11.0f, getContext());
        b();
        c();
    }

    private void b() {
        if (isInEditMode()) {
            return;
        }
        this.f22106k = new Paint(1);
        this.f22106k.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Regular.ttf"));
        this.f22106k.setTextSize(TypedValue.applyDimension(1, 14.0f, getResources().getDisplayMetrics()));
        this.f22106k.setColor(getResources().getColor(u7.f.warm_grey));
    }

    private void c() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        this.f22111s = (int) a0.a(6.0f, getContext());
        Drawable thumb = getThumb();
        if (thumb != null && thumb.getIntrinsicWidth() / 2 > this.f22111s) {
            this.f22111s = thumb.getIntrinsicWidth() / 2;
        }
        boolean z11 = this.f22114x;
        if (z11) {
            i11 = this.f22110r;
            i12 = this.f22098a;
        } else {
            i11 = this.f22098a;
            i12 = this.f22111s;
        }
        int i17 = i11 + i12;
        if (z11) {
            i13 = this.f22110r;
            i14 = this.f22099b;
        } else {
            i13 = this.f22099b;
            i14 = this.f22111s;
        }
        int i18 = i13 + i14;
        if (z11) {
            i15 = this.f22110r;
            i16 = this.f22100c;
        } else {
            i15 = this.f22100c;
            i16 = this.f22111s;
        }
        int i19 = i15 + i16;
        int i21 = this.f22101d + this.f22111s;
        this.f22102e = true;
        setPadding(i18, i17, i19, i21);
        this.f22102e = false;
    }

    private float getTextHei() {
        Paint.FontMetrics fontMetrics = this.f22106k.getFontMetrics();
        return ((float) Math.ceil(fontMetrics.descent - fontMetrics.top)) + 2.0f;
    }

    public void d(boolean z11) {
        this.f22114x = z11;
    }

    public int getNumber() {
        return Math.round(getProgress() + this.f22115y);
    }

    public float getProgressPercent() {
        return (getProgress() + this.f22115y) / (getMax() + this.f22115y);
    }

    public int getTextpaddingleft() {
        return this.f22108p;
    }

    public int getTextpaddingtop() {
        return this.f22109q;
    }

    public int getTextsize() {
        return this.f22107o;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        a aVar;
        try {
            super.onDraw(canvas);
            if (this.f22114x) {
                int i11 = this.f22116z;
                if (i11 == 0) {
                    this.f22103f = getNumber() + "%";
                } else if (i11 == 1) {
                    this.f22103f = getResources().getString(p.seconds, Integer.valueOf(getNumber()));
                } else if (i11 == 2) {
                    this.f22103f = getNumber() + "m";
                } else if (i11 == 3) {
                    this.f22103f = getNumber() + "ft";
                } else if (i11 != 4 || (aVar = this.A) == null) {
                    this.f22103f = getNumber() + "";
                } else {
                    this.f22103f = aVar.a(getProgress());
                }
                this.f22105i = this.f22106k.measureText(this.f22103f);
                Rect bounds = getProgressDrawable().getBounds();
                setThumbOffset(getThumb().getIntrinsicWidth() / 2);
                float f11 = this.f22098a;
                float fWidth = ((bounds.width() * getProgress()) / getMax()) + this.f22111s;
                float f12 = this.f22105i;
                float width = (fWidth - (f12 / 2.0f)) + this.f22108p + this.f22099b;
                if (width < 0.0f) {
                    width = 0.0f;
                } else if (f12 + width > getWidth()) {
                    width = getWidth() - this.f22105i;
                }
                canvas.drawText(this.f22103f, width, f11 + this.f22109q + (getTextHei() / 4.0f), this.f22106k);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isActivated()) {
            if (motionEvent.getAction() == 1) {
                sendAccessibilityEvent(32768);
            }
            return super.onTouchEvent(motionEvent);
        }
        View.OnClickListener onClickListener = this.f22113w;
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
        setOnSeekBarChangeListener(z11 ? this.f22112v : null);
    }

    public void setDisplayMode(int i11) {
        this.f22116z = i11;
    }

    public void setMaxValue(int i11) {
        setMax(i11 - this.f22115y);
    }

    public void setMinValue(int i11) {
        this.f22115y = i11;
        setMax(getMax() - i11);
    }

    public void setMyPadding(int i11, int i12, int i13, int i14) {
        this.f22098a = (int) a0.a(i12, getContext());
        this.f22099b = (int) a0.a(i11, getContext());
        this.f22100c = (int) a0.a(i13, getContext());
        int iA = (int) a0.a(i14, getContext());
        this.f22101d = iA;
        this.f22102e = true;
        int i15 = this.f22099b;
        int i16 = this.f22111s;
        setPadding(i15 + i16, this.f22114x ? this.f22098a + this.f22110r : this.f22098a, this.f22100c + i16, iA);
        this.f22102e = false;
    }

    public void setNumber(int i11) {
        this.f22104g = i11;
        setProgress(Math.round(i11 - this.f22115y));
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f22113w = onClickListener;
        super.setOnClickListener(onClickListener);
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (onSeekBarChangeListener != null) {
            this.f22112v = onSeekBarChangeListener;
        }
        super.setOnSeekBarChangeListener(onSeekBarChangeListener);
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        if (this.f22102e) {
            super.setPadding(i11, i12, i13, i14);
        }
    }

    public void setStringResolver(a aVar) {
        this.A = aVar;
    }

    public void setTextColor(int i11) {
        this.f22106k.setColor(i11);
    }

    public void setTextFont(String str) {
        this.f22106k.setTypeface(Typeface.createFromAsset(getContext().getAssets(), str));
    }

    public void setTextPadding(int i11) {
        this.f22109q = (int) a0.a(i11, getContext());
    }

    public void setTextSize(int i11) {
        this.f22107o = i11;
        this.f22106k.setTextSize(i11);
    }

    public NumberSeekBarPlus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22102e = true;
        this.f22107o = 14;
        this.f22114x = false;
        this.f22116z = -1;
        a();
    }

    public NumberSeekBarPlus(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22102e = true;
        this.f22107o = 14;
        this.f22114x = false;
        this.f22116z = -1;
        a();
    }
}
