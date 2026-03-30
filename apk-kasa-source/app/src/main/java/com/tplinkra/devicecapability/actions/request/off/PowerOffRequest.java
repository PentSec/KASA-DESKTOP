package com.tplinkra.devicecapability.actions.request.off;

import com.tplinkra.devicecapability.actions.request.ActionRequest;

/* JADX INFO: loaded from: classes7.dex */
public class PowerOffRequest extends ActionRequest {
    private Integer transitionPeriod;

    public static final class Builder {
        private Integer transitionPeriod;

        public PowerOffRequest build() {
            PowerOffRequest powerOffRequest = new PowerOffRequest();
            powerOffRequest.setTransitionPeriod(this.transitionPeriod);
            return powerOffRequest;
        }

        public Builder transitionPeriod(Integer num) {
            this.transitionPeriod = num;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Integer getTransitionPeriod() {
        return this.transitionPeriod;
    }

    public void setTransitionPeriod(Integer num) {
        this.transitionPeriod = num;
    }
}
