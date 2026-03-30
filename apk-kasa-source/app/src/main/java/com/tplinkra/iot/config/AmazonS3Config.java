package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class AmazonS3Config {

    @Element(name = "BucketName", required = false)
    private String bucketName;

    @Element(name = "Endpoint", required = false)
    private String endpoint;

    @Element(name = "Region", required = false)
    private String region;

    @Element(name = "SseEncrypt", required = false)
    private Boolean sseEncrypt;

    public String getBucketName() {
        return this.bucketName;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public String getRegion() {
        return this.region;
    }

    public Boolean getSseEncrypt() {
        return this.sseEncrypt;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setEndpoint(String str) {
        this.endpoint = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setSseEncrypt(Boolean bool) {
        this.sseEncrypt = bool;
    }
}
