package com.tplink.libtpcommonstream.stream.control.request.channel;

import com.tplink.libtpcommonstream.stream.control.request.Request;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoAddPreviewChannelsRequest extends Request {

    @c("preview_add_channels")
    private AddPreviewChannelParams params;

    public DoAddPreviewChannelsRequest() {
        super("do");
    }

    public AddPreviewChannelParams getParams() {
        return this.params;
    }

    public void setParams(AddPreviewChannelParams params) {
        this.params = params;
    }
}
