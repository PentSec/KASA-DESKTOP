package rb;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.detail.dimmer.SmartDimmerDetailFragment;
import com.tplink.hellotp.features.device.detail.hubdevice.camera.CameraHubDetailFragment;
import com.tplink.hellotp.features.device.detail.hubdevice.hublite.CameraHubLiteDetailFragment;
import com.tplink.hellotp.features.device.detail.light.SmartBulbDetailFragment;
import com.tplink.hellotp.features.device.detail.light.zdevice.IOTRouterSmartBulbDetailFragment;
import com.tplink.hellotp.features.device.detail.smartplug.ClassASmartPlugDetailFragment;
import com.tplink.hellotp.features.device.detail.smartplug.SmartPlugDetailFragment;
import com.tplink.hellotp.features.device.detail.smartplug.smartmode.SmartPlugSmartModeDetailFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: DeviceDetailFragmentFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {
    @Nullable
    private static Fragment a(DeviceContext deviceContext, Bundle bundle) {
        String deviceType = deviceContext.getDeviceType();
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (td0.b.E(deviceContext)) {
            return SmartDimmerDetailFragment.INSTANCE.a(deviceContext);
        }
        if ("IOT.SMARTPLUGSWITCH".equalsIgnoreCase(deviceType)) {
            return td0.b.y(deviceContext) ? ClassASmartPlugDetailFragment.ve(bundle) : DeviceRegistry.SmartPlug.KS200M.equals(deviceContext.getModel()) ? SmartPlugSmartModeDetailFragment.De(bundle) : SmartPlugDetailFragment.ve(bundle);
        }
        if (DeviceType.IOT_ROUTER_SMART_BULB.equals(deviceTypeFrom)) {
            return IOTRouterSmartBulbDetailFragment.Le(deviceContext);
        }
        if (DeviceType.SMART_BULB.equals(deviceTypeFrom)) {
            return SmartBulbDetailFragment.INSTANCE.a(deviceContext);
        }
        if (DeviceType.HUB.equals(deviceTypeFrom)) {
            return b(deviceContext) ? CameraHubDetailFragment.jf(deviceContext) : CameraHubLiteDetailFragment.INSTANCE.a(deviceContext);
        }
        return null;
    }

    private static boolean b(DeviceContext deviceContext) {
        return td0.b.m(deviceContext, "traits.devices.Siren");
    }

    @Nullable
    public static Fragment c(DeviceContext deviceContext) {
        return d(deviceContext, null);
    }

    @Nullable
    public static Fragment d(DeviceContext deviceContext, Bundle bundle) {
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
