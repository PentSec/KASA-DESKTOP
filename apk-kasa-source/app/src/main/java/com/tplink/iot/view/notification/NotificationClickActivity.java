package com.tplink.iot.view.notification;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.firebase.CloudMessageBean;
import com.tplink.iot.view.welcome.StartupActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import org.json.JSONException;
import xc0.b;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationClickActivity extends AppCompatActivity {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55504a;

        static {
            int[] iArr = new int[EnumMsgSubscribeType.values().length];
            f55504a = iArr;
            try {
                iArr[EnumMsgSubscribeType.CAMERA_MOTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_CRYING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_AREA_INTRUSION_DETECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_LINE_CROSSING_DETECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_TAMPERING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_PERSON_DETECTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_PERSON_ENHANCED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f55504a[EnumMsgSubscribeType.IOT_DEVICE_MANUAL_RECORDING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f55504a[EnumMsgSubscribeType.IOT_DOOR_BELL_RING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_HUB_TRIGGERED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_MOTION_SENSOR_TRIGGERED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_CONTACT_SENSOR_TRIGGERED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_SMART_BUTTON_TRIGGERED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_WATER_LEAN_SENSOR_SOLVED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_WATER_LEAK_SENSOR_TRIGGERED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_DEVICE_OVERHEAT.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_DEVICE_OVERHEAT_RELIEVE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_DEVICE_POWER_PROTECTION.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_SWITCH_OVERHEAT.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_SWITCH_OVERHEAT_RELIEVE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f55504a[EnumMsgSubscribeType.MEOW_DETECTION.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f55504a[EnumMsgSubscribeType.BARK_DETECTION.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f55504a[EnumMsgSubscribeType.GLASS_DETECTION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f55504a[EnumMsgSubscribeType.SMOKE_ALARM_DETECTION.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_BATTERY_EMPTY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_BATTERY_FULLY_CHARGED.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_POWER_SAVING_MODE_ENABLED.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_LOW_BATTERY.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_PET_DETECTED.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CAMERA_VEHICLE_DETECTED.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f55504a[EnumMsgSubscribeType.PICK_UP_PACKAGE_DETECTED.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f55504a[EnumMsgSubscribeType.DELIVER_PACKAGE_DETECTED.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f55504a[EnumMsgSubscribeType.RING_EVENT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f55504a[EnumMsgSubscribeType.MISS_RING_EVENT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f55504a[EnumMsgSubscribeType.ANTI_THEFT.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f55504a[EnumMsgSubscribeType.CHARGING_PRIVACY_MODE_ENABLE.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_SENSOR_TOO_HUMID.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_SENSOR_TOO_DRY.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_SENSOR_TEMP_TOO_COOL.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_SENSOR_TEMP_TOO_WARM.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_THERMOSTAT_RADIATOR_VALVE.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_DAILY_SUMMARY_CREATED.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_DAILY_SUMMARY_CAN_CREATE.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_CARE_WEEKLY_REPORT.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f55504a[EnumMsgSubscribeType.MFA_VERIFICATION.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f55504a[EnumMsgSubscribeType.KASA_KS230_DEVICE_ABNORMAL.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f55504a[EnumMsgSubscribeType.KASA_KS230_DEVICE_LOAD_ABNORMAL.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f55504a[EnumMsgSubscribeType.ROBOT_BATTERY_EXCEPTION_EVENT.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f55504a[EnumMsgSubscribeType.ROBOT_CLEAN_RELATIVE_EVENT.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f55504a[EnumMsgSubscribeType.ROBOT_LOCATE_FAIL_EVENT.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f55504a[EnumMsgSubscribeType.ROBOT_ISSUE_DETECTED.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_CARE_TRIAL_EXPIRED.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_EXPIRED.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f55504a[EnumMsgSubscribeType.TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
        }
    }

    private void eh(Activity activity, CloudMessageBean cloudMessageBean) {
        if (!(k.a() != 0)) {
            hh(activity, cloudMessageBean);
            return;
        }
        Intent intentA = ax.a.a(activity, cloudMessageBean);
        if (intentA != null) {
            startActivity(intentA);
        }
        finish();
    }

    private CloudMessageBean fh(Intent intent) {
        String strJh;
        String strKh = "";
        String strGh = gh(intent, "msgId", "");
        String strGh2 = gh(intent, FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "");
        String strGh3 = gh(intent, FirebaseAnalytics.Param.CONTENT, "");
        String strGh4 = gh(intent, "msgType", "");
        String strGh5 = gh(intent, "time", "");
        gh(intent, "deviceCount", String.valueOf(0));
        String strGh6 = gh(intent, "userName", "");
        String strGh7 = gh(intent, "deviceId", "");
        String strGh8 = gh(intent, "imgUrl", "");
        String strGh9 = gh(intent, "alias", "");
        String strGh10 = gh(intent, "uuid", "");
        String strGh11 = gh(intent, "iac", "");
        String strGh12 = gh(intent, "summaryDate", "");
        String strGh13 = gh(intent, "date", "");
        String strGh14 = gh(intent, "code", "");
        if (TextUtils.isEmpty(strGh11) || TextUtils.isEmpty(jh(strGh11))) {
            strJh = strGh4;
        } else {
            strJh = jh(strGh11);
            strKh = kh(strGh11, strJh);
        }
        CloudMessageBean cloudMessageBean = new CloudMessageBean(strGh, strJh, strGh5);
        cloudMessageBean.setTitle(strGh2);
        cloudMessageBean.setContent(strGh3);
        cloudMessageBean.setUserName(strGh6);
        cloudMessageBean.setDeviceId(strGh7);
        cloudMessageBean.setImgUrl(strGh8);
        cloudMessageBean.setAlias(strGh9);
        cloudMessageBean.setUuid(strGh10);
        cloudMessageBean.setTaskId(strKh);
        cloudMessageBean.setSummaryDate(strGh12);
        cloudMessageBean.setDate(strGh13);
        cloudMessageBean.setVerificationCode(strGh14);
        return cloudMessageBean;
    }

    private String gh(Intent intent, String str, String str2) {
        String stringExtra;
        return (intent == null || !intent.hasExtra(str) || (stringExtra = intent.getStringExtra(str)) == null) ? str2 : stringExtra;
    }

    private void hh(Context context, CloudMessageBean cloudMessageBean) {
        Intent intent = new Intent();
        intent.setClass(context, StartupActivity.class);
        intent.setFlags(268435456);
        if (!TextUtils.isEmpty(cloudMessageBean.getTaskId())) {
            intent.putExtra("task_id", cloudMessageBean.getTaskId());
        }
        qb0.a.b("cloudMessageBean.getMessageType() = " + cloudMessageBean.getMessageType());
        switch (a.f55504a[EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType()).ordinal()]) {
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
                mh(intent, cloudMessageBean);
                break;
            case 47:
            case 48:
                ph(intent, cloudMessageBean);
                break;
            case 49:
                ph(intent, cloudMessageBean);
                break;
            case 50:
                lh(intent, cloudMessageBean);
                break;
            case 51:
            case 52:
                nh(intent, cloudMessageBean);
                break;
            case 53:
            case 54:
            case 55:
            case 56:
                intent.putExtra("fcm_device_id", cloudMessageBean.getDeviceId());
                intent.putExtra("fcm_event_time", cloudMessageBean.getTimestamp());
                oh(intent, cloudMessageBean);
                break;
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
                oh(intent, cloudMessageBean);
                break;
        }
        context.startActivity(intent);
        finish();
        overridePendingTransition(0, 0);
    }

    private void ih() {
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        CloudMessageBean cloudMessageBeanFh = fh(intent);
        if (TextUtils.isEmpty(cloudMessageBeanFh.getMessageType())) {
            finish();
        } else {
            qb0.a.d("NotificationClick", b.i(cloudMessageBeanFh));
            eh(this, cloudMessageBeanFh);
        }
    }

    public static String jh(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new org.json.b(str).optString("msgType", "");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static String kh(String str, String str2) {
        if (TextUtils.isEmpty(str) || !"pushWithTaskId".equals(str2)) {
            return "";
        }
        try {
            return new org.json.b(str).optString("taskId", "");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    private void lh(Intent intent, CloudMessageBean cloudMessageBean) {
        intent.putExtra("fcm_verification_code", cloudMessageBean.getVerificationCode());
        oh(intent, cloudMessageBean);
    }

    private void mh(Intent intent, CloudMessageBean cloudMessageBean) {
        intent.putExtra("fcm_device_id", cloudMessageBean.getDeviceId());
        intent.putExtra("fcm_event_time", cloudMessageBean.getTimestamp());
        intent.putExtra("fcm_uuid", cloudMessageBean.getUuid());
        intent.putExtra("msg_id", cloudMessageBean.getMessageId());
        oh(intent, cloudMessageBean);
    }

    private void nh(Intent intent, CloudMessageBean cloudMessageBean) {
        intent.putExtra("fcm_device_id", cloudMessageBean.getDeviceId());
        intent.putExtra("fcm_event_time", cloudMessageBean.getTimestamp());
        oh(intent, cloudMessageBean);
    }

    private static void oh(Intent intent, CloudMessageBean cloudMessageBean) {
        intent.putExtra("notification_msg_type", cloudMessageBean.getMessageType());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        qb0.a.d("notification process: ", "clicked");
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setContentView(R.layout.activity_notification_click);
        ih();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    private void ph(Intent intent, CloudMessageBean cloudMessageBean) {
    }
}
