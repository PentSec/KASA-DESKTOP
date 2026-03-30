package com.tplink.libtpcommonstream.stream.control.notification;

import com.tplinkra.iot.events.EventConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelSmartCodecInfo {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private List<String> enabled = new ArrayList();

    @Retention(RetentionPolicy.SOURCE)
    public @interface SmartCodecInfo {
        public static final String OFF = "off";
        public static final String ON = "on";
    }

    public String getChannelSmartCodecStatus(String channelId) {
        int iIndexOf = this.channels.indexOf(channelId);
        if (iIndexOf <= 0 || iIndexOf >= this.enabled.size()) {
            return null;
        }
        return this.enabled.get(iIndexOf);
    }

    public List<Integer> getChannels() {
        return this.channels;
    }

    public List<String> getEnabled() {
        return this.enabled;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }

    public void setEnabled(List<String> enabled) {
        this.enabled = enabled;
    }
}
