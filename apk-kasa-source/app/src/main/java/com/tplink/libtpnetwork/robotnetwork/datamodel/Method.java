package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplinkra.iot.device.AbstractDevice;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;

/* JADX INFO: compiled from: Method.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bc\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\be¨\u0006f"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Method;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MULTIPLE_REQUEST", "LOGIN", "HEART_BEAT", "CLOSE_DEVICE_BLE", "GET_QS_COMPONENT_LIST", "SET_LANGUAGE", "SCAN_AP_LIST", "SET_QUICK_SETUP_INFO", "SET_QUICK_SETUP_EXTRA_INFO", "GET_CONNECT_STATUS", "GET_INHERIT_INFO", "SET_INHERIT_INFO", "GET_COMPONENT_LIST", "GET_DEVICE_INFO", "SET_DEVICE_INFO", "GET_DEVICE_TIME", "SET_DEVICE_TIME", "GET_WIRELESS_CONNECTED_LIST", "SET_LED_INFO", "GET_LED_INFO", "SET_VOLUME", "GET_VOLUME", "GET_CHILD_LOCK_INFO", "SET_CHILD_LOCK_INFO", "GET_CARPET_CLEAN", "SET_CARPET_CLEAN", "GET_CONSUMABLES_INFO", "RESET_CONSUMABLES_TIME", "PLAY_POSITION_AUDIO", "PLAY_SELECT_AUDIO", "PLAY_TEST_AUDIO", "SET_DO_NOT_DISTURB", "GET_DO_NOT_DISTURB", "GET_AUTO_EMPTYING", "SET_AUTO_EMPTYING", "SET_DUST_COLLECTION_INFO", "GET_DUST_COLLECTION_INFO", "DEVICE_REBOOT", "DEVICE_RESET", "GET_AREA_UNIT", "SET_AREA_UNIT", "GET_WIRELESS_CONNECTED_STATUS", "DEL_WIRELESS_CONNECTED_ITEM", "SET_VOICE_LANGUAGE", "GET_SUPPORT_VOICE_LANGUAGE", "GET_VOICE_DOWNLOAD_STATE", "GET_CURRENT_VOICE_LANGUAGE", "ADD_SCHEDULE_RULE", "EDIT_SCHEDULE_RULE", "GET_SCHEDULE_RULES", "REMOVE_SCHEDULE_RULES", "GET_BATTERY_INFO", "GET_VAC_STATUS", "GET_CLEAN_STATUS", "GET_CLEAN_ATTR", "SET_CLEAN_ATTR", "GET_MOP_STATE", "SWITCH_FAST_MAPPING", "SET_SWITCH_CLEAN", "GET_CLEAN_INFO", "GET_ROBOT_PAUSE_TIME", "SET_SWITCH_CHARGE", "SET_SWITCH_DUST_COLLECTION", "SET_ROBOT_PAUSE", "GET_MAP_INFO", "GET_MAP_DATA", "GET_PATH_DATA", "GET_AREA_INFO", "GET_UPDATE_MAP_DATA", "START_UPDATE_MAP_DATA", "GET_CLEAN_RECORDS", "DELETE_CLEAN_RECORDS", "SET_CLEAN_RECORD", "GET_CLEAN_RECORD_EXTRA_INFO", "GET_POST_CLEAN_ATTR", "SET_POST_CLEAN_ATTR", "GET_LATEST_FIRMWARE", "FIRMWARE_UPGRADE", "GET_FIRMWARE_UPGRADE_STATE", "GET_AUTO_UPDATE_INFO", "SET_AUTO_UPDATE_INFO", "DIRECTION_CONTROL", "SET_SWEEP_WALK", "GET_SWEEP_WALK", "GET_CUSTOMIZATION_RULES_INFO", "GET_CUSTOMIZATION_RULE_DATA", "ADD_CUSTOMIZATION_RULE", "DEL_CUSTOMIZATION_RULE", "SET_MAP_INFO", "DELETE_MAP", "SET_AREA_INFO", "SET_AUTO_AREA_DATA", "METHOD_GET_CONNECT_CLOUD_STATE", "METHOD_CONNECT_CLOUD", "METHOD_ACCOUNT_SYNC", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum Method {
    MULTIPLE_REQUEST("multipleRequest"),
    LOGIN("login"),
    HEART_BEAT("heartBeat"),
    CLOSE_DEVICE_BLE("closeDeviceBLE"),
    GET_QS_COMPONENT_LIST("getQsComponentList"),
    SET_LANGUAGE("setLanguage"),
    SCAN_AP_LIST("getWirelessScanInfo"),
    SET_QUICK_SETUP_INFO("setQuickSetupInfo"),
    SET_QUICK_SETUP_EXTRA_INFO("setQuickSetupExtraInfo"),
    GET_CONNECT_STATUS(AbstractCamera.getConnectStatus),
    GET_INHERIT_INFO("getInheritInfo"),
    SET_INHERIT_INFO("setInheritInfo"),
    GET_COMPONENT_LIST("getComponentList"),
    GET_DEVICE_INFO(AbstractDevice.getDeviceInfo),
    SET_DEVICE_INFO("setDeviceInfo"),
    GET_DEVICE_TIME("getDeviceTime"),
    SET_DEVICE_TIME("setDeviceTime"),
    GET_WIRELESS_CONNECTED_LIST("getWirelessConnectedList"),
    SET_LED_INFO("setLedInfo"),
    GET_LED_INFO("getLedInfo"),
    SET_VOLUME("setVolume"),
    GET_VOLUME("getVolume"),
    GET_CHILD_LOCK_INFO("getChildLockInfo"),
    SET_CHILD_LOCK_INFO("setChildLockInfo"),
    GET_CARPET_CLEAN("getCarpetClean"),
    SET_CARPET_CLEAN("setCarpetClean"),
    GET_CONSUMABLES_INFO("getConsumablesInfo"),
    RESET_CONSUMABLES_TIME("resetConsumablesTime"),
    PLAY_POSITION_AUDIO("playPositionAudio"),
    PLAY_SELECT_AUDIO("playSelectAudio"),
    PLAY_TEST_AUDIO("playTestAudio"),
    SET_DO_NOT_DISTURB("setDoNotDisturb"),
    GET_DO_NOT_DISTURB("getDoNotDisturb"),
    GET_AUTO_EMPTYING("getAutoDustCollection"),
    SET_AUTO_EMPTYING("setAutoDustCollection"),
    SET_DUST_COLLECTION_INFO("setDustCollectionInfo"),
    GET_DUST_COLLECTION_INFO("getDustCollectionInfo"),
    DEVICE_REBOOT("deviceReboot"),
    DEVICE_RESET("deviceReset"),
    GET_AREA_UNIT("getAreaUnit"),
    SET_AREA_UNIT("setAreaUnit"),
    GET_WIRELESS_CONNECTED_STATUS("getWirelessConnectedStatus"),
    DEL_WIRELESS_CONNECTED_ITEM("delWirelessConnectedItem"),
    SET_VOICE_LANGUAGE("setVoiceLanguage"),
    GET_SUPPORT_VOICE_LANGUAGE("getSupportVoiceLanguage"),
    GET_VOICE_DOWNLOAD_STATE("getVoiceDownloadState"),
    GET_CURRENT_VOICE_LANGUAGE("getCurrentVoiceLanguage"),
    ADD_SCHEDULE_RULE("addScheduleRule"),
    EDIT_SCHEDULE_RULE("editScheduleRule"),
    GET_SCHEDULE_RULES("getScheduleRules"),
    REMOVE_SCHEDULE_RULES("removeScheduleRules"),
    GET_BATTERY_INFO("getBatteryInfo"),
    GET_VAC_STATUS("getVacStatus"),
    GET_CLEAN_STATUS("getCleanStatus"),
    GET_CLEAN_ATTR("getCleanAttr"),
    SET_CLEAN_ATTR("setCleanAttr"),
    GET_MOP_STATE("getMopState"),
    SWITCH_FAST_MAPPING("switchFastMapping"),
    SET_SWITCH_CLEAN("setSwitchClean"),
    GET_CLEAN_INFO("getCleanInfo"),
    GET_ROBOT_PAUSE_TIME("getRobotPauseTime"),
    SET_SWITCH_CHARGE("setSwitchCharge"),
    SET_SWITCH_DUST_COLLECTION("setSwitchDustCollection"),
    SET_ROBOT_PAUSE("setRobotPause"),
    GET_MAP_INFO("getMapInfo"),
    GET_MAP_DATA("getMapData"),
    GET_PATH_DATA("getPathData"),
    GET_AREA_INFO("getAreaInfo"),
    GET_UPDATE_MAP_DATA("getUpdateMapData"),
    START_UPDATE_MAP_DATA("startUpdateMapData"),
    GET_CLEAN_RECORDS("getCleanRecords"),
    DELETE_CLEAN_RECORDS("deleteCleanRecord"),
    SET_CLEAN_RECORD("setCleanRecord"),
    GET_CLEAN_RECORD_EXTRA_INFO("getCleanRecordExtraInfo"),
    GET_POST_CLEAN_ATTR("getPoseCleanAttr"),
    SET_POST_CLEAN_ATTR("setPoseCleanAttr"),
    GET_LATEST_FIRMWARE("getLatestFirmware"),
    FIRMWARE_UPGRADE("firmwareUpgrade"),
    GET_FIRMWARE_UPGRADE_STATE("getFirmwareUpgradeState"),
    GET_AUTO_UPDATE_INFO("getAutoUpdateInfo"),
    SET_AUTO_UPDATE_INFO("setAutoUpdateInfo"),
    DIRECTION_CONTROL("directionControl"),
    SET_SWEEP_WALK("setSweepWalk"),
    GET_SWEEP_WALK("getSweepWalk"),
    GET_CUSTOMIZATION_RULES_INFO("getCustomizationRulesInfo"),
    GET_CUSTOMIZATION_RULE_DATA("getCustomizationRuleData"),
    ADD_CUSTOMIZATION_RULE("addCustomizationRule"),
    DEL_CUSTOMIZATION_RULE("delCustomizationRule"),
    SET_MAP_INFO("setMapInfo"),
    DELETE_MAP("deleteMap"),
    SET_AREA_INFO("setAreaInfo"),
    SET_AUTO_AREA_DATA("setAutoAreaData"),
    METHOD_GET_CONNECT_CLOUD_STATE("get_connect_cloud_state"),
    METHOD_CONNECT_CLOUD("connect_cloud"),
    METHOD_ACCOUNT_SYNC(AbstractSmartDevice.accountSync);

    private final String value;

    Method(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
