package com.tplinkra.common.media;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class VideoEvent {
    private String classification;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72436id;
    private String objectId;
    private List<Integer> position;
    private Image snapshot;
    private Long timestamp;
    private String type;

    public static final class VideoEventBuilder {
        private String classification;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72437id;
        private String objectId;
        private List<Integer> position;
        private Image snapshot;
        private Long timestamp;
        private String type;

        public static VideoEventBuilder aVideoEvent() {
            return new VideoEventBuilder();
        }

        public VideoEvent build() {
            VideoEvent videoEvent = new VideoEvent();
            videoEvent.setId(this.f72437id);
            videoEvent.setTimestamp(this.timestamp);
            videoEvent.setType(this.type);
            videoEvent.setObjectId(this.objectId);
            videoEvent.setPosition(this.position);
            videoEvent.setSnapshot(this.snapshot);
            videoEvent.setClassification(this.classification);
            return videoEvent;
        }

        public VideoEventBuilder classification(String str) {
            this.classification = str;
            return this;
        }

        public VideoEventBuilder id(String str) {
            this.f72437id = str;
            return this;
        }

        public VideoEventBuilder objectId(String str) {
            this.objectId = str;
            return this;
        }

        public VideoEventBuilder position(List<Integer> list) {
            this.position = list;
            return this;
        }

        public VideoEventBuilder snapshot(Image image) {
            this.snapshot = image;
            return this;
        }

        public VideoEventBuilder timestamp(Long l11) {
            this.timestamp = l11;
            return this;
        }

        public VideoEventBuilder type(String str) {
            this.type = str;
            return this;
        }

        private VideoEventBuilder() {
        }
    }

    public static VideoEventBuilder builder() {
        return new VideoEventBuilder();
    }

    public String getClassification() {
        return this.classification;
    }

    public String getId() {
        return this.f72436id;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public List<Integer> getPosition() {
        return this.position;
    }

    public Image getSnapshot() {
        return this.snapshot;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public String getType() {
        return this.type;
    }

    public void setClassification(String str) {
        this.classification = str;
    }

    public void setId(String str) {
        this.f72436id = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setPosition(List<Integer> list) {
        this.position = list;
    }

    public void setSnapshot(Image image) {
        this.snapshot = image;
    }

    public void setTimestamp(Long l11) {
        this.timestamp = l11;
    }

    public void setType(String str) {
        this.type = str;
    }
}
