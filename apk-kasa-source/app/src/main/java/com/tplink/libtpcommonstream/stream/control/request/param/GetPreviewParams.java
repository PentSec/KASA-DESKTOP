package com.tplink.libtpcommonstream.stream.control.request.param;

import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetPreviewParams {
    private String deviceId;

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("resolutions")
    private List<String> resolutions = new ArrayList();

    @c("audio")
    private List<String> audio = new ArrayList();

    public List<String> getAudio() {
        return this.audio;
    }

    public List<Integer> getChannels() {
        return this.channels;
    }

    public String getDeviceId() {
        return this.deviceId;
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

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setResolutions(List<String> resolutions) {
        this.resolutions = resolutions;
    }
}
