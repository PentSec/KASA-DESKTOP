package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class TargetGroupIPDiscoveryConfig {

    @Element(name = "InitialDelay", required = false)
    private Long initialDelay;

    @Element(name = "Period", required = false)
    private Long period;

    @Element(name = "TargetGroupArn")
    private String targetGroupArn;

    public Long getInitialDelay() {
        return this.initialDelay;
    }

    public Long getPeriod() {
        return this.period;
    }

    public String getTargetGroupArn() {
        return this.targetGroupArn;
    }

    public void setInitialDelay(Long l11) {
        this.initialDelay = l11;
    }

    public void setPeriod(Long l11) {
        this.period = l11;
    }

    public void setTargetGroupArn(String str) {
        this.targetGroupArn = str;
    }
}
