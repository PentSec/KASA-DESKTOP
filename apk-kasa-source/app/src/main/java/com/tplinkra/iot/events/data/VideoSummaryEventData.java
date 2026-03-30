package com.tplinkra.iot.events.data;

import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Video;

/* JADX INFO: loaded from: classes7.dex */
public class VideoSummaryEventData extends EventData implements MediaEventData {
    private String jobId;
    private Image snapshot;
    private Video video;

    public VideoSummaryEventData getIndexData() {
        VideoSummaryEventData videoSummaryEventData = new VideoSummaryEventData();
        videoSummaryEventData.setTypeUri(null);
        if (this.video != null) {
            Video video = new Video();
            videoSummaryEventData.setVideo(video);
            video.setStatus(this.video.getStatus());
            video.setSize(this.video.getSize());
            video.setDuration(this.video.getDuration());
        }
        if (this.snapshot != null) {
            Image image = new Image();
            videoSummaryEventData.setSnapshot(image);
            image.setStatus(this.snapshot.getStatus());
            image.setSize(this.snapshot.getSize());
        }
        return videoSummaryEventData;
    }

    public String getJobId() {
        return this.jobId;
    }

    @Override // com.tplinkra.iot.events.data.MediaEventData
    public Image getSnapshot() {
        return this.snapshot;
    }

    @Override // com.tplinkra.iot.events.data.MediaEventData
    public Video getVideo() {
        return this.video;
    }

    public void setJobId(String str) {
        this.jobId = str;
    }

    @Override // com.tplinkra.iot.events.data.MediaEventData
    public void setSnapshot(Image image) {
        this.snapshot = image;
    }

    @Override // com.tplinkra.iot.events.data.MediaEventData
    public void setVideo(Video video) {
        this.video = video;
    }
}
