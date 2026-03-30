package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class EventBusSubscriberConfig {

    @Element(name = "ExecutorThreadPool", required = false)
    private ExecutorThreadPoolConfig executorThreadPoolConfig;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @Element(name = "Id", required = false)
    private String f72820id;

    public ExecutorThreadPoolConfig getExecutorThreadPoolConfig() {
        return this.executorThreadPoolConfig;
    }

    public String getId() {
        return this.f72820id;
    }

    public void setExecutorThreadPoolConfig(ExecutorThreadPoolConfig executorThreadPoolConfig) {
        this.executorThreadPoolConfig = executorThreadPoolConfig;
    }

    public void setId(String str) {
        this.f72820id = str;
    }
}
