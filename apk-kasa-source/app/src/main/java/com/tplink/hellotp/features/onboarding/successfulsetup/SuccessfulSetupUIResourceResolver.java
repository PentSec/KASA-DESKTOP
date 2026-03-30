package com.tplink.hellotp.features.onboarding.successfulsetup;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import td0.b;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SuccessfulSetupUIResourceResolver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, String> f19724b = new HashMap<String, String>() { // from class: com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupUIResourceResolver.1
        {
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.getValue(), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.getValue(), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.getValue(), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB.getValue(), "svg/onboarding/background/kh300_background.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_LITE.getValue(), "svg/onboarding/background/kh300_background.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.getValue(), "svg/onboarding/background/kc300_background.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.getValue(), "svg/onboarding/background/kc300_background.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125.getValue(), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG.getValue(), "svg/onboarding/background/smart_plug_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB.getValue(), "svg/onboarding/background/kl_100_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES.getValue(), "svg/onboarding/background/kl_100_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.getValue(), "svg/onboarding/background/kl_200_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.getValue(), "svg/onboarding/background/kl_100_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.getValue(), "svg/onboarding/background/hs220_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_IP_CAMERA.getValue(), "svg/onboarding/background/kc_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.getValue(), "svg/onboarding/background/kc_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.getValue(), "svg/onboarding/background/kc420ws_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.getValue(), "svg/onboarding/background/hs107_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_POWER_STRIP.getValue(), "svg/onboarding/background/hs_300_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.getValue(), "svg/onboarding/background/kp_200_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SPOT_CAMERA.getValue(), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.getValue(), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_CAMERA_DOORBELL.getValue(), "svg/onboarding/background/kd_110_doorbell_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_LIGHT_STRIP.getValue(), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES.getValue(), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES.getValue(), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f19725c = new HashMap<String, String>() { // from class: com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupUIResourceResolver.2
        {
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.getValue(), "svg/onboarding/devicegraphics/kp_401_405.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.getValue(), "svg/onboarding/devicegraphics/ep_40a.svg");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.getValue(), "svg/onboarding/devicegraphics/ep_40a.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125.getValue(), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH.getValue(), "svg/onboarding/devicegraphics/hs_200.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.getValue(), "svg/onboarding/devicegraphics/ks_200m.svg");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.getValue(), "svg/onboarding/devicegraphics/hs_200.svg");
            put(AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.getValue(), "svg/onboarding/devicegraphics/ks_200.svg");
            put(AddDeviceViewType.DEVICE_SMART_PLUG.getValue(), "svg/onboarding/devicegraphics/hs_100.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB.getValue(), "svg/onboarding/devicegraphics/kl_100.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES.getValue(), "svg/onboarding/devicegraphics/kl_100.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.getValue(), "svg/onboarding/devicegraphics/kl_200.svg");
            put(AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.getValue(), "svg/onboarding/devicegraphics/kl_100.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.getValue(), "svg/onboarding/devicegraphics/hs_220.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.getValue(), "svg/onboarding/devicegraphics/ks_220m.svg");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.getValue(), "svg/onboarding/devicegraphics/hs_220.svg");
            put(AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.getValue(), "svg/onboarding/devicegraphics/ks_220.svg");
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
            put(AddDeviceViewType.DEVICE_CAMERA_DOORBELL.getValue(), "svg/onboarding/devicegraphics/kd_110.svg");
            put(AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.getValue(), "svg/onboarding/devicegraphics/kc_110.svg");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KasaUserFormFactors f19726a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19727a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f19727a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_CAMERA_HUB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19727a[AddDeviceViewType.DEVICE_CAMERA_HUB_LITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19727a[AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SuccessfulSetupUIResourceResolver(KasaUserFormFactors kasaUserFormFactors) {
        this.f19726a = kasaUserFormFactors;
    }

    @Nullable
    public static List<DeviceContext> a(Context context) {
        i.u();
        return t7.a.e(DeviceRegistry.IOT_HUB);
    }

    @Nullable
    public static String b() {
        return "lottie/successfulsetup/onboarding_congrats.json";
    }

    @Nullable
    public static String f(AddDeviceViewType addDeviceViewType, Context context) {
        List<DeviceContext> listA;
        int i11 = a.f19727a[addDeviceViewType.ordinal()];
        if ((i11 == 1 || i11 == 2) && (listA = a(context)) != null && listA.size() == 1) {
            return context.getString(p.kh300_connect_pair_cam_later_button);
        }
        return null;
    }

    @NonNull
    public static String g(AddDeviceViewType addDeviceViewType, Resources resources) {
        int i11 = a.f19727a[addDeviceViewType.ordinal()];
        return (i11 == 1 || i11 == 2) ? resources.getString(p.button_next) : resources.getString(p.button_sounds_good);
    }

    @NonNull
    public static String h(AddDeviceViewType addDeviceViewType, Context context) {
        int i11 = a.f19727a[addDeviceViewType.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return context.getString(p.kh300_connect_msg);
        }
        if (i11 == 3) {
            return context.getString(p.almost_done_config_message_plural, context.getString(p.smart_switches));
        }
        return context.getString(p.almost_done_config_message_2, addDeviceViewType.getDisplayString(context));
    }

    @NonNull
    public static String i(AddDeviceViewType addDeviceViewType, Resources resources) {
        int i11 = a.f19727a[addDeviceViewType.ordinal()];
        return (i11 == 1 || i11 == 2) ? resources.getString(p.kh300_connect_title) : resources.getString(p.text_congratulations);
    }

    @Nullable
    public String c(AddDeviceViewType addDeviceViewType) {
        String str = f19724b.get(addDeviceViewType.getValue());
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f19726a.getFileNameFromAssets(str);
    }

    @Nullable
    public String d(AddDeviceViewType addDeviceViewType) {
        String str = f19725c.get(addDeviceViewType.getValue());
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f19726a.getFileNameFromAssets(str);
    }

    public String e(AddDeviceViewType addDeviceViewType, DeviceContext deviceContext) {
        if (deviceContext != null) {
            String model = deviceContext.getModel();
            if (!TextUtils.isEmpty(model)) {
                model.hashCode();
                switch (model) {
                    case "HS300":
                        return this.f19726a.getFileNameFromAssets("svg/onboarding/devicegraphics/hs_300.svg");
                    case "KP303":
                        return this.f19726a.getFileNameFromAssets("svg/onboarding/devicegraphics/kp_303.svg");
                    case "KS230":
                        return !b.f0(deviceContext) ? "svg/onboarding/devicegraphics/ks_230_2.0.svg" : "svg/onboarding/devicegraphics/hs_220.svg";
                }
            }
        }
        return d(addDeviceViewType);
    }
}
