package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import com.tplinkra.router.iotrouter.xml.converters.NetworkTypeConverter;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;
import org.simpleframework.xml.convert.Convert;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "NetworkType")
@Convert(NetworkTypeConverter.class)
public enum NetworkType {
    DEFAULT(0),
    ZIGBEE(1),
    ZWAVE_IP(2),
    BLUETOOTH(3),
    WIFI2G(4),
    WIFI5G(5),
    NFC(6),
    ALLJOYN(7);


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final Integer f73510id;

    NetworkType(Integer num) {
        this.f73510id = num;
    }

    public Integer id() {
        return this.f73510id;
    }

    public static NetworkType valueOf(Integer num) {
        for (NetworkType networkType : values()) {
            if (networkType.f73510id.equals(num)) {
                return networkType;
            }
        }
        throw new IllegalArgumentException(String.valueOf(num));
    }
}
