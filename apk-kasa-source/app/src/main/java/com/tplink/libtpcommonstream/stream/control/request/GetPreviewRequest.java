package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpcommonstream.stream.control.request.param.GetPreviewParams;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetPreviewRequest extends Request {

    @c(UriStreamType.PREVIEW)
    private GetPreviewParams preview;

    public GetPreviewRequest() {
        super("get");
    }

    public GetPreviewParams getPreview() {
        return this.preview;
    }

    public void setPreview(GetPreviewParams preview) {
        this.preview = preview;
    }
}
