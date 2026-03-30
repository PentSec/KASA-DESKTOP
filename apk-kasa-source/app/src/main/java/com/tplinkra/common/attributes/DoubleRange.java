package com.tplinkra.common.attributes;

/* JADX INFO: loaded from: classes7.dex */
public class DoubleRange extends AbstractRange<Double> {
    private Double from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Double f72310to;

    public static final class Builder {
        private Double from;

        /* JADX INFO: renamed from: to, reason: collision with root package name */
        private Double f72311to;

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
            this.f72311to = d11;
            return this;
        }
    }

    public DoubleRange() {
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public Double getFrom() {
        return this.from;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public Double getTo() {
        return this.f72310to;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public void setFrom(Double d11) {
        this.from = d11;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public void setTo(Double d11) {
        this.f72310to = d11;
    }

    private DoubleRange(Builder builder) {
        setFrom(builder.from);
        setTo(builder.f72311to);
    }
}
