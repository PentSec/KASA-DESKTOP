package com.tplink.iot.view.quicksetup.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class RemodelOnboardingLoadingUIResourceResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f55529a = new HashMap<String, String>() { // from class: com.tplink.iot.view.quicksetup.base.RemodelOnboardingLoadingUIResourceResolver.1
        {
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), "svg/onboarding/background/kp_125m_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_KS205.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_KS225.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_KS240.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_HS200.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_HS220.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M.getValue(), "svg/onboarding/background/ep40m_background_artwork.svg");
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, String> f55530b = new HashMap<String, String>() { // from class: com.tplink.iot.view.quicksetup.base.RemodelOnboardingLoadingUIResourceResolver.2
        {
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), "svg/onboarding/devicegraphics/kp_125m.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_KS205.getValue(), "svg/onboarding/devicegraphics/ks_200.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_KS225.getValue(), "svg/onboarding/devicegraphics/ks_220.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_KS240.getValue(), "svg/onboarding/devicegraphics/ks_240.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_HS200.getValue(), "svg/onboarding/devicegraphics/ks_200.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_HS220.getValue(), "svg/onboarding/devicegraphics/ks_220.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M.getValue(), "svg/onboarding/devicegraphics/ep_40m.svg");
        }
    };

    @NonNull
    public static String a() {
        return "lottie/device/onboarding_loading.json";
    }

    @Nullable
    public static String b(AddDeviceViewType addDeviceViewType) {
        String str = f55529a.get(addDeviceViewType.getValue());
        return TextUtils.isEmpty(str) ? "svg/onboarding/background/kp_125m_background_artwork.svg" : str;
    }

    @Nullable
    public static String c(AddDeviceViewType addDeviceViewType) {
        String str = f55530b.get(addDeviceViewType.getValue());
        return TextUtils.isEmpty(str) ? "svg/onboarding/devicegraphics/kp_125m.svg" : str;
    }
}
