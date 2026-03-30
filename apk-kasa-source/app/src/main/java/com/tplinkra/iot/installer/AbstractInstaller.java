package com.tplinkra.iot.installer;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.Configuration;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractInstaller implements Installer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f72927a = SDKLogger.v(AbstractInstaller.class);

    @Override // com.tplinkra.iot.installer.Installer
    public boolean a() {
        return false;
    }

    @Override // com.tplinkra.iot.installer.Installer
    public IOTResponse b() {
        f72927a.info("Stub!");
        return null;
    }

    @Override // com.tplinkra.iot.installer.Installer
    public String getAppType() {
        return Configuration.getConfig().getTplinkAppServer().getAppType();
    }

    @Override // com.tplinkra.iot.installer.Installer
    public String getVersion() {
        return "1.0";
    }
}
