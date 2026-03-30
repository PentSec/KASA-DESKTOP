package be;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.notifications.model.DeviceSetting;
import com.tplinkra.notifications.model.EventSetting;
import com.tplinkra.notifications.model.NotificationSetting;
import com.tplinkra.notifications.model.NotificationSettingSchedule;
import com.tplinkra.notifications.model.ThrottleSettings;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: DeviceNotificationSettingHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: compiled from: DeviceNotificationSettingHelper.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1249a;

        static {
            int[] iArr = new int[DeviceNotificationSettingType.values().length];
            f1249a = iArr;
            try {
                iArr[DeviceNotificationSettingType.VIDEO_SUMMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1249a[DeviceNotificationSettingType.INTELLIGENCE_DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1249a[DeviceNotificationSettingType.MAIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static boolean a(@NonNull NotificationSetting notificationSetting, @NonNull DeviceContext deviceContext) {
        return (notificationSetting.getDevice() == null || notificationSetting.getDevice().getDeviceIds() == null || !notificationSetting.getDevice().getDeviceIds().contains(deviceContext.getDeviceId())) ? false : true;
    }

    @NonNull
    public static List<DayOfWeek> b(@Nullable NotificationSetting notificationSetting) {
        ArrayList arrayList = new ArrayList();
        NotificationSettingSchedule notificationSettingScheduleT = t(notificationSetting);
        if (notificationSettingScheduleT != null && notificationSettingScheduleT.getDayOfWeeks() != null && !notificationSettingScheduleT.getDayOfWeeks().isEmpty()) {
            return notificationSettingScheduleT.getDayOfWeeks();
        }
        arrayList.add(DayOfWeek.SUNDAY);
        arrayList.add(DayOfWeek.MONDAY);
        arrayList.add(DayOfWeek.TUESDAY);
        arrayList.add(DayOfWeek.WEDNESDAY);
        arrayList.add(DayOfWeek.THURSDAY);
        arrayList.add(DayOfWeek.FRIDAY);
        arrayList.add(DayOfWeek.SATURDAY);
        return arrayList;
    }

    @Nullable
    public static NotificationSetting c(DeviceContext deviceContext, DeviceNotificationSettingType deviceNotificationSettingType, List<NotificationSetting> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new com.tplink.hellotp.features.notification.b());
            for (NotificationSetting notificationSetting : list) {
                int i11 = a.f1249a[deviceNotificationSettingType.ordinal()];
                if (i11 == 1) {
                    if (r(notificationSetting) && a(notificationSetting, deviceContext)) {
                        return notificationSetting;
                    }
                } else if (i11 != 2) {
                    if (i11 == 3 && a(notificationSetting, deviceContext) && !r(notificationSetting) && !n(notificationSetting)) {
                        return notificationSetting;
                    }
                } else if (n(notificationSetting) && a(notificationSetting, deviceContext)) {
                    return notificationSetting;
                }
            }
        }
        return null;
    }

    @Nullable
    public static DeviceNotificationSettingType d(@Nullable NotificationSetting notificationSetting) {
        if (notificationSetting == null) {
            return null;
        }
        if (o(notificationSetting)) {
            return DeviceNotificationSettingType.MAIN;
        }
        if (r(notificationSetting)) {
            return DeviceNotificationSettingType.VIDEO_SUMMARY;
        }
        if (n(notificationSetting)) {
            return DeviceNotificationSettingType.INTELLIGENCE_DETECTION;
        }
        return null;
    }

    @NonNull
    public static LocalTime e(@Nullable NotificationSetting notificationSetting) {
        NotificationSettingSchedule notificationSettingScheduleT = t(notificationSetting);
        if (notificationSettingScheduleT == null) {
            return new LocalTime(17, 0);
        }
        int iJ = Utils.J(notificationSettingScheduleT.getEnd(), 1700);
        return new LocalTime(iJ / 100, iJ % 100);
    }

    @NonNull
    public static List<String> f(@Nullable NotificationSetting notificationSetting) {
        EventSetting event;
        ArrayList arrayList = new ArrayList();
        return (notificationSetting == null || (event = notificationSetting.getEvent()) == null || event.getNames() == null) ? arrayList : event.getNames();
    }

    @Nullable
    public static NotificationSetting g(@Nullable List<NotificationSetting> list) {
        return h(list, new com.tplink.hellotp.features.notification.b());
    }

    @Nullable
    public static NotificationSetting h(@Nullable List<NotificationSetting> list, @NonNull Comparator comparator) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Collections.sort(list, comparator);
        return list.get(0);
    }

    @Nullable
    public static NotificationSetting i(DeviceContext deviceContext, List<NotificationSetting> list, String str) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            Collections.sort(list, new com.tplink.hellotp.features.notification.b());
            for (NotificationSetting notificationSetting : list) {
                if (n(notificationSetting) && a(notificationSetting, deviceContext) && notificationSetting.getEvent().getNames().contains(str)) {
                    return notificationSetting;
                }
            }
        }
        return null;
    }

    @NonNull
    public static List<String> j(@Nullable List<NotificationSetting> list) {
        return k(list, new com.tplink.hellotp.features.notification.b());
    }

    @NonNull
    public static List<String> k(@Nullable List<NotificationSetting> list, @NonNull Comparator comparator) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            return arrayList;
        }
        Collections.sort(list, comparator);
        for (NotificationSetting notificationSetting : list) {
            if (notificationSetting != null) {
                arrayList.add(notificationSetting.getId());
            }
        }
        return arrayList;
    }

    @NonNull
    public static LocalTime l(@Nullable NotificationSetting notificationSetting) {
        NotificationSettingSchedule notificationSettingScheduleT = t(notificationSetting);
        if (notificationSettingScheduleT == null) {
            return new LocalTime(9, 0);
        }
        int iJ = Utils.J(notificationSettingScheduleT.getStart(), TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS);
        return new LocalTime(iJ / 100, iJ % 100);
    }

    @Nullable
    private static ThrottleSettings m(@Nullable NotificationSetting notificationSetting) {
        if (notificationSetting == null) {
            return null;
        }
        return notificationSetting.getThrottle();
    }

    public static boolean n(@Nullable NotificationSetting notificationSetting) {
        if (notificationSetting == null || notificationSetting.getMeta() == null) {
            return false;
        }
        String key = notificationSetting.getMeta().getKey();
        if (TextUtils.isEmpty(key)) {
            return false;
        }
        boolean zEndsWith = key.endsWith(".ai.INTELLIGENCE_DETECTION");
        List<String> listF = f(notificationSetting);
        boolean zContains = listF.contains(EventType.DEVICE_PERSON_DETECTED.getName());
        boolean zContains2 = listF.contains(EventType.DEVICE_BABY_CRY_DETECTED.getName());
        boolean zContains3 = listF.contains(EventType.DEVICE_RING.getName());
        if (zEndsWith) {
            return zContains || zContains2 || zContains3;
        }
        return false;
    }

    public static boolean o(@Nullable NotificationSetting notificationSetting) {
        return (!com.tplink.hellotp.features.appsettings.notification.b.b(notificationSetting) || r(notificationSetting) || n(notificationSetting)) ? false : true;
    }

    public static boolean p(@Nullable NotificationSetting notificationSetting, DeviceContext deviceContext) {
        ThrottleSettings throttleSettingsM = m(notificationSetting);
        return throttleSettingsM == null ? u(deviceContext) : Utils.O(throttleSettingsM.getEnabled(), true);
    }

    public static boolean q(@Nullable NotificationSetting notificationSetting) {
        NotificationSettingSchedule notificationSettingScheduleT;
        if (notificationSetting == null || (notificationSettingScheduleT = t(notificationSetting)) == null) {
            return false;
        }
        return Utils.O(notificationSettingScheduleT.getEnabled(), false);
    }

    public static boolean r(@Nullable NotificationSetting notificationSetting) {
        if (notificationSetting == null || notificationSetting.getMeta() == null) {
            return false;
        }
        String key = notificationSetting.getMeta().getKey();
        if (TextUtils.isEmpty(key)) {
            return false;
        }
        return key.endsWith(".ai.VIDEO_SUMMARY") && f(notificationSetting).contains(EventType.DEVICE_VIDEO_SUMMARY.getName());
    }

    @Nullable
    public static String s(@Nullable NotificationSetting notificationSetting) {
        DeviceSetting device;
        List<String> deviceIds;
        if (notificationSetting == null || (device = notificationSetting.getDevice()) == null || (deviceIds = device.getDeviceIds()) == null || deviceIds.isEmpty()) {
            return null;
        }
        return deviceIds.get(0);
    }

    @Nullable
    private static NotificationSettingSchedule t(@Nullable NotificationSetting notificationSetting) {
        List<NotificationSettingSchedule> schedule;
        if (notificationSetting == null || (schedule = notificationSetting.getSchedule()) == null || schedule.isEmpty()) {
            return null;
        }
        return notificationSetting.getSchedule().get(0);
    }

    private static boolean u(DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        return (deviceTypeFrom == DeviceType.DOOR_LOCK || deviceTypeFrom == DeviceType.MOTION_SENSOR || deviceTypeFrom == DeviceType.CONTACT_SENSOR) ? false : true;
    }
}
