package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

/* JADX INFO: loaded from: classes6.dex */
public class IntegerRange extends AbstractRange<Integer> {
    private Integer from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Integer f70258to;

    public static final class Builder {
        private Integer from;

        /* JADX INFO: renamed from: to, reason: collision with root package name */
        private Integer f70259to;

        public IntegerRange build() {
            return new IntegerRange(this);
        }

        public Builder from(Integer num) {
            this.from = num;
            return this;
        }

        public Builder to(Integer num) {
            this.f70259to = num;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public IntegerRange() {
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public Integer getFrom() {
        return this.from;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public Integer getTo() {
        return this.f70258to;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public void setFrom(Integer num) {
        this.from = num;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public void setTo(Integer num) {
        this.f70258to = num;
    }

    private IntegerRange(Builder builder) {
        setFrom(builder.from);
        setTo(builder.f70259to);
    }
}
