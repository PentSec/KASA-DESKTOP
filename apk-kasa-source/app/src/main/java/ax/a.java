package ax;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230V2WiringActivity;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230WiringActivity;
import com.tplink.hellotp.features.kasaweb.KasaCareWebActivity;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.firebase.CloudMessageBean;
import com.tplink.iot.mfa.home.VerificationCodeBottomActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceActivity;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.home.message.NotificationCategoryListActivity;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.notification.NotificationClickLoadingActivity;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.l;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: NotificationClickUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f879a = "task_id";

    /* JADX INFO: renamed from: ax.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationClickUtils.java */
    static /* synthetic */ class C0022a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f880a;

        static {
            int[] iArr = new int[EnumMsgSubscribeType.values().length];
            f880a = iArr;
            try {
                iArr[EnumMsgSubscribeType.NEW_FIRMWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f880a[EnumMsgSubscribeType.DEVICE_SHARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_MOTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_CRYING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_AREA_INTRUSION_DETECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_LINE_CROSSING_DETECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_TAMPERING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_PERSON_DETECTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_PERSON_ENHANCED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f880a[EnumMsgSubscribeType.IOT_DEVICE_MANUAL_RECORDING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f880a[EnumMsgSubscribeType.IOT_DOOR_BELL_RING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_HUB_TRIGGERED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SMART_BUTTON_TRIGGERED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CONTACT_SENSOR_TRIGGERED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_MOTION_SENSOR_TRIGGERED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_WATER_LEAK_SENSOR_TRIGGERED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_WATER_LEAN_SENSOR_SOLVED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f880a[EnumMsgSubscribeType.MEOW_DETECTION.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f880a[EnumMsgSubscribeType.BARK_DETECTION.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f880a[EnumMsgSubscribeType.GLASS_DETECTION.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f880a[EnumMsgSubscribeType.SMOKE_ALARM_DETECTION.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_BATTERY_EMPTY.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_BATTERY_FULLY_CHARGED.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_POWER_SAVING_MODE_ENABLED.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_LOW_BATTERY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_PET_DETECTED.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_VEHICLE_DETECTED.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_DEVICE_OVERHEAT.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_DEVICE_OVERHEAT_RELIEVE.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f880a[EnumMsgSubscribeType.PICK_UP_PACKAGE_DETECTED.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f880a[EnumMsgSubscribeType.DELIVER_PACKAGE_DETECTED.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f880a[EnumMsgSubscribeType.RING_EVENT.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f880a[EnumMsgSubscribeType.MISS_RING_EVENT.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f880a[EnumMsgSubscribeType.ANTI_THEFT.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_DEVICE_POWER_PROTECTION.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SWITCH_OVERHEAT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SWITCH_OVERHEAT_RELIEVE.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SENSOR_TEMP_TOO_COOL.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SENSOR_TEMP_TOO_WARM.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SENSOR_TOO_DRY.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SENSOR_TOO_HUMID.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_THERMOSTAT_RADIATOR_VALVE.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f880a[EnumMsgSubscribeType.CHARGING_PRIVACY_MODE_ENABLE.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f880a[EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f880a[EnumMsgSubscribeType.IN_APP_MARKETING.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_DOWNGRADE_HANDLED.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_DOWNGRADE_TO_HANDLE.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f880a[EnumMsgSubscribeType.FFS_NEW_DEVICE_FOUND.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f880a[EnumMsgSubscribeType.DEVICE_ACTIVITY.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_SMART_SWITCH_TRIGGERED.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_DEVICE_LOW_BATTERY.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f880a[EnumMsgSubscribeType.IOT_DEVICE_ACTIVITY.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_TRIAL_EXPIRED.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f880a[EnumMsgSubscribeType.KASA_CARE_FREE_TRIAL_ENDED.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f880a[EnumMsgSubscribeType.KASA_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f880a[EnumMsgSubscribeType.KASA_CARE_PAYMENT_FAILED.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f880a[EnumMsgSubscribeType.KASA_CARE_SUBSCRIPTION_CANCELLATION_FAILED.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_DAILY_SUMMARY_CREATED.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_DAILY_SUMMARY_CAN_CREATE.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_WEEKLY_REPORT.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f880a[EnumMsgSubscribeType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f880a[EnumMsgSubscribeType.MFA_VERIFICATION.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f880a[EnumMsgSubscribeType.ROBOT_BATTERY_EXCEPTION_EVENT.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f880a[EnumMsgSubscribeType.ROBOT_CLEAN_RELATIVE_EVENT.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f880a[EnumMsgSubscribeType.ROBOT_LOCATE_FAIL_EVENT.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f880a[EnumMsgSubscribeType.ROBOT_ISSUE_DETECTED.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f880a[EnumMsgSubscribeType.KASA_KS230_DEVICE_ABNORMAL.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f880a[EnumMsgSubscribeType.KASA_KS230_DEVICE_LOAD_ABNORMAL.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f880a[EnumMsgSubscribeType.IAC_PUSH_TASK_ID.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Intent a(Activity activity, CloudMessageBean cloudMessageBean) {
        EnumMsgSubscribeType enumMsgSubscribeTypeFromString = EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType());
        Intent intent = new Intent();
        switch (C0022a.f880a[enumMsgSubscribeTypeFromString.ordinal()]) {
            case 1:
                intent.setClass(activity, FirmwareSlideActivity.class);
                intent.putExtra("entry", StreamControlType.NOTIFICATION);
                break;
            case 2:
                intent.setClass(activity, ShareDeviceActivity.class);
                intent.putExtra("share_push_msg", true);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                if ((activity instanceof VideoPlayActivity) && ((VideoPlayActivity) activity).Si(cloudMessageBean.getDeviceId())) {
                }
                intent.setClass(activity, MainActivity.class);
                c(intent, cloudMessageBean);
                break;
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
                intent.setClass(activity, MainActivity.class);
                c(intent, cloudMessageBean);
                break;
            case 46:
            case 47:
                if (!l.d()) {
                    intent.setClass(activity, MainActivity.class);
                    c(intent, cloudMessageBean);
                    break;
                }
                break;
            case 48:
                intent.setClass(activity, MainActivity.class);
                intent.putExtra("app_marketing_source", true);
                intent.addFlags(67108864);
                break;
            case 49:
            case 50:
                intent.setClass(activity, MainActivity.class);
                intent.putExtra("app_downgrade_required", true);
                intent.addFlags(67108864);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
                if (y.r(ac0.a.h(cloudMessageBean.getDeviceId()))) {
                    intent.setClass(activity, MainActivity.class);
                    c(intent, cloudMessageBean);
                    break;
                } else if (!l.d()) {
                    intent.setClass(activity, NotificationClickLoadingActivity.class);
                    break;
                }
                break;
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
                intent.setClass(activity, BillingActivity.class);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
                if (!m.i()) {
                    intent.setClass(activity, BillingActivity.class);
                } else {
                    intent.setClass(activity, KasaCareWebActivity.class);
                }
                break;
            case 65:
            case 66:
                break;
            case 67:
                e(activity, intent, cloudMessageBean, false);
                break;
            case 68:
                e(activity, intent, cloudMessageBean, true);
                break;
            case 69:
                intent.setClass(activity, VerificationCodeBottomActivity.class);
                intent.putExtra("VERIFICATION_CODE", cloudMessageBean.getVerificationCode());
                break;
            case 70:
            case 71:
            case 72:
            case 73:
                intent.setClass(activity, MainActivity.class);
                intent.putExtra("fcm_device_id", cloudMessageBean.getDeviceId());
                intent.putExtra("fcm_event_time", cloudMessageBean.getTimestamp());
                d(intent, cloudMessageBean);
                break;
            case 74:
            case 75:
                if (cloudMessageBean.getDeviceId() == null) {
                    intent.setClass(activity, CheckKS230V2WiringActivity.class);
                } else {
                    BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(cloudMessageBean.getDeviceId()));
                    if ((baseALIoTDeviceW0 instanceof ALKasaDevice) && td0.b.f0(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext())) {
                        intent.setClass(activity, CheckKS230WiringActivity.class);
                    } else {
                        intent.setClass(activity, CheckKS230V2WiringActivity.class);
                    }
                }
                break;
            case 76:
                intent.setClass(activity, MainActivity.class);
                if (!TextUtils.isEmpty(cloudMessageBean.getTaskId())) {
                    intent.putExtra("task_id", cloudMessageBean.getTaskId());
                }
                break;
            default:
                if (!m.i()) {
                    intent.setClass(activity, NotificationCategoryListActivity.class);
                    if (!TextUtils.isEmpty(cloudMessageBean.getTaskId())) {
                        intent.putExtra(f879a, cloudMessageBean.getTaskId());
                    }
                } else {
                    intent.setClass(activity, MainActivity.class);
                }
                break;
        }
        return null;
    }

    public static boolean b(EnumMsgSubscribeType enumMsgSubscribeType) {
        if (enumMsgSubscribeType == null) {
            return false;
        }
        switch (C0022a.f880a[enumMsgSubscribeType.ordinal()]) {
        }
        return false;
    }

    public static void c(Intent intent, CloudMessageBean cloudMessageBean) {
        intent.putExtra("fcm_device_id", cloudMessageBean.getDeviceId());
        intent.putExtra("fcm_event_time", cloudMessageBean.getTimestamp());
        intent.putExtra("fcm_uuid", cloudMessageBean.getUuid());
        intent.putExtra("msg_id", cloudMessageBean.getMessageId());
        d(intent, cloudMessageBean);
    }

    private static void d(Intent intent, CloudMessageBean cloudMessageBean) {
        intent.putExtra("notification_msg_type", cloudMessageBean.getMessageType());
    }

    private static void e(Activity activity, Intent intent, CloudMessageBean cloudMessageBean, boolean z11) {
    }
}
