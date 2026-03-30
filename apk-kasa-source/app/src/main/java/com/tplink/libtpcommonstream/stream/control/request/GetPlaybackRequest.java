package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.request.param.GetVodParams;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetPlaybackRequest extends Request {

    @c("playback")
    private GetVodParams playback;

    public GetPlaybackRequest() {
        super("get");
    }

    public GetVodParams getPlayback() {
        return this.playback;
    }

    public void setPlayback(GetVodParams playback) {
        this.playback = playback;
    }
}
