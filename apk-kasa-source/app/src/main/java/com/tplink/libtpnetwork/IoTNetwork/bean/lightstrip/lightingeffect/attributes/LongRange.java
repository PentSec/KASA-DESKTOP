package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

/* JADX INFO: loaded from: classes6.dex */
public class LongRange extends AbstractRange<Long> {
    private Long from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Long f70260to;

    public static final class Builder {
        private Long from;

        /* JADX INFO: renamed from: to, reason: collision with root package name */
        private Long f70261to;

        public LongRange build() {
            return new LongRange(this);
        }

        public Builder from(Long l11) {
            this.from = l11;
            return this;
        }

        public Builder to(Long l11) {
            this.f70261to = l11;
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

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public Long getFrom() {
        return this.from;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public Long getTo() {
        return this.f70260to;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public void setFrom(Long l11) {
        this.from = l11;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.AbstractRange
    public void setTo(Long l11) {
        this.f70260to = l11;
    }

    private LongRange(Builder builder) {
        setFrom(builder.from);
        setTo(builder.f70261to);
    }
}
