package com.tplink.libtpappcommonmedia.bean;

import androidx.annotation.Nullable;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public enum DeviceModel implements Serializable {
    CAMERA_OTHER(0, "Other"),
    CAMERA_C200(8, "C200"),
    CAMERA_C100(9, "C100"),
    CAMERA_C310(10, "C310"),
    CAMERA_TC60(11, "TC60"),
    CAMERA_TC70(12, "TC70"),
    CAMERA_C210(13, "C210"),
    CAMERA_C110(14, "C110"),
    CAMERA_C320WS(15, "C320WS"),
    CAMERA_TC80(16, "TC80");


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Integer f68040id;
    private String value;

    DeviceModel(Integer id2, String value) {
        this.f68040id = id2;
        this.value = value;
    }

    public static DeviceModel fromId(int id2) {
        for (DeviceModel deviceModel : values()) {
            if (deviceModel.f68040id.intValue() == id2) {
                return deviceModel;
            }
        }
        return CAMERA_OTHER;
    }

    public static DeviceModel fromValue(@Nullable String v11) {
        if (v11 == null) {
            return CAMERA_OTHER;
        }
        if (v11.matches(".*\\(.*\\)$")) {
            v11 = v11.substring(0, v11.indexOf("("));
        } else if (v11.contains(SSLClient.WHITE_SPACE)) {
            v11 = v11.substring(0, v11.indexOf(SSLClient.WHITE_SPACE));
        }
        for (DeviceModel deviceModel : values()) {
            if (deviceModel.value.equalsIgnoreCase(v11)) {
                return deviceModel;
            }
        }
        return CAMERA_OTHER;
    }

    public Integer getId() {
        return this.f68040id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return value();
    }

    public String value() {
        return this.value;
    }
}
