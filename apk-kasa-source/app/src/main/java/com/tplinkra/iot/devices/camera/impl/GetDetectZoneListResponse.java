package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetDetectZoneListResponse extends Response {
    private Long endTime;
    private Long startTime;
    private Integer totalNumber;
    private List<VideoOnDemandClip> videoOnDemandClips;

    public Long getEndTime() {
        return this.endTime;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public Integer getTotalNumber() {
        return this.totalNumber;
    }

    public List<VideoOnDemandClip> getVideoOnDemandClips() {
        return this.videoOnDemandClips;
    }

    public void setEndTime(Long l11) {
        this.endTime = l11;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public void setTotalNumber(Integer num) {
        this.totalNumber = num;
    }

    public void setVideoOnDemandClips(List<VideoOnDemandClip> list) {
        this.videoOnDemandClips = list;
    }
}
