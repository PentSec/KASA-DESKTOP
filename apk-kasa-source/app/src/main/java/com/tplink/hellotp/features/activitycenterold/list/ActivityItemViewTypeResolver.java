package com.tplink.hellotp.features.activitycenterold.list;

import com.tplink.hellotp.features.activitycenterold.list.items.camerabatteryitem.CameraBatteryItemViewModel;
import com.tplink.hellotp.features.activitycenterold.list.items.onlineofflineitem.OnlineOfflineEventViewModel;
import com.tplink.hellotp.features.activitycenterold.list.items.sensoractivityitems.SensorActivityItemViewModel;
import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import java.util.HashMap;
import java.util.Map;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityItemViewTypeResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, Integer> f11520a = new HashMap<Class<?>, Integer>() { // from class: com.tplink.hellotp.features.activitycenterold.list.ActivityItemViewTypeResolver.1
        {
            put(fa.a.class, Integer.valueOf(j.view_item_notification_app_information));
            put(CameraClipItemViewModel.class, Integer.valueOf(j.view_item_notification_camera_clip));
            put(y9.a.class, Integer.valueOf(j.view_item_notificaion_no_event));
            put(SensorActivityItemViewModel.class, Integer.valueOf(j.view_item_notification_sensor_activities));
            put(OnlineOfflineEventViewModel.class, Integer.valueOf(j.view_item_notification_online_offline_activities));
            put(com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a.class, Integer.valueOf(j.view_item_notification_device_overheat_activities));
            put(com.tplink.hellotp.features.activitycenterold.list.items.devicewiringabnormal.a.class, Integer.valueOf(j.view_item_notification_device_wiring_abnormal));
            put(CameraBatteryItemViewModel.class, Integer.valueOf(j.view_item_camera_battery_activities));
        }
    };

    public static int a(Class<?> cls) {
        Map<Class<?>, Integer> map = f11520a;
        if (map.containsKey(cls)) {
            return map.get(cls).intValue();
        }
        return 0;
    }
}
