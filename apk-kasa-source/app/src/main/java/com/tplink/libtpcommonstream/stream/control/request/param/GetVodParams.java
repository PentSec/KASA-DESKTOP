package com.tplink.libtpcommonstream.stream.control.request.param;

import androidx.core.provider.FontsContractCompat;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetVodParams {

    @c("client_id")
    private int clientId;

    @c("end_time")
    private String endTime;

    @c(FontsContractCompat.Columns.FILE_ID)
    private String fileId;

    @c("filter")
    private Boolean filter;

    @c("interval")
    private String interval;

    @c("media_type")
    private Integer mediaType;

    @c("range")
    private String range;

    @c("scale")
    private String scale;

    @c("speed")
    private String speed;

    @c("start_time")
    private String startTime;

    @c("channels")
    private List<Integer> channels = new ArrayList();

    @c("event_type")
    private List<Integer> eventType = new ArrayList();

    public List<Integer> getChannels() {
        return this.channels;
    }

    public int getClientId() {
        return this.clientId;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public List<Integer> getEventType() {
        return this.eventType;
    }

    public String getFileId() {
        return this.fileId;
    }

    public Boolean getFilter() {
        return this.filter;
    }

    public String getInterval() {
        return this.interval;
    }

    public Integer getMediaType() {
        return this.mediaType;
    }

    public String getRange() {
        return this.range;
    }

    public String getScale() {
        return this.scale;
    }

    public String getSpeed() {
        return this.speed;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setChannels(List<Integer> channels) {
        this.channels = channels;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setEventType(List<Integer> eventType) {
        this.eventType = eventType;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public void setFilter(Boolean filter) {
        this.filter = filter;
    }

    public void setInterval(String interval) {
        this.interval = interval;
    }

    public void setMediaType(Integer mediaType) {
        this.mediaType = mediaType;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public void setScale(String scale) {
        this.scale = scale;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
}
