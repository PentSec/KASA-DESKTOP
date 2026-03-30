package com.tplinkra.devicecapability.actions.request.on;

import com.tplinkra.devicecapability.actions.request.ActionRequest;

/* JADX INFO: loaded from: classes7.dex */
public class PowerOnRequest extends ActionRequest {
    private Integer transitionPeriod;

    public static final class Builder {
        private Integer transitionPeriod;

        public PowerOnRequest build() {
            PowerOnRequest powerOnRequest = new PowerOnRequest();
            powerOnRequest.setTransitionPeriod(this.transitionPeriod);
            return powerOnRequest;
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
