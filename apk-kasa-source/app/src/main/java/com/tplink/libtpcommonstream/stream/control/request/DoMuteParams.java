package com.tplink.libtpcommonstream.stream.control.request;

import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoMuteParams {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("audio")
    private List<String> audio = new ArrayList();

    public List<String> getAudio() {
        return this.audio;
    }

    public List<Integer> getChannels() {
        return this.channels;
    }

    public void setAudio(List<String> audio) {
        this.audio = audio;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }
}
