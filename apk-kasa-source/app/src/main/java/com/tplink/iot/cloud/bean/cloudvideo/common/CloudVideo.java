package com.tplink.iot.cloud.bean.cloudvideo.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CloudVideo {
    private long createdTime;
    private String eventLocalTime;
    private List<CloudVideoThumbnail> image;
    private String uuid;
    private List<PartCloudVideo> video;

    public long getCreatedTime() {
        return this.createdTime;
    }

    public String getEventLocalTime() {
        return this.eventLocalTime;
    }

    public List<PartCloudVideo> getPartCloudVideos() {
        return this.video;
    }

    public String getUuid() {
        return this.uuid;
    }

    public List<CloudVideoThumbnail> getVideoThumbnails() {
        return this.image;
    }

    public void setCreatedTime(long j11) {
        this.createdTime = j11;
    }

    public void setEventLocalTime(String str) {
        this.eventLocalTime = str;
    }

    public void setPartCloudVideos(List<PartCloudVideo> list) {
        this.video = list;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setVideoThumbnails(List<CloudVideoThumbnail> list) {
        this.image = list;
    }
}
