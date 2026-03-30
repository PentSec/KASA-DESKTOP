package com.tplink.hellotp.features.device.devicelist.item.camera;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import cn.f;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.detail.camera.CameraDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.DoNotDisturbSwitchState;
import com.tplinkra.iot.devices.common.DeviceState;
import u7.h;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraListItemView extends AbstractDeviceListItemView<b, a, DeviceListItemViewModel> implements b, View.OnClickListener {
    private static final String I = "CameraListItemView";
    private static final String L = CameraListItemView.class.getSimpleName() + "_TAG_PROGRESS_DIALOG";
    private TextView A;
    protected DevicePowerButtonView B;
    private d H;

    public CameraListItemView(Context context) {
        super(context);
        Y();
    }

    private void S() {
        this.f14990k.setVisibility(8);
        this.f14989i.setActivated(false);
        this.f14989i.setAlpha(0.3f);
        this.f14988g.setAlpha(0.3f);
        this.B.setVisibility(8);
        this.A.setVisibility(0);
        this.A.setText(getResources().getString(p.text_updating_firmware));
        this.A.setCompoundDrawablesWithIntrinsicBounds(h.ic_fw_updating, 0, 0, 0);
        this.A.setCompoundDrawablePadding(14);
    }

    private void V(boolean z11) {
        this.f14989i.setActivated(true);
        this.f14989i.setAlpha(1.0f);
        this.f14988g.setAlpha(1.0f);
        setPowerButtonView(z11, true);
    }

    private String W(DeviceContext deviceContext) {
        Long lastActivityTimeStamp;
        return (deviceContext == null || deviceContext.getDeviceState() == null || !(deviceContext.getDeviceState() instanceof CameraDeviceState) || (lastActivityTimeStamp = ((CameraDeviceState) deviceContext.getDeviceState()).getLastActivityTimeStamp()) == null) ? getContext().getString(p.no_activity_last_30_days) : this.H.a(lastActivityTimeStamp.longValue());
    }

    private void Y() {
        this.H = new d(getContext());
    }

    private boolean Z(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            return org.apache.commons.lang.b.d(cameraDeviceState.getUpdating());
        }
        return false;
    }

    private boolean a0(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        return (cameraDeviceState == null || cameraDeviceState.getSwitchState() == null || cameraDeviceState.getSwitchState() != CameraSwitchState.ON) ? false : true;
    }

    private void e0(String str) {
        Snackbar.make(this, str, 3000).show();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        r.a(I, "onRowClicked position = " + i11);
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) ((DeviceListItemViewModel) this.f14986e).c();
        if (this.f14986e == 0 || Z(deviceContextImpl)) {
            return;
        }
        CameraDetailActivity.Fh(activity, deviceContextImpl, false, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public a i1() {
        i iVarU = i.u();
        com.tplink.hellotp.discovery.d discoveryManager = iVarU.c().getDiscoveryManager();
        return new c(td0.c.o(zd0.a.s(getContext())), iVarU.c(), discoveryManager, (com.tplink.hellotp.data.kasacare.a) iVarU.h().get(com.tplink.hellotp.data.kasacare.a.class), (AuthenticatingIOTDeviceInteractor) iVarU.h().get(AuthenticatingIOTDeviceInteractor.class));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.camera.b
    public void Zb(boolean z11) {
        if (z11) {
            this.B.c(false);
            this.B.setPowerState(true);
            e0(getContext().getString(p.cloud_terrace_correcting_hint));
        } else if (getPresenter() != 0) {
            com.tplink.hellotp.features.device.devicelist.a aVar = this.f14987f;
            if (aVar != null) {
                aVar.Z(f.f2106q.intValue());
            }
            ((a) getPresenter()).c((DeviceListItemViewModel) this.f14986e, false);
        }
    }

    public void onClick(View view) {
        if (view.getId() == u7.i.device_switch) {
            if (!((DeviceListItemViewModel) this.f14986e).a()) {
                setPowerButtonView(false, false);
                return;
            }
            this.B.c(true);
            boolean zA = this.B.a();
            if (!zA && td0.b.Y(((DeviceListItemViewModel) this.f14986e).c())) {
                if (getPresenter() != 0) {
                    ((a) getPresenter()).C1((DeviceListItemViewModel) this.f14986e);
                }
            } else if (getPresenter() != 0) {
                com.tplink.hellotp.features.device.devicelist.a aVar = this.f14987f;
                if (aVar != null) {
                    aVar.Z(f.f2106q.intValue());
                }
                ((a) getPresenter()).c((DeviceListItemViewModel) this.f14986e, zA);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) findViewById(u7.i.power_button_view);
        this.B = devicePowerButtonView;
        devicePowerButtonView.setOnClickListener(this);
        this.A = (TextView) findViewById(u7.i.camera_status_text);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setOnlineStateView(xa.a aVar) {
        super.setOnlineStateView(aVar);
        DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
        if (!p(aVar)) {
            this.B.setVisibility(4);
            this.A.setText(getContext().getString(p.home_item_offline));
        } else if (Z(deviceContextC)) {
            S();
        } else {
            V(a0(deviceContextC));
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.devicelist.item.camera.b
    public void setPowerButtonView(boolean z11, boolean z12) {
        super.setPowerButtonView(z11, z12);
        r.e(I, z11 ? "display enable camera: ON" : "display enable camera: OFF");
        this.B.setVisibility((this.f15000z || !z12) ? 4 : 0);
        this.B.setPowerState(z11);
        this.B.setEnabled(z12);
        this.B.c(false);
        this.A.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        if (!z11) {
            this.A.setText(getContext().getString(p.text_privacy_mode));
            return;
        }
        DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
        DeviceState deviceState = deviceContextC.getDeviceState();
        if (deviceState instanceof CameraDeviceState) {
            CameraDeviceState cameraDeviceState = (CameraDeviceState) deviceState;
            if (cameraDeviceState.getDoNotDisturbSwitchState() != null && cameraDeviceState.getDoNotDisturbSwitchState() == DoNotDisturbSwitchState.ON) {
                this.A.setText(p.dnd_device_status_info);
                this.A.setCompoundDrawablePadding((int) a0.a(3.0f, getContext()));
                this.A.setCompoundDrawablesWithIntrinsicBounds(h.ic_overheat_warning, 0, 0, 0);
                return;
            }
        }
        this.A.setText(W(deviceContextC));
    }

    public CameraListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Y();
    }

    public CameraListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Y();
    }
}
