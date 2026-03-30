package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

/* JADX INFO: loaded from: classes6.dex */
public class DoubleRange extends AbstractRange<Double> {
    private Double from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Double f70256to;

    public static final class Builder {
        private Double from;

        /* JADX INFO: renamed from: to, reason: collision with root package name */
        private Double f70257to;

        private Builder() {
        }

        public DoubleRange build() {
            return new DoubleRange(this);
        }

        public Builder from(Double d11) {
            this.from = d11;
            return this;
        }

        public Builder to(Double d11) {
            this.f70257to = d11;
            return this;
        }
    }

    public DoubleRange() {
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public Double getFrom() {
        return this.from;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public Double getTo() {
        return this.f70256to;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public void setFrom(Double d11) {
        this.from = d11;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public void setTo(Double d11) {
        this.f70256to = d11;
    }

    private DoubleRange(Builder builder) {
        setFrom(builder.from);
        setTo(builder.f70257to);
    }
}
