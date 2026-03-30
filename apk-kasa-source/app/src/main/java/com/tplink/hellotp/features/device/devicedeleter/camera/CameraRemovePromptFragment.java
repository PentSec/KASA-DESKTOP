package com.tplink.hellotp.features.device.devicedeleter.camera;

import android.os.Bundle;
import com.tplink.hellotp.features.device.devicedeleter.AbstractRemoveDevicePromptFragment;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraRemovePromptFragment extends AbstractRemoveDevicePromptFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f14887r = "CameraRemovePromptFragment";

    public static CameraRemovePromptFragment Ad(DeviceContext deviceContext) {
        CameraRemovePromptFragment cameraRemovePromptFragment = new CameraRemovePromptFragment();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        cameraRemovePromptFragment.setArguments(bundle);
        return cameraRemovePromptFragment;
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.AbstractRemoveDevicePromptFragment
    protected int ud() {
        return j.fragment_camera_remove_prompt;
    }
}
