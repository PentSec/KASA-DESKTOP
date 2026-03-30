package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class RedisConfig {

    @Element(name = "AWS", required = false)
    private AWSElasticacheRedisConfig aws;

    @Element(name = "Host", required = false)
    private String host;

    @Element(name = "IsLocal", required = false)
    private Boolean isLocal;

    @Element(name = "MaxIdle", required = false)
    private Integer maxIdle;

    @Element(name = "MaxTotal", required = false)
    private Integer maxTotal;

    @Element(name = "MaxWaitMillis", required = false)
    private Long maxWaitMillis;

    @Element(name = "Port", required = false)
    private Integer port;

    @Element(name = "ShardedEnabled", required = false)
    private Boolean shardedEnabled;

    @Element(name = "TimeoutMillis", required = false)
    private Integer timeout;

    public AWSElasticacheRedisConfig getAws() {
        return this.aws;
    }

    public String getHost() {
        return this.host;
    }

    public Boolean getLocal() {
        return this.isLocal;
    }

    public Integer getMaxIdle() {
        return this.maxIdle;
    }

    public Integer getMaxTotal() {
        return this.maxTotal;
    }

    public Long getMaxWaitMillis() {
        return this.maxWaitMillis;
    }

    public Integer getPort() {
        return this.port;
    }

    public Boolean getShardedEnabled() {
        return this.shardedEnabled;
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public void setAws(AWSElasticacheRedisConfig aWSElasticacheRedisConfig) {
        this.aws = aWSElasticacheRedisConfig;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setLocal(Boolean bool) {
        this.isLocal = bool;
    }

    public void setMaxIdle(Integer num) {
        this.maxIdle = num;
    }

    public void setMaxTotal(Integer num) {
        this.maxTotal = num;
    }

    public void setMaxWaitMillis(Long l11) {
        this.maxWaitMillis = l11;
    }

    public void setPort(Integer num) {
        this.port = num;
    }

    public void setShardedEnabled(Boolean bool) {
        this.shardedEnabled = bool;
    }

    public void setTimeout(Integer num) {
        this.timeout = num;
    }
}
