package com.tplink.libtapocameranetwork.bean;

import androidx.core.app.FrameMetricsAggregator;
import androidx.core.view.InputDeviceCompat;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.devices.DeviceRegistry;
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
    CAMERA_C325WB(15, "C325WB"),
    CAMERA_TC65(16, "TC65"),
    CAMERA_HUB_H200(17, "H200"),
    CAMERA_C420(18, "C420"),
    CAMERA_C125(19, "C125"),
    CAMERA_C225(20, "C225"),
    CAMERA_C400(21, "C400"),
    CAMERA_C720(22, "C720"),
    CAMERA_DOORBELL_D230(23, "D230"),
    CAMERA_C500(24, "C500"),
    CAMERA_DOORBELL_D200(25, "D200"),
    CAMERA_KC100(500, DeviceRegistry.IPCamera.KC100),
    CAMERA_KC105(501, DeviceRegistry.IPCamera.KC105),
    CAMERA_KC110(502, DeviceRegistry.IPCamera.KC110),
    CAMERA_KC115(503, DeviceRegistry.IPCamera.KC115),
    CAMERA_KC120(504, DeviceRegistry.IPCamera.KC120),
    CAMERA_KC200(505, DeviceRegistry.IPCamera.KC200),
    CAMERA_KC300(506, "KC300"),
    CAMERA_KC310(507, DeviceRegistry.IPCamera.KC310),
    CAMERA_KC310S2(508, "KC310S2"),
    CAMERA_KC400(509, DeviceRegistry.IPCamera.KC400),
    CAMERA_KC401(510, DeviceRegistry.IPCamera.KC401),
    CAMERA_KC410S(Integer.valueOf(FrameMetricsAggregator.EVERY_DURATION), DeviceRegistry.IPCamera.KC410S),
    CAMERA_KC411S(512, DeviceRegistry.IPCamera.KC411S),
    CAMERA_KC420WS(Integer.valueOf(InputDeviceCompat.SOURCE_DPAD), DeviceRegistry.IPCamera.KC420WS),
    CAMERA_EC60(514, DeviceRegistry.IPCamera.EC60),
    CAMERA_EC70(515, DeviceRegistry.IPCamera.EC70),
    CAMERA_KD110(516, DeviceRegistry.IPCamera.KD110);


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Integer f66762id;
    private String value;

    DeviceModel(Integer num, String str) {
        this.f66762id = num;
        this.value = str;
    }

    public static DeviceModel fromId(int i11) {
        for (DeviceModel deviceModel : values()) {
            if (deviceModel.f66762id.intValue() == i11) {
                return deviceModel;
            }
        }
        return CAMERA_OTHER;
    }

    public static DeviceModel fromValue(String str) {
        if (str == null) {
            return CAMERA_OTHER;
        }
        if (str.matches(".*\\(.*\\)$")) {
            str = str.substring(0, str.indexOf("("));
        } else if (str.contains(SSLClient.WHITE_SPACE)) {
            str = str.substring(0, str.indexOf(SSLClient.WHITE_SPACE));
        }
        for (DeviceModel deviceModel : values()) {
            if (deviceModel.value.equalsIgnoreCase(str)) {
                return deviceModel;
            }
        }
        return CAMERA_OTHER;
    }

    public static int getBaseKasaId() {
        return 100;
    }

    public Integer getId() {
        return this.f66762id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return value();
    }

    public String value() {
        return this.value;
    }
}
