package com.tplink.hellotp.features.devicesettings.smartre.led;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LedControlComponentView extends AbstractMvpLinearLayout<b, com.tplink.hellotp.features.devicesettings.smartre.led.a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f17618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SilentSwitch f17619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f17620g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CircularProgressView f17621i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17622k;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (LedControlComponentView.this.getPresenter() != null) {
                LedControlComponentView.this.getPresenter().Z1(LedControlComponentView.this.f17620g, z11);
                LedControlComponentView.this.w();
            }
        }
    }

    public LedControlComponentView(Context context) {
        super(context);
        this.f17622k = new a();
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartre.led.b
    public void h(IOTResponse iOTResponse) {
        if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
            Toast.makeText(getContext(), p.error_performing_request, 0).show();
        } else {
            Toast.makeText(getContext(), iOTResponse.getMsg(), 0).show();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartre.led.a i1() {
        return new c(zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartre.led.b
    public void m3(boolean z11) {
        this.f17621i.setVisibility(4);
        this.f17619f.setChecked(z11, true);
        this.f17618e.setVisibility(0);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        p(this.f17620g);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17618e = findViewById(i.switch_container);
        SilentSwitch silentSwitch = (SilentSwitch) findViewById(i.led_switch);
        this.f17619f = silentSwitch;
        silentSwitch.setOnCheckedChangeListener(this.f17622k);
        this.f17621i = (CircularProgressView) findViewById(i.switch_progress);
    }

    public void p(DeviceContext deviceContext) {
        this.f17620g = deviceContext;
        if (getPresenter() != null) {
            getPresenter().R1(deviceContext);
        }
    }

    public void w() {
        this.f17618e.setVisibility(4);
        this.f17621i.setVisibility(0);
    }

    public LedControlComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17622k = new a();
    }

    public LedControlComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17622k = new a();
    }
}
