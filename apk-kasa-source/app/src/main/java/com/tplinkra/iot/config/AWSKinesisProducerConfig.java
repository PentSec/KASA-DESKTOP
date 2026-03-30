package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class AWSKinesisProducerConfig extends AbstractSecurityConfig {

    @Element(name = "AccessKeyId", required = false)
    private String accessKeyId;

    @Element(name = "AggregationEnabled", required = false)
    private Boolean aggregationEnabled;

    @Element(name = "AggregationMaxCount", required = false)
    private Long aggregationMaxCount;

    @Element(name = "AggregationMaxSize", required = false)
    private Integer aggregationMaxSize;

    @Element(name = "CheckPostedMessage", required = false)
    private Boolean checkPostedMessage;

    @Element(name = "CheckPostedMessageTimeoutMs", required = false)
    private Long checkPostedMessageTimeoutMs;

    @Element(name = "CollectionMaxCount", required = false)
    private Integer collectionMaxCount;

    @Element(name = "CollectionMaxSize", required = false)
    private Long collectionMaxSize;

    @Element(name = "ConnectTimeout", required = false)
    private Integer connectTimeout;

    @Element(name = "CredentialsRefreshDelay", required = false)
    private Long credentialsRefreshDelay;

    @Element(name = "DisableCbor", required = false)
    private Boolean disableCbor;

    @Element(name = "ExternalAccountRegion", required = false)
    private String externalAccountRegion;

    @Element(name = "ExternalRoleArn", required = false)
    private String externalAccountRoleArn;

    @Element(name = "ExternalRoleId", required = false)
    private String externalRoleId;

    @Element(name = "ExternalRoleSessionName", required = false)
    private String externalRoleSessionName;

    @Element(name = "FailIfThrottled", required = false)
    private Boolean failIfThrottled;

    @Element(name = "KinesisEndpoint", required = false)
    private String kinesisEndpoint;

    @Element(name = "KinesisPort", required = false)
    private Integer kinesisPort;

    @Element(name = "LogLevel", required = false)
    private String logLevel;

    @Element(name = "MaxConnections", required = false)
    private Integer maxConnections;

    @Element(name = "MetricsGranularity", required = false)
    private String metricsGranularity;

    @Element(name = "MetricsLevel", required = false)
    private String metricsLevel;

    @Element(name = "MetricsNamespace", required = false)
    private String metricsNamespace;

    @Element(name = "MetricsUploadDelay", required = false)
    private Integer metricsUploadDelay;

    @Element(name = "MinConnections", required = false)
    private Integer minConnections;

    @Element(name = "RateLimit", required = false)
    private Long rateLimit;

    @Element(name = "RecordMaxBufferTime", required = false)
    private Long recordMaxBufferTime;

    @Element(name = "RecordTtl", required = false)
    private Long recordTtl;

    @Element(name = "Region", required = false)
    private String region;

    @Element(name = "RequestTimeout", required = false)
    private Integer requestTimeout;

    @Element(name = "SecretAccessKey", required = false)
    private String secretAccessKey;

    @Element(name = "StreamName", required = false)
    private String streamName;

    @Element(name = "ThreadPoolSize", required = false)
    private Integer threadPoolSize;

    @Element(name = "ThreadingModel", required = false)
    private String threadingModel;

    @Element(name = "VerifyCertificate", required = false)
    private Boolean verifyCertificate;

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public Boolean getAggregationEnabled() {
        return this.aggregationEnabled;
    }

    public Long getAggregationMaxCount() {
        return this.aggregationMaxCount;
    }

    public Integer getAggregationMaxSize() {
        return this.aggregationMaxSize;
    }

    public Boolean getCheckPostedMessage() {
        return this.checkPostedMessage;
    }

    public Long getCheckPostedMessageTimeoutMs() {
        return this.checkPostedMessageTimeoutMs;
    }

    public Integer getCollectionMaxCount() {
        return this.collectionMaxCount;
    }

    public Long getCollectionMaxSize() {
        return this.collectionMaxSize;
    }

    public Integer getConnectTimeout() {
        return this.connectTimeout;
    }

    public Long getCredentialsRefreshDelay() {
        return this.credentialsRefreshDelay;
    }

    public Boolean getDisableCbor() {
        return this.disableCbor;
    }

    public String getExternalAccountRegion() {
        return this.externalAccountRegion;
    }

    public String getExternalAccountRoleArn() {
        return this.externalAccountRoleArn;
    }

    public String getExternalRoleId() {
        return this.externalRoleId;
    }

    public String getExternalRoleSessionName() {
        return this.externalRoleSessionName;
    }

    public Boolean getFailIfThrottled() {
        return this.failIfThrottled;
    }

    public String getKinesisEndpoint() {
        return this.kinesisEndpoint;
    }

    public Integer getKinesisPort() {
        return this.kinesisPort;
    }

    public String getLogLevel() {
        return this.logLevel;
    }

    public Integer getMaxConnections() {
        return this.maxConnections;
    }

    public String getMetricsGranularity() {
        return this.metricsGranularity;
    }

    public String getMetricsLevel() {
        return this.metricsLevel;
    }

    public String getMetricsNamespace() {
        return this.metricsNamespace;
    }

    public Integer getMetricsUploadDelay() {
        return this.metricsUploadDelay;
    }

    public Integer getMinConnections() {
        return this.minConnections;
    }

    public Long getRateLimit() {
        return this.rateLimit;
    }

    public Long getRecordMaxBufferTime() {
        return this.recordMaxBufferTime;
    }

    public Long getRecordTtl() {
        return this.recordTtl;
    }

    public String getRegion() {
        return this.region;
    }

    public Integer getRequestTimeout() {
        return this.requestTimeout;
    }

    public String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public Integer getThreadPoolSize() {
        return this.threadPoolSize;
    }

    public String getThreadingModel() {
        return this.threadingModel;
    }

    public Boolean getVerifyCertificate() {
        return this.verifyCertificate;
    }

    public void setAccessKeyId(String str) {
        this.accessKeyId = str;
    }

    public void setAggregationEnabled(Boolean bool) {
        this.aggregationEnabled = bool;
    }

    public void setAggregationMaxCount(Long l11) {
        this.aggregationMaxCount = l11;
    }

    public void setAggregationMaxSize(Integer num) {
        this.aggregationMaxSize = num;
    }

    public void setCheckPostedMessage(Boolean bool) {
        this.checkPostedMessage = bool;
    }

    public void setCheckPostedMessageTimeoutMs(Long l11) {
        this.checkPostedMessageTimeoutMs = l11;
    }

    public void setCollectionMaxCount(Integer num) {
        this.collectionMaxCount = num;
    }

    public void setCollectionMaxSize(Long l11) {
        this.collectionMaxSize = l11;
    }

    public void setConnectTimeout(Integer num) {
        this.connectTimeout = num;
    }

    public void setCredentialsRefreshDelay(Long l11) {
        this.credentialsRefreshDelay = l11;
    }

    public void setDisableCbor(Boolean bool) {
        this.disableCbor = bool;
    }

    public void setExternalAccountRegion(String str) {
        this.externalAccountRegion = str;
    }

    public void setExternalAccountRoleArn(String str) {
        this.externalAccountRoleArn = str;
    }

    public void setExternalRoleId(String str) {
        this.externalRoleId = str;
    }

    public void setExternalRoleSessionName(String str) {
        this.externalRoleSessionName = str;
    }

    public void setFailIfThrottled(Boolean bool) {
        this.failIfThrottled = bool;
    }

    public void setKinesisEndpoint(String str) {
        this.kinesisEndpoint = str;
    }

    public void setKinesisPort(Integer num) {
        this.kinesisPort = num;
    }

    public void setLogLevel(String str) {
        this.logLevel = str;
    }

    public void setMaxConnections(Integer num) {
        this.maxConnections = num;
    }

    public void setMetricsGranularity(String str) {
        this.metricsGranularity = str;
    }

    public void setMetricsLevel(String str) {
        this.metricsLevel = str;
    }

    public void setMetricsNamespace(String str) {
        this.metricsNamespace = str;
    }

    public void setMetricsUploadDelay(Integer num) {
        this.metricsUploadDelay = num;
    }

    public void setMinConnections(Integer num) {
        this.minConnections = num;
    }

    public void setRateLimit(Long l11) {
        this.rateLimit = l11;
    }

    public void setRecordMaxBufferTime(Long l11) {
        this.recordMaxBufferTime = l11;
    }

    public void setRecordTtl(Long l11) {
        this.recordTtl = l11;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setRequestTimeout(Integer num) {
        this.requestTimeout = num;
    }

    public void setSecretAccessKey(String str) {
        this.secretAccessKey = str;
    }

    public void setStreamName(String str) {
        this.streamName = str;
    }

    public void setThreadPoolSize(Integer num) {
        this.threadPoolSize = num;
    }

    public void setThreadingModel(String str) {
        this.threadingModel = str;
    }

    public void setVerifyCertificate(Boolean bool) {
        this.verifyCertificate = bool;
    }
}
