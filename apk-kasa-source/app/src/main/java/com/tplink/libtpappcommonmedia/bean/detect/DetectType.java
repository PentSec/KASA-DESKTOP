package com.tplink.libtpappcommonmedia.bean.detect;

import com.tplink.cloud.bean.push.NotificationMsgBean;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum DetectType {
    MOTION(1, NotificationMsgBean.MsgType.MOTION),
    LINE_CROSS(2, "Line Crossing"),
    AREA(3, "Area Intrusion"),
    PEOPLE(4, "Person"),
    PET(5, "Pet"),
    VEHICLE(6, "Vehicle"),
    PACKAGE(7, "Package");

    private static final Map<Integer, DetectType> dist = new HashMap();
    private final String label;
    private final int value;

    static {
        for (DetectType detectType : values()) {
            dist.put(Integer.valueOf(detectType.getValue()), detectType);
        }
    }

    DetectType(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getLabel() {
        return this.label;
    }

    public int getValue() {
        return this.value;
    }

    public static DetectType valueOf(int type) {
        return dist.get(Integer.valueOf(type));
    }
}
