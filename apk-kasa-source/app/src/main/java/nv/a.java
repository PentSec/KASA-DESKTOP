package nv;

import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FilterConstant.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f83663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f83664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f83665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f83666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f83667e;

    static {
        ArrayList arrayList = new ArrayList();
        f83663a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f83664b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        f83665c = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        f83666d = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        f83667e = arrayList5;
        arrayList.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        arrayList.add(EnumMsgSubscribeType.FFS_NEW_DEVICE_FOUND.getName());
        arrayList.add(EnumMsgSubscribeType.IN_APP_MARKETING.getName());
        arrayList.add(EnumMsgSubscribeType.IAC_PUSH_TASK_ID.getName());
        arrayList.add(EnumMsgSubscribeType.TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS.getName());
        arrayList.add(EnumMsgSubscribeType.TAPO_CARE_TRIAL_EXPIRED.getName());
        arrayList.add(EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS.getName());
        arrayList.add(EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_EXPIRED.getName());
        arrayList.add(EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED.getName());
        arrayList.add(EnumMsgSubscribeType.KASA_CARE_FREE_TRIAL_ENDED.getName());
        arrayList.add(EnumMsgSubscribeType.KASA_CARE_SUBSCRIPTION_EXPIRED.getName());
        arrayList.add(EnumMsgSubscribeType.KASA_CARE_PAYMENT_FAILED.getName());
        arrayList.add(EnumMsgSubscribeType.KASA_CARE_SUBSCRIPTION_CANCELLATION_FAILED.getName());
        arrayList2.add(EnumMsgSubscribeType.DEVICE_SHARE.getName());
        arrayList3.add(EnumMsgSubscribeType.TAPO_THERMOSTAT_RADIATOR_VALVE.getName());
        arrayList3.add(EnumMsgSubscribeType.TAPO_DEVICE_LOW_BATTERY.getName());
        arrayList3.add(EnumMsgSubscribeType.DEVICE_ACTIVITY.getName());
        arrayList3.add(EnumMsgSubscribeType.IOT_DEVICE_ACTIVITY.getName());
        arrayList3.add(EnumMsgSubscribeType.IOT_DEVICE_TAMPERED.getName());
        arrayList3.add(EnumMsgSubscribeType.IOT_DEVICE_TRANSACTION_TIMEOUT.getName());
        arrayList3.add(EnumMsgSubscribeType.IOT_DEVICE_TEMP_OVERHEAT.getName());
        arrayList3.add(EnumMsgSubscribeType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.getName());
        arrayList4.add(EnumMsgSubscribeType.TAPO_CONTACT_SENSOR_TRIGGERED.getName());
        arrayList4.add(EnumMsgSubscribeType.TAPO_MOTION_SENSOR_TRIGGERED.getName());
        arrayList4.add(EnumMsgSubscribeType.TAPO_HUB_TRIGGERED.getName());
        arrayList4.add(EnumMsgSubscribeType.TAPO_SMART_BUTTON_TRIGGERED.getName());
        arrayList4.add(EnumMsgSubscribeType.TAPO_SMART_SWITCH_TRIGGERED.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_MOTION.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_CRYING.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_AUDIO.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_PERSON_DETECTED.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_PERSON_ENHANCED.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_LINE_CROSSING_DETECTION.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_AREA_INTRUSION_DETECTION.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_TAMPERING.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION.getName());
        arrayList5.add(EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE.getName());
        arrayList5.add(EnumMsgSubscribeType.IOT_DEVICE_MANUAL_RECORDING.getName());
        arrayList5.add(EnumMsgSubscribeType.IOT_DEVICE_VIDEO_SUMMARY.getName());
        arrayList5.add(EnumMsgSubscribeType.IOT_DOOR_BELL_RING.getName());
    }

    private static String a(String str) {
        if (f83663a.contains(str)) {
            return "system";
        }
        if (f83664b.contains(str)) {
            return "device_share";
        }
        if (f83665c.contains(str)) {
            return "device_alert";
        }
        if (f83666d.contains(str)) {
            return "sensor_trigger";
        }
        if (f83667e.contains(str)) {
            return "camera_notification";
        }
        return null;
    }

    public static boolean b(List<String> list, String str) {
        if (str == null) {
            return false;
        }
        if (list == null || list.isEmpty()) {
            return true;
        }
        String strA = a(str);
        return strA != null && list.contains(strA);
    }
}
