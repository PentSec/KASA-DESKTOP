package com.tplink.libtpcommonstream.stream.control.request.channel;

import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class AddPreviewChannelParams {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("resolutions")
    private List<String> resolutions = new ArrayList();

    public List<Integer> getChannels() {
        return this.channels;
    }

    public List<String> getResolutions() {
        return this.resolutions;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }

    public void setResolutions(List<String> resolutions) {
        this.resolutions = resolutions;
    }
}
