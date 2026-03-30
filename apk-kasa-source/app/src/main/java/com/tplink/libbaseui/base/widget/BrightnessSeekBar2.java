package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;

/* JADX INFO: loaded from: classes6.dex */
public class BrightnessSeekBar2 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f64392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppCompatSeekBar f64393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f64396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f64397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f64398g;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (i11 < 1 || i11 > 100) {
                i11 = i11 < 1 ? 1 : 100;
                seekBar.setProgress(i11);
            }
            BrightnessSeekBar2.this.setTextProgress(i11);
            if (BrightnessSeekBar2.this.f64398g != null) {
                BrightnessSeekBar2.this.f64398g.a(z11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (BrightnessSeekBar2.this.f64398g != null) {
                BrightnessSeekBar2.this.f64398g.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (BrightnessSeekBar2.this.f64398g != null) {
                BrightnessSeekBar2.this.f64398g.onStopTrackingTouch(seekBar);
            }
        }
    }

    public interface b {
        void a(boolean z11);

        void onStartTrackingTouch(SeekBar seekBar);

        void onStopTrackingTouch(SeekBar seekBar);
    }

    public BrightnessSeekBar2(Context context) {
        this(context, null);
    }

    public int getMax() {
        return this.f64393b.getMax();
    }

    public int getProgress() {
        return this.f64393b.getProgress();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f64396e) {
            return;
        }
        this.f64396e = true;
        setTextProgress(this.f64393b.getProgress());
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f64394c = getMeasuredWidth();
    }

    public void setMax(int i11) {
        this.f64393b.setMax(i11);
    }

    public void setOnSeekbarChangeListener(b bVar) {
        this.f64398g = bVar;
    }

    public void setProgress(int i11) {
        if (i11 < 1 || i11 > 100) {
            i11 = i11 < 1 ? 1 : 100;
        }
        this.f64393b.setProgress(i11);
        setTextProgress(i11);
    }

    public void setProgressTextColor(int i11) {
        this.f64392a.setTextColor(i11);
    }

    public void setTextProgress(int i11) {
        int i12;
        String str = String.format("%d%%", Integer.valueOf(i11));
        int iMeasureText = (int) this.f64392a.getPaint().measureText(str);
        if (this.f64397f) {
            int i13 = this.f64394c;
            int i14 = this.f64395d;
            i12 = i13 - (i14 + (((i13 - (i14 * 2)) * i11) / 100));
        } else {
            int i15 = this.f64395d;
            i12 = i15 + (((this.f64394c - (i15 * 2)) * i11) / 100);
        }
        int i16 = i12 - (iMeasureText / 2);
        if (i16 <= 0) {
            i16 = 0;
        } else {
            int i17 = this.f64394c;
            if (i16 >= i17 - iMeasureText) {
                i16 = i17 - iMeasureText;
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f64392a.getLayoutParams();
        layoutParams.gravity = 0;
        layoutParams.leftMargin = i16;
        this.f64392a.setLayoutParams(layoutParams);
        this.f64392a.setText(str);
    }

    public BrightnessSeekBar2(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BrightnessSeekBar2(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64396e = false;
        this.f64397f = false;
        LayoutInflater.from(context).inflate(rz.g.view_brightness_seek_bar_v2, (ViewGroup) this, true);
        this.f64397f = n00.a.d(context);
        this.f64392a = (TextView) findViewById(rz.f.tv_brightness);
        AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) findViewById(rz.f.seek_bar);
        this.f64393b = appCompatSeekBar;
        this.f64395d = Math.max(appCompatSeekBar.getPaddingLeft(), this.f64393b.getPaddingRight());
        this.f64393b.setOnSeekBarChangeListener(new a());
    }
}
