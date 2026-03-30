package com.tplink.libtpcommonstream.stream.control.request;

import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetPanoramaParams {

    @c("channels")
    private List<Integer> channels = new ArrayList();

    public List<Integer> getChannels() {
        return this.channels;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }
}
