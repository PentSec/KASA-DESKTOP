package com.tplink.hellotp.features.device.detail.camera;

import android.os.Bundle;
import com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraDetailFragment extends AbstractCameraDetailFragment {
    public static CameraDetailFragment Nh(DeviceContext deviceContext, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        bundle.putBoolean("EXTRA_IS_WATCH_LIVE", z11);
        CameraDetailFragment cameraDetailFragment = new CameraDetailFragment();
        cameraDetailFragment.setArguments(bundle);
        return cameraDetailFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    public int Xf() {
        return j.fragment_outdoor_camera_detail;
    }
}
