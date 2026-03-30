package com.tplinkra.common.attributes;

/* JADX INFO: loaded from: classes7.dex */
public class IntegerRange extends AbstractRange<Integer> {
    private Integer from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Integer f72312to;

    public static final class Builder {
        private Integer from;

        /* JADX INFO: renamed from: to, reason: collision with root package name */
        private Integer f72313to;

        public IntegerRange build() {
            return new IntegerRange(this);
        }

        public Builder from(Integer num) {
            this.from = num;
            return this;
        }

        public Builder to(Integer num) {
            this.f72313to = num;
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

    @Override // com.tplinkra.common.attributes.AbstractRange
    public Integer getFrom() {
        return this.from;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public Integer getTo() {
        return this.f72312to;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public void setFrom(Integer num) {
        this.from = num;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public void setTo(Integer num) {
        this.f72312to = num;
    }

    private IntegerRange(Builder builder) {
        setFrom(builder.from);
        setTo(builder.f72313to);
    }
}
