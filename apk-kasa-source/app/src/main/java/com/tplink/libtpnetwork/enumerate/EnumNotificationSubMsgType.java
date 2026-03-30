package com.tplink.libtpnetwork.enumerate;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumNotificationSubMsgType {
    UNKNOWN("UNKNOWN_NOTIFICATION_MSG"),
    ROBOT_BATTERY_LOW("robotBatteryLow"),
    ROBOT_BATTERY_EMPTY("robotBatteryEmpty"),
    ROBOT_CLEANING_COMPLETE("robotCleaningComplete"),
    ROBOT_CLEANING_INCOMPLETE("robotCleaningIncomplete"),
    ROBOT_NEW_AREA_DISCOVERED("robotNewAreaDiscovered"),
    ROBOT_MAP_SWITCHED("robotMapSwitched"),
    ROBOT_AUTO_CLEANING_ALARM("robotAutoCleaningAlarm"),
    ROBOT_SCHEDULE_START_FAILED("robotScheduleStartFailed"),
    ROBOT_RESTRICTED_AREA_DETECTED("robotRestrickedAreaDetected"),
    ROBOT_UNINSTALL_WATER_TANK("robotUninstallWaterTank"),
    ROBOT_CHECK_MOP_HOLDER("robotCheckMopHolder"),
    ROBOT_DUST_BAG_IS_FULL("robotDustBagIsFull"),
    ROBOT_DUST_BAG_UNINSTALLED("robotDustBagUninstalled"),
    ROBOT_CLEANING_STOPPED("robotCleaningStopped"),
    ROBOT_HEADING_HOME_STOPPED("robotHeadingHomeStopped"),
    ROBOT_RECREATING_MAP("robotRecreatingMap"),
    ROBOT_CHARGING_STATION_NOT_FOUND("robotCharingStationNotFound"),
    ROBOT_FRONT_BUMPER_STUCK("robotFrontBumperStucked"),
    ROBOT_WHEEL_STUCK("robotWheelStucked"),
    ROBOT_SIDE_WHEEL_STUCK("robotSideBrushStucked"),
    ROBOT_ROLLING_BRUSH_STUCK("robotRollingBrushStucked"),
    ROBOT_LASER_SENSOR_STUCK("robotLaserSensorStucked"),
    ROBOT_WHEEL_SUSPENDED("robotWheelSuspended"),
    ROBOT_TRAPPED("robotTrapped"),
    ROBOT_IS_TILTING("robotIsTilting"),
    ROBOT_FRONT_SENSOR_OBSTRUCTED("robotFrontSensorObstructed"),
    ROBOT_EDGE_SENSOR_OBSTRUCTED("robotEdgeSensorObstructed"),
    ROBOT_ANTI_DROP_SENSOR_OBSTRUCTED("robotAntiDropSensorObstructed"),
    ROBOT_LASER_SENSOR_OBSTRUCTED("robotLaserSensorObstructed"),
    ROBOT_SUCTION_FAN_ERROR("robotSuctionFanError"),
    ROBOT_WATER_PUMP_ERROR("robotWaterPumpError"),
    ROBOT_LASER_SENSOR_ERROR("robotLaserSensorError"),
    ROBOT_BATTERY_ERROR("robotBatteryError");

    private static final Map<String, EnumNotificationSubMsgType> typeMap = new HashMap();
    private boolean isImportMsg;
    private String name;

    static {
        for (EnumNotificationSubMsgType enumNotificationSubMsgType : values()) {
            typeMap.put(enumNotificationSubMsgType.name, enumNotificationSubMsgType);
        }
    }

    EnumNotificationSubMsgType(String str) {
        this.name = str;
        this.isImportMsg = false;
    }

    @NonNull
    public static EnumNotificationSubMsgType fromString(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return UNKNOWN;
        }
        EnumNotificationSubMsgType enumNotificationSubMsgType = typeMap.get(str);
        return enumNotificationSubMsgType != null ? enumNotificationSubMsgType : UNKNOWN;
    }

    public String getName() {
        return this.name;
    }

    public boolean isImportantMsg() {
        return this.isImportMsg;
    }

    EnumNotificationSubMsgType(String str, boolean z11) {
        this.name = str;
        this.isImportMsg = z11;
    }
}
