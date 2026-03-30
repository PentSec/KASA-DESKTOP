package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

/* JADX INFO: loaded from: classes6.dex */
public class DoubleAttributeValue extends AbstractNumberAttributeValue<Double> {
    private Double absolute;
    private DoubleAttributeLimits limits;
    private DoubleRange range;

    public static final class Builder {
        private Double absolute;
        private DoubleAttributeLimits limits;
        private DoubleRange range;

        private Builder() {
        }

        public Builder absolute(Double d11) {
            this.absolute = d11;
            return this;
        }

        public DoubleAttributeValue build() {
            return new DoubleAttributeValue(this);
        }

        public Builder limits(DoubleAttributeLimits doubleAttributeLimits) {
            this.limits = doubleAttributeLimits;
            return this;
        }

        public Builder range(DoubleRange doubleRange) {
            this.range = doubleRange;
            return this;
        }
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractNumberAttributeValue
    public void setLimits(AbstractNumberAttributeLimits<Double> abstractNumberAttributeLimits) {
        this.limits = (DoubleAttributeLimits) abstractNumberAttributeLimits;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractNumberAttributeValue
    public void setRange(AbstractRange<Double> abstractRange) {
        this.range = (DoubleRange) abstractRange;
    }

    public DoubleAttributeValue() {
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractNumberAttributeValue
    public Double getAbsolute() {
        return this.absolute;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractNumberAttributeValue
    public DoubleAttributeLimits getLimits() {
        return this.limits;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractNumberAttributeValue
    public DoubleRange getRange() {
        return this.range;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractNumberAttributeValue
    public void setAbsolute(Double d11) {
        this.absolute = d11;
    }

    public void setLimits(DoubleAttributeLimits doubleAttributeLimits) {
        this.limits = doubleAttributeLimits;
    }

    public void setRange(DoubleRange doubleRange) {
        this.range = doubleRange;
    }

    private DoubleAttributeValue(Builder builder) {
        setAbsolute(builder.absolute);
        setRange(builder.range);
        setLimits(builder.limits);
    }
}
