package com.tplink.libiotcloud.bean.cloudvideo;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CloudVideoV2 {
    private long createdTime;
    private String eventLocalTime;
    private List<String> eventTypeList;
    private List<CloudVideoThumbnailSecure> image;
    private String uuid;
    private List<PartCloudVideoSecure> video;

    public long getCreatedTime() {
        return this.createdTime;
    }

    public String getEventLocalTime() {
        return this.eventLocalTime;
    }

    public List<String> getEventTypes() {
        return this.eventTypeList;
    }

    public List<PartCloudVideoSecure> getPartCloudVideos() {
        return this.video;
    }

    public String getUuid() {
        return this.uuid;
    }

    public List<CloudVideoThumbnailSecure> getVideoThumbnails() {
        return this.image;
    }

    public void setCreatedTime(long j11) {
        this.createdTime = j11;
    }

    public void setEventLocalTime(String str) {
        this.eventLocalTime = str;
    }

    public void setEventTypes(List<String> list) {
        this.eventTypeList = list;
    }

    public void setPartCloudVideos(List<PartCloudVideoSecure> list) {
        this.video = list;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setVideoThumbnails(List<CloudVideoThumbnailSecure> list) {
        this.image = list;
    }
}
