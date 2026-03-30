package com.tplinkra.devicecapability.actions.request.color;

import com.tplinkra.devicecapability.actions.request.ActionRequest;
import com.tplinkra.devicecapability.model.Color;

/* JADX INFO: loaded from: classes7.dex */
public class ColorRequest extends ActionRequest {
    private Color color;
    private Integer transitionPeriod;

    public static final class Builder {
        private Color color;
        private Integer transitionPeriod;

        public ColorRequest build() {
            ColorRequest colorRequest = new ColorRequest();
            colorRequest.setColor(this.color);
            colorRequest.setTransitionPeriod(this.transitionPeriod);
            return colorRequest;
        }

        public Builder color(Color color) {
            this.color = color;
            return this;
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

    public Color getColor() {
        return this.color;
    }

    public Integer getTransitionPeriod() {
        return this.transitionPeriod;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setTransitionPeriod(Integer num) {
        this.transitionPeriod = num;
    }
}
