package com.tplink.hellotp.util;

import com.tplink.hellotp.model.DeviceType;
import com.tplink.libtpnetwork.enumerate.EnumClassifyType;
import java.util.List;

/* JADX INFO: compiled from: ClassifyUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {
    public static int a(EnumClassifyType enumClassifyType) {
        return EnumClassifyType.BULBS == enumClassifyType ? u7.p.smart_lighting_uppercase_v2 : EnumClassifyType.CAMERAS == enumClassifyType ? u7.p.ip_cameras_uppercase : EnumClassifyType.GROUPS == enumClassifyType ? u7.p.groups_type_uppercase : EnumClassifyType.HUBS == enumClassifyType ? u7.p.hubs_and_routers_uppercase : EnumClassifyType.SENSORS == enumClassifyType ? u7.p.smart_sensors_uppercase : EnumClassifyType.SWITCHES == enumClassifyType ? u7.p.iot_switches : EnumClassifyType.EXTENDER_SMART_PLUG == enumClassifyType ? u7.p.wifi_extender_uppercase_v2 : EnumClassifyType.RANGE_EXTENDER == enumClassifyType ? u7.p.range_extenders_uppercase : EnumClassifyType.PLUGS == enumClassifyType ? u7.p.iot_plugs : EnumClassifyType.THERMOSTATS == enumClassifyType ? u7.p.iot_thermostats : u7.p.iot_plugs;
    }

    public static EnumClassifyType b(DeviceType deviceType) {
        return (DeviceType.SMART_BULB == deviceType || DeviceType.IOT_ROUTER_SMART_BULB == deviceType) ? EnumClassifyType.BULBS : (DeviceType.SMART_PLUG == deviceType || DeviceType.SMART_PLUG_MINI == deviceType) ? EnumClassifyType.PLUGS : (DeviceType.SMART_SWITCH == deviceType || DeviceType.SMART_DIMMER == deviceType) ? EnumClassifyType.SWITCHES : DeviceType.EXTENDER_SMART_PLUG == deviceType ? EnumClassifyType.EXTENDER_SMART_PLUG : (DeviceType.CONTACT_SENSOR == deviceType || DeviceType.MOTION_SENSOR == deviceType || DeviceType.DOOR_LOCK == deviceType) ? EnumClassifyType.SENSORS : DeviceType.IP_CAMERA == deviceType ? EnumClassifyType.CAMERAS : (DeviceType.SMART_ROUTER == deviceType || DeviceType.HUB == deviceType) ? EnumClassifyType.HUBS : DeviceType.RANGE_EXTENDER == deviceType ? EnumClassifyType.RANGE_EXTENDER : DeviceType.THERMOSTAT == deviceType ? EnumClassifyType.THERMOSTATS : EnumClassifyType.PLUGS;
    }

    public static boolean c(List<EnumClassifyType> list, List<EnumClassifyType> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                if (!list.get(i11).getClassifyType().equals(list2.get(i11).getClassifyType())) {
                    return false;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return false;
            }
        }
        return true;
    }
}
