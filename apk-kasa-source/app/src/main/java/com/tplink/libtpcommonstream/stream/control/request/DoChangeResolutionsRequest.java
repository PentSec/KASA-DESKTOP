package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.request.param.GetPreviewParams;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoChangeResolutionsRequest extends Request {

    @c("change_resolutions")
    private GetPreviewParams changeResolutions;

    public DoChangeResolutionsRequest() {
        super("do");
    }

    public GetPreviewParams getChangeResolutions() {
        return this.changeResolutions;
    }

    public void setChangeResolutions(GetPreviewParams changeResolutions) {
        this.changeResolutions = changeResolutions;
    }
}
