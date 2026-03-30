package com.tplink.hellotp.features.activityevent.helper.parsers;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activityevent.helper.SupportedIotDeviceActivityNames;
import com.tplink.hellotp.pushnotification.model.IotEventType;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.SimpleEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityParserFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Map<String, b> f12105a = new HashMap<String, b>() { // from class: com.tplink.hellotp.features.activityevent.helper.parsers.ActivityParserFactory.1
        {
            put(EventConstants.Device.ONLINE.name(), new h());
            put(EventConstants.Device.OFFLINE.name(), new h());
            put(EventConstants.Device.TEMP_OVERHEAT.name(), new g());
            put(EventConstants.Device.TEMP_RECOVER.name(), new g());
            put(EventConstants.Device.VIDEO_SUMMARY.name(), new e());
            put(EventConstants.Device.BATTERY.name(), new d());
            put(EventConstants.Device.DEVICE_ABNORMAL.name(), new f());
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f12107b;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            f12107b = iArr;
            try {
                iArr[DeviceCategory.DEVICE_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12107b[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12107b[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12107b[DeviceCategory.DEVICE_DOOR_LOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12107b[DeviceCategory.DEVICE_LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[IotEventType.values().length];
            f12106a = iArr2;
            try {
                iArr2[IotEventType.IOT_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12106a[IotEventType.IOT_SMART_ACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Nullable
    private static b a(Activity activity) {
        DeviceCategory deviceCategory = activity.getDevice().getDeviceCategory();
        String name = activity.getEvent().getName();
        if (deviceCategory == null) {
            return null;
        }
        int i11 = a.f12107b[deviceCategory.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5) {
            }
            return null;
        }
        if (SupportedIotDeviceActivityNames.f12101a.contains(name)) {
            return new e();
        }
        if (SupportedIotDeviceActivityNames.f12102b.contains(name)) {
            return new i();
        }
        return null;
    }

    @Nullable
    private static b b(Activity activity) {
        if (activity.getDevice() == null || activity.getEvent() == null) {
            return null;
        }
        b bVarD = d(activity);
        return bVarD != null ? bVarD : a(activity);
    }

    @Nullable
    public static b c(Activity activity) {
        IotEventType iotEventTypeFromValue;
        if (activity.getEvent() == null || (iotEventTypeFromValue = IotEventType.fromValue(activity.getEvent().getType())) == null) {
            return null;
        }
        int i11 = a.f12106a[iotEventTypeFromValue.ordinal()];
        if (i11 == 1) {
            return b(activity);
        }
        if (i11 != 2) {
            return null;
        }
        return new j();
    }

    @Nullable
    private static b d(Activity activity) {
        SimpleEvent event = activity.getEvent();
        if (TextUtils.isEmpty(event.getName())) {
            return null;
        }
        Map<String, b> map = f12105a;
        if (map.containsKey(event.getName())) {
            return map.get(event.getName());
        }
        return null;
    }
}
