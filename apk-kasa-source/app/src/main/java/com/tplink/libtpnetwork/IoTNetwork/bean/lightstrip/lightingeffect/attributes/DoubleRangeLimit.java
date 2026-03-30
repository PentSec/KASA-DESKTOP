package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

/* JADX INFO: loaded from: classes6.dex */
public class DoubleRangeLimit extends AbstractRangeLimit<Double> {
    private DoubleRange max;
    private DoubleRange min;

    public static final class Builder {
        private DoubleRange max;
        private DoubleRange min;

        public DoubleRangeLimit build() {
            DoubleRangeLimit doubleRangeLimit = new DoubleRangeLimit();
            doubleRangeLimit.setMax(this.max);
            doubleRangeLimit.setMin(this.min);
            return doubleRangeLimit;
        }

        public Builder max(DoubleRange doubleRange) {
            this.max = doubleRange;
            return this;
        }

        public Builder min(DoubleRange doubleRange) {
            this.min = doubleRange;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public void setMax(AbstractRange<Double> abstractRange) {
        this.max = (DoubleRange) abstractRange;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public void setMin(AbstractRange<Double> abstractRange) {
        this.min = (DoubleRange) abstractRange;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public DoubleRange getMax() {
        return this.max;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public DoubleRange getMin() {
        return this.min;
    }

    public void setMax(DoubleRange doubleRange) {
        this.max = doubleRange;
    }

    public void setMin(DoubleRange doubleRange) {
        this.min = doubleRange;
    }
}
