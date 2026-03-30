package com.tplink.hellotp.features.devicesettings.camera.deviceinfo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.deviceinfo.hubnetworkinfo.CameraHubNetworkInfoComponentView;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubChildDeviceInfoFragment extends CameraDeviceInfoFragment {
    private CameraHubNetworkInfoComponentView H;

    public static CameraHubChildDeviceInfoFragment Ld(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        CameraHubChildDeviceInfoFragment cameraHubChildDeviceInfoFragment = new CameraHubChildDeviceInfoFragment();
        cameraHubChildDeviceInfoFragment.setArguments(bundle);
        return cameraHubChildDeviceInfoFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.deviceinfo.CameraDeviceInfoFragment, com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment
    public void Ad(DeviceContext deviceContext) {
        super.Ad(deviceContext);
        CameraHubNetworkInfoComponentView cameraHubNetworkInfoComponentView = this.H;
        if (cameraHubNetworkInfoComponentView != null) {
            cameraHubNetworkInfoComponentView.w(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.H = (CameraHubNetworkInfoComponentView) viewOnCreateView.findViewById(i.component_hub_network_info);
        return viewOnCreateView;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.deviceinfo.CameraDeviceInfoFragment, com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        DeviceContext deviceContext = this.f16863f;
        if (deviceContext != null) {
            deviceContext.getParentDeviceContext();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.deviceinfo.CameraDeviceInfoFragment, com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment
    public int ud() {
        return j.fragment_camera_hub_child_device_info_setting;
    }
}
