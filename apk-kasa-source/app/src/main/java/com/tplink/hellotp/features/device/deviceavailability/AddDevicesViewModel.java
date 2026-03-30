package com.tplink.hellotp.features.device.deviceavailability;

import java.util.HashMap;
import java.util.Map;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class AddDevicesViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AddDeviceViewType f14709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Integer> f14684e = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.1
        {
            put("Device_name", Integer.valueOf(p.smart_plug));
            put("Device_model", Integer.valueOf(p.device_HS100_HS110));
            put("Device_image", Integer.valueOf(h.graphic_select_sp));
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, Integer> f14685f = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.2
        {
            put("Device_name", Integer.valueOf(p.smart_dimmer));
            put("Device_image", Integer.valueOf(h.graphic_select_sd_hs220));
            put("Device_model", Integer.valueOf(p.smart_dimmer_sub_title));
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Integer> f14686g = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.3
        {
            put("Device_name", Integer.valueOf(p.motion_actived_dimmer));
            put("Device_image", Integer.valueOf(h.graphic_select_sd_ks220));
            put("Device_model", Integer.valueOf(p.text_ks220m));
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<String, Integer> f14687h = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.4
        {
            put("Device_name", Integer.valueOf(p.range_extender));
            put("Device_model", Integer.valueOf(p.device_re350k));
            put("Device_image", Integer.valueOf(h.graphic_select_r_e));
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<String, Integer> f14688i = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.5
        {
            put("Device_name", Integer.valueOf(p.smart_switch));
            put("Device_image", Integer.valueOf(h.graphic_select_s_w));
            put("Device_model", Integer.valueOf(p.text_hs200));
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<String, Integer> f14689j = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.6
        {
            put("Device_name", Integer.valueOf(p.three_way_switch));
            put("Device_image", Integer.valueOf(h.graphic_select_sw_210_series));
            put("Device_model", Integer.valueOf(p.text_hs210));
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<String, Integer> f14690k = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.7
        {
            put("Device_name", Integer.valueOf(p.three_way_dimmer));
            put("Device_image", Integer.valueOf(h.graphic_select_sw_210_series));
            put("Device_model", Integer.valueOf(p.text_ks230));
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Map<String, Integer> f14691l = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.8
        {
            put("Device_name", Integer.valueOf(p.smart_switch_ks200));
            put("Device_image", Integer.valueOf(h.ic_ks200));
            put("Device_model", Integer.valueOf(p.text_ks200));
        }
    };

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Map<String, Integer> f14692m = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.9
        {
            put("Device_name", Integer.valueOf(p.smart_bulb));
            put("Device_model", Integer.valueOf(p.device_LB_KL_100));
            put("Device_image", Integer.valueOf(h.graphic_select_l_b));
        }
    };

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map<String, Integer> f14693n = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.10
        {
            put("Device_name", Integer.valueOf(p.smart_bulb));
            put("Device_model", Integer.valueOf(p.device_LB100));
            put("Device_image", Integer.valueOf(h.graphic_select_l_b));
        }
    };

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map<String, Integer> f14694o = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.11
        {
            put("Device_name", Integer.valueOf(p.smart_bulb));
            put("Device_model", Integer.valueOf(p.device_LB200));
            put("Device_image", Integer.valueOf(h.graphic_select_lb_200_series));
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map<String, Integer> f14695p = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.12
        {
            put("Device_name", Integer.valueOf(p.smart_plug));
            put("Device_model", Integer.valueOf(p.device_mini));
            put("Device_image", Integer.valueOf(h.graphic_select_sp_mini));
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map<String, Integer> f14696q = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.13
        {
            put("Device_name", Integer.valueOf(p.smart_plug_mini_two_outlet));
            put("Device_model", Integer.valueOf(p.device_hs107));
            put("Device_image", Integer.valueOf(h.graphic_sp_two_outlet));
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Map<String, Integer> f14697r = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.14
        {
            put("Device_name", Integer.valueOf(p.smart_router));
            put("Device_image", Integer.valueOf(h.icon_sr20_add_device));
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Map<String, Integer> f14698s = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.15
        {
            put("Device_name", Integer.valueOf(p.smart_router));
            put("Device_image", Integer.valueOf(h.icon_sr20_add_disable));
            put("Device_model", Integer.valueOf(p.add_device_installed));
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Map<String, Integer> f14699t = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.16
        {
            put("Device_name", Integer.valueOf(p.wifi_extender));
            put("Device_model", Integer.valueOf(p.device_extender_list));
            put("Device_image", Integer.valueOf(h.graphic_select_re_270_120));
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Map<String, Integer> f14700u = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.17
        {
            put("Device_name", Integer.valueOf(p.kasa_camera_smart_spot));
            put("Device_image", Integer.valueOf(h.graphic_select_kc100));
            put("Device_model", Integer.valueOf(p.device_kc100));
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Map<String, Integer> f14701v = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.18
        {
            put("Device_name", Integer.valueOf(p.kasa_camera_outdoor));
            put("Device_model", Integer.valueOf(p.device_KC200));
            put("Device_image", Integer.valueOf(h.icon_select_outdoor_camera));
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Map<String, Integer> f14702w = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.19
        {
            put("Device_name", Integer.valueOf(p.kasa_camera));
            put("Device_image", Integer.valueOf(h.graphic_select_camera));
            put("Device_model", Integer.valueOf(p.device_kc120));
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map<String, Integer> f14703x = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.20
        {
            put("Device_name", Integer.valueOf(p.open_close_sensor));
            put("Device_image", Integer.valueOf(h.graphic_cs_100));
            put("Device_model", Integer.valueOf(p.device_cs100));
        }
    };

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Map<String, Integer> f14704y = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.21
        {
            put("Device_name", Integer.valueOf(p.open_close_sensor));
            put("Device_image", Integer.valueOf(h.graphic_cs_100_disable));
            put("Device_model", Integer.valueOf(p.device_cs100));
        }
    };

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Map<String, Integer> f14705z = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.22
        {
            put("Device_name", Integer.valueOf(p.motion_sensor));
            put("Device_image", Integer.valueOf(h.graphic_ms_100));
            put("Device_model", Integer.valueOf(p.device_ms100));
        }
    };
    private static final Map<String, Integer> A = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.23
        {
            put("Device_name", Integer.valueOf(p.motion_sensor));
            put("Device_image", Integer.valueOf(h.graphic_ms_100_disable));
            put("Device_model", Integer.valueOf(p.device_ms100));
        }
    };
    private static final Map<String, Integer> B = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.24
        {
            put("Device_name", Integer.valueOf(p.smart_power_strip));
            put("Device_model", Integer.valueOf(p.device_HS300));
            put("Device_image", Integer.valueOf(h.graphics_hs_300));
        }
    };
    private static final Map<String, Integer> C = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.25
        {
            put("Device_name", Integer.valueOf(p.smart_outlet));
            put("Device_image", Integer.valueOf(h.graphics_kp200));
            put("Device_model", Integer.valueOf(p.device_kp200));
        }
    };
    private static final Map<String, Integer> D = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.26
        {
            put("Device_name", Integer.valueOf(p.smart_plug_outdoor_smart_plug));
            put("Device_image", Integer.valueOf(h.graphics_kp400));
            put("Device_model", Integer.valueOf(p.device_KP405));
        }
    };
    private static final Map<String, Integer> E = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.27
        {
            put("Device_name", Integer.valueOf(p.smart_plug_outdoor_smart_plug_two_outlet));
            put("Device_image", Integer.valueOf(h.graphics_kp400));
            put("Device_model", Integer.valueOf(p.device_kp400));
        }
    };
    private static final Map<String, Integer> F = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.deviceavailability.AddDevicesViewModel.28
        {
            put("Device_name", Integer.valueOf(p.kc310_camera_battery));
            put("Device_image", Integer.valueOf(h.ic_select_kc_300));
            put("Device_model", Integer.valueOf(p.device_KC300));
        }
    };

    public int a() {
        return this.f14708c;
    }

    public int b() {
        return this.f14707b;
    }

    public int c() {
        return this.f14706a;
    }

    public AddDeviceViewType d() {
        return this.f14709d;
    }
}
