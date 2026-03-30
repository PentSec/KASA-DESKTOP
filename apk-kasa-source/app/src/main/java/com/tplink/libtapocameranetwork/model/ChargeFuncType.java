package com.tplink.libtapocameranetwork.model;

/* JADX INFO: loaded from: classes6.dex */
public enum ChargeFuncType {
    UNKNOWN("unknown", 0),
    CLOUD_VIDEO("CloudVideo", 1),
    MOTION_DETECTION("detection", 2),
    CAMERA_TAMPERING_DETECTION("tamperDetection", 3),
    LINE_CROSSING_DETECTION("linecrossingDetection", 4),
    AREA_INTRUSION_DETECTION("intrusionDetection", 5),
    PERSON_DETECTION("personDetection", 6),
    BABY_CRYING("babyCryDetection", 7),
    VEHICLE_DETECTION("vehicleDetection", 8),
    PET_DETECTION("petDetection", 9),
    RICH_NOTIFICATION("msgPush", 10),
    PRIVACY_MASK("blockZone", 11),
    MOTION_TRACKING("targetTrack", 12),
    BARK_DETECTION("barkDetection", 13),
    MEOW_DETECTION("meowDetection", 14),
    GLASS_DETECTION("glassDetection", 15),
    ALARM_DETECTION("alarmDetection", 16),
    EXPRESSION_DETECTION("expressionDetection", 17),
    HPR_DETECTION("hprDetection", 18);

    private String componentName;
    private Integer toWebCode;

    ChargeFuncType(String str, Integer num) {
        this.componentName = str;
        this.toWebCode = num;
    }

    public static Integer getToWebCode(String str) {
        for (ChargeFuncType chargeFuncType : values()) {
            if (chargeFuncType.getComponentName().equals(str)) {
                return chargeFuncType.toWebCode;
            }
        }
        return null;
    }

    public String getComponentName() {
        return this.componentName;
    }
}
