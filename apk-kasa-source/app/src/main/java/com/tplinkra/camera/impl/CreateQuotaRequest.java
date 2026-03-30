package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes4.dex */
public class CreateQuotaRequest extends Request {
    private String configKey;
    private Long snapshotTimeLimit;
    private Long videoSizeLimit;
    private Long videoTimeLimit;

    public static final class CreateQuotaRequestBuilder {
        private String configKey;
        private Long snapshotTimeLimit;
        private Long videoSizeLimit;
        private Long videoTimeLimit;

        public static CreateQuotaRequestBuilder aCreateQuotaRequest() {
            return new CreateQuotaRequestBuilder();
        }

        public CreateQuotaRequest build() {
            CreateQuotaRequest createQuotaRequest = new CreateQuotaRequest();
            createQuotaRequest.setConfigKey(this.configKey);
            createQuotaRequest.setSnapshotTimeLimit(this.snapshotTimeLimit);
            createQuotaRequest.setVideoTimeLimit(this.videoTimeLimit);
            createQuotaRequest.setVideoSizeLimit(this.videoSizeLimit);
            return createQuotaRequest;
        }

        public CreateQuotaRequestBuilder configKey(String str) {
            this.configKey = str;
            return this;
        }

        public CreateQuotaRequestBuilder snapshotTimeLimit(Long l11) {
            this.snapshotTimeLimit = l11;
            return this;
        }

        public CreateQuotaRequestBuilder videoSizeLimit(Long l11) {
            this.videoSizeLimit = l11;
            return this;
        }

        public CreateQuotaRequestBuilder videoTimeLimit(Long l11) {
            this.videoTimeLimit = l11;
            return this;
        }

        private CreateQuotaRequestBuilder() {
        }
    }

    public static CreateQuotaRequestBuilder builder() {
        return new CreateQuotaRequestBuilder();
    }

    public String getConfigKey() {
        return this.configKey;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.createQuota;
    }

    public Long getSnapshotTimeLimit() {
        return this.snapshotTimeLimit;
    }

    public Long getVideoSizeLimit() {
        return this.videoSizeLimit;
    }

    public Long getVideoTimeLimit() {
        return this.videoTimeLimit;
    }

    public void setConfigKey(String str) {
        this.configKey = str;
    }

    public void setSnapshotTimeLimit(Long l11) {
        this.snapshotTimeLimit = l11;
    }

    public void setVideoSizeLimit(Long l11) {
        this.videoSizeLimit = l11;
    }

    public void setVideoTimeLimit(Long l11) {
        this.videoTimeLimit = l11;
    }
}
