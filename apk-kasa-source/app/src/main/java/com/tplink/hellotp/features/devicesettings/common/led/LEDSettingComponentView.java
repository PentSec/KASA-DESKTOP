package com.tplink.hellotp.features.devicesettings.common.led;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LEDSettingComponentView extends AbstractMvpLinearLayout<b, com.tplink.hellotp.features.devicesettings.common.led.a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ve.a f16879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SwitchWithProgressView f16880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f16881g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f16882i;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (LEDSettingComponentView.this.getPresenter() == null) {
                return;
            }
            LEDSettingComponentView.this.e(true);
            LEDSettingComponentView.this.getPresenter().s(LEDSettingComponentView.this.f16881g, z11);
        }
    }

    public LEDSettingComponentView(Context context) {
        super(context);
        this.f16882i = new a();
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.led.b
    public void d6(boolean z11) {
        e(false);
        AbstractMvpLinearLayout.a aVar = this.f22619d;
        if (aVar != null) {
            aVar.a(z11);
        }
        this.f16880f.setEnableState(z11, true);
        this.f16880f.setContentDescription(z11 ? getContext().getString(p.talkback_turn_off) : getContext().getString(p.talkback_turn_on));
    }

    public void e(boolean z11) {
        if (z11) {
            this.f16880f.b();
        } else {
            this.f16880f.a();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.common.led.a td() {
        return new c(zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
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
        if (this.f16880f == null) {
            this.f16880f = (SwitchWithProgressView) findViewById(i.switch_with_progress_view);
        }
        this.f16880f.setOnCheckedChangeListener(this.f16882i);
        setImportantForAccessibility(2);
        setPresenter(td());
    }

    public void p(DeviceContext deviceContext) {
        this.f16881g = deviceContext;
        if (deviceContext == null || getPresenter() == null) {
            return;
        }
        e(this.f22619d == null);
        getPresenter().A0(deviceContext);
    }

    public void setDeviceSettingActivityDelegate(ve.a aVar) {
        this.f16879e = aVar;
    }

    public void w(DeviceContext deviceContext) {
        this.f16881g = deviceContext;
    }

    public LEDSettingComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16882i = new a();
    }

    public LEDSettingComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16882i = new a();
    }
}
