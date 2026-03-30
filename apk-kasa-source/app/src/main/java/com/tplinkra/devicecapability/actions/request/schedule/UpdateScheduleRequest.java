package com.tplinkra.devicecapability.actions.request.schedule;

import com.tplinkra.devicecapability.actions.request.ActionRequest;
import com.tplinkra.iot.devices.common.Schedule;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateScheduleRequest extends ActionRequest {
    private Schedule schedule;

    public static final class Builder {
        private Schedule schedule;

        public UpdateScheduleRequest build() {
            UpdateScheduleRequest updateScheduleRequest = new UpdateScheduleRequest();
            updateScheduleRequest.setSchedule(this.schedule);
            return updateScheduleRequest;
        }

        public Builder schedule(Schedule schedule) {
            this.schedule = schedule;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Schedule getSchedule() {
        return this.schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }
}
