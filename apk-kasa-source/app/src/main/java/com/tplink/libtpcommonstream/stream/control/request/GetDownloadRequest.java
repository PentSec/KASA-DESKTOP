package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpcommonstream.stream.control.request.param.GetDownloadParams;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetDownloadRequest extends Request {

    @c(UriStreamType.SD_DOWNLOAD)
    private GetDownloadParams download;

    public GetDownloadRequest() {
        super("get");
    }

    public GetDownloadParams getDownload() {
        return this.download;
    }

    public void setDownload(GetDownloadParams download) {
        this.download = download;
    }
}
