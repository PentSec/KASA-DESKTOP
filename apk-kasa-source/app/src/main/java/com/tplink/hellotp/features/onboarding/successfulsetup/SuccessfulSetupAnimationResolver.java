package com.tplink.hellotp.features.onboarding.successfulsetup;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class SuccessfulSetupAnimationResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f19713a = new HashMap<String, String>() { // from class: com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupAnimationResolver.1
        {
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.getValue(), "lottie/successfulsetup/congrats_dimmer.json");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.getValue(), "lottie/successfulsetup/congrats_dimmer.json");
            put(AddDeviceViewType.DEVICE_IP_CAMERA.getValue(), "lottie/successfulsetup/congrats_camera.json");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.getValue(), "lottie/successfulsetup/congrats_outdoor_cam.json");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.getValue(), "lottie/successfulsetup/congrats_outdoor_cam.json");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.getValue(), "lottie/successfulsetup/congrats_two_outlet_smartplug.json");
            put(AddDeviceViewType.DEVICE_SMART_POWER_STRIP.getValue(), "lottie/successfulsetup/congrats_smart_power_strip.json");
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, String> f19714b = new HashMap<String, String>() { // from class: com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupAnimationResolver.2
        {
            put(AddDeviceViewType.DEVICE_IP_CAMERA.getValue(), "lottie/successfulsetup/almost_done_camera.json");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.getValue(), "lottie/successfulsetup/almost_done_outdoor_cam.json");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.getValue(), "lottie/successfulsetup/almost_done_outdoor_cam_kc420ws.json");
        }
    };

    @NonNull
    public static String a(AddDeviceViewType addDeviceViewType) {
        String str = f19714b.get(addDeviceViewType.getValue());
        return TextUtils.isEmpty(str) ? "lottie/successfulsetup/almost_done_camera.json" : str;
    }
}
