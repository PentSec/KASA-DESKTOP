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
public class BrightnessSeekBarV2 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppCompatSeekBar f62457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f62460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f62461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f62462g;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            BrightnessSeekBarV2.this.setTextProgress(BrightnessSeekBarV2.this.getBrightness());
            if (BrightnessSeekBarV2.this.f62462g != null) {
                BrightnessSeekBarV2.this.f62462g.a(z11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (BrightnessSeekBarV2.this.f62462g != null) {
                BrightnessSeekBarV2.this.f62462g.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (BrightnessSeekBarV2.this.f62462g != null) {
                BrightnessSeekBarV2.this.f62462g.onStopTrackingTouch(seekBar);
            }
        }
    }

    public interface b {
        void a(boolean z11);

        void onStartTrackingTouch(SeekBar seekBar);

        void onStopTrackingTouch(SeekBar seekBar);
    }

    public BrightnessSeekBarV2(Context context) {
        this(context, null);
    }

    public void d(final int i11) {
        post(new Runnable() { // from class: com.tplink.iot.widget.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f62871a.c(i11);
            }
        });
    }

    public int getBrightness() {
        return this.f62461f.f(this.f62457b.getProgress());
    }

    public int getMax() {
        return this.f62457b.getMax();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f62460e) {
            return;
        }
        this.f62460e = true;
        setTextProgress(this.f62457b.getProgress());
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f62458c = getMeasuredWidth();
    }

    /* JADX INFO: renamed from: setBrightness, reason: merged with bridge method [inline-methods] */
    public void c(int i11) {
        this.f62457b.setProgress(this.f62461f.h(i11));
    }

    public void setMax(int i11) {
        this.f62457b.setMax(i11);
    }

    public void setMaxBrightness(int i11) {
        this.f62461f.i(i11);
        this.f62457b.setMax(this.f62461f.g());
    }

    public void setMinAndMaxBrightness(int i11, int i12) {
        this.f62461f.j(i11);
        this.f62461f.i(i12);
        this.f62457b.setMax(this.f62461f.g());
    }

    public void setMinBrightness(int i11) {
        this.f62461f.j(i11);
        this.f62457b.setMax(this.f62461f.g());
    }

    public void setOnSeekbarChangeListener(b bVar) {
        this.f62462g = bVar;
    }

    public void setProgressTextColor(int i11) {
        this.f62456a.setTextColor(i11);
    }

    public void setTextProgress(int i11) {
        String str = String.format("%s%%", String.valueOf(i11));
        int iMeasureText = (int) this.f62456a.getPaint().measureText(str);
        int i12 = this.f62459d;
        int i13 = this.f62458c;
        int i14 = (i12 + (((i13 - (i12 * 2)) * i11) / 100)) - (iMeasureText / 2);
        if (i14 <= 0) {
            i14 = 0;
        } else if (i14 >= i13 - iMeasureText) {
            i14 = i13 - iMeasureText;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f62456a.getLayoutParams();
        layoutParams.gravity = 0;
        layoutParams.leftMargin = i14;
        this.f62456a.setLayoutParams(layoutParams);
        this.f62456a.setText(str);
    }

    public BrightnessSeekBarV2(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BrightnessSeekBarV2(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62460e = false;
        this.f62461f = new c(this, null);
        LayoutInflater.from(context).inflate(R.layout.view_brightness_seek_bar, (ViewGroup) this, true);
        this.f62456a = (TextView) findViewById(R.id.tv_brightness);
        AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) findViewById(R.id.seek_bar);
        this.f62457b = appCompatSeekBar;
        this.f62459d = Math.max(appCompatSeekBar.getPaddingLeft(), this.f62457b.getPaddingRight());
        setMinAndMaxBrightness(1, 100);
        this.f62457b.setOnSeekBarChangeListener(new a());
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f62464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f62465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f62466c;

        private c() {
            this.f62464a = 1;
            this.f62465b = 100;
            this.f62466c = 100 - 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int f(int i11) {
            return i11 + this.f62464a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int g() {
            return this.f62466c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int h(int i11) {
            return i11 - this.f62464a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(int i11) {
            this.f62465b = i11;
            k();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(int i11) {
            this.f62464a = i11;
            k();
        }

        private void k() {
            this.f62466c = this.f62465b - this.f62464a;
        }

        /* synthetic */ c(BrightnessSeekBarV2 brightnessSeekBarV2, a aVar) {
            this();
        }
    }
}
