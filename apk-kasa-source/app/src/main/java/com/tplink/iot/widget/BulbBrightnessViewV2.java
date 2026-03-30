package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import com.tplink.iot.widget.BrightnessSeekBarV2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbPresetsView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class BulbBrightnessViewV2 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BrightnessSeekBarV2 f62477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BulbPresetsView f62478b;

    class a implements BulbPresetsView.c {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbPresetsView.c
        public void a(int i11) {
            BulbBrightnessViewV2.this.f62477a.c(i11);
        }
    }

    public interface c {
    }

    public BulbBrightnessViewV2(Context context) {
        this(context, null);
    }

    static /* synthetic */ c c(BulbBrightnessViewV2 bulbBrightnessViewV2) {
        bulbBrightnessViewV2.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i11) {
        this.f62477a.d(i11);
    }

    public void f(final int i11) {
        this.f62477a.post(new Runnable() { // from class: com.tplink.iot.widget.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f63298a.e(i11);
            }
        });
    }

    public int getBrightness() {
        return this.f62477a.getBrightness();
    }

    public void setBrightness(int i11) {
        this.f62477a.c(i11);
    }

    public void setMaxBrightness(int i11) {
        this.f62477a.setMaxBrightness(i11);
    }

    public void setMinAndMaxBrightness(int i11, int i12) {
        this.f62477a.setMinAndMaxBrightness(i11, i12);
    }

    public void setMinBrightness(int i11) {
        this.f62477a.setMinBrightness(i11);
    }

    public void setPresets(List<Integer> list) {
        this.f62478b.setPresets(list);
    }

    public BulbBrightnessViewV2(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BulbBrightnessViewV2(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.view_bulb_brightness_setting_v2, (ViewGroup) this, true);
        this.f62477a = (BrightnessSeekBarV2) findViewById(R.id.brightness_seekbar);
        BulbPresetsView bulbPresetsView = (BulbPresetsView) findViewById(R.id.preset_view);
        this.f62478b = bulbPresetsView;
        bulbPresetsView.setOnPresetItemCheckListener(new a());
        this.f62477a.setOnSeekbarChangeListener(new b());
    }

    class b implements BrightnessSeekBarV2.b {
        b() {
        }

        @Override // com.tplink.iot.widget.BrightnessSeekBarV2.b
        public void a(boolean z11) {
            BulbBrightnessViewV2.c(BulbBrightnessViewV2.this);
            if (z11) {
                BulbBrightnessViewV2.this.f62478b.d();
            }
        }

        @Override // com.tplink.iot.widget.BrightnessSeekBarV2.b
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // com.tplink.iot.widget.BrightnessSeekBarV2.b
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public void setOnProgressBarChangeListener(c cVar) {
    }
}
