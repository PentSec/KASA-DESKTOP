package com.tplink.libtpcommonstream.stream.control.notification;

import com.tplinkra.iot.events.EventConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelLensMaskInfo {

    @c("channels")
    private int channels;

    @c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private String enabled;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LensMaskStatus {
        public static final String OFF = "off";
        public static final String ON = "on";
    }

    public int getChannels() {
        return this.channels;
    }

    public String getEnabled() {
        return this.enabled;
    }

    public void setChannels(int channels) {
        this.channels = channels;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }
}
