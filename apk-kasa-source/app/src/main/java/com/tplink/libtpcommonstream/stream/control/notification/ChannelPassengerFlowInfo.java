package com.tplink.libtpcommonstream.stream.control.notification;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelPassengerFlowInfo {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("in")
    private List<String> passengerIn = new ArrayList();

    @c("out")
    private List<String> passengerOut = new ArrayList();

    @c("timestamp")
    private List<String> timestamp = new ArrayList();

    public Pair<String, String> getChannelPassengerInInfo(String channelId) {
        int iIndexOf = this.channels.indexOf(channelId);
        if (iIndexOf <= 0 || iIndexOf >= this.passengerIn.size() || iIndexOf >= this.timestamp.size()) {
            return null;
        }
        return new Pair<>(this.passengerIn.get(iIndexOf), this.timestamp.get(iIndexOf));
    }

    public Pair<String, String> getChannelPassengerOutInfo(String channelId) {
        int iIndexOf = this.channels.indexOf(channelId);
        if (iIndexOf <= 0 || iIndexOf >= this.passengerOut.size() || iIndexOf >= this.timestamp.size()) {
            return null;
        }
        return new Pair<>(this.passengerOut.get(iIndexOf), this.timestamp.get(iIndexOf));
    }

    public List<Integer> getChannels() {
        return this.channels;
    }

    public List<String> getPassengerIn() {
        return this.passengerIn;
    }

    public List<String> getPassengerOut() {
        return this.passengerOut;
    }

    public List<String> getTimestamp() {
        return this.timestamp;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }

    public void setPassengerIn(List<String> passengerIn) {
        this.passengerIn = passengerIn;
    }

    public void setPassengerOut(List<String> passengerOut) {
        this.passengerOut = passengerOut;
    }

    public void setTimestamp(List<String> timestamp) {
        this.timestamp = timestamp;
    }
}
