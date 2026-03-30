package com.tplink.libtpappcommonmedia.enumerate;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumAppType {
    TAPO(AppType.TAPO),
    VIGI("vigi"),
    KASA(AppType.KASA);

    private static Map<String, EnumAppType> appTypeMap = new HashMap();
    private String name;

    static {
        for (EnumAppType enumAppType : values()) {
            appTypeMap.put(enumAppType.name, enumAppType);
        }
    }

    EnumAppType(String name) {
        this.name = name;
    }

    public static EnumAppType fromString(String string) {
        return appTypeMap.get(string);
    }

    public String getName() {
        return this.name;
    }
}
