package com.tplink.hellotp.features.devicesettings.camera.deviceinfo;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.deviceinfo.powerfrequency.PowerFrequencyComponentView;
import com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraDeviceInfoFragment extends DeviceInfoSettingFragment {
    private PowerFrequencyComponentView B;

    public static CameraDeviceInfoFragment Gd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        CameraDeviceInfoFragment cameraDeviceInfoFragment = new CameraDeviceInfoFragment();
        cameraDeviceInfoFragment.setArguments(bundle);
        return cameraDeviceInfoFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment
    public void Ad(DeviceContext deviceContext) {
        super.Ad(deviceContext);
        this.B.y(deviceContext);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        this.B = (PowerFrequencyComponentView) view.findViewById(i.component_view_power_frequency);
        super.onViewCreated(view, bundle);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment
    public int ud() {
        return j.fragment_camera_device_info_setting;
    }
}
