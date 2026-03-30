package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetVideoResolutionResponse extends Response {
    private Integer mChannel;
    private VideoResolution mVideoResolution;

    public Integer getChannel() {
        return this.mChannel;
    }

    public VideoResolution getVideoResolution() {
        return this.mVideoResolution;
    }

    public void setChannel(Integer num) {
        this.mChannel = num;
    }

    public void setVideoResolution(VideoResolution videoResolution) {
        this.mVideoResolution = videoResolution;
    }
}
