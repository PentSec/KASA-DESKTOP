package com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate;

import android.text.TextUtils;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PostSetupFirmwareUpdateHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, Integer> f19256b = new HashMap<com.tplink.hellotp.features.device.a, Integer>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.1
        {
            com.tplink.hellotp.features.device.a aVar = new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", null);
            int i11 = p.smart_plug;
            put(aVar, Integer.valueOf(i11));
            com.tplink.hellotp.features.device.a aVar2 = new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS103);
            int i12 = p.smart_plug_mini;
            put(aVar2, Integer.valueOf(i12));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS105), Integer.valueOf(i12));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP100), Integer.valueOf(i12));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS107), Integer.valueOf(i11));
            com.tplink.hellotp.features.device.a aVar3 = new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS200);
            int i13 = p.smart_switch;
            put(aVar3, Integer.valueOf(i13));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200M), Integer.valueOf(i13));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS210), Integer.valueOf(p.three_way_switch));
            com.tplink.hellotp.features.device.a aVar4 = new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS220);
            int i14 = p.smart_dimmer;
            put(aVar4, Integer.valueOf(i14));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220M), Integer.valueOf(i14));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES20M), Integer.valueOf(i14));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS230), Integer.valueOf(i14));
            com.tplink.hellotp.features.device.a aVar5 = new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS300);
            int i15 = p.smart_power_strip;
            put(aVar5, Integer.valueOf(i15));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP115), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP10), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP125), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP25), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP200), Integer.valueOf(p.smart_outlet));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP303), Integer.valueOf(i15));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP400), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP40), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP401), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP40A), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP405), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES10), Integer.valueOf(i13));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200), Integer.valueOf(i13));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220), Integer.valueOf(i14));
            com.tplink.hellotp.features.device.a aVar6 = new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", null);
            int i16 = p.smart_bulb;
            put(aVar6, Integer.valueOf(i16));
            com.tplink.hellotp.features.device.a aVar7 = new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL430);
            int i17 = p.light_strip;
            put(aVar7, Integer.valueOf(i17));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL400L5), Integer.valueOf(i17));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL400L10), Integer.valueOf(i17));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL420L5), Integer.valueOf(i17));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.LB200), Integer.valueOf(i16));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.LB230), Integer.valueOf(i16));
            put(new com.tplink.hellotp.features.device.a("IOT.RANGEEXTENDER.SMARTPLUG", null), Integer.valueOf(p.wifi_extender));
            put(new com.tplink.hellotp.features.device.a("IOT.ROUTER", null), Integer.valueOf(p.smart_router));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, null), Integer.valueOf(p.ip_camera));
            com.tplink.hellotp.features.device.a aVar8 = new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC100);
            int i18 = p.kasa_camera_smart_spot;
            put(aVar8, Integer.valueOf(i18));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC105), Integer.valueOf(i18));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC60), Integer.valueOf(i18));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC400), Integer.valueOf(i18));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC401), Integer.valueOf(i18));
            com.tplink.hellotp.features.device.a aVar9 = new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC110);
            int i19 = p.kasa_spot_pan_tilt_camera_short_name;
            put(aVar9, Integer.valueOf(i19));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC115), Integer.valueOf(i19));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KD110), Integer.valueOf(p.kasa_smart_doorbell));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC70), Integer.valueOf(i19));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC71), Integer.valueOf(i19));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC410S), Integer.valueOf(i19));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC411S), Integer.valueOf(i19));
            com.tplink.hellotp.features.device.a aVar10 = new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC200);
            int i21 = p.kasa_camera_outdoor;
            put(aVar10, Integer.valueOf(i21));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS), Integer.valueOf(i21));
            com.tplink.hellotp.features.device.a aVar11 = new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, null);
            int i22 = p.kasa_hub;
            put(aVar11, Integer.valueOf(i22));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, DeviceRegistry.Hub.KH310), Integer.valueOf(i22));
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, Integer> f19257c = new HashMap<com.tplink.hellotp.features.device.a, Integer>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.2
        {
            put(new com.tplink.hellotp.features.device.a("IOT.RANGEEXTENDER.SMARTPLUG", null), Integer.valueOf(h.graphic_firmware_ready_smart_extender));
            put(new com.tplink.hellotp.features.device.a("IOT.ROUTER", null), Integer.valueOf(h.graphic_firmware_ready_router));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, Integer> f19258d = new HashMap<com.tplink.hellotp.features.device.a, Integer>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.3
        {
            put(new com.tplink.hellotp.features.device.a("IOT.RANGEEXTENDER.SMARTPLUG", null), Integer.valueOf(h.graphic_firmware_updating_smart_extender));
            put(new com.tplink.hellotp.features.device.a("IOT.ROUTER", null), Integer.valueOf(h.graphic_firmware_updating_router));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, Integer> f19259e = new HashMap<com.tplink.hellotp.features.device.a, Integer>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.4
        {
            put(new com.tplink.hellotp.features.device.a("IOT.RANGEEXTENDER.SMARTPLUG", null), Integer.valueOf(h.graphic_firmware_failed_smart_extender));
            put(new com.tplink.hellotp.features.device.a("IOT.ROUTER", null), Integer.valueOf(h.graphic_firmware_failed_router));
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, Integer> f19260f = new HashMap<com.tplink.hellotp.features.device.a, Integer>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.5
        {
            put(new com.tplink.hellotp.features.device.a("IOT.RANGEEXTENDER.SMARTPLUG", null), Integer.valueOf(h.graphic_firmware_succeed_smart_extender));
            put(new com.tplink.hellotp.features.device.a("IOT.ROUTER", null), Integer.valueOf(h.graphic_firmware_succeed_router));
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<com.tplink.hellotp.features.device.a> f19261g = new HashSet<com.tplink.hellotp.features.device.a>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.6
        {
            add(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", null));
            add(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", null));
            add(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, null));
            add(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, null));
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set<String> f19262h = new HashSet<String>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.7
        {
            add(DeviceRegistry.SmartPlug.HS103);
            add(DeviceRegistry.SmartPlug.HS105);
            add(DeviceRegistry.SmartPlug.KP100);
            add(DeviceRegistry.SmartPlug.HS107);
            add(DeviceRegistry.SmartPlug.HS200);
            add(DeviceRegistry.SmartPlug.KS200M);
            add(DeviceRegistry.SmartPlug.HS210);
            add(DeviceRegistry.SmartPlug.HS220);
            add(DeviceRegistry.SmartPlug.KS230);
            add(DeviceRegistry.SmartPlug.KS220M);
            add(DeviceRegistry.SmartPlug.ES20M);
            add(DeviceRegistry.SmartPlug.HS300);
            add(DeviceRegistry.SmartPlug.KP115);
            add(DeviceRegistry.SmartPlug.EP10);
            add(DeviceRegistry.SmartPlug.KP125);
            add(DeviceRegistry.SmartPlug.EP25);
            add(DeviceRegistry.SmartPlug.KP200);
            add(DeviceRegistry.SmartPlug.KP303);
            add(DeviceRegistry.SmartPlug.KP400);
            add(DeviceRegistry.SmartPlug.EP40A);
            add(DeviceRegistry.SmartPlug.EP40);
            add(DeviceRegistry.SmartPlug.KP401);
            add(DeviceRegistry.SmartPlug.KP405);
            add(DeviceRegistry.SmartPlug.ES10);
            add(DeviceRegistry.SmartPlug.KS200);
            add(DeviceRegistry.SmartPlug.KS220);
            add(DeviceRegistry.Light.LB200);
            add(DeviceRegistry.Light.LB230);
            add(DeviceRegistry.Light.KL430);
            add(DeviceRegistry.Light.KL400L5);
            add(DeviceRegistry.Light.KL400L10);
            add(DeviceRegistry.Light.KL420L5);
            add(DeviceRegistry.IPCamera.KC100);
            add(DeviceRegistry.IPCamera.KC105);
            add(DeviceRegistry.IPCamera.EC60);
            add(DeviceRegistry.IPCamera.KC400);
            add(DeviceRegistry.IPCamera.KC401);
            add(DeviceRegistry.IPCamera.KC110);
            add(DeviceRegistry.IPCamera.KC115);
            add(DeviceRegistry.IPCamera.KD110);
            add(DeviceRegistry.IPCamera.EC70);
            add(DeviceRegistry.IPCamera.EC71);
            add(DeviceRegistry.IPCamera.KC410S);
            add(DeviceRegistry.IPCamera.KC411S);
            add(DeviceRegistry.IPCamera.KC200);
            add(DeviceRegistry.IPCamera.KC420WS);
            add(DeviceRegistry.Hub.KH310);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Set<com.tplink.hellotp.features.device.a> f19263i = new HashSet<com.tplink.hellotp.features.device.a>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.8
        {
            add(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", null));
            add(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", null));
            add(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, null));
            add(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, null));
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, String> f19264j = new HashMap<com.tplink.hellotp.features.device.a, String>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.9
        {
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", null), "svg/onboarding/devicegraphics/hs_100.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS103), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS105), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP100), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS107), "svg/onboarding/devicegraphics/hs_107.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS200), "svg/onboarding/devicegraphics/hs_200.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200M), "svg/onboarding/devicegraphics/ks_200m.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS210), "svg/onboarding/devicegraphics/hs_200.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS230), "svg/onboarding/devicegraphics/hs_220.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS220), "svg/onboarding/devicegraphics/hs_220.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220M), "svg/onboarding/devicegraphics/ks_220m.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES20M), "svg/onboarding/devicegraphics/ks_220m.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS300), "svg/onboarding/devicegraphics/hs_300.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP115), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP10), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP125), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP25), "svg/onboarding/devicegraphics/smart_plug_mini.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP200), "svg/onboarding/devicegraphics/kp_200.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP303), "svg/onboarding/devicegraphics/kp_303.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP400), "svg/onboarding/devicegraphics/ep_40a.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP40A), "svg/onboarding/devicegraphics/ep_40a.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP40), "svg/onboarding/devicegraphics/ep_40a.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP401), "svg/onboarding/devicegraphics/kp_401_405.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP405), "svg/onboarding/devicegraphics/kp_401_405.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES10), "svg/onboarding/devicegraphics/hs_200.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200), "svg/onboarding/devicegraphics/ks_200.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220), "svg/onboarding/devicegraphics/ks_220.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", null), "svg/onboarding/devicegraphics/kl_100.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL430), null);
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL400L5), null);
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL400L10), null);
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL420L5), null);
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.LB200), "svg/onboarding/devicegraphics/kl_200.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.LB230), "svg/onboarding/devicegraphics/kl_200.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, null), "svg/onboarding/devicegraphics/kc_120.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC100), "svg/onboarding/devicegraphics/kc_100.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC105), "svg/onboarding/devicegraphics/kc_100.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC60), "svg/onboarding/devicegraphics/kc_100.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC400), "svg/onboarding/devicegraphics/kc_100.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC401), "svg/onboarding/devicegraphics/kc_100.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC110), "svg/onboarding/devicegraphics/kc_110.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC115), "svg/onboarding/devicegraphics/kc_110.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KD110), "svg/onboarding/devicegraphics/kd_110.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC70), "svg/onboarding/devicegraphics/kc_110.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC71), "svg/onboarding/devicegraphics/kc_110.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC410S), "svg/onboarding/devicegraphics/kc_110.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC411S), "svg/onboarding/devicegraphics/kc_110.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC200), "svg/onboarding/devicegraphics/kc_200.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS), "svg/onboarding/devicegraphics/kc_420ws.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, null), "svg/onboarding/devicegraphics/kh300_device_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, DeviceRegistry.Hub.KH310), "svg/onboarding/devicegraphics/kh_310.svg");
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, String> f19265k = new HashMap<com.tplink.hellotp.features.device.a, String>() { // from class: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper.10
        {
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", null), "svg/onboarding/background/smart_plug_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS103), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS105), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP100), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS107), "svg/onboarding/background/hs107_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS200), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200M), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS210), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS220), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS230), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220M), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES20M), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS300), "svg/onboarding/background/hs_300_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP115), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP10), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP125), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP25), "svg/onboarding/background/smart_plug_mini_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP200), "svg/onboarding/background/kp_200_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP303), "svg/onboarding/background/hs_300_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP400), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP40A), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP40), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP401), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP405), "svg/onboarding/background/kp_400_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES10), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220), "svg/onboarding/background/hs220_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", null), "svg/onboarding/background/kl_100_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL430), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL400L5), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL400L10), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL420L5), "svg/onboarding/background/kl_430_light_strip_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.LB200), "svg/onboarding/background/kl_200_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.LB230), "svg/onboarding/background/kl_200_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, null), "svg/onboarding/background/kc_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC100), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC105), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC60), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC400), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC401), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC110), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC115), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KD110), "svg/onboarding/background/kd_110_doorbell_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC70), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC71), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC410S), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC411S), "svg/onboarding/background/kc_100_spot_camera_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC200), "svg/onboarding/background/kc_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS), "svg/onboarding/background/kc420ws_background_artwork.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, null), "svg/onboarding/background/kh300_background.svg");
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, DeviceRegistry.Hub.KH310), "svg/onboarding/background/kh300_background.svg");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KasaUserFormFactors f19266a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19267a;

        static {
            int[] iArr = new int[UpdateStatus.values().length];
            f19267a = iArr;
            try {
                iArr[UpdateStatus.UPDATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19267a[UpdateStatus.SUCCEED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19267a[UpdateStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19267a[UpdateStatus.NOT_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19267a[UpdateStatus.CHECK_NEW_FIRMWARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public PostSetupFirmwareUpdateHelper(KasaUserFormFactors kasaUserFormFactors) {
        this.f19266a = kasaUserFormFactors;
    }

    static boolean a(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return f19263i.contains(e(deviceContext));
    }

    public static boolean b(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return f19261g.contains(e(deviceContext));
    }

    private static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strL = l(str);
        if (f19262h.contains(strL)) {
            return strL;
        }
        return null;
    }

    private static com.tplink.hellotp.features.device.a d(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", null);
        }
        return new com.tplink.hellotp.features.device.a(deviceContext.getDeviceType(), !TextUtils.isEmpty(deviceContext.getModel()) ? c(deviceContext.getModel()) : c(deviceContext.getDeviceModel()));
    }

    private static com.tplink.hellotp.features.device.a e(DeviceContext deviceContext) {
        return new com.tplink.hellotp.features.device.a(deviceContext.getDeviceType(), null);
    }

    public static String f() {
        return "lottie/postfirmwareupdate/update_succeed.json";
    }

    public static String i(UpdateStatus updateStatus) {
        int i11 = a.f19267a[updateStatus.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? (i11 == 4 || i11 == 5) ? "lottie/postfirmwareupdate/updating.json" : "" : "lottie/postfirmwareupdate/update_failed.json" : "lottie/postfirmwareupdate/update_succeed.json" : "lottie/postfirmwareupdate/updating.json";
    }

    @Deprecated
    public static int j(DeviceContext deviceContext, UpdateStatus updateStatus) {
        com.tplink.hellotp.features.device.a aVarD = d(deviceContext);
        int i11 = a.f19267a[updateStatus.ordinal()];
        if (i11 == 1) {
            Map<com.tplink.hellotp.features.device.a, Integer> map = f19258d;
            if (map.containsKey(aVarD)) {
                return map.get(aVarD).intValue();
            }
        } else if (i11 == 2) {
            Map<com.tplink.hellotp.features.device.a, Integer> map2 = f19260f;
            if (map2.containsKey(aVarD)) {
                return map2.get(aVarD).intValue();
            }
        } else if (i11 == 3) {
            Map<com.tplink.hellotp.features.device.a, Integer> map3 = f19259e;
            if (map3.containsKey(aVarD)) {
                return map3.get(aVarD).intValue();
            }
        } else if (i11 == 4) {
            Map<com.tplink.hellotp.features.device.a, Integer> map4 = f19257c;
            if (map4.containsKey(aVarD)) {
                return map4.get(aVarD).intValue();
            }
        }
        return -1;
    }

    public static int k(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.a aVarD = d(deviceContext);
        Map<com.tplink.hellotp.features.device.a, Integer> map = f19256b;
        if (map.containsKey(aVarD)) {
            return map.get(aVarD).intValue();
        }
        return -1;
    }

    private static String l(String str) {
        return str.contains(".") ? str.split("[.]")[0] : str;
    }

    public String g(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return "";
        }
        com.tplink.hellotp.features.device.a aVarD = d(deviceContext);
        Map<com.tplink.hellotp.features.device.a, String> map = f19265k;
        if (!map.containsKey(aVarD)) {
            return "";
        }
        String str = map.get(aVarD);
        return str != null ? this.f19266a.getFileNameFromAssets(str) : str;
    }

    public String h(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return "";
        }
        com.tplink.hellotp.features.device.a aVarD = d(deviceContext);
        if (DeviceRegistry.SmartPlug.KS230.equals(deviceContext.getModel()) && !td0.b.f0(deviceContext)) {
            return "svg/onboarding/devicegraphics/ks_230_2.0.svg";
        }
        Map<com.tplink.hellotp.features.device.a, String> map = f19264j;
        if (!map.containsKey(aVarD)) {
            return "";
        }
        String str = map.get(aVarD);
        return str != null ? this.f19266a.getFileNameFromAssets(str) : str;
    }
}
