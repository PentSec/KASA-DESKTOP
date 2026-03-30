package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpcommonstream.stream.control.request.param.GetTalkParams;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetTalkRequest extends Request {

    @c(UriStreamType.TALK)
    private GetTalkParams talk;

    public GetTalkRequest() {
        super("get");
    }

    public GetTalkParams getTalk() {
        return this.talk;
    }

    public void setTalk(GetTalkParams talk) {
        this.talk = talk;
    }
}
