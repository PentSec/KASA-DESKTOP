package vb;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.detail.camera.CameraDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.doorbell.DoorBellCameraDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.hubchild.CameraHubChildDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.outdoor.whitelight.WhiteLightCameraDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.pantilt.PanTiltCameraDetailFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: CameraDetailFragmentFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class q {
    @Nullable
    private static Fragment a(DeviceContext deviceContext, Bundle bundle) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (td0.b.m(deviceContext, "traits.devices.PatrolMode")) {
            return PanTiltCameraDetailFragment.INSTANCE.a(deviceContext, bundle.getBoolean("EXTRA_IS_WATCH_LIVE"));
        }
        if (!DeviceType.IP_CAMERA.equals(deviceTypeFrom)) {
            return null;
        }
        String model = deviceContext.getModel();
        model.hashCode();
        switch (model) {
            case "KC420WS":
                return WhiteLightCameraDetailFragment.hi(deviceContext, bundle.getBoolean("EXTRA_IS_WATCH_LIVE"));
            case "KC200":
                return OutdoorCameraDetailFragment.Xh(deviceContext, bundle.getBoolean("EXTRA_IS_WATCH_LIVE"));
            case "KC300":
            case "KC310":
                return CameraHubChildDetailFragment.hi(deviceContext, bundle.getBoolean("EXTRA_IS_WATCH_LIVE"));
            case "KD110":
                return DoorBellCameraDetailFragment.Sh(deviceContext, bundle.getBoolean("EXTRA_IS_WATCH_LIVE"));
            default:
                return CameraDetailFragment.Nh(deviceContext, bundle.getBoolean("EXTRA_IS_WATCH_LIVE"));
        }
    }

    @Nullable
    public static Fragment b(DeviceContext deviceContext, @Nullable Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        Fragment fragmentA = a(deviceContext, bundle);
        if (fragmentA != null) {
            fragmentA.setArguments(bundle);
        }
        return fragmentA;
    }
}
