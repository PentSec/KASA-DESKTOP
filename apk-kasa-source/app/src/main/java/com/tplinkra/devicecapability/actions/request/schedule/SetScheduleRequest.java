package com.tplinkra.devicecapability.actions.request.schedule;

import com.tplinkra.devicecapability.actions.request.ActionRequest;

/* JADX INFO: loaded from: classes7.dex */
public class SetScheduleRequest extends ActionRequest {
    Boolean enabled;

    public static final class Builder {
        Boolean enabled;

        public SetScheduleRequest build() {
            SetScheduleRequest setScheduleRequest = new SetScheduleRequest();
            setScheduleRequest.setEnabled(this.enabled);
            return setScheduleRequest;
        }

        public Builder enabled(Boolean bool) {
            this.enabled = bool;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }
}
