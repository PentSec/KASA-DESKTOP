package com.tplinkra.devicecapability.actions.response.schedule;

import com.tplinkra.devicecapability.actions.response.ActionResponse;

/* JADX INFO: loaded from: classes7.dex */
public class CreateScheduleResponse extends ActionResponse {
    private String scheduleId;

    public static final class Builder {
        private String scheduleId;

        public CreateScheduleResponse build() {
            CreateScheduleResponse createScheduleResponse = new CreateScheduleResponse();
            createScheduleResponse.setScheduleId(this.scheduleId);
            return createScheduleResponse;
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
