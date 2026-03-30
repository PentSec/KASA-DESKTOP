package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import l1.b;
import l1.c;

/* JADX INFO: loaded from: classes.dex */
public class ProgressBarDeterminate extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f3723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f3724g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f3725i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    View f3726k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f3727o;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ProgressBarDeterminate.this.f3726k.getLayoutParams();
            layoutParams.height = ProgressBarDeterminate.this.getHeight();
            ProgressBarDeterminate.this.f3726k.setLayoutParams(layoutParams);
        }
    }

    public ProgressBarDeterminate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3722e = 100;
        this.f3723f = 0;
        this.f3724g = 0;
        this.f3725i = Color.parseColor("#1E88E5");
        this.f3727o = -1;
        setAttributes(attributeSet);
    }

    protected int a() {
        int i11 = this.f3725i;
        return Color.argb(128, (i11 >> 16) & 255, (i11 >> 8) & 255, (i11 >> 0) & 255);
    }

    public int getProgress() {
        return this.f3724g;
    }

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i11 = this.f3727o;
        if (i11 != -1) {
            setProgress(i11);
        }
    }

    protected void setAttributes(AttributeSet attributeSet) {
        this.f3726k = new View(getContext());
        this.f3726k.setLayoutParams(new RelativeLayout.LayoutParams(1, 1));
        this.f3726k.setBackgroundResource(b.background_progress);
        addView(this.f3726k);
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue));
        } else {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
            if (attributeIntValue != -1) {
                setBackgroundColor(attributeIntValue);
            } else {
                setBackgroundColor(Color.parseColor("#1E88E5"));
            }
        }
        this.f3723f = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "min", 0);
        this.f3722e = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "max", 100);
        this.f3724g = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "integerProgress", this.f3723f);
        setMinimumHeight(m1.a.a(3.0f, getResources()));
        post(new a());
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f3725i = i11;
        if (isEnabled()) {
            this.f3699b = this.f3725i;
        }
        ((GradientDrawable) ((LayerDrawable) this.f3726k.getBackground()).findDrawableByLayerId(c.shape_bacground)).setColor(i11);
        super.setBackgroundColor(a());
    }

    public void setMax(int i11) {
        this.f3722e = i11;
    }

    public void setMin(int i11) {
        this.f3723f = i11;
    }

    public void setProgress(int i11) {
        if (getWidth() == 0) {
            this.f3727o = i11;
            return;
        }
        this.f3724g = i11;
        int i12 = this.f3722e;
        if (i11 > i12) {
            i11 = i12;
        }
        int i13 = this.f3723f;
        if (i11 < i13) {
            i11 = i13;
        }
        int width = (int) (((double) getWidth()) * (((double) i11) / ((double) (i12 - i13))));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f3726k.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = getHeight();
        this.f3726k.setLayoutParams(layoutParams);
        this.f3727o = -1;
    }
}
