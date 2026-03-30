package com.tplink.hellotp.features.device.setdevicename;

import android.os.Bundle;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes3.dex */
public class SetDeviceNameFragment extends AbstractSetDeviceNameFragment {
    public static final String A = "SetDeviceNameFragment";

    public static SetDeviceNameFragment Le(DeviceContext deviceContext, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_KEY_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        bundle.putBoolean("EXTRA_KEY_IS_ONBOARDING", z11);
        SetDeviceNameFragment setDeviceNameFragment = new SetDeviceNameFragment();
        setDeviceNameFragment.setArguments(bundle);
        return setDeviceNameFragment;
    }
}
