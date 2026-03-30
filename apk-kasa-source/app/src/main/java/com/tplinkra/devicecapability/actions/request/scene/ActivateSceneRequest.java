package com.tplinkra.devicecapability.actions.request.scene;

import com.tplinkra.devicecapability.actions.request.ActionRequest;

/* JADX INFO: loaded from: classes7.dex */
public class ActivateSceneRequest extends ActionRequest {
    private Long sceneId;

    public static final class Builder {
        private Long sceneId;

        public ActivateSceneRequest build() {
            ActivateSceneRequest activateSceneRequest = new ActivateSceneRequest();
            activateSceneRequest.setSceneId(this.sceneId);
            return activateSceneRequest;
        }

        public Builder sceneId(Long l11) {
            this.sceneId = l11;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getSceneId() {
        return this.sceneId;
    }

    public void setSceneId(Long l11) {
        this.sceneId = l11;
    }
}
