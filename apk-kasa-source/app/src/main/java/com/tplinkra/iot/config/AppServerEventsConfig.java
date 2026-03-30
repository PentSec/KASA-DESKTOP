package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class AppServerEventsConfig {

    @Element(name = "StreamConsumer", required = false)
    private AWSKinesisConsumerConfig streamConsumer;

    public AWSKinesisConsumerConfig getStreamConsumer() {
        return this.streamConsumer;
    }

    public void setStreamConsumer(AWSKinesisConsumerConfig aWSKinesisConsumerConfig) {
        this.streamConsumer = aWSKinesisConsumerConfig;
    }
}
