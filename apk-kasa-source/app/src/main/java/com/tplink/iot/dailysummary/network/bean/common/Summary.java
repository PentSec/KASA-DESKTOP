package com.tplink.iot.dailysummary.network.bean.common;

/* JADX INFO: loaded from: classes4.dex */
public class Summary {
    private Integer clipSize;
    private String date;
    private Long duration;
    private String eventId;
    private SummaryImage image;
    private Integer status;
    private String strategy;
    private String uuid;
    private SummaryVideo video;

    public Integer getClipSize() {
        return this.clipSize;
    }

    public String getDate() {
        return this.date;
    }

    public Long getDuration() {
        return this.duration;
    }

    public String getEventId() {
        return this.eventId;
    }

    public SummaryImage getImage() {
        return this.image;
    }

    public int getStatus() {
        return this.status.intValue();
    }

    public String getStrategy() {
        return this.strategy;
    }

    public String getUuid() {
        return this.uuid;
    }

    public SummaryVideo getVideo() {
        return this.video;
    }

    public boolean isEncrypt() {
        SummaryVideo summaryVideo = this.video;
        return summaryVideo != null && summaryVideo.isEncrypt();
    }

    public void setClipSize(int i11) {
        this.clipSize = Integer.valueOf(i11);
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDuration(long j11) {
        this.duration = Long.valueOf(j11);
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setImage(SummaryImage summaryImage) {
        this.image = summaryImage;
    }

    public void setStatus(int i11) {
        this.status = Integer.valueOf(i11);
    }

    public void setStrategy(String str) {
        this.strategy = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setVideo(SummaryVideo summaryVideo) {
        this.video = summaryVideo;
    }

    public String toString() {
        return "Summary{uuid='" + this.uuid + "', date='" + this.date + "', video=" + this.video + ", image=" + this.image + ", status=" + this.status + ", eventId='" + this.eventId + "', clipSize=" + this.clipSize + ", duration=" + this.duration + ", strategy=" + this.strategy + '}';
    }
}
