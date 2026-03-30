package com.tplink.hellotp.features.onboarding;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class OnboardingLoadingUIResourceResolver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, String> f18620b = new HashMap<String, String>() { // from class: com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver.1
        {
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.getValue(), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.getValue(), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.getValue(), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125.getValue(), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG.getValue(), "svg/onboarding/background/smart_plug_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB.getValue(), "svg/onboarding/background/kl_100_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES.getValue(), "svg/onboarding/background/kl_100_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.getValue(), "svg/onboarding/background/kl_200_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.getValue(), "svg/onboarding/background/kl_100_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_IP_CAMERA.getValue(), "svg/onboarding/background/kc_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.getValue(), "svg/onboarding/background/kc_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.getValue(), "svg/onboarding/background/kc420ws_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.getValue(), "svg/onboarding/background/hs107_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_POWER_STRIP.getValue(), "svg/onboarding/background/hs_300_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.getValue(), "svg/onboarding/background/kp_200_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SPOT_CAMERA.getValue(), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.getValue(), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB.getValue(), "svg/onboarding/background/kh300_background.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_LITE.getValue(), "svg/onboarding/background/kh300_background.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.getValue(), "svg/onboarding/background/kc300_background.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.getValue(), "svg/onboarding/background/kc300_background.svg");
            put(AddDeviceViewType.DEVICE_LIGHT_STRIP.getValue(), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES.getValue(), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES.getValue(), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_DOORBELL.getValue(), "svg/onboarding/background/kd_110_doorbell_background_artwork.svg");
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f18621c = new HashMap<String, String>() { // from class: com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver.2
        {
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.getValue(), "svg/onboarding/devicegraphics/kp_401_405.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.getValue(), "svg/onboarding/devicegraphics/ep_40a.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.getValue(), "svg/onboarding/devicegraphics/ep_40a.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125.getValue(), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH.getValue(), "svg/onboarding/devicegraphics/hs_200.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.getValue(), "svg/onboarding/devicegraphics/hs_200.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.getValue(), "svg/onboarding/devicegraphics/ks_200m.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG.getValue(), "svg/onboarding/devicegraphics/hs_100.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.getValue(), "svg/onboarding/devicegraphics/hs_220.svg");
            put(AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.getValue(), "svg/onboarding/devicegraphics/ks_200.svg");
            put(AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.getValue(), "svg/onboarding/devicegraphics/ks_220.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB.getValue(), "svg/onboarding/devicegraphics/kl_100.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES.getValue(), "svg/onboarding/devicegraphics/kl_100.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.getValue(), "svg/onboarding/devicegraphics/kl_200.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.getValue(), "svg/onboarding/devicegraphics/kl_100.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.getValue(), "svg/onboarding/devicegraphics/hs_220.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.getValue(), "svg/onboarding/devicegraphics/ks_220m.svg");
            put(AddDeviceViewType.DEVICE_IP_CAMERA.getValue(), "svg/onboarding/devicegraphics/kc_120.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.getValue(), "svg/onboarding/devicegraphics/kc_200.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.getValue(), "svg/onboarding/devicegraphics/kc_420ws.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.getValue(), "svg/onboarding/devicegraphics/hs_107.svg");
            put(AddDeviceViewType.DEVICE_SMART_POWER_STRIP.getValue(), "svg/onboarding/devicegraphics/hs_300.svg");
            put(AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.getValue(), "svg/onboarding/devicegraphics/kp_200.svg");
            put(AddDeviceViewType.DEVICE_SPOT_CAMERA.getValue(), "svg/onboarding/devicegraphics/kc_100.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB.getValue(), "svg/onboarding/devicegraphics/kh300_device_artwork.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_LITE.getValue(), "svg/onboarding/devicegraphics/kh_310.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.getValue(), "svg/onboarding/devicegraphics/kc300_device_artwork.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.getValue(), "svg/onboarding/devicegraphics/kc310_device_artwork.svg");
            put(AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.getValue(), "svg/onboarding/devicegraphics/kc_110.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_DOORBELL.getValue(), "svg/onboarding/devicegraphics/kd_110.svg");
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, String> f18622d = new HashMap<String, String>() { // from class: com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver.3
        {
            put(DeviceRegistry.SmartPlug.HS300, "svg/onboarding/devicegraphics/hs_300.svg");
            put(DeviceRegistry.SmartPlug.KP303, "svg/onboarding/devicegraphics/kp_303.svg");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KasaUserFormFactors f18623a;

    public OnboardingLoadingUIResourceResolver(KasaUserFormFactors kasaUserFormFactors) {
        this.f18623a = kasaUserFormFactors;
    }

    @NonNull
    public String a() {
        return "lottie/device/onboarding_loading.json";
    }

    @Nullable
    public String b(AddDeviceViewType addDeviceViewType) {
        String str = f18620b.get(addDeviceViewType.getValue());
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f18623a.getFileNameFromAssets(str);
    }

    @Nullable
    public String c(AddDeviceViewType addDeviceViewType) {
        if (AddDeviceViewType.DEVICE_SMART_DIMMER_KS230 == addDeviceViewType) {
            return lj.a.c() ? "svg/onboarding/devicegraphics/hs_220.svg" : "svg/onboarding/devicegraphics/ks_230_2.0.svg";
        }
        String str = f18621c.get(addDeviceViewType.getValue());
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f18623a.getFileNameFromAssets(str);
    }

    @Nullable
    public String d(AddDeviceViewType addDeviceViewType, DeviceContext deviceContext) {
        if (deviceContext == null) {
            return c(addDeviceViewType);
        }
        String model = deviceContext.getModel();
        if (DeviceRegistry.SmartPlug.KS230.equals(model)) {
            return !td0.b.f0(deviceContext) ? "svg/onboarding/devicegraphics/ks_230_2.0.svg" : "svg/onboarding/devicegraphics/hs_220.svg";
        }
        String str = !TextUtils.isEmpty(model) ? f18622d.get(model) : null;
        return TextUtils.isEmpty(str) ? c(addDeviceViewType) : this.f18623a.getFileNameFromAssets(str);
    }
}
