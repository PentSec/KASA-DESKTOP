package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.BulbPresetsView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class BulbBrightnessView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BrightnessSeekBar f64400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BulbPresetsView f64401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f64402c;

    class a implements BulbPresetsView.c {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbPresetsView.c
        public void a(int i11) {
            BulbBrightnessView.this.f64400a.c(i11);
        }
    }

    public interface c {
        void onChange();
    }

    public BulbBrightnessView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i11) {
        this.f64400a.c(i11);
    }

    public void f(final int i11) {
        this.f64400a.post(new Runnable() { // from class: com.tplink.libbaseui.base.widget.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f64801a.e(i11);
            }
        });
    }

    public int getBrightness() {
        return this.f64400a.getProgress();
    }

    public void setBrightness(int i11) {
        this.f64400a.c(i11);
    }

    public void setOnProgressBarChangeListener(c cVar) {
        this.f64402c = cVar;
    }

    public void setPresets(List<Integer> list) {
        this.f64401b.setPresets(list);
    }

    public BulbBrightnessView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BulbBrightnessView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(rz.g.view_bulb_brightness_setting, (ViewGroup) this, true);
        this.f64400a = (BrightnessSeekBar) findViewById(rz.f.brightness_seekbar);
        BulbPresetsView bulbPresetsView = (BulbPresetsView) findViewById(rz.f.preset_view);
        this.f64401b = bulbPresetsView;
        bulbPresetsView.setOnPresetItemCheckListener(new a());
        this.f64400a.setOnSeekbarChangeListener(new b());
    }

    class b implements BrightnessSeekBar.b {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void a(boolean z11) {
            if (BulbBrightnessView.this.f64402c != null) {
                BulbBrightnessView.this.f64402c.onChange();
            }
            if (z11) {
                BulbBrightnessView.this.f64401b.d();
            }
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
