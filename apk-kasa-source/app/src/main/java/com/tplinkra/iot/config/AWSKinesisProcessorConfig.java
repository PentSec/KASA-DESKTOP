package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class AWSKinesisProcessorConfig {

    @Element(name = "BackoffTimeInMills")
    private Long backoffTimeInMills;

    @Element(name = "CheckpointIntervalInMills")
    private Long checkpointIntervalInMills;

    @Element(name = "Retries")
    private Integer retries;

    public Long getBackoffTimeInMills() {
        return this.backoffTimeInMills;
    }

    public Long getCheckpointIntervalInMills() {
        return this.checkpointIntervalInMills;
    }

    public Integer getRetries() {
        return this.retries;
    }

    public void setBackoffTimeInMills(Long l11) {
        this.backoffTimeInMills = l11;
    }

    public void setCheckpointIntervalInMills(Long l11) {
        this.checkpointIntervalInMills = l11;
    }

    public void setRetries(Integer num) {
        this.retries = num;
    }
}
