package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class DistributedLockConfig {

    @Element(name = "Cache", required = false)
    private CacheConfig cache;

    @Element(name = "DefaultTimeoutInSeconds", required = false)
    private Integer defaultTimeoutInSeconds;

    public CacheConfig getCache() {
        return this.cache;
    }

    public Integer getDefaultTimeoutInSeconds() {
        return this.defaultTimeoutInSeconds;
    }

    public void setCache(CacheConfig cacheConfig) {
        this.cache = cacheConfig;
    }

    public void setDefaultTimeoutInSeconds(Integer num) {
        this.defaultTimeoutInSeconds = num;
    }
}
