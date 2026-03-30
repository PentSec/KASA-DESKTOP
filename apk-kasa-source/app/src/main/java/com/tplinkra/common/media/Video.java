package com.tplinkra.common.media;

import com.tplinkra.common.media.Media;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Video extends Media {
    private List<VideoClassification> classifications;
    private Long duration;
    private String format;
    private String resolution;
    private Long size;
    private String streamUrl;

    public static class Builder extends Media.Builder<Builder> {
        private List<VideoClassification> classifications;
        private Long duration;
        private String format;
        private String resolution;
        private Long size;
        private String streamUrl;

        public Builder classification(VideoClassification videoClassification) {
            if (Utils.n0(this.classifications)) {
                this.classifications = new ArrayList();
            }
            if (!this.classifications.contains(videoClassification)) {
                this.classifications.add(videoClassification);
            }
            return this;
        }

        public Builder classifications(List<VideoClassification> list) {
            this.classifications = list;
            return this;
        }

        public Builder duration(Long l11) {
            this.duration = l11;
            return this;
        }

        public Builder format(String str) {
            this.format = str;
            return this;
        }

        public Builder resolution(String str) {
            this.resolution = str;
            return this;
        }

        public Builder size(Long l11) {
            this.size = l11;
            return this;
        }

        public Builder streamUrl(String str) {
            this.streamUrl = str;
            return this;
        }

        @Override // com.tplinkra.common.media.Media.Builder
        public Video build() {
            Video video = new Video();
            video.setTitle(this.title);
            video.setUrl(this.url);
            video.setPublic(this.isPublic);
            video.setDeletedOn(this.deletedOn);
            video.setCreatedOn(this.createdOn);
            video.setStatus(this.status);
            video.setStatusCode(this.statusCode);
            video.setStreamUrl(this.streamUrl);
            video.setFormat(this.format);
            video.setSize(this.size);
            video.setDuration(this.duration);
            video.setResolution(this.resolution);
            video.setClassifications(this.classifications);
            return video;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public List<VideoClassification> getClassifications() {
        return this.classifications;
    }

    public Long getDuration() {
        return this.duration;
    }

    public String getFormat() {
        return this.format;
    }

    public String getResolution() {
        return this.resolution;
    }

    public Long getSize() {
        return this.size;
    }

    public String getStreamUrl() {
        return this.streamUrl;
    }

    public void setClassifications(List<VideoClassification> list) {
        this.classifications = list;
    }

    public void setDuration(Long l11) {
        this.duration = l11;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setSize(Long l11) {
        this.size = l11;
    }

    public void setStreamUrl(String str) {
        this.streamUrl = str;
    }
}
