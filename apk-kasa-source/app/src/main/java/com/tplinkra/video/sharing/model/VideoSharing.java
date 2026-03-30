package com.tplinkra.video.sharing.model;

import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class VideoSharing {
    private Long accountId;
    private List<String> activityIds;
    private Long createdOn;
    private List<String> eventIds;
    private Long expirationInSecs;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73728id;
    private Long ttl;
    private Long updatedOn;
    private String url;

    public static final class Builder {
        private Long accountId;
        private List<String> activityIds;
        private Long createdOn;
        private List<String> eventIds;
        private Long expirationInSecs;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f73729id;
        private Long ttl;
        private Long updatedOn;
        private String url;

        public Builder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public Builder activityId(String str) {
            if (Utils.i0(this.activityIds)) {
                this.activityIds = new ArrayList();
            }
            this.activityIds.add(str);
            return this;
        }

        public Builder activityIds(List<String> list) {
            this.activityIds = list;
            return this;
        }

        public VideoSharing build() {
            VideoSharing videoSharing = new VideoSharing();
            videoSharing.setId(this.f73729id);
            videoSharing.setAccountId(this.accountId);
            videoSharing.setEventIds(this.eventIds);
            videoSharing.setActivityIds(this.activityIds);
            videoSharing.setUrl(this.url);
            videoSharing.setCreatedOn(this.createdOn);
            videoSharing.setUpdatedOn(this.updatedOn);
            videoSharing.setExpirationInSecs(this.expirationInSecs);
            videoSharing.setTtl(this.ttl);
            return videoSharing;
        }

        public Builder createdOn(Long l11) {
            this.createdOn = l11;
            return this;
        }

        public Builder eventId(String str) {
            if (Utils.i0(this.eventIds)) {
                this.eventIds = new ArrayList();
            }
            this.eventIds.add(str);
            return this;
        }

        public Builder eventIds(List<String> list) {
            this.eventIds = list;
            return this;
        }

        public Builder expirationInSecs(Long l11) {
            this.expirationInSecs = l11;
            return this;
        }

        public Builder id(String str) {
            this.f73729id = str;
            return this;
        }

        public Builder ttl(Long l11) {
            this.ttl = l11;
            return this;
        }

        public Builder updatedOn(Long l11) {
            this.updatedOn = l11;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public List<String> getActivityIds() {
        return this.activityIds;
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public List<String> getEventIds() {
        return this.eventIds;
    }

    public Long getExpirationInSecs() {
        return this.expirationInSecs;
    }

    public String getId() {
        return this.f73728id;
    }

    public Long getTtl() {
        return this.ttl;
    }

    public Long getUpdatedOn() {
        return this.updatedOn;
    }

    public String getUrl() {
        return this.url;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setActivityIds(List<String> list) {
        this.activityIds = list;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setEventIds(List<String> list) {
        this.eventIds = list;
    }

    public void setExpirationInSecs(Long l11) {
        this.expirationInSecs = l11;
    }

    public void setId(String str) {
        this.f73728id = str;
    }

    public void setTtl(Long l11) {
        this.ttl = l11;
    }

    public void setUpdatedOn(Long l11) {
        this.updatedOn = l11;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
