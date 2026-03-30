package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class DeviceTelemetryConfig {

    @Element(name = "StreamProducer")
    private AWSKinesisProducerConfig streamProducer;

    public AWSKinesisProducerConfig getStreamProducer() {
        return this.streamProducer;
    }

    public void setStreamProducer(AWSKinesisProducerConfig aWSKinesisProducerConfig) {
        this.streamProducer = aWSKinesisProducerConfig;
    }
}
