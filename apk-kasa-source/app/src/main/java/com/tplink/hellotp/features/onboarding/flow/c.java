package com.tplink.hellotp.features.onboarding.flow;

import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.flow.camera.CameraOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.camera.DoorbellOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.camera.SpotCameraOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.dimmer.SmartBLEDimmerOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.dimmer.SmartDimmerOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.hubdevice.CameraHubChildOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.hubdevice.CameraHubOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.smartoutlet.SmartIndoorPowerOutletOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.smartplug.OutdoorBleSmartPlugOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.smartplug.OutdoorSmartPlugOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.smartplug.SmartPlugOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.smartplug.SmartPlugTwoOutletOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.smartplug.SmartPowerStripOnboardingFlow;
import com.tplink.hellotp.features.onboarding.flow.smartswitch.SmartBLESwitchOnboardingFlow;

/* JADX INFO: compiled from: OnboardingFlowFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: compiled from: OnboardingFlowFactory.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18801a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f18801a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_IP_CAMERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_CAMERA_DOORBELL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SPOT_CAMERA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_POWER_STRIP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_CAMERA_HUB.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_CAMERA_HUB_LITE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_PLUG_MINI.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_SWITCH.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_PLUG.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_BULB.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_LIGHT_STRIP.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_LIGHT_STRIP_EXTENSION.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f18801a[AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f18801a[AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f18801a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
        }
    }

    @NonNull
    private static b a(OnboardingCriteria onboardingCriteria) {
        AddDeviceViewType addDeviceViewTypeFromValue = AddDeviceViewType.fromValue(onboardingCriteria.getAddDeviceViewTypeVal());
        if (addDeviceViewTypeFromValue != null) {
            switch (a.f18801a[addDeviceViewTypeFromValue.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return new SmartDimmerOnboardingFlow();
                case 5:
                case 6:
                case 7:
                    return new CameraOnboardingFlow();
                case 8:
                    return new DoorbellOnboardingFlow();
                case 9:
                case 10:
                    return new SpotCameraOnboardingFlow();
                case 11:
                    return new SmartPlugTwoOutletOnboardingFlow();
                case 12:
                    return new SmartPowerStripOnboardingFlow();
                case 13:
                    return new SmartIndoorPowerOutletOnboardingFlow();
                case 14:
                    return new OutdoorSmartPlugOnboardingFlow();
                case 15:
                case 16:
                    return new CameraHubOnboardingFlow();
                case 17:
                case 18:
                    return new CameraHubChildOnboardingFlow();
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                    return new SmartPlugOnboardingFlow(onboardingCriteria);
                case 29:
                case 30:
                case 31:
                    return new ej.b();
                case 32:
                    return new ej.a();
                case 33:
                    return new SmartBLESwitchOnboardingFlow();
                case 34:
                    return new SmartBLEDimmerOnboardingFlow();
                case 35:
                    return new OutdoorBleSmartPlugOnboardingFlow();
            }
        }
        return new DefaultOnboardingFlow();
    }

    @NonNull
    public static b b(OnboardingCriteria onboardingCriteria) {
        return a(onboardingCriteria);
    }
}
