package com.tplinkra.common.attributes;

/* JADX INFO: loaded from: classes7.dex */
public class LongRange extends AbstractRange<Long> {
    private Long from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Long f72314to;

    public static final class Builder {
        private Long from;

        /* JADX INFO: renamed from: to, reason: collision with root package name */
        private Long f72315to;

        public LongRange build() {
            return new LongRange(this);
        }

        public Builder from(Long l11) {
            this.from = l11;
            return this;
        }

        public Builder to(Long l11) {
            this.f72315to = l11;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public LongRange() {
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public Long getFrom() {
        return this.from;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public Long getTo() {
        return this.f72314to;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public void setFrom(Long l11) {
        this.from = l11;
    }

    @Override // com.tplinkra.common.attributes.AbstractRange
    public void setTo(Long l11) {
        this.f72314to = l11;
    }

    private LongRange(Builder builder) {
        setFrom(builder.from);
        setTo(builder.f72315to);
    }
}
