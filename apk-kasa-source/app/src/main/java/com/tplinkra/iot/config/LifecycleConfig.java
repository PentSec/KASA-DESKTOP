package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class LifecycleConfig {

    @Element(name = "LifecycleEventQueue", required = false)
    private AmazonSQSConfig lifecycleEventQueue;

    public AmazonSQSConfig getLifecycleEventQueue() {
        return this.lifecycleEventQueue;
    }

    public void setLifecycleEventQueue(AmazonSQSConfig amazonSQSConfig) {
        this.lifecycleEventQueue = amazonSQSConfig;
    }
}
