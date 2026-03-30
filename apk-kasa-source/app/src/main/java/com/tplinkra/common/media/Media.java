package com.tplinkra.common.media;

/* JADX INFO: loaded from: classes7.dex */
public class Media {
    private Long createdOn;
    private Long deletedOn;
    private Boolean isPublic;
    private Status status;
    private Integer statusCode;
    private String title;
    private String url;

    public static class Builder<T extends Builder> {
        protected Long createdOn;
        protected Long deletedOn;
        protected Boolean isPublic;
        protected Status status;
        protected Integer statusCode;
        protected String title;
        protected String url;

        public Media build() {
            Media media = new Media();
            media.setTitle(this.title);
            media.setUrl(this.url);
            media.setPublic(this.isPublic);
            media.setDeletedOn(this.deletedOn);
            media.setCreatedOn(this.createdOn);
            media.setStatus(this.status);
            media.setStatusCode(this.statusCode);
            return media;
        }

        public T createdOn(Long l11) {
            this.createdOn = l11;
            return this;
        }

        public T deletedOn(Long l11) {
            this.deletedOn = l11;
            return this;
        }

        public T isPublic(Boolean bool) {
            this.isPublic = bool;
            return this;
        }

        public T status(Status status) {
            this.status = status;
            return this;
        }

        public T statusCode(Integer num) {
            this.statusCode = num;
            return this;
        }

        public T title(String str) {
            this.title = str;
            return this;
        }

        public T url(String str) {
            this.url = str;
            return this;
        }
    }

    public enum Status {
        not_available,
        preparing,
        uploading,
        ready,
        expired,
        deleted,
        failed
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public Long getDeletedOn() {
        return this.deletedOn;
    }

    public Boolean getPublic() {
        return this.isPublic;
    }

    public Status getStatus() {
        return this.status;
    }

    public Integer getStatusCode() {
        return this.statusCode;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setDeletedOn(Long l11) {
        this.deletedOn = l11;
    }

    public void setPublic(Boolean bool) {
        this.isPublic = bool;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
