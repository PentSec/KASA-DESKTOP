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
public class FadeOnOffSeekBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f64527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppCompatSeekBar f64528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f64531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f64532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64533g;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (i11 < 1 || i11 > FadeOnOffSeekBar.this.f64533g) {
                i11 = i11 < 1 ? 1 : FadeOnOffSeekBar.this.f64533g;
                seekBar.setProgress(i11);
            }
            FadeOnOffSeekBar.this.setTextProgress(i11);
            FadeOnOffSeekBar.b(FadeOnOffSeekBar.this);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            FadeOnOffSeekBar.b(FadeOnOffSeekBar.this);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            FadeOnOffSeekBar.b(FadeOnOffSeekBar.this);
        }
    }

    public interface b {
    }

    public FadeOnOffSeekBar(Context context) {
        this(context, null);
    }

    static /* synthetic */ b b(FadeOnOffSeekBar fadeOnOffSeekBar) {
        fadeOnOffSeekBar.getClass();
        return null;
    }

    public int getMax() {
        return this.f64528b.getMax();
    }

    public int getProgress() {
        return this.f64528b.getProgress();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f64531e) {
            return;
        }
        this.f64531e = true;
        setTextProgress(this.f64528b.getProgress());
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f64529c = getMeasuredWidth();
    }

    public void setMax(int i11) {
        this.f64528b.setMax(i11);
    }

    public void setMaxProgress(int i11) {
        this.f64533g = i11;
        this.f64528b.setMax(i11);
    }

    public void setProgress(int i11) {
        if (i11 < 1 || i11 > this.f64533g) {
            i11 = i11 < 1 ? 1 : this.f64533g;
        }
        this.f64528b.setProgress(i11);
        setTextProgress(i11);
    }

    public void setProgressTextColor(int i11) {
        this.f64527a.setTextColor(i11);
    }

    public void setTextProgress(int i11) {
        int i12;
        String str = i11 == 1 ? String.format(getResources().getString(rz.i.time_second), Integer.valueOf(i11)) : String.format(getResources().getString(rz.i.int_x_seconds), Integer.valueOf(i11));
        int iMeasureText = (int) this.f64527a.getPaint().measureText(str);
        if (this.f64532f) {
            int i13 = this.f64529c;
            int i14 = this.f64530d;
            i12 = i13 - (i14 + (((i13 - (i14 * 2)) * i11) / this.f64533g));
        } else {
            int i15 = this.f64530d;
            i12 = i15 + (((this.f64529c - (i15 * 2)) * i11) / this.f64533g);
        }
        int i16 = i12 - (iMeasureText / 2);
        if (i16 <= 0) {
            i16 = 0;
        } else {
            int i17 = this.f64529c;
            if (i16 >= i17 - iMeasureText) {
                i16 = i17 - iMeasureText;
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f64527a.getLayoutParams();
        layoutParams.gravity = 0;
        layoutParams.leftMargin = i16;
        this.f64527a.setLayoutParams(layoutParams);
        this.f64527a.setText(str);
    }

    public FadeOnOffSeekBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FadeOnOffSeekBar(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64531e = false;
        this.f64532f = false;
        this.f64533g = 30;
        LayoutInflater.from(context).inflate(rz.g.view_brightness_seek_bar_v2, (ViewGroup) this, true);
        this.f64532f = n00.a.d(context);
        this.f64527a = (TextView) findViewById(rz.f.tv_brightness);
        AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) findViewById(rz.f.seek_bar);
        this.f64528b = appCompatSeekBar;
        appCompatSeekBar.setMax(this.f64533g);
        this.f64530d = Math.max(this.f64528b.getPaddingLeft(), this.f64528b.getPaddingRight());
        this.f64528b.setOnSeekBarChangeListener(new a());
    }

    public void setOnSeekbarChangeListener(b bVar) {
    }
}
