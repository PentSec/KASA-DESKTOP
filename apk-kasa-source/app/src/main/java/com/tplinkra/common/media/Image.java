package com.tplinkra.common.media;

import com.tplinkra.common.media.Media;

/* JADX INFO: loaded from: classes7.dex */
public class Image extends Media {
    private Integer height;
    private Long size;
    private Integer width;

    public static class Builder extends Media.Builder<Builder> {
        private Integer height;
        private Long size;
        private Integer width;

        public Builder height(Integer num) {
            this.height = num;
            return this;
        }

        public Builder size(Long l11) {
            this.size = l11;
            return this;
        }

        public Builder width(Integer num) {
            this.width = num;
            return this;
        }

        @Override // com.tplinkra.common.media.Media.Builder
        public Image build() {
            Image image = new Image();
            image.setTitle(this.title);
            image.setUrl(this.url);
            image.setPublic(this.isPublic);
            image.setDeletedOn(this.deletedOn);
            image.setCreatedOn(this.createdOn);
            image.setStatus(this.status);
            image.setStatusCode(this.statusCode);
            image.setSize(this.size);
            image.setHeight(this.height);
            image.setWidth(this.width);
            return image;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Integer getHeight() {
        return this.height;
    }

    public Long getSize() {
        return this.size;
    }

    public Integer getWidth() {
        return this.width;
    }

    public void setHeight(Integer num) {
        this.height = num;
    }

    public void setSize(Long l11) {
        this.size = l11;
    }

    public void setWidth(Integer num) {
        this.width = num;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Image m122clone() {
        return builder().title(getTitle()).url(getUrl()).isPublic(getPublic()).deletedOn(getDeletedOn()).createdOn(getCreatedOn()).status(getStatus()).statusCode(getStatusCode()).size(getSize()).height(getHeight()).width(getWidth()).build();
    }
}
