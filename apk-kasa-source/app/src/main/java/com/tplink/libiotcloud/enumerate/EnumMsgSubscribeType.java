package com.tplink.libiotcloud.enumerate;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumMsgSubscribeType {
    ALL(1, "all"),
    NEW_FIRMWARE(1, NotificationMsgBean.MsgType.NEW_FIRMWARE),
    DEVICE_SHARE(2, NotificationMsgBean.MsgType.SHARE_LAUNCH),
    CAMERA_MOTION(3, NotificationMsgBean.MsgType.MOTION),
    CAMERA_AUDIO(4, NotificationMsgBean.MsgType.AUDIO),
    CAMERA_CRYING(5, NotificationMsgBean.MsgType.CRYING),
    IN_APP_MARKETING(6, "in_app_marketing"),
    FFS_NEW_DEVICE_FOUND(7, "tapoFfsNewDeviceFound"),
    DEVICE_ACTIVITY(8, "smartTapoDeviceActivity"),
    CAMERA_SD_NEED_INITIALIZATION(9, "tapoCameraSDNeedInitialization"),
    CAMERA_SD_INSUFFICIENT_STORAGE(10, "tapoCameraSDInsufficientStorage"),
    CAMERA_AREA_INTRUSION_DETECTION(11, "tapoCameraAreaIntrusionDetection"),
    CAMERA_LINE_CROSSING_DETECTION(12, "tapoCameraLinecrossingDetection"),
    CAMERA_TAMPERING(13, "tapoCameraCameraTampering"),
    CAMERA_PERSON_DETECTED(14, NotificationMsgBean.MsgType.PERSON_DETECTED),
    CAMERA_PERSON_ENHANCED(15, NotificationMsgBean.MsgType.PERSON_ENHANCED),
    TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS(16, "TAPO_CARE_TRIAL_EXPIRING_IN_3_DAYS"),
    TAPO_CARE_TRIAL_EXPIRED(17, "TAPO_CARE_TRIAL_EXPIRED"),
    TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS(18, "TAPO_CARE_SUBSCRIPTION_EXPIRING_IN_3_DAYS"),
    TAPO_CARE_SUBSCRIPTION_EXPIRED(19, "TAPO_CARE_SUBSCRIPTION_EXPIRED"),
    TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED(20, "TAPO_CARE_SUBSCRIPTION_PAYMENT_FAILED"),
    TAPO_CARE_DOWNGRADE_TO_HANDLE(21, "tapoCareSubscriptionDowngradePreference"),
    TAPO_CARE_DOWNGRADE_HANDLED(22, "tapoCareSubscriptionDowngradeActivated"),
    IAC_PUSH_TASK_ID(23, "pushWithTaskId"),
    TAPO_HUB_TRIGGERED(24, "tapoHubTriggered"),
    TAPO_CONTACT_SENSOR_TRIGGERED(25, "tapoContactSensorTriggered"),
    TAPO_MOTION_SENSOR_TRIGGERED(26, "tapoMotionSensorTriggered"),
    TAPO_SMART_BUTTON_TRIGGERED(27, "tapoSmartButtonTriggered"),
    TAPO_SMART_SWITCH_TRIGGERED(28, "tapoSmartSwitchTriggered"),
    TAPO_THERMOSTAT_RADIATOR_VALVE(29, "tapoThermostatRadiatorValve"),
    TAPO_DEVICE_LOW_BATTERY(30, "tapoDeviceLowBattery"),
    TAPO_SENSOR_FREQUENTLY_TRIGGERED(31, "tapoSensorFrequentlyTriggered"),
    KASA_CARE_FREE_TRIAL_ENDED(32, "kasaCareFreeTrialEnded"),
    KASA_CARE_SUBSCRIPTION_EXPIRED(33, "kasaCareSubscriptionExpired"),
    KASA_CARE_PAYMENT_FAILED(34, "kasaCarePaymentFailed"),
    KASA_CARE_SUBSCRIPTION_CANCELLATION_FAILED(35, "kasaCareSubscriptionCancellationFailed"),
    IOT_DEVICE_ACTIVITY(36, "iotDeviceActivity"),
    IOT_DEVICE_MANUAL_RECORDING(37, "iotDeviceManualRecording"),
    IOT_DEVICE_TAMPERED(38, "iotDeviceTampered"),
    IOT_DEVICE_TRANSACTION_TIMEOUT(39, "iotDeviceTransactionTimeout"),
    IOT_DOOR_BELL_RING(40, "iotDoorBellRing"),
    IOT_DEVICE_MOTION_TRIGGERED_STOP(40, "iotDeviceMotionTriggeredStop"),
    IOT_DEVICE_TRIGGER_STOP(40, "iotDeviceTriggerStop"),
    IOT_DEVICE_LOCK(40, "iotDeviceLock"),
    IOT_DEVICE_UNLOCK(40, "iotDeviceUnlock"),
    IOT_DEVICE_LOCKING(40, "iotDeviceLocking"),
    IOT_DEVICE_UNLOCKING(40, "iotDeviceUnlocking"),
    IOT_DEVICE_UNKNOWN(40, "iotDeviceUnknown"),
    IOT_DEVICE_TEMP_OVERHEAT(41, "iotDeviceTempOverheat"),
    IOT_DEVICE_VIDEO_SUMMARY(42, "iotDeviceVideoSummary"),
    TAPO_DAILY_SUMMARY_CREATED(43, "videosummaryGenerated"),
    TAPO_DAILY_SUMMARY_CAN_CREATE(44, "videosummaryCanCreateFromClips"),
    TAPO_CARE_WEEKLY_REPORT(45, "tapoCareWeeklyReport"),
    TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE(46, "tapoCareWeeklyReportNewFeature"),
    GLASS_DETECTION(47, "tapoGlassBreakingDetected"),
    MEOW_DETECTION(37, "tapoMeowDetected"),
    BARK_DETECTION(38, "tapoBarkDetected"),
    SMOKE_ALARM_DETECTION(39, "tapoSmokeAlarmDetected"),
    CAMERA_BATTERY_EMPTY(40, "BatteryEmpty"),
    CAMERA_BATTERY_FULLY_CHARGED(41, "BatteryFullyCharged"),
    CAMERA_POWER_SAVING_MODE_ENABLED(42, "PowerSavingModeEnabled"),
    CAMERA_LOW_BATTERY(43, "CameraLowBattery"),
    CAMERA_PET_DETECTED(44, "PetDetected"),
    CAMERA_VEHICLE_DETECTED(45, "VehicleDetected"),
    TAPO_DEVICE_OVERHEAT(46, "tapoDeviceOverheat"),
    TAPO_DEVICE_OVERHEAT_RELIEVE(47, "tapoDeviceOverheatRelieve"),
    MFA_VERIFICATION(48, "verification"),
    TAPO_WATER_LEAK_SENSOR_TRIGGERED(43, "tapoSensorWaterLeakDetected"),
    TAPO_WATER_LEAN_SENSOR_SOLVED(44, "tapoSensorWaterLeakSolved"),
    TAPO_SENSOR_TEMP_TOO_WARM(45, "tapoSensorTempTooWarm"),
    TAPO_SENSOR_TEMP_TOO_COOL(46, "tapoSensorTempTooCool"),
    TAPO_SENSOR_TOO_HUMID(47, "tapoSensorTooHumid"),
    TAPO_SENSOR_TOO_DRY(48, "tapoSensorTooDry"),
    TAPO_SWITCH_OVERHEAT(49, "tapoSwitchOverheat"),
    TAPO_SWITCH_OVERHEAT_RELIEVE(50, "tapoSwitchOverheatRelieve"),
    CHARGING_PRIVACY_MODE_ENABLE(49, "lensMaskChargingEnabled"),
    DELIVER_PACKAGE_DETECTED(50, "deliverPackageDetected"),
    PICK_UP_PACKAGE_DETECTED(51, "pickUpPackageDetected"),
    ANTI_THEFT(52, "antiTheft"),
    RING_EVENT(53, "ringEvent"),
    MISS_RING_EVENT(54, "missRingEvent"),
    TAPO_DEVICE_POWER_PROTECTION(51, "tapoDevicePowerProtection"),
    KASA_KS230_DEVICE_ABNORMAL(34, "iotDeviceAbnormal"),
    KASA_KS230_DEVICE_LOAD_ABNORMAL(35, "iotDeviceLoadAbnormal"),
    UNKNOWN(100, "unknown"),
    ROBOT_BATTERY_EXCEPTION_EVENT(52, "robotBatteryExceptionEvent"),
    ROBOT_CLEAN_RELATIVE_EVENT(53, "robotCleanRelativeEvent"),
    ROBOT_LOCATE_FAIL_EVENT(54, "robotLocateFailEvent"),
    ROBOT_ISSUE_DETECTED(55, "robotIssueDetected");

    private static Map<String, EnumMsgSubscribeType> stringToEnum = new HashMap();
    private String name;
    private int value;

    static {
        for (EnumMsgSubscribeType enumMsgSubscribeType : values()) {
            stringToEnum.put(enumMsgSubscribeType.getName(), enumMsgSubscribeType);
        }
    }

    EnumMsgSubscribeType(int i11, String str) {
        this.value = i11;
        this.name = str;
    }

    public static EnumMsgSubscribeType fromString(String str) {
        return TextUtils.isEmpty(str) ? UNKNOWN : stringToEnum.get(str) == null ? UNKNOWN : stringToEnum.get(str);
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return getName();
    }
}
