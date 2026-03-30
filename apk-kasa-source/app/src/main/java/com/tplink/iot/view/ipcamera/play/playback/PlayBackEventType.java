package com.tplink.iot.view.ipcamera.play.playback;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapocameranetwork.model.ComponentType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public enum PlayBackEventType {
    TIMING(1, "1"),
    MOTION(2, ExifInterface.GPS_MEASUREMENT_2D),
    TAMPER(3, ExifInterface.GPS_MEASUREMENT_3D),
    LINECROSS(4, "4"),
    AREAINTRUSION(5, "5"),
    HUMAN(6, "6"),
    BABYCRY(7, "7"),
    VEHICLE(8, "8"),
    PET(9, "9"),
    RINGALARM(10, "10"),
    ALARMBARK(11, "11"),
    ALARMMEOW(12, "12"),
    ALARMGLASS(13, "13"),
    ALARMSMOKE(14, "14"),
    DELIVERPACKAGE(15, "15"),
    PICKUPPACKAGE(16, "16"),
    DOLLBELLRINGMISSED(17, "17"),
    DOLLBELLRINGANSWERED(18, "18"),
    ANTITHEFT(19, "19");

    private static Map<String, PlayBackEventType> map = new HashMap();
    private String name;
    private int value;

    static {
        for (PlayBackEventType playBackEventType : values()) {
            map.put(playBackEventType.name, playBackEventType);
        }
    }

    PlayBackEventType(int i11, String str) {
        this.value = i11;
        this.name = str;
    }

    public static PlayBackEventType fromName(String str) {
        return map.get(str);
    }

    public static ComponentType getComponentTypeFromValue(int i11) {
        switch (i11) {
            case 1:
                return ComponentType.UNKNOWN;
            case 2:
                return ComponentType.DETECTION;
            case 3:
                return ComponentType.TAMPER_DETECTION;
            case 4:
                return ComponentType.LINE_CROSSING_DETECTION;
            case 5:
                return ComponentType.INTRUSION_DETECTION;
            case 6:
                return ComponentType.PERSON_DETECTION;
            case 7:
                return ComponentType.BABY_CRYING_DETECTION;
            case 8:
                return ComponentType.VEHICLE_DETECTION;
            case 9:
                return ComponentType.PET_DETECTION;
            case 10:
                return ComponentType.RING;
            case 11:
                return ComponentType.BARK_DETECTION;
            case 12:
                return ComponentType.MEOW_DETECTION;
            case 13:
                return ComponentType.GLASS_DETECTION;
            case 14:
                return ComponentType.ALARM_DETECTION;
            case 15:
                return ComponentType.PACKAGE_DETECTION;
            case 16:
                return ComponentType.PACKAGE_DETECTION;
            case 17:
                return ComponentType.RING;
            case 18:
                return ComponentType.RING;
            case 19:
                return ComponentType.ANTI_THEFT;
            default:
                return null;
        }
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
