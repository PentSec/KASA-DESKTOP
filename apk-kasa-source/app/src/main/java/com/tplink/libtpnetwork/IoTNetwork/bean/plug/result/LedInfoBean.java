package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LedInfoBean implements Serializable {

    @c("bri_config")
    private BrightnessConfigBean briConfig;

    @c("led_rule")
    private String ledRule;

    @c("led_status")
    private Boolean ledStatus;

    @c("night_mode")
    private LedNightModeBean nightMode;

    public BrightnessConfigBean getBriConfig() {
        return this.briConfig;
    }

    public String getLedRule() {
        return this.ledRule;
    }

    public Boolean getLedStatus() {
        return this.ledStatus;
    }

    public boolean getLocalLedStatus() {
        Boolean bool = this.ledStatus;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public LedNightModeBean getNightMode() {
        return this.nightMode;
    }

    public void setBriConfig(BrightnessConfigBean brightnessConfigBean) {
        this.briConfig = brightnessConfigBean;
    }

    public void setLedRule(String str) {
        this.ledRule = str;
    }

    public void setLedStatus(Boolean bool) {
        this.ledStatus = bool;
    }

    public void setNightMode(LedNightModeBean ledNightModeBean) {
        this.nightMode = ledNightModeBean;
    }

    public void updateLedInfoParams(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            setLedStatus(ledInfoBean.getLedStatus());
            setLedRule(ledInfoBean.getLedRule());
            setBriConfig(ledInfoBean.getBriConfig());
            setNightMode(ledInfoBean.getNightMode());
        }
    }
}
