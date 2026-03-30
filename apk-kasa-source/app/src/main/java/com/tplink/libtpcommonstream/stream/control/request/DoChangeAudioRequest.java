package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.request.param.GetPreviewParams;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoChangeAudioRequest extends Request {

    @c("change_audio")
    private GetPreviewParams changeAudio;

    public DoChangeAudioRequest() {
        super("do");
    }

    public GetPreviewParams getChangeAudio() {
        return this.changeAudio;
    }

    public void setChangeAudio(GetPreviewParams changeAudio) {
        this.changeAudio = changeAudio;
    }
}
