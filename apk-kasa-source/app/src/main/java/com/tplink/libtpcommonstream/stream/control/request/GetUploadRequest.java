package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.request.param.GetUploadParams;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetUploadRequest extends Request {

    @c("upload")
    private GetUploadParams upload;

    public GetUploadRequest() {
        super("get");
    }

    public GetUploadParams getUpload() {
        return this.upload;
    }

    public void setUpload(GetUploadParams upload) {
        this.upload = upload;
    }
}
