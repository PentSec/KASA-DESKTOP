package com.tplink.hellotp.features.device.detail.light.picker.components.brightness;

import ae.f;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.ui.NumberSeekBarPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class BrightnessBarComponentViewV2 extends AbstractMvpFrameLayout<Object, com.tplink.hellotp.features.device.detail.light.picker.components.brightness.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NumberSeekBarPlus f14021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f14022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14023g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f14024i;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11 && BrightnessBarComponentViewV2.this.f14021e.isActivated()) {
                if (i11 < 1) {
                    seekBar.setProgress(1);
                }
                if (i11 < 1) {
                    i11 = 1;
                }
                if (BrightnessBarComponentViewV2.this.f14023g != i11) {
                    BrightnessBarComponentViewV2.this.f14023g = i11;
                    if (BrightnessBarComponentViewV2.this.f14022f != null) {
                        BrightnessBarComponentViewV2.this.f14022f.p(i11, z11);
                    }
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (BrightnessBarComponentViewV2.this.f14022f != null) {
                BrightnessBarComponentViewV2.this.f14022f.a0();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (BrightnessBarComponentViewV2.this.f14022f != null) {
                BrightnessBarComponentViewV2.this.f14022f.U0();
            }
        }
    }

    public interface b {
        void U0();

        void a0();

        void p(int i11, boolean z11);
    }

    public BrightnessBarComponentViewV2(Context context) {
        super(context);
        this.f14023g = 1;
        this.f14024i = new a();
    }

    public void A(LightState lightState) {
        B(lightState, true);
    }

    public void B(LightState lightState, boolean z11) {
        if (lightState != null) {
            int iMax = Math.max(Utils.J(lightState.getBrightness(), 1), 1);
            boolean z12 = Utils.J(lightState.getRelayState(), 0) > 0;
            if (z12 && z11 && lightState.getMode() != LightMode.CIRCADIAN) {
                this.f14021e.setThumb(ContextCompat.getDrawable(getContext(), h.seekbar_button_shape));
            } else {
                this.f14021e.setThumb(ContextCompat.getDrawable(getContext(), h.brightness_picker_circular_transparent));
            }
            this.f14021e.setActivated(z12 && z11 && lightState.getMode() != LightMode.CIRCADIAN);
            this.f14021e.setNumber(iMax);
        }
    }

    public void E(DeviceContext deviceContext, int i11) {
        G(deviceContext, i11, null);
    }

    public void G(DeviceContext deviceContext, int i11, AndroidResponseHandler androidResponseHandler) {
        if (getPresenter() != null) {
            getPresenter().t6(deviceContext, i11, androidResponseHandler);
        }
    }

    public int getBrightnessValue() {
        int number = this.f14021e.getNumber();
        if (number < 1) {
            return 1;
        }
        return number;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        NumberSeekBarPlus numberSeekBarPlus = (NumberSeekBarPlus) findViewById(i.brightnessBar);
        this.f14021e = numberSeekBarPlus;
        numberSeekBarPlus.setOnSeekBarChangeListener(this.f14024i);
        this.f14021e.d(true);
        this.f14021e.setDisplayMode(0);
        this.f14021e.setMinValue(0);
        this.f14021e.setMax(100);
        this.f14021e.setMyPadding(0, 16, 0, 0);
    }

    public void setBrightnessBar(int i11) {
        this.f14021e.setNumber(i11);
    }

    public void setBrightnessChangeListener(b bVar) {
        this.f14022f = bVar;
    }

    public void setBrightnessDesc(String str) {
        this.f14021e.setContentDescription(str);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.light.picker.components.brightness.a td() {
        return new com.tplink.hellotp.features.device.detail.light.picker.components.brightness.b(zd0.a.s(getContext()));
    }

    public void y(DeviceContext deviceContext) {
        LightState lightStateS = f.s(deviceContext);
        if (lightStateS != null) {
            B(lightStateS, new d(deviceContext).a());
        }
    }

    public BrightnessBarComponentViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14023g = 1;
        this.f14024i = new a();
    }

    public BrightnessBarComponentViewV2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14023g = 1;
        this.f14024i = new a();
    }

    public static abstract class c implements b {
        @Override // com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentViewV2.b
        public void U0() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentViewV2.b
        public void a0() {
        }
    }
}
