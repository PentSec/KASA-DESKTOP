package com.tplinkra.iot.config;

import com.tplinkra.iot.config.util.ConfigUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public class Configuration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SDKConfig f72816a;

    public Configuration(SDKConfig sDKConfig) {
        if (sDKConfig == null) {
            throw new RuntimeException("sdkConfig is required");
        }
        f72816a = sDKConfig;
        a(sDKConfig);
    }

    private static void a(SDKConfig sDKConfig) {
        if (sDKConfig == null || sDKConfig.getTplinkAppServer() == null || !ConfigUtils.b(sDKConfig.getTplinkAppServer().getTerminalUUID())) {
            return;
        }
        sDKConfig.getTplinkAppServer().setTerminalUUID(UUID.randomUUID().toString());
    }

    public static SDKConfig getConfig() {
        return f72816a;
    }

    public static void setTerminalUUID(String str) {
        if (f72816a == null) {
            throw new RuntimeException("SDK has not been initialized");
        }
        if (ConfigUtils.b(str)) {
            throw new RuntimeException("terminalUUID is required");
        }
        f72816a.getTplinkAppServer().setTerminalUUID(str);
    }
}
