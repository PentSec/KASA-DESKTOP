package com.tplink.libtpnetwork.enumerate;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumNotificationMsgType {
    UNKNOWN("UNKNOWN_NOTIFICATION_MSG"),
    SHARE_LAUNCH(NotificationMsgBean.MsgType.SHARE_LAUNCH, true),
    NEW_FIRMWARE(NotificationMsgBean.MsgType.NEW_FIRMWARE, true),
    MOTION(NotificationMsgBean.MsgType.MOTION),
    AUDIO(NotificationMsgBean.MsgType.AUDIO),
    CRYING(NotificationMsgBean.MsgType.CRYING),
    FFS_NEW_DEVICE_FOUND("tapoFfsNewDeviceFound"),
    DEVICE_ACTIVITY("smartTapoDeviceActivity"),
    PERSON_DETECTED(NotificationMsgBean.MsgType.PERSON_DETECTED),
    PERSON_ENHANCED(NotificationMsgBean.MsgType.PERSON_ENHANCED),
    SD_NEED_INITIALIZATION("tapoCameraSDNeedInitialization"),
    SD_INSUFFICIENT_STORAGE("tapoCameraSDInsufficientStorage"),
    AREA_INTRUSION_DETECTION("tapoCameraAreaIntrusionDetection"),
    LINE_CROSSING_DETECTION("tapoCameraLinecrossingDetection"),
    CAMERA_TAMPERING("tapoCameraCameraTampering"),
    GLASS_DETECTION("tapoGlassBreakingDetected"),
    SMOKE_ALARM_DETECTION("tapoSmokeAlarmDetected"),
    MEOW_DETECTION("tapoMeowDetected"),
    BARK_DETECTION("tapoBarkDetected"),
    TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS("TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS"),
    TAPO_CARE_TRIAL_EXPIRED("TAPO_CARE_TRIAL_EXPIRED"),
    TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS("TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS"),
    TAPO_CARE_SUBSCRIPTION_EXPIRED("TAPO_CARE_SUBSCRIPTION_EXPIRED"),
    TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED("TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED"),
    TAPO_HUB_TRIGGERED("tapoHubTriggered"),
    TAPO_CONTACT_SENSOR_TRIGGERED("tapoContactSensorTriggered"),
    TAPO_MOTION_SENSOR_TRIGGERED("tapoMotionSensorTriggered"),
    TAPO_SMART_BUTTON_TRIGGERED("tapoSmartButtonTriggered"),
    TAPO_SMART_SWITCH_TRIGGERED("tapoSmartSwitchTriggered"),
    TAPO_THERMOSTAT_RADIATOR_VALVE("tapoThermostatRadiatorValve", true),
    TAPO_DEVICE_LOW_BATTERY("tapoDeviceLowBattery", true),
    TAPO_SENSOR_FREQUENTLY_TRIGGERED("tapoSensorFrequentlyTriggered"),
    BRAND_PROMOTION("brandPromotion"),
    MARKET_PROMOTION("marketPromotion"),
    ANNOUNCEMENT("announcement"),
    USER_RESEARCH("userResearch"),
    TAPO_DEVICE_OVERHEAT("tapoDeviceOverheat", true),
    TAPO_DEVICE_OVERHEAT_RELIEVE("tapoDeviceOverheatRelieve"),
    TAPO_DAILY_SUMMARY_CREATED("videosummaryGenerated"),
    TAPO_DAILY_SUMMARY_CAN_CREATE("videosummaryCanCreateFromClips"),
    TAPO_CARE_WEEKLY_REPORT("tapoCareWeeklyReport"),
    TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE("tapoCareWeeklyReportNewFeature"),
    CAMERA_BATTERY_EMPTY("BatteryEmpty", true),
    CAMERA_BATTERY_FULLY_CHARGED("BatteryFullyCharged"),
    CAMERA_POWER_SAVING_MODE_ENABLED("PowerSavingModeEnabled", true),
    CAMERA_LOW_BATTERY("CameraLowBattery", true),
    PET_DETECTED("PetDetected"),
    VEHICLE_DETECTED("VehicleDetected"),
    DELIVER_PACKAGE_DETECTED("deliverPackageDetected"),
    PICK_UP_PACKAGE_DETECTED("pickUpPackageDetected"),
    ANTI_THEFT("antiTheft"),
    RING_EVENT("ringEvent"),
    MISS_RING_EVENT("missRingEvent"),
    TAPO_SENSOR_WATER_LEAK_DETECTED("tapoSensorWaterLeakDetected"),
    TAPO_SENSOR_WATER_LEAK_SOLVED("tapoSensorWaterLeakSolved"),
    TAPO_SENSOR_TEMP_TOO_WARM("tapoSensorTempTooWarm"),
    TAPO_SENSOR_TEMP_TOO_COOL("tapoSensorTempTooCool"),
    TAPO_SENSOR_TOO_HUMID("tapoSensorTooHumid"),
    TAPO_SENSOR_TOO_DRY("tapoSensorTooDry"),
    CHARGING_PRIVACY_MODE_ENABLE("lensMaskChargingEnabled"),
    TAPO_DEVICE_POWER_PROTECTION("tapoDevicePowerProtection"),
    TP_SIMPLE_SETUP("tpSimpleSetup"),
    OTHER("other"),
    ROBOT_BATTERY_EXCEPTION_EVENT("robotBatteryExceptionEvent"),
    ROBOT_CLEAN_RELATIVE_EVENT("robotCleanRelativeEvent"),
    ROBOT_LOCATE_FAIL_EVENT("robotLocateFailEvent"),
    ROBOT_ISSUE_DETECTED("robotIssueDetected"),
    KASA_CARE_FREE_TRIAL_ENDED("kasaCareFreeTrialEnded"),
    KASA_CARE_SUBSCRIPTION_EXPIRED("kasaCareSubscriptionExpired"),
    KASA_CARE_PAYMENT_FAILED("kasaCarePaymentFailed"),
    KASA_CARE_SUBSCRIPTION_CANCELLATION_FAILED("kasaCareSubscriptionCancellationFailed"),
    IOT_DEVICE_ACTIVITY("iotDeviceActivity"),
    IOT_DEVICE_MANUAL_RECORDING("iotDeviceManualRecording"),
    IOT_DEVICE_TAMPERED("iotDeviceTampered"),
    IOT_DEVICE_TRANSACTION_TIMEOUT("iotDeviceTransactionTimeout"),
    IOT_DOOR_BELL_RING("iotDoorBellRing"),
    IOT_DEVICE_TEMP_OVERHEAT("iotDeviceTempOverheat"),
    IOT_DEVICE_VIDEO_SUMMARY("iotDeviceVideoSummary");

    private static final Map<String, EnumNotificationMsgType> typeMap = new HashMap();
    private boolean isImportMsg;
    private String name;

    static {
        for (EnumNotificationMsgType enumNotificationMsgType : values()) {
            typeMap.put(enumNotificationMsgType.name, enumNotificationMsgType);
        }
    }

    EnumNotificationMsgType(String str) {
        this.name = str;
        this.isImportMsg = false;
    }

    @NonNull
    public static EnumNotificationMsgType fromString(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return UNKNOWN;
        }
        EnumNotificationMsgType enumNotificationMsgType = typeMap.get(str);
        return enumNotificationMsgType != null ? enumNotificationMsgType : UNKNOWN;
    }

    public String getName() {
        return this.name;
    }

    public boolean isImportantMsg() {
        return this.isImportMsg;
    }

    EnumNotificationMsgType(String str, boolean z11) {
        this.name = str;
        this.isImportMsg = z11;
    }
}
