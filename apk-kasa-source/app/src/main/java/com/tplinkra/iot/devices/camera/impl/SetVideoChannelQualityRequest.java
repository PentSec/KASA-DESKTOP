package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.VideoChannel;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SetVideoChannelQualityRequest extends Request {
    private List<VideoChannel> videoChannelList;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setVideoChannelQuality;
    }

    public List<VideoChannel> getVideoChannelList() {
        return this.videoChannelList;
    }

    public void setVideoChannelList(List<VideoChannel> list) {
        this.videoChannelList = list;
    }
}
