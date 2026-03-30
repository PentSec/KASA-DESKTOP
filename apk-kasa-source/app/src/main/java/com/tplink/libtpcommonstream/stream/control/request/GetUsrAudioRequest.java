package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpcommonstream.stream.control.request.param.GetUsrAudioParams;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetUsrAudioRequest extends Request {

    @c(UriStreamType.USR_DEF_AUDIO)
    private GetUsrAudioParams usrDefAudio;

    public GetUsrAudioRequest() {
        super("get");
    }

    public GetUsrAudioParams getUsrDefAudio() {
        return this.usrDefAudio;
    }

    public void setUsrDefAudio(GetUsrAudioParams usrDefAudio) {
        this.usrDefAudio = usrDefAudio;
    }
}
