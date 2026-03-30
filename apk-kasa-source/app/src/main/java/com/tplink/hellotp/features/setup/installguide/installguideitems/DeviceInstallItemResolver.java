package com.tplink.hellotp.features.setup.installguide.installguideitems;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceInstallItemResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, List<BaseInstallGuideViewModel>> f20699a = new HashMap<String, List<BaseInstallGuideViewModel>>() { // from class: com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver.1
        {
            put(DeviceRegistry.Sensor.MS100, DeviceInstallItemResolver.g());
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, List<BaseInstallGuideViewModel>> f20700b = new HashMap<String, List<BaseInstallGuideViewModel>>() { // from class: com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver.2
        {
            put(DeviceRegistry.Sensor.CS100, DeviceInstallItemResolver.c());
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20701a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f20701a = iArr;
            try {
                iArr[DeviceType.CONTACT_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20701a[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20701a[DeviceType.SMART_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20701a[DeviceType.RANGE_EXTENDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20701a[DeviceType.SMART_ROUTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20701a[DeviceType.DOOR_LOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20701a[DeviceType.IOT_ROUTER_SMART_BULB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20701a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<BaseInstallGuideViewModel> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BaseInstallGuideViewModel(p.contact_sensor_start_onboarding_title, p.contact_sensor_start_onboarding_desc, p.button_next, u7.h.graphic_cs_qig_1));
        arrayList.add(new BaseInstallGuideViewModel(p.contact_sensor_pairing_title, p.tp_contact_sensor_pairing_desc, p.button_look_for_devices_uppercase, u7.h.cs100_animated_drawable));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BaseInstallGuideViewModel(p.contact_sensor_start_onboarding_title, p.contact_sensor_start_onboarding_desc, p.button_next, u7.h.contact_sensor_placement));
        arrayList.add(new c(p.contact_sensor_pairing_title, p.contact_sensor_pairing_desc, p.button_look_for_devices_uppercase, u7.h.contact_sensor_pairing_instructions, p.contact_sensor_pairing_tips_text, p.smart_router_tips_title));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new i(p.before_we_start_title, p.before_we_start_detail, p.smart_switch_install_guide_not_yet, u7.h.installed_door_lock, p.smart_switch_install_guide_yes_i_have));
        arrayList.add(new BaseInstallGuideViewModel(p.install_lock, p.install_lock_detail, u7.h.install_door_lock));
        arrayList.add(new c(p.contact_sensor_pairing_title, p.door_lock_pairing_detail, p.button_look_for_devices_uppercase, u7.h.door_lock_paring, p.smart_bulb_zigbee_turn_on_your_light_fixture_tips_detail, p.smart_router_tips_title));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> f() {
        ArrayList arrayList = new ArrayList();
        int i11 = p.smart_bulb_install_guide_title_1;
        int i12 = p.smart_bulb_zigbee_install_guide;
        int i13 = p.button_next;
        arrayList.add(new BaseInstallGuideViewModel(i11, i12, i13, u7.h.install_bulb));
        arrayList.add(new c(p.smart_bulb_zigbee_turn_on_your_light_fixture, p.smart_bulb_zigbee_turn_on_your_light_fixture_detail, i13, u7.h.power_on_bulb, p.smart_bulb_zigbee_turn_on_your_light_fixture_tips_detail, p.smart_router_tips_title));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<BaseInstallGuideViewModel> g() {
        ArrayList arrayList = new ArrayList();
        int i11 = p.contact_sensor_start_onboarding_title;
        int i12 = p.tp_ms_motion_get_started_desc;
        int i13 = p.button_next;
        arrayList.add(new BaseInstallGuideViewModel(i11, i12, i13, u7.h.ms100_animated_drawable));
        arrayList.add(new BaseInstallGuideViewModel(p.tp_ms_sensor_placement_title, p.tp_ms_sensor_placement_desc, i13, u7.h.graphic_ms_qig_2));
        arrayList.add(new BaseInstallGuideViewModel(p.contact_sensor_pairing_title, p.tp_ms_pairing_mode_desc, p.button_look_for_devices_uppercase, u7.h.ms_100_animated_drawable_2));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> h() {
        ArrayList arrayList = new ArrayList();
        int i11 = p.contact_sensor_start_onboarding_title;
        int i12 = p.motion_sensor_get_started_detail;
        int i13 = p.button_next;
        arrayList.add(new BaseInstallGuideViewModel(i11, i12, i13, u7.h.motion_sensor_placement));
        arrayList.add(new BaseInstallGuideViewModel(p.motion_sensor_placement, p.motion_sensor_placement_detail, i13, u7.h.motion_sensor_placement_2));
        arrayList.add(new c(p.contact_sensor_pairing_title, p.contact_sensor_pairing_desc, p.button_look_for_devices_uppercase, u7.h.motion_sensor_pairing_instructions, p.contact_sensor_pairing_tips_text, p.smart_router_tips_title));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BaseInstallGuideViewModel(p.range_extender_install_guide_title_1, p.range_extender_install_guide_desc_1, u7.h.range_extender_install_guide_img_1));
        arrayList.add(new BaseInstallGuideViewModel(p.range_extender_install_guide_title_2, p.range_extender_install_guide_desc_2, u7.h.range_extender_install_guide_img_2));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> j() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new d(p.smart_bulb_install_guide_title_1, p.smart_bulb_install_guide_desc_1, u7.h.smart_bulb_200_series_install_guide_img_1, p.smart_bulb_install_guide_note));
        arrayList.add(new e(p.smart_bulb_install_guide_title_2, p.smart_bulb_install_guide_desc_2, u7.h.smart_bulb_200_series_animated_drawable_1, p.smart_bulb_blink_text));
        arrayList.add(new BaseInstallGuideViewModel(p.smart_bulb_install_guide_title_3, p.smart_bulb_install_guide_desc_3, u7.h.smart_bulb_animated_drawable_2));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> k() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e(p.smart_bulb_install_guide_title_1, p.smart_bulb_install_guide_desc_1, u7.h.smart_bulb_install_guide_img_1, p.smart_bulb_install_guide_helpful_tips));
        arrayList.add(new e(p.smart_bulb_install_guide_title_2, p.smart_bulb_install_guide_desc_2, u7.h.smart_bulb_animated_drawable_1, p.smart_bulb_blink_text));
        arrayList.add(new BaseInstallGuideViewModel(p.smart_bulb_install_guide_title_3, p.smart_bulb_install_guide_desc_3, u7.h.smart_bulb_animated_drawable_2));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BaseInstallGuideViewModel(p.extender_smart_plug_install_guide_title_1, p.extender_smart_plug_install_guide_desc_1, BaseInstallGuideViewModel.CustomResourceType.CUSTOM_IMAGE, u7.i.custom_find_suitable_location_image));
        arrayList.add(new BaseInstallGuideViewModel(p.extender_smart_plug_install_guide_title_2, p.extender_smart_plug_install_guide_desc_2, u7.h.extender_smart_plug_install_guide_img_2));
        arrayList.add(new e(p.extender_smart_plug_install_guide_title_3, p.extender_smart_plug_install_guide_desc_3, u7.h.extender_smart_plug_animated_drawable_1, p.extender_smart_plug_install_text_not_blinking));
        arrayList.add(new BaseInstallGuideViewModel(p.extender_smart_plug_install_guide_title_4, p.extender_smart_plug_install_guide_desc_4, u7.h.extender_smart_plug_animated_drawable_2));
        return arrayList;
    }

    private static List<BaseInstallGuideViewModel> m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new f(p.smart_router_start_onboarding_title, p.smart_router_start_onboarding_desc, u7.h.icon_install_router, u7.h.icon_install_power_cord, u7.h.icon_install_ethernet_cable, u7.h.icon_install_modem, p.button_start_uppercase, p.smart_router_start_onboarding_image_desc_router, p.smart_router_start_onboarding_image_desc_power, p.smart_router_start_onboarding_image_desc_ethernet, p.smart_router_start_onboarding_image_desc_modem, p.smart_router_skip_install_guide));
        int i11 = p.smart_router_choose_location_title;
        int i12 = p.smart_router_choose_location_desc;
        int i13 = u7.h.smart_router_install_guide_img_2;
        int i14 = p.smart_router_choose_location_tips_text;
        int i15 = p.smart_router_tips_title;
        arrayList.add(new c(i11, i12, i13, i14, i15));
        arrayList.add(new c(p.smart_router_remove_old_router_title, p.smart_router_remove_old_router_desc, u7.h.smart_router_install_guide_img_3, p.smart_router_remove_old_router_tips_text, i15));
        arrayList.add(new BaseInstallGuideViewModel(p.smart_router_connect_to_modem_title, p.smart_router_connect_to_modem_desc, u7.h.smart_router_install_guide_img_4));
        arrayList.add(new BaseInstallGuideViewModel(p.smart_router_power_up_title, p.smart_router_power_up_desc, u7.h.smart_router_install_guide_img_5));
        arrayList.add(new e(p.smart_router_wait_for_setup_title, p.smart_router_wait_for_setting_desc, u7.h.smart_router_install_guide_img_6, p.smart_router_dont_see_this_screen));
        return arrayList;
    }

    public static List<BaseInstallGuideViewModel> n(DeviceType deviceType) {
        return o(deviceType, null);
    }

    public static List<BaseInstallGuideViewModel> o(DeviceType deviceType, @Nullable AddDeviceViewType addDeviceViewType) {
        switch (a.f20701a[deviceType.ordinal()]) {
            case 1:
                return d();
            case 2:
                return h();
            case 3:
                return AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.equals(addDeviceViewType) ? j() : k();
            case 4:
                return i();
            case 5:
                return m();
            case 6:
                return e();
            case 7:
                return f();
            case 8:
                return l();
            default:
                return null;
        }
    }

    @Nullable
    public static List<BaseInstallGuideViewModel> p(DeviceType deviceType, String str) {
        int i11 = a.f20701a[deviceType.ordinal()];
        if (i11 == 1) {
            Map<String, List<BaseInstallGuideViewModel>> map = f20700b;
            return map.containsKey(str) ? map.get(str) : n(deviceType);
        }
        if (i11 != 2) {
            return n(deviceType);
        }
        Map<String, List<BaseInstallGuideViewModel>> map2 = f20699a;
        return map2.containsKey(str) ? map2.get(str) : n(deviceType);
    }

    public static int q(BaseInstallGuideViewModel baseInstallGuideViewModel) {
        return baseInstallGuideViewModel instanceof d ? u7.j.view_install_guide_item_with_note : baseInstallGuideViewModel instanceof e ? u7.j.view_sub_text_install_guide : baseInstallGuideViewModel instanceof j ? u7.j.view_two_button_with_subtext_install_guide : baseInstallGuideViewModel instanceof h ? u7.j.view_three_button_install_guide : baseInstallGuideViewModel instanceof i ? u7.j.view_two_button_install_guide : baseInstallGuideViewModel instanceof c ? u7.j.view_install_guide_item_with_note_title : baseInstallGuideViewModel instanceof f ? u7.j.view_install_guide_item_with_four_images : baseInstallGuideViewModel instanceof g ? u7.j.view_install_guide_item_with_two_images : baseInstallGuideViewModel instanceof b ? u7.j.view_install_guide_animation : u7.j.view_base_install_guide;
    }
}
