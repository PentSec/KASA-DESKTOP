package com.tplink.hellotp.features.device.detail.light.picker.components.brightness;

import ae.f;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.ui.NumberSeekBar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class BrightnessBarComponentView extends AbstractMvpFrameLayout<Object, com.tplink.hellotp.features.device.detail.light.picker.components.brightness.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NumberSeekBar f14016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f14017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14018g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f14019i;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11 && BrightnessBarComponentView.this.f14016e.isActivated()) {
                if (i11 < 1) {
                    seekBar.setProgress(1);
                }
                int iA = BrightnessBarComponentView.this.f14016e.a(i11);
                int i12 = iA >= 1 ? iA : 1;
                if (BrightnessBarComponentView.this.f14018g != i12) {
                    BrightnessBarComponentView.this.f14018g = i12;
                    if (BrightnessBarComponentView.this.f14017f != null) {
                        BrightnessBarComponentView.this.f14017f.p(i12, z11);
                    }
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (BrightnessBarComponentView.this.f14017f != null) {
                BrightnessBarComponentView.this.f14017f.a0();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (BrightnessBarComponentView.this.f14017f != null) {
                BrightnessBarComponentView.this.f14017f.U0();
            }
        }
    }

    public interface b {
        void U0();

        void a0();

        void p(int i11, boolean z11);
    }

    public BrightnessBarComponentView(Context context) {
        super(context);
        this.f14018g = 1;
        this.f14019i = new a();
    }

    public void A(LightState lightState, boolean z11) {
        if (lightState != null) {
            int iMax = Math.max(Utils.J(lightState.getBrightness(), 1), 1);
            boolean z12 = Utils.J(lightState.getRelayState(), 0) > 0;
            if (z12 && z11 && lightState.getMode() != LightMode.CIRCADIAN) {
                this.f14016e.setThumb(ContextCompat.getDrawable(getContext(), h.brightness_picker_circular));
            } else {
                this.f14016e.setThumb(ContextCompat.getDrawable(getContext(), h.brightness_picker_circular_transparent));
            }
            this.f14016e.setActivated(z12 && z11 && lightState.getMode() != LightMode.CIRCADIAN);
            this.f14016e.setNumber(iMax);
        }
    }

    public void B(DeviceContext deviceContext, int i11) {
        E(deviceContext, i11, null);
    }

    public void E(DeviceContext deviceContext, int i11, AndroidResponseHandler androidResponseHandler) {
        if (getPresenter() != null) {
            getPresenter().t6(deviceContext, i11, androidResponseHandler);
        }
    }

    public int getBrightnessValue() {
        int number = this.f14016e.getNumber();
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
        NumberSeekBar numberSeekBar = (NumberSeekBar) findViewById(i.brightnessBar);
        this.f14016e = numberSeekBar;
        numberSeekBar.setOnSeekBarChangeListener(this.f14019i);
        this.f14016e.e(false);
    }

    public void setBrightnessBar(int i11) {
        this.f14016e.setNumber(i11);
    }

    public void setBrightnessChangeListener(b bVar) {
        this.f14017f = bVar;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.light.picker.components.brightness.a i1() {
        return new com.tplink.hellotp.features.device.detail.light.picker.components.brightness.b(zd0.a.s(getContext()));
    }

    public void y(DeviceContext deviceContext) {
        LightState lightStateS = f.s(deviceContext);
        if (lightStateS != null) {
            A(lightStateS, new d(deviceContext).a());
        }
    }

    public BrightnessBarComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14018g = 1;
        this.f14019i = new a();
    }

    public BrightnessBarComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14018g = 1;
        this.f14019i = new a();
    }
}
