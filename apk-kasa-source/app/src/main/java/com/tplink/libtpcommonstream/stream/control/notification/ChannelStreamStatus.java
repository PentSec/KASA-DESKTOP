package com.tplink.libtpcommonstream.stream.control.notification;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelStreamStatus {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("status")
    private List<String> status = new ArrayList();

    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaybackStreamStatus {
        public static final String LACK_BANDWIDTH = "lack_bandwidth";
        public static final String NORMAL = "normal";
        public static final String NO_DATA = "no_data";
        public static final String OFFLINE = "offline";
    }

    public String getChannelStreamStatus(String channelId) {
        int iIndexOf = this.channels.indexOf(channelId);
        if (iIndexOf <= 0 || iIndexOf >= this.status.size()) {
            return null;
        }
        return this.status.get(iIndexOf);
    }

    public List<Integer> getChannels() {
        return this.channels;
    }

    public List<String> getStatus() {
        return this.status;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }

    public void setStatus(List<String> status) {
        this.status = status;
    }
}
