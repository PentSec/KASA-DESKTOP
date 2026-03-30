package com.tplinkra.common.attributes;

/* JADX INFO: loaded from: classes7.dex */
public class LongAttributeValue extends AbstractNumberAttributeValue<Long> {
    private Long absolute;
    private LongAttributeLimits limits;
    private LongRange range;

    public static final class Builder {
        private Long absolute;
        private LongAttributeLimits limits;
        private LongRange range;

        public Builder absolute(Long l11) {
            this.absolute = l11;
            return this;
        }

        public LongAttributeValue build() {
            return new LongAttributeValue(this);
        }

        public Builder limits(LongAttributeLimits longAttributeLimits) {
            this.limits = longAttributeLimits;
            return this;
        }

        public Builder range(LongRange longRange) {
            this.range = longRange;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public void setLimits(AbstractNumberAttributeLimits<Long> abstractNumberAttributeLimits) {
        this.limits = (LongAttributeLimits) abstractNumberAttributeLimits;
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public void setRange(AbstractRange<Long> abstractRange) {
        this.range = (LongRange) abstractRange;
    }

    public LongAttributeValue() {
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public Long getAbsolute() {
        return this.absolute;
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public LongAttributeLimits getLimits() {
        return this.limits;
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public LongRange getRange() {
        return this.range;
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public void setAbsolute(Long l11) {
        this.absolute = l11;
    }

    public void setLimits(LongAttributeLimits longAttributeLimits) {
        this.limits = longAttributeLimits;
    }

    public void setRange(LongRange longRange) {
        this.range = longRange;
    }

    private LongAttributeValue(Builder builder) {
        setAbsolute(builder.absolute);
        setRange(builder.range);
        setLimits(builder.limits);
    }
}
