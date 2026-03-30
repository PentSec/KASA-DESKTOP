package com.tplinkra.iot.config.messagebroker;

import com.tplinkra.iot.config.AWSKinesisConsumerConfig;
import com.tplinkra.iot.config.AWSKinesisProducerConfig;
import com.tplinkra.iot.config.JMSDestinationConfig;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class MessageBrokerConfig {

    @Element(name = "MessageBrokerProvider", required = false)
    private String messageBrokerProvider;

    @Element(name = "StreamConsumer", required = false)
    private AWSKinesisConsumerConfig streamConsumer;

    @Element(name = "StreamProducer", required = false)
    private AWSKinesisProducerConfig streamProducer;

    @Element(name = "Topic", required = false)
    private JMSDestinationConfig topic;

    public String getMessageBrokerProvider() {
        return this.messageBrokerProvider;
    }

    public AWSKinesisConsumerConfig getStreamConsumer() {
        return this.streamConsumer;
    }

    public AWSKinesisProducerConfig getStreamProducer() {
        return this.streamProducer;
    }

    public JMSDestinationConfig getTopic() {
        return this.topic;
    }

    public void setMessageBrokerProvider(String str) {
        this.messageBrokerProvider = str;
    }

    public void setStreamConsumer(AWSKinesisConsumerConfig aWSKinesisConsumerConfig) {
        this.streamConsumer = aWSKinesisConsumerConfig;
    }

    public void setStreamProducer(AWSKinesisProducerConfig aWSKinesisProducerConfig) {
        this.streamProducer = aWSKinesisProducerConfig;
    }

    public void setTopic(JMSDestinationConfig jMSDestinationConfig) {
        this.topic = jMSDestinationConfig;
    }
}
