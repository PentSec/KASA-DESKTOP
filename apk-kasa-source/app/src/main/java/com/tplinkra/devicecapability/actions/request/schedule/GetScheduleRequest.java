package com.tplinkra.devicecapability.actions.request.schedule;

import com.tplinkra.devicecapability.actions.request.ActionRequest;

/* JADX INFO: loaded from: classes7.dex */
public class GetScheduleRequest extends ActionRequest {
    private String scheduleId;

    public static final class Builder {
        private String scheduleId;

        public GetScheduleRequest build() {
            GetScheduleRequest getScheduleRequest = new GetScheduleRequest();
            getScheduleRequest.setScheduleId(this.scheduleId);
            return getScheduleRequest;
        }

        public Builder scheduleId(String str) {
            this.scheduleId = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getScheduleId() {
        return this.scheduleId;
    }

    public void setScheduleId(String str) {
        this.scheduleId = str;
    }
}
