package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

/* JADX INFO: loaded from: classes6.dex */
public class LongRangeLimit extends AbstractRangeLimit<Long> {
    private LongRange max;
    private LongRange min;

    public static final class Builder {
        private LongRange max;
        private LongRange min;

        public LongRangeLimit build() {
            LongRangeLimit longRangeLimit = new LongRangeLimit();
            longRangeLimit.setMax(this.max);
            longRangeLimit.setMin(this.min);
            return longRangeLimit;
        }

        public Builder max(LongRange longRange) {
            this.max = longRange;
            return this;
        }

        public Builder min(LongRange longRange) {
            this.min = longRange;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public void setMax(AbstractRange<Long> abstractRange) {
        this.max = (LongRange) abstractRange;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public void setMin(AbstractRange<Long> abstractRange) {
        this.min = (LongRange) abstractRange;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public LongRange getMax() {
        return this.max;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRangeLimit
    public LongRange getMin() {
        return this.min;
    }

    public void setMax(LongRange longRange) {
        this.max = longRange;
    }

    public void setMin(LongRange longRange) {
        this.min = longRange;
    }
}
