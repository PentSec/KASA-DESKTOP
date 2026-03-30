package com.tplink.hellotp.features.device.devicelist.item.camera;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraPowerMode;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubChildListItemView extends CameraListItemView {
    private DeviceContext M;
    private CameraBatteryStatusView P;
    private View Q;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    public CameraHubChildListItemView(Context context) {
        super(context);
    }

    private boolean i0(Context context) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.M, CameraDeviceState.class);
        if (cameraDeviceState == null || cameraDeviceState.getBatteryLevel().intValue() != 0 || cameraDeviceState.getPowerMode() != CameraPowerMode.BATTERY) {
            return false;
        }
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(context);
        builderTc.setTitle(p.kc_battery_level_low_title);
        builderTc.setMessage(p.kc_battery_level_low_message);
        builderTc.setPositiveButton(p.button_ok, new a());
        builderTc.show();
        return true;
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.camera.CameraListItemView, com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        if (i0(activity)) {
            return;
        }
        super.A(activity, i11);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.camera.CameraListItemView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.device_switch) {
            if (!i0(view.getContext())) {
                super.onClick(view);
            } else {
                this.B.setPowerState(!r3.a());
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.camera.CameraListItemView, com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.P = (CameraBatteryStatusView) findViewById(i.view_camera_battery);
        this.Q = findViewById(i.v_divider);
        this.B.setOnClickListener(this);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected boolean p(xa.a aVar) {
        DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
        DeviceContext parentDeviceContext = deviceContextC.getParentDeviceContext();
        if (parentDeviceContext != null) {
            DeviceContext deviceContextZ = x7.i.u().c().z(parentDeviceContext.getDeviceId());
            if (deviceContextZ != null && !new com.tplink.hellotp.features.device.d(deviceContextZ).a()) {
                qb0.a.k("ONLINE_LOG_TAG", "hub camera offline for parent is offline deviceModel = " + deviceContextC.getDeviceModel());
                return false;
            }
        }
        return super.p(this.f14986e);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.camera.CameraListItemView, com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setOnlineStateView(xa.a aVar) {
        super.setOnlineStateView(aVar);
        if (this.P != null) {
            DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
            this.M = deviceContextC;
            this.P.f(deviceContextC);
        }
        if (p(aVar)) {
            this.P.setVisibility(0);
            this.Q.setVisibility(0);
        } else {
            this.P.setVisibility(8);
            this.Q.setVisibility(8);
        }
    }

    public CameraHubChildListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraHubChildListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
