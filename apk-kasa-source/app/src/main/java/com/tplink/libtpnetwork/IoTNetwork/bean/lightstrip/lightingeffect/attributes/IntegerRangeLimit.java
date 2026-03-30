package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

/* JADX INFO: loaded from: classes6.dex */
public class IntegerRangeLimit extends AbstractRangeLimit<Integer> {
    private IntegerRange max;
    private IntegerRange min;

    public static final class Builder {
        private IntegerRange max;
        private IntegerRange min;

        public IntegerRangeLimit build() {
            IntegerRangeLimit integerRangeLimit = new IntegerRangeLimit();
            integerRangeLimit.setMax(this.max);
            integerRangeLimit.setMin(this.min);
            return integerRangeLimit;
        }

        public Builder max(IntegerRange integerRange) {
            this.max = integerRange;
            return this;
        }

        public Builder min(IntegerRange integerRange) {
            this.min = integerRange;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public void setMax(AbstractRange<Integer> abstractRange) {
        this.max = (IntegerRange) abstractRange;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public void setMin(AbstractRange<Integer> abstractRange) {
        this.min = (IntegerRange) abstractRange;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public IntegerRange getMax() {
        return this.max;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public IntegerRange getMin() {
        return this.min;
    }

    public void setMax(IntegerRange integerRange) {
        this.max = integerRange;
    }

    public void setMin(IntegerRange integerRange) {
        this.min = integerRange;
    }
}
