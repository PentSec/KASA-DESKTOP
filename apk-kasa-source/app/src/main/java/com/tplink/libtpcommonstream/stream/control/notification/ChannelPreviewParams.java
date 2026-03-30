package com.tplink.libtpcommonstream.stream.control.notification;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelPreviewParams {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("resolutions")
    private List<String> resolutions = new ArrayList();

    @c("audio")
    private List<String> audio = new ArrayList();

    public List<String> getAudio() {
        return this.audio;
    }

    public Pair<String, String> getChannelPreviewParams(String channelId) {
        int iIndexOf = this.channels.indexOf(channelId);
        if (iIndexOf <= 0 || iIndexOf >= this.resolutions.size() || iIndexOf >= this.audio.size()) {
            return null;
        }
        return new Pair<>(this.resolutions.get(iIndexOf), this.audio.get(iIndexOf));
    }

    public List<Integer> getChannels() {
        return this.channels;
    }

    public List<String> getResolutions() {
        return this.resolutions;
    }

    public void setAudio(List<String> audio) {
        this.audio = audio;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }

    public void setResolutions(List<String> resolutions) {
        this.resolutions = resolutions;
    }
}
