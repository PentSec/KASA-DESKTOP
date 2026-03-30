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
public class BrightnessSeekBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f64384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppCompatSeekBar f64385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f64388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f64389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f64390g;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (i11 < 1 || i11 > 100) {
                i11 = i11 < 1 ? 1 : 100;
                seekBar.setProgress(i11);
            }
            BrightnessSeekBar.this.setTextProgress(i11);
            if (BrightnessSeekBar.this.f64390g != null) {
                BrightnessSeekBar.this.f64390g.a(z11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (BrightnessSeekBar.this.f64390g != null) {
                BrightnessSeekBar.this.f64390g.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (BrightnessSeekBar.this.f64390g != null) {
                BrightnessSeekBar.this.f64390g.onStopTrackingTouch(seekBar);
            }
        }
    }

    public interface b {
        void a(boolean z11);

        void onStartTrackingTouch(SeekBar seekBar);

        void onStopTrackingTouch(SeekBar seekBar);
    }

    public BrightnessSeekBar(Context context) {
        this(context, null);
    }

    public void d(final int i11) {
        post(new Runnable() { // from class: com.tplink.libbaseui.base.widget.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f64799a.c(i11);
            }
        });
    }

    public int getMax() {
        return this.f64385b.getMax();
    }

    public int getProgress() {
        return this.f64385b.getProgress();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f64388e) {
            return;
        }
        this.f64388e = true;
        setTextProgress(this.f64385b.getProgress());
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f64386c = getMeasuredWidth();
    }

    public void setMax(int i11) {
        this.f64385b.setMax(i11);
    }

    public void setOnSeekbarChangeListener(b bVar) {
        this.f64390g = bVar;
    }

    /* JADX INFO: renamed from: setProgress, reason: merged with bridge method [inline-methods] */
    public void c(int i11) {
        if (i11 < 1 || i11 > 100) {
            i11 = i11 < 1 ? 1 : 100;
        }
        this.f64385b.setProgress(i11);
        setTextProgress(i11);
    }

    public void setProgressTextColor(int i11) {
        this.f64384a.setTextColor(i11);
    }

    public void setTextProgress(int i11) {
        int i12;
        String str = String.format("%d%%", Integer.valueOf(i11));
        int iMeasureText = (int) this.f64384a.getPaint().measureText(str);
        if (this.f64389f) {
            int i13 = this.f64386c;
            int i14 = this.f64387d;
            i12 = i13 - (i14 + (((i13 - (i14 * 2)) * i11) / 100));
        } else {
            int i15 = this.f64387d;
            i12 = i15 + (((this.f64386c - (i15 * 2)) * i11) / 100);
        }
        int i16 = i12 - (iMeasureText / 2);
        if (i16 <= 0) {
            i16 = 0;
        } else {
            int i17 = this.f64386c;
            if (i16 >= i17 - iMeasureText) {
                i16 = i17 - iMeasureText;
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f64384a.getLayoutParams();
        layoutParams.gravity = 0;
        layoutParams.leftMargin = i16;
        this.f64384a.setLayoutParams(layoutParams);
        this.f64384a.setText(str);
    }

    public BrightnessSeekBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BrightnessSeekBar(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64388e = false;
        this.f64389f = false;
        LayoutInflater.from(context).inflate(rz.g.view_brightness_seek_bar, (ViewGroup) this, true);
        this.f64389f = n00.a.d(context);
        this.f64384a = (TextView) findViewById(rz.f.tv_brightness);
        AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) findViewById(rz.f.seek_bar);
        this.f64385b = appCompatSeekBar;
        this.f64387d = Math.max(appCompatSeekBar.getPaddingLeft(), this.f64385b.getPaddingRight());
        this.f64385b.setOnSeekBarChangeListener(new a());
    }
}
