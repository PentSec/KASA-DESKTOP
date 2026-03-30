package com.tplink.libtpcommonstream.stream.control.request;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetPanoramaRequest extends Request {

    @c("panorama")
    private GetPanoramaParams panorama;

    public GetPanoramaRequest() {
        super("get");
    }

    public GetPanoramaParams getPanorama() {
        return this.panorama;
    }

    public void setPanorama(GetPanoramaParams panorama) {
        this.panorama = panorama;
    }
}
