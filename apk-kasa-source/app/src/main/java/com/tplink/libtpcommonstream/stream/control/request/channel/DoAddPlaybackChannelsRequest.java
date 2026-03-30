package com.tplink.libtpcommonstream.stream.control.request.channel;

import com.tplink.libtpcommonstream.stream.control.request.Request;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoAddPlaybackChannelsRequest extends Request {

    @c("playback_add_channels")
    private List<Integer> playbackAddChannels;

    public DoAddPlaybackChannelsRequest() {
        super("do");
        this.playbackAddChannels = new ArrayList();
    }

    public List<Integer> getPlaybackAddChannels() {
        return this.playbackAddChannels;
    }

    public void setPlaybackAddChannels(List<Integer> playbackAddChannels) {
        this.playbackAddChannels = playbackAddChannels;
    }
}
