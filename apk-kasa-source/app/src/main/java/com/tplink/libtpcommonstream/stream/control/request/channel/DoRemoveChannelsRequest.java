package com.tplink.libtpcommonstream.stream.control.request.channel;

import com.tplink.libtpcommonstream.stream.control.request.Request;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoRemoveChannelsRequest extends Request {

    @c("remove_channels")
    private List<Integer> removeChannels;

    public DoRemoveChannelsRequest(String method) {
        super("do");
        this.removeChannels = new ArrayList();
    }

    public List<Integer> getRemoveChannels() {
        return this.removeChannels;
    }

    public void setRemoveChannels(List<Integer> removeChannels) {
        this.removeChannels = removeChannels;
    }
}
