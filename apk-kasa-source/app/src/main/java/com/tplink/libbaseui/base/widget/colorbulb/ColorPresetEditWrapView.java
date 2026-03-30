package com.tplink.libbaseui.base.widget.colorbulb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.tplink.libbaseui.base.widget.colorbulb.TitleSelectorView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import df0.g;
import java.util.concurrent.TimeUnit;
import rz.e;
import rz.f;
import rz.k;
import t00.c;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class ColorPresetEditWrapView extends LinearLayout implements TitleSelectorView.a, c, SeekBar.OnSeekBarChangeListener, t00.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TitleSelectorView f64962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f64963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppCompatSeekBar f64964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorTempWrapView f64965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorPlateWrapView f64966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f64967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64968g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f64969i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64970k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f64971o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.reactivex.disposables.b f64972p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64973q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f64974r;

    class a implements g<Long> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            int progress = ColorPresetEditWrapView.this.f64964c.getProgress();
            if (progress != ColorPresetEditWrapView.this.f64973q) {
                ColorPresetEditWrapView.this.j(progress);
            }
            ColorPresetEditWrapView.this.f64973q = progress;
            if (!ColorPresetEditWrapView.this.f64974r || ColorPresetEditWrapView.this.f64972p == null) {
                return;
            }
            ColorPresetEditWrapView.this.f64972p.dispose();
        }
    }

    public interface b {
        void a(LightStateBean lightStateBean);
    }

    public ColorPresetEditWrapView(Context context) {
        this(context, null);
    }

    private void i(Context context) {
        LayoutInflater.from(context).inflate(rz.g.view_color_brightness_preset_layout, (ViewGroup) this, true);
        this.f64962a = (TitleSelectorView) findViewById(f.title_selector_view);
        this.f64967f = findViewById(f.ll_brightness);
        this.f64963b = (TextView) findViewById(f.tv_brightness);
        this.f64964c = (AppCompatSeekBar) findViewById(f.seek_bar);
        this.f64967f.setVisibility(this.f64969i ? 0 : 8);
        ColorTempWrapView colorTempWrapView = (ColorTempWrapView) findViewById(f.color_temperature_wrap_view);
        this.f64965d = colorTempWrapView;
        colorTempWrapView.setOnSampleLightStateCallback(this);
        this.f64965d.setOnLightTypeSelectListener(this);
        ColorPlateWrapView colorPlateWrapView = (ColorPlateWrapView) findViewById(f.color_plate_wrap_view);
        this.f64966e = colorPlateWrapView;
        colorPlateWrapView.setOnSampleLightStateCallback(this);
        this.f64966e.setOnLightTypeSelectListener(this);
        this.f64965d.setColorTemp(2700);
        this.f64964c.setProgress(100);
        this.f64963b.setText(String.format("%d%%", 100));
        this.f64964c.setOnSeekBarChangeListener(this);
        this.f64962a.setOnSelectedTitleListener(this);
        setColorMode(this.f64968g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i11) {
        if (this.f64971o != null) {
            LightStateBean lightState = getLightState();
            lightState.setBrightness(i11);
            this.f64971o.a(lightState);
        }
    }

    private void k() {
        io.reactivex.disposables.b bVar = this.f64972p;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f64974r = false;
        this.f64973q = this.f64964c.getProgress();
        this.f64972p = q.c0(500L, 500L, TimeUnit.MILLISECONDS).R0(jf0.a.c()).M0(new a());
    }

    private void setSelectedItem(int i11) {
        this.f64962a.setSelectedTitleIndex(i11);
    }

    @Override // t00.c
    public void a(int i11, int i12, int i13) {
        if (this.f64971o != null) {
            this.f64971o.a(new LightStateBean(i12, i13, i11, this.f64964c.getProgress()));
        }
    }

    public LightStateBean getLightState() {
        LightStateBean lightStateBean = new LightStateBean(true);
        if (this.f64970k == 0) {
            lightStateBean.setColorTemp(this.f64965d.getColorTemp());
        } else {
            lightStateBean.setColorTemp(0);
            lightStateBean.setHue(this.f64966e.getHue());
            lightStateBean.setSaturation(this.f64966e.getSat());
        }
        lightStateBean.setBrightness(this.f64964c.getProgress());
        return lightStateBean;
    }

    public void h() {
        setSelectedItem(1);
        this.f64962a.setShowColorTemperature(false);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TitleSelectorView.a
    public void i2(int i11) {
        if (i11 == 0) {
            this.f64965d.setVisibility(0);
            this.f64966e.setVisibility(4);
        } else {
            this.f64965d.setVisibility(4);
            this.f64966e.setVisibility(0);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        if (i11 < 1) {
            seekBar.setProgress(1);
            i11 = 1;
        }
        this.f64963b.setText(String.format("%d%%", Integer.valueOf(i11)));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f64974r = false;
        k();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f64974r = true;
    }

    @Override // t00.b
    public void ra(int i11, boolean z11) {
        if (i11 == 0) {
            this.f64970k = 0;
            this.f64966e.setSelectedStatus(false);
        } else if (i11 == 1) {
            this.f64970k = 1;
            this.f64965d.setSelectedStatus(false);
        }
    }

    public void setColorMode(int i11) {
        this.f64968g = i11;
        if (i11 == 1) {
            this.f64962a.setBackgroundResource(e.bg_title_select);
        } else {
            this.f64962a.setBackgroundResource(e.bg_title_select_dark_mode);
        }
    }

    public void setColorTempRange(int i11, int i12) {
        ColorTempWrapView colorTempWrapView = this.f64965d;
        if (colorTempWrapView != null) {
            colorTempWrapView.setColorTempRange(i11, i12);
        }
    }

    public void setIsHideTitleSelectorView(boolean z11) {
        if (!z11) {
            this.f64962a.setVisibility(0);
        } else {
            this.f64962a.setVisibility(8);
            setSelectedItem(0);
        }
    }

    @SuppressLint({"SetTextI18n"})
    public void setLightStates(LightStateBean lightStateBean) {
        if (lightStateBean != null) {
            if (lightStateBean.getColorTemp() == 0) {
                setSelectedItem(1);
                this.f64966e.setColor(com.tplink.libbaseui.base.utils.b.a(lightStateBean.getHue(), lightStateBean.getSaturation()), lightStateBean.getHue(), lightStateBean.getSaturation());
            } else {
                setSelectedItem(0);
                this.f64965d.setColorTemp(lightStateBean.getColorTemp());
            }
            this.f64964c.setProgress(lightStateBean.getBrightness());
            this.f64963b.setText(String.format("%d%%", Integer.valueOf(lightStateBean.getBrightness())));
        }
    }

    public void setOnSampleLightStateChangeCallback(b bVar) {
        this.f64971o = bVar;
    }

    public ColorPresetEditWrapView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPresetEditWrapView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64968g = 1;
        this.f64969i = true;
        this.f64970k = 0;
        this.f64974r = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.ColorPresetEditWrapView, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f64968g = typedArrayObtainStyledAttributes.getInt(k.ColorPresetEditWrapView_colorMode, 1);
            this.f64969i = typedArrayObtainStyledAttributes.getBoolean(k.ColorPresetEditWrapView_brightnessVisible, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        i(context);
    }
}
