package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class EventBusConfig {

    @Element(name = "Async", required = false)
    private Boolean async;

    @Element(name = "ExecutorThreadPoolSize", required = false)
    private Integer executorThreadPoolSize;

    @Element(name = "ExecutorThreadPoolTimeout", required = false)
    private Integer executorThreadPoolTimeout;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @Element(name = "Id", required = false)
    private String f72819id;

    public Boolean getAsync() {
        return this.async;
    }

    public Integer getExecutorThreadPoolSize() {
        return this.executorThreadPoolSize;
    }

    public Integer getExecutorThreadPoolTimeout() {
        return this.executorThreadPoolTimeout;
    }

    public String getId() {
        return this.f72819id;
    }

    public void setAsync(Boolean bool) {
        this.async = bool;
    }

    public void setExecutorThreadPoolSize(Integer num) {
        this.executorThreadPoolSize = num;
    }

    public void setExecutorThreadPoolTimeout(Integer num) {
        this.executorThreadPoolTimeout = num;
    }

    public void setId(String str) {
        this.f72819id = str;
    }
}
