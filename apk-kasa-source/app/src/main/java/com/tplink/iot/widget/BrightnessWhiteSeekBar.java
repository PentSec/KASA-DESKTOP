package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class BrightnessWhiteSeekBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppCompatSeekBar f62469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f62474g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62475i;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (i11 < BrightnessWhiteSeekBar.this.f62471d || i11 > seekBar.getMax()) {
                i11 = i11 < 1 ? 1 : seekBar.getMax();
                seekBar.setProgress(i11);
            }
            BrightnessWhiteSeekBar.this.setTextProgress(i11);
            if (BrightnessWhiteSeekBar.this.f62474g != null) {
                BrightnessWhiteSeekBar.this.f62474g.a(z11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (BrightnessWhiteSeekBar.this.f62474g != null) {
                BrightnessWhiteSeekBar.this.f62474g.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (BrightnessWhiteSeekBar.this.f62474g != null) {
                BrightnessWhiteSeekBar.this.f62474g.onStopTrackingTouch(seekBar);
            }
        }
    }

    public interface b {
        void a(boolean z11);

        void onStartTrackingTouch(SeekBar seekBar);

        void onStopTrackingTouch(SeekBar seekBar);
    }

    public BrightnessWhiteSeekBar(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextProgress(int i11) {
        String strValueOf = String.valueOf(i11);
        if (this.f62475i) {
            strValueOf = String.format("%s%%", Integer.valueOf(i11));
        }
        int iMeasureText = (int) this.f62468a.getPaint().measureText(strValueOf);
        int max = (this.f62472e + ((int) ((this.f62470c - (r3 * 2)) * ((i11 - this.f62471d) / (this.f62469b.getMax() - this.f62471d))))) - (iMeasureText / 2);
        if (max <= 0) {
            max = 0;
        } else {
            int i12 = this.f62470c;
            if (max >= i12 - iMeasureText) {
                max = i12 - iMeasureText;
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f62468a.getLayoutParams();
        layoutParams.gravity = 0;
        layoutParams.leftMargin = max;
        this.f62468a.setLayoutParams(layoutParams);
        this.f62468a.setText(strValueOf);
    }

    public int getMax() {
        return this.f62469b.getMax();
    }

    public int getProgress() {
        return this.f62469b.getProgress();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f62473f) {
            return;
        }
        this.f62473f = true;
        setTextProgress(this.f62469b.getProgress());
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f62470c = getMeasuredWidth();
    }

    public void setMax(int i11) {
        this.f62469b.setMax(i11);
    }

    public void setOnSeekbarChangeListener(b bVar) {
        this.f62474g = bVar;
    }

    public void setProgress(int i11) {
        if (i11 < this.f62471d || i11 > this.f62469b.getMax()) {
            int i12 = this.f62471d;
            i11 = i11 < i12 ? i12 : this.f62469b.getMax();
        }
        this.f62469b.setProgress(i11);
        setTextProgress(i11);
    }

    public void setProgressTextColor(int i11) {
        this.f62468a.setTextColor(i11);
    }

    public BrightnessWhiteSeekBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BrightnessWhiteSeekBar(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62471d = 1;
        this.f62473f = false;
        this.f62475i = context.obtainStyledAttributes(attributeSet, oo.b.BrightnessWhiteSeekBar, i11, 0).getBoolean(0, true);
        LayoutInflater.from(context).inflate(R.layout.view_brightness_white_seek_bar, (ViewGroup) this, true);
        this.f62468a = (TextView) findViewById(R.id.tv_brightness);
        AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) findViewById(R.id.seek_bar);
        this.f62469b = appCompatSeekBar;
        this.f62472e = Math.max(appCompatSeekBar.getPaddingLeft(), this.f62469b.getPaddingRight());
        this.f62469b.setOnSeekBarChangeListener(new a());
    }
}
