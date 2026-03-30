package com.tplink.libtpnetwork.enumerate;

import com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumFeatureType {
    ON_OFF_GRADUALLY("onOffGradually"),
    LED_MODE("ledMode"),
    TRIGGER_CONFIG("triggerConfig"),
    ON_OFF_DELAY("onOffDelay"),
    DOUBLE_CLICK_CONFIG("doubleClickConfig"),
    AUTO_UPDATE_MODE("autoUpdateMode"),
    SEGMENT_CONFIG("segmentConfig"),
    FROST_PROTECTION_CONFIG("frostProtectionConfig"),
    CHILD_PROTECTION_MODE("childProtectionMode"),
    TEMPERATURE_RANGE("temperatureRange"),
    WINDOW_OPEN_DETECTION("windowOpenDetection"),
    TEMPERATURE_CORRECTION("temperatureCorrection"),
    AUTO_REMOVE_SCALE("autoRemoveScale"),
    SHUTDOWN_MODE("shutDownMode"),
    EARLY_START("earlyStart"),
    BATTERY_DETECTION("batteryDetection"),
    MUSIC_RHYTHM_GLOBAL_CONFIG("musicRhythmGlobalConfig"),
    MUSIC_RHYTHM_CRYPTO("musicRhythmCrypto"),
    AUTO_OFF_CONFIG("autoOffConfig"),
    ALARMER_CONFIG("alarmerConfig"),
    ALARM_CONFIG("alarmConfig"),
    CALIBRATE_BRIGHTNESS(AbstractDimmableSmartSwitch.calibrateBrightness),
    COMFORT_TEMPERATURE_CONFIG("comfortTemperatureConfig"),
    COMFORT_HUMIDITY_CONFIG("comfortHumidityConfig"),
    SET_TEMP_HUMIDITY_NOTIFICATION("setTempHumidityNotification"),
    PROTECTION_POWER("protectionPower"),
    ELECTRICITY_PRICE_CONFIG("electricityPriceConfig"),
    CURRENT_POWER("currentPower"),
    MAX_POWER("maxPower"),
    AUTO_LIGHT_CONTROL_CONFIG("autoLightControlConfig"),
    REPORT_MODE("reportMode"),
    BOOST_MODE("boostMode"),
    HOLD_ON_MODE("holdOn"),
    TEMP_HUMIDITY_RECORDS("tempHumidityRecords"),
    SCREEN_CONFIG("screenConfig"),
    NIGHT_MODE("nightMode"),
    SMART_CONTROL_CONFIG("smartControlConfig"),
    SLEEP_MODE_CONFIG("sleepModeConfig"),
    DIMMER_CUSTOM_ACTION("dimmerCustomAction"),
    BOUND_DEVICE_INFO("boundDeviceInfo"),
    HIDDEN_STATUS_INFO("hidden");

    private String name;

    EnumFeatureType(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.name;
    }
}
