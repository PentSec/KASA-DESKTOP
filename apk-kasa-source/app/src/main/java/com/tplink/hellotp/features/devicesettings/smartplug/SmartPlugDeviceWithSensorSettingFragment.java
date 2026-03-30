package com.tplink.hellotp.features.devicesettings.smartplug;

import android.os.Bundle;
import com.tplink.hellotp.features.devicesettings.smartdimmer.SmartDimmerWithSensorSettingFragment;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugDeviceWithSensorSettingFragment extends SmartDimmerWithSensorSettingFragment {
    public static SmartPlugDeviceWithSensorSettingFragment Xf(Bundle bundle) {
        SmartPlugDeviceWithSensorSettingFragment smartPlugDeviceWithSensorSettingFragment = new SmartPlugDeviceWithSensorSettingFragment();
        smartPlugDeviceWithSensorSettingFragment.setArguments(bundle);
        return smartPlugDeviceWithSensorSettingFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.SmartDimmerWithSensorSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return j.fragment_layout_smart_plug_with_sensor_settings;
    }
}
