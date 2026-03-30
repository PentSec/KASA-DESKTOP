package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class ReadWriteStrongConsistencyConfig {

    @Element(name = "RetryLimit", required = true)
    private int retryLimit;

    @Element(name = "WaitBetweenRetryInMs", required = true)
    private int waitBetweenRetryInMs;

    public int getRetryLimit() {
        return this.retryLimit;
    }

    public int getWaitBetweenRetryInMs() {
        return this.waitBetweenRetryInMs;
    }

    public void setRetryLimit(int i11) {
        this.retryLimit = i11;
    }

    public void setWaitBetweenRetryInMs(int i11) {
        this.waitBetweenRetryInMs = i11;
    }
}
