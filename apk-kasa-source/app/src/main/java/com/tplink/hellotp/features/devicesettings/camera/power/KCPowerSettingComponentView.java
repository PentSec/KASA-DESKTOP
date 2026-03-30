package com.tplink.hellotp.features.devicesettings.camera.power;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCPowerSettingComponentView extends AbstractMvpLinearLayout<com.tplink.hellotp.features.devicesettings.camera.power.b, com.tplink.hellotp.features.devicesettings.camera.power.a> implements com.tplink.hellotp.features.devicesettings.camera.power.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SwitchWithProgressView f16522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f16523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f16524g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f16525i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f16526k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f16527o;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (KCPowerSettingComponentView.this.getPresenter() != null) {
                KCPowerSettingComponentView.this.f16522e.b();
                if (KCPowerSettingComponentView.this.f16524g != null) {
                    if (!td0.b.Y(KCPowerSettingComponentView.this.f16524g) || !Boolean.TRUE.equals(fc.a.b().c().getValue())) {
                        KCPowerSettingComponentView.this.getPresenter().e6(KCPowerSettingComponentView.this.f16524g, z11);
                        return;
                    }
                    KCPowerSettingComponentView kCPowerSettingComponentView = KCPowerSettingComponentView.this;
                    kCPowerSettingComponentView.G(kCPowerSettingComponentView.getContext().getString(p.cloud_terrace_correcting_hint));
                    KCPowerSettingComponentView.this.f16522e.setEnableState(true, true);
                }
            }
        }
    }

    public interface b {
        void a(IOTResponse iOTResponse);

        void b(CameraSwitchState cameraSwitchState);
    }

    public interface c {
        void A1();

        void B1(IOTResponse iOTResponse);

        void C1(IOTResponse iOTResponse);

        void x1();
    }

    public KCPowerSettingComponentView(Context context) {
        super(context);
        this.f16527o = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(String str) {
        Snackbar.make(this, str, 3000).show();
    }

    public void A(DeviceContext deviceContext) {
        if (deviceContext != null) {
            getPresenter().y1(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.b
    public void A1() {
        c cVar = this.f16526k;
        if (cVar != null) {
            cVar.A1();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.b
    public void Ae(IOTResponse iOTResponse) {
        c cVar = this.f16526k;
        if (cVar != null) {
            cVar.B1(iOTResponse);
        }
    }

    public void B(DeviceContext deviceContext) {
        if (deviceContext != null) {
            this.f16524g = deviceContext;
            if (getPresenter() != null) {
                l0(true);
                getPresenter().g6(deviceContext);
            }
            x(deviceContext);
        }
        this.f16523f.setText(p.camera_power_switch_msg_new);
    }

    public void E(DeviceContext deviceContext) {
        this.f16524g = deviceContext;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.b
    public void gf(IOTResponse iOTResponse) {
        b bVar = this.f16525i;
        if (bVar != null) {
            bVar.a(iOTResponse);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.b
    public void h7(IOTResponse iOTResponse) {
        c cVar = this.f16526k;
        if (cVar != null) {
            cVar.C1(iOTResponse);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.b
    public void l0(boolean z11) {
        if (z11) {
            this.f16522e.b();
        } else {
            this.f16522e.a();
        }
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
        if (this.f16522e == null) {
            this.f16522e = (SwitchWithProgressView) findViewById(i.switch_with_progress_view);
        }
        this.f16522e.setOnCheckedChangeListener(this.f16527o);
        this.f16523f = (TextView) findViewById(i.power_setting_help_text);
        setPresenter(i1());
    }

    public void setGetMultiSettingListener(c cVar) {
        this.f16526k = cVar;
    }

    public void setStateChangeListener(b bVar) {
        this.f16525i = bVar;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.camera.power.a i1() {
        x7.i iVarU = x7.i.u();
        com.tplink.hellotp.domain.device.camera.multisetting.a aVar = (com.tplink.hellotp.domain.device.camera.multisetting.a) iVarU.h().get(com.tplink.hellotp.domain.device.camera.multisetting.a.class);
        aVar.c(io.b.d(io.b.c()));
        return new com.tplink.hellotp.features.devicesettings.camera.power.c(zd0.a.s(getContext()), iVarU.c(), aVar);
    }

    public void x(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            y8(cameraDeviceState.getSwitchState());
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.b
    public void x1() {
        c cVar = this.f16526k;
        if (cVar != null) {
            cVar.x1();
        }
    }

    public void y(DeviceContext deviceContext) {
        if (deviceContext != null) {
            getPresenter().x8(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.power.b
    public void y8(CameraSwitchState cameraSwitchState) {
        if (cameraSwitchState == null) {
            cameraSwitchState = CameraSwitchState.ON;
        }
        this.f16522e.setEnableState(CameraSwitchState.ON.equals(cameraSwitchState), true);
        this.f16523f.setText(p.camera_power_switch_msg_new);
        b bVar = this.f16525i;
        if (bVar != null) {
            bVar.b(cameraSwitchState);
        }
    }

    public KCPowerSettingComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16527o = new a();
    }

    public KCPowerSettingComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16527o = new a();
    }
}
