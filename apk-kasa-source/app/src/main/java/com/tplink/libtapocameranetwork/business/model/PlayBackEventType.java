package com.tplink.libtapocameranetwork.business.model;

import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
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

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
