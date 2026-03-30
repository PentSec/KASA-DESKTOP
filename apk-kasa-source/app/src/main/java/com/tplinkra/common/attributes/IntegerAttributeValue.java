package com.tplinkra.common.attributes;

/* JADX INFO: loaded from: classes7.dex */
public class IntegerAttributeValue extends AbstractNumberAttributeValue<Integer> {
    private Integer absolute;
    private IntegerAttributeLimits limits;
    private IntegerRange range;

    public static final class Builder {
        private Integer absolute;
        private IntegerAttributeLimits limits;
        private IntegerRange range;

        public Builder absolute(Integer num) {
            this.absolute = num;
            return this;
        }

        public IntegerAttributeValue build() {
            return new IntegerAttributeValue(this);
        }

        public Builder limits(IntegerAttributeLimits integerAttributeLimits) {
            this.limits = integerAttributeLimits;
            return this;
        }

        public Builder range(IntegerRange integerRange) {
            this.range = integerRange;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public void setLimits(AbstractNumberAttributeLimits<Integer> abstractNumberAttributeLimits) {
        this.limits = (IntegerAttributeLimits) abstractNumberAttributeLimits;
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public void setRange(AbstractRange<Integer> abstractRange) {
        this.range = (IntegerRange) abstractRange;
    }

    public IntegerAttributeValue() {
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public Integer getAbsolute() {
        return this.absolute;
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public IntegerAttributeLimits getLimits() {
        return this.limits;
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public IntegerRange getRange() {
        return this.range;
    }

    @Override // com.tplinkra.common.attributes.AbstractNumberAttributeValue
    public void setAbsolute(Integer num) {
        this.absolute = num;
    }

    public void setLimits(IntegerAttributeLimits integerAttributeLimits) {
        this.limits = integerAttributeLimits;
    }

    public void setRange(IntegerRange integerRange) {
        this.range = integerRange;
    }

    private IntegerAttributeValue(Builder builder) {
        setAbsolute(builder.absolute);
        setRange(builder.range);
        setLimits(builder.limits);
    }
}
