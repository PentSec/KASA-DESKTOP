package com.tplink.hellotp.features.device.detail.camera.hubchild;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment;
import com.tplink.hellotp.features.device.devicelist.item.camera.CameraBatteryStatusView;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubChildDetailFragment extends OutdoorCameraDetailFragment {
    private CameraBatteryStatusView O4;

    public static CameraHubChildDetailFragment hi(DeviceContext deviceContext, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        bundle.putBoolean("EXTRA_IS_WATCH_LIVE", z11);
        CameraHubChildDetailFragment cameraHubChildDetailFragment = new CameraHubChildDetailFragment();
        cameraHubChildDetailFragment.setArguments(bundle);
        return cameraHubChildDetailFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    public int Xf() {
        return j.fragment_camera_hub_child_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        CameraBatteryStatusView cameraBatteryStatusView = this.O4;
        if (cameraBatteryStatusView != null) {
            cameraBatteryStatusView.f(this.A);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.O4 = (CameraBatteryStatusView) view.findViewById(i.view_camera_battery);
    }
}
