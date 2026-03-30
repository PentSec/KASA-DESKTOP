package com.tplinkra.iot.config.apptoapplinking;

import com.tplink.iab.beans.Platform;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class AppToAppLinkingConfig {

    /* JADX INFO: renamed from: android, reason: collision with root package name */
    @Element(name = Platform.ANDROID, required = false)
    private AndroidApptoAppLinkingConfig f72824android;

    @Element(name = "IOS", required = false)
    private IOSApptoAppLinkingConfig ios;

    public AndroidApptoAppLinkingConfig getAndroid() {
        return this.f72824android;
    }

    public IOSApptoAppLinkingConfig getIos() {
        return this.ios;
    }

    public void setAndroid(AndroidApptoAppLinkingConfig androidApptoAppLinkingConfig) {
        this.f72824android = androidApptoAppLinkingConfig;
    }

    public void setIos(IOSApptoAppLinkingConfig iOSApptoAppLinkingConfig) {
        this.ios = iOSApptoAppLinkingConfig;
    }
}
