package com.tplink.libtpcommonstream.stream.control.notification;

import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelMotorStatus {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("status")
    private List<String> status = new ArrayList();

    @c("direction")
    private List<String> direction = new ArrayList();

    public String getChannelMotorDirection(String channelId) {
        int iIndexOf = this.channels.indexOf(channelId);
        if (iIndexOf <= 0 || iIndexOf >= this.direction.size()) {
            return null;
        }
        return this.direction.get(iIndexOf);
    }

    public String getChannelMotorStatus(String channelId) {
        int iIndexOf = this.channels.indexOf(channelId);
        if (iIndexOf <= 0 || iIndexOf >= this.status.size()) {
            return null;
        }
        return this.status.get(iIndexOf);
    }

    public List<Integer> getChannels() {
        return this.channels;
    }

    public List<String> getDirection() {
        return this.direction;
    }

    public List<String> getStatus() {
        return this.status;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }

    public void setDirection(List<String> direction) {
        this.direction = direction;
    }

    public void setStatus(List<String> status) {
        this.status = status;
    }
}
