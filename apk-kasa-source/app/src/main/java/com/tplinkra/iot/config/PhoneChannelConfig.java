package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class PhoneChannelConfig {

    @Element(name = "DefaultSetting")
    private Boolean defaultSetting;

    @Element(name = "Enabled")
    private Boolean enabled;

    public Boolean getDefaultSetting() {
        return this.defaultSetting;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setDefaultSetting(Boolean bool) {
        this.defaultSetting = bool;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }
}
