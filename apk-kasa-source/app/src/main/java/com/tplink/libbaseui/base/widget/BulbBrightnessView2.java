package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar2;
import com.tplink.libbaseui.base.widget.BulbPresetsView2;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class BulbBrightnessView2 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BrightnessSeekBar2 f64405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BulbPresetsView2 f64406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f64407c;

    class a implements BulbPresetsView2.c {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbPresetsView2.c
        public void a(int i11) {
            BulbBrightnessView2.this.f64405a.setProgress(i11);
        }
    }

    public interface c {
        void onChange();
    }

    public BulbBrightnessView2(Context context) {
        this(context, null);
    }

    public int getBrightness() {
        return this.f64405a.getProgress();
    }

    public void setBrightness(int i11) {
        this.f64405a.setProgress(i11);
        this.f64406b.d();
    }

    public void setDefaultPresets() {
        this.f64406b.setDefaultPresets();
    }

    public void setOnProgressBarChangeListener(c cVar) {
        this.f64407c = cVar;
    }

    public void setPresets(List<Integer> list) {
        this.f64406b.setPresets(list);
    }

    public BulbBrightnessView2(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BulbBrightnessView2(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(rz.g.view_bulb_brightness_setting_kasa_style, (ViewGroup) this, true);
        this.f64405a = (BrightnessSeekBar2) findViewById(rz.f.brightness_seekbar);
        BulbPresetsView2 bulbPresetsView2 = (BulbPresetsView2) findViewById(rz.f.preset_view);
        this.f64406b = bulbPresetsView2;
        bulbPresetsView2.setOnPresetItemCheckListener(new a());
        this.f64405a.setOnSeekbarChangeListener(new b());
    }

    class b implements BrightnessSeekBar2.b {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar2.b
        public void a(boolean z11) {
            if (BulbBrightnessView2.this.f64407c != null) {
                BulbBrightnessView2.this.f64407c.onChange();
            }
            if (z11) {
                BulbBrightnessView2.this.f64406b.d();
            }
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar2.b
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar2.b
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
