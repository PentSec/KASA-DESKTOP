package pv;

import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;

/* JADX INFO: compiled from: MsgUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: pv.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MsgUtil.java */
    static /* synthetic */ class C0682a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86784a;

        static {
            int[] iArr = new int[EnumNotificationMsgType.values().length];
            f86784a = iArr;
            try {
                iArr[EnumNotificationMsgType.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86784a[EnumNotificationMsgType.CRYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86784a[EnumNotificationMsgType.PERSON_DETECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86784a[EnumNotificationMsgType.PERSON_ENHANCED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86784a[EnumNotificationMsgType.LINE_CROSSING_DETECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86784a[EnumNotificationMsgType.AREA_INTRUSION_DETECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86784a[EnumNotificationMsgType.CAMERA_TAMPERING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86784a[EnumNotificationMsgType.IOT_DEVICE_MANUAL_RECORDING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86784a[EnumNotificationMsgType.IOT_DEVICE_VIDEO_SUMMARY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86784a[EnumNotificationMsgType.IOT_DOOR_BELL_RING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_HUB_TRIGGERED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_CONTACT_SENSOR_TRIGGERED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_MOTION_SENSOR_TRIGGERED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_SMART_SWITCH_TRIGGERED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_SMART_BUTTON_TRIGGERED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f86784a[EnumNotificationMsgType.SHARE_LAUNCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f86784a[EnumNotificationMsgType.NEW_FIRMWARE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f86784a[EnumNotificationMsgType.FFS_NEW_DEVICE_FOUND.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f86784a[EnumNotificationMsgType.DEVICE_ACTIVITY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f86784a[EnumNotificationMsgType.MOTION.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f86784a[EnumNotificationMsgType.SD_NEED_INITIALIZATION.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f86784a[EnumNotificationMsgType.SD_INSUFFICIENT_STORAGE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f86784a[EnumNotificationMsgType.GLASS_DETECTION.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f86784a[EnumNotificationMsgType.SMOKE_ALARM_DETECTION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f86784a[EnumNotificationMsgType.MEOW_DETECTION.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f86784a[EnumNotificationMsgType.BARK_DETECTION.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f86784a[EnumNotificationMsgType.PET_DETECTED.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f86784a[EnumNotificationMsgType.VEHICLE_DETECTED.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f86784a[EnumNotificationMsgType.CAMERA_BATTERY_EMPTY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f86784a[EnumNotificationMsgType.CAMERA_BATTERY_FULLY_CHARGED.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f86784a[EnumNotificationMsgType.CAMERA_LOW_BATTERY.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f86784a[EnumNotificationMsgType.CAMERA_POWER_SAVING_MODE_ENABLED.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_CARE_TRIAL_EXPIRED.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f86784a[EnumNotificationMsgType.KASA_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f86784a[EnumNotificationMsgType.IOT_DEVICE_TRANSACTION_TIMEOUT.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f86784a[EnumNotificationMsgType.KASA_CARE_SUBSCRIPTION_CANCELLATION_FAILED.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_THERMOSTAT_RADIATOR_VALVE.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_DEVICE_LOW_BATTERY.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CAN_CREATE.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_DAILY_SUMMARY_CREATED.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f86784a[EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT_RELIEVE.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f86784a[EnumNotificationMsgType.BRAND_PROMOTION.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f86784a[EnumNotificationMsgType.MARKET_PROMOTION.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f86784a[EnumNotificationMsgType.USER_RESEARCH.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f86784a[EnumNotificationMsgType.ANNOUNCEMENT.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f86784a[EnumNotificationMsgType.OTHER.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f86784a[EnumNotificationMsgType.KASA_CARE_FREE_TRIAL_ENDED.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f86784a[EnumNotificationMsgType.KASA_CARE_PAYMENT_FAILED.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f86784a[EnumNotificationMsgType.IOT_DEVICE_TEMP_OVERHEAT.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
        }
    }

    public static int a(EnumNotificationMsgType enumNotificationMsgType, boolean z11) {
        if (z11 && enumNotificationMsgType != null) {
            switch (C0682a.f86784a[enumNotificationMsgType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    return R.mipmap.ic_notification_camera;
                case 11:
                    return R.mipmap.ic_notification_hub_triggered;
                case 12:
                    return R.mipmap.ic_notification_contact_sensor_triggered;
                case 13:
                    return R.mipmap.ic_notification_motion_sensor_triggered;
                case 14:
                    return R.mipmap.ic_notification_switch_triggered;
                case 15:
                    return R.mipmap.ic_notification_button_triggered;
            }
        }
        return b(enumNotificationMsgType);
    }

    public static int b(EnumNotificationMsgType enumNotificationMsgType) {
        if (enumNotificationMsgType == null) {
            return R.mipmap.ic_notification_camera;
        }
        switch (C0682a.f86784a[enumNotificationMsgType.ordinal()]) {
        }
        return R.mipmap.ic_notification_camera;
    }

    public static Video c(EventData eventData) {
        if (eventData instanceof CameraEventData) {
            return ((CameraEventData) eventData).getVideo();
        }
        if (eventData instanceof VideoSummaryEventData) {
            return ((VideoSummaryEventData) eventData).getVideo();
        }
        return null;
    }
}
