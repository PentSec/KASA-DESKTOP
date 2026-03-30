package com.tplink.libtapocameranetwork.model;

import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public enum ComponentType {
    UNKNOWN("unknown", null),
    SD_CARD("sdCard", Arrays.asList(1, 2)),
    TIME_ZONE(Location.TIMEZONE, Collections.singletonList(1)),
    SYSTEM("system", Arrays.asList(1, 2, 3, 4)),
    LED("led", Collections.singletonList(1)),
    PLAYBACK("playback", Arrays.asList(1, 2, 3, 4)),
    DETECTION("detection", Arrays.asList(1, 2, 3)),
    ALERT("alert", Arrays.asList(1, 2)),
    FIRMWARE("firmware", Arrays.asList(1, 2)),
    ACCOUNT("account", Collections.singletonList(1)),
    QUICK_SETUP("quickSetup", Collections.singletonList(1)),
    PTZ("ptz", Collections.singletonList(1)),
    VIDEO("video", Arrays.asList(1, 2, 3)),
    LEN_MASK("lensMask", Arrays.asList(1, 2)),
    LIGHT_FREQUENCY("lightFrequency", Arrays.asList(1, 2)),
    DAY_NIGHT_MODE("dayNightMode", Collections.singletonList(1)),
    OSD("osd", Arrays.asList(1, 2)),
    RECORD("record", Collections.singletonList(1)),
    VIDEO_ROTATION("videoRotation", Collections.singletonList(1)),
    AUDIO("audio", Arrays.asList(1, 2, 3)),
    DIAGNOSE("diagnose", Collections.singletonList(1)),
    LDC("ldc", Collections.singletonList(1)),
    MSG_PUSH("msgPush", Arrays.asList(2, 3)),
    DEVICE_SHARE("deviceShare", Collections.singletonList(1)),
    TAMPER_DETECTION("tamperDetection", Collections.singletonList(1)),
    INTRUSION_DETECTION("intrusionDetection", Collections.singletonList(2)),
    LINE_CROSSING_DETECTION("linecrossingDetection", Collections.singletonList(2)),
    PERSON_DETECTION("personDetection", Arrays.asList(1, 2)),
    TAPO_CARE("tapoCare", Collections.singletonList(1)),
    BABY_CRYING_DETECTION("babyCryDetection", Collections.singletonList(1)),
    BLOCK_ZONE("blockZone", Collections.singletonList(1)),
    TARGET_TRACK("targetTrack", Collections.singletonList(1)),
    AI_DETECTION("aiDetection", Collections.singletonList(1)),
    NIGHT_VISION_MODE("nightVisionMode", Arrays.asList(1, 2, 3)),
    IOT_CLOUD("iotCloud", Collections.singletonList(1)),
    UPNPC("upnpc", Collections.singletonList(2)),
    PATROL("patrol", Collections.singletonList(1)),
    BARK_DETECTION("barkDetection", Collections.singletonList(1)),
    MEOW_DETECTION("meowDetection", Collections.singletonList(1)),
    GLASS_DETECTION("glassDetection", Collections.singletonList(1)),
    ALARM_DETECTION("alarmDetection", Collections.singletonList(1)),
    EXPRESSION_DETECTION("expressionDetection", Collections.singletonList(1)),
    HPR_DETECTION("hprDetection", Collections.singletonList(1)),
    NEED_SUBSCRIPTION_SERVICE_LIST("needSubscriptionServiceList", Collections.singletonList(1)),
    DATE_TIME("dateTime", Collections.singletonList(1)),
    SIREN(AbstractSiren.MODULE, Collections.singletonList(1)),
    CHILD_CONTROL("childControl", Collections.singletonList(1)),
    DOORBELL("doorbell", Collections.singletonList(1)),
    DEVICE_LOAD("deviceLoad", Collections.singletonList(1)),
    HUB_RECORD("hubRecord", Collections.singletonList(1)),
    CHILD_QUICK_SETUP("childQuickSetup", Collections.singletonList(1)),
    CHILD_INHERIT("childInherit", Collections.singletonList(1)),
    BAT_CAM_SYSTEM("batCamSystem", Collections.singletonList(1)),
    BAT_CAM_ALARM("batCamAlarm", Arrays.asList(1, 2)),
    CLIPS("clips", Collections.singletonList(1)),
    BATTERY("battery", Arrays.asList(1, 2)),
    PET_DETECTION("petDetection", Collections.singletonList(1)),
    VEHICLE_DETECTION("vehicleDetection", Collections.singletonList(1)),
    PACKAGE_DETECTION("packageDetection", Collections.singletonList(1)),
    BAT_CAM_OSD("batCamOsd", Collections.singletonList(1)),
    PIR("pir", Collections.singletonList(1)),
    WHITE_LAMP("whiteLamp", Collections.singletonList(1)),
    INF_LAMP("infLamp", Collections.singletonList(1)),
    PANORAMIC_VIEW("panoramicView", Collections.singletonList(1)),
    MARKER_BOX("markerBox", Collections.singletonList(1)),
    DN_SWITCH_MODE("dnSwitchMode", Collections.singletonList(1)),
    FLOOD_LIGHT("floodlight", Collections.singletonList(1)),
    WAKE_UP("wakeUp", Collections.singletonList(1)),
    RING("ring", Collections.singletonList(1)),
    ANTI_THEFT("antiTheft", Collections.singletonList(1)),
    QUICK_RESPONSE("quickResponse", Collections.singletonList(1)),
    DOORBELL_NIGHT_VISION("doorbellNightVision", Collections.singletonList(1)),
    RECORD_DOWNLOAD("recordDownload", Collections.singletonList(1)),
    PRE_WAKE_UP("preWakeUp", Collections.singletonList(1)),
    BAT_CAM_PRE_RELAY("batCamPreRelay", Collections.singletonList(1)),
    BAT_CAM_NODE_RELAY("batCamNodeRelay", Collections.singletonList(1)),
    BAT_CAM_P2P_NEED_END("batCamP2pNeedEnd", Collections.singletonList(1)),
    NVMP("nvmp", Collections.singletonList(1)),
    DARK_LIGHT_NIGHT_VISION("darkLightNightVision", Collections.singletonList(1)),
    NONE("null", Collections.singletonList(0));

    private List<Integer> appSupportVersions;
    private String componentName;

    ComponentType(String str, List list) {
        this.componentName = str;
        this.appSupportVersions = list;
    }

    public static ComponentType fromComponentName(String str) {
        for (ComponentType componentType : values()) {
            if (componentType.getComponentName().equals(str)) {
                return componentType;
            }
        }
        return UNKNOWN;
    }

    public String getComponentName() {
        return this.componentName;
    }

    public boolean isTargetComponentVersionAPPSupport(Integer num) {
        List<Integer> list = this.appSupportVersions;
        return list != null && list.contains(num);
    }
}
