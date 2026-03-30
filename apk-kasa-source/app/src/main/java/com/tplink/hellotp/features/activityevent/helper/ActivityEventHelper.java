package com.tplink.hellotp.features.activityevent.helper;

import com.tplink.hellotp.pushnotification.model.IotEventType;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.network.common.URLBuilder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityEventHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f12098a = "ActivityEventHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, Set<String>> f12099b = new HashMap<String, Set<String>>() { // from class: com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper.1
        {
            put(DeviceCategory.DEVICE_CAMERA.value(), SupportedIotDeviceActivityNames.f12101a);
            String strValue = DeviceCategory.DEVICE_CONTACT_SENSOR.value();
            Set<String> set = SupportedIotDeviceActivityNames.f12102b;
            put(strValue, set);
            put(DeviceCategory.DEVICE_DOOR_LOCK.value(), set);
            put(DeviceCategory.DEVICE_LOCK.value(), set);
            put(DeviceCategory.DEVICE_MOTION_SENSOR.value(), set);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12100a;

        static {
            int[] iArr = new int[IotEventType.values().length];
            f12100a = iArr;
            try {
                iArr[IotEventType.IOT_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12100a[IotEventType.IOT_SMART_ACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static String a(String str, String str2) {
        try {
            URLBuilder uRLBuilder = new URLBuilder(str);
            uRLBuilder.a("token", str2);
            return uRLBuilder.b().toString();
        } catch (Exception e11) {
            r.c(f12098a, "Get url fail", e11);
            return "";
        }
    }

    public static String b(Activity activity) {
        return activity.getEvent() == null ? "" : activity.getEvent().getName();
    }

    public static Long c(Activity activity) {
        return (activity == null || activity.getEvent() == null) ? Long.valueOf(System.currentTimeMillis()) : Long.valueOf(Utils.L(activity.getEvent().getTimestamp(), System.currentTimeMillis()));
    }

    public static boolean d(Activity activity) {
        IotEventType iotEventTypeFromValue;
        if (activity.getEvent() == null || (iotEventTypeFromValue = IotEventType.fromValue(activity.getEvent().getType())) == null) {
            return false;
        }
        int i11 = a.f12100a[iotEventTypeFromValue.ordinal()];
        if (i11 == 1) {
            return e(activity);
        }
        if (i11 != 2) {
            return false;
        }
        return f(activity);
    }

    private static boolean e(Activity activity) {
        DeviceContextImpl device = activity.getDevice();
        if (device != null) {
            String strB = b(activity);
            if (h(strB)) {
                return true;
            }
            if (device.getDeviceCategory() != null && g(device.getDeviceCategory().value(), strB)) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(Activity activity) {
        return SupportedIotDeviceActivityNames.f12104d.contains(b(activity));
    }

    private static boolean g(String str, String str2) {
        Map<String, Set<String>> map = f12099b;
        if (map.containsKey(str)) {
            return map.get(str).contains(str2);
        }
        return false;
    }

    private static boolean h(String str) {
        return SupportedIotDeviceActivityNames.f12103c.contains(str);
    }
}
