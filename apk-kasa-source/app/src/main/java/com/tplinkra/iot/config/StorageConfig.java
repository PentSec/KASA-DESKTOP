package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class StorageConfig {

    @Element(name = "LocalStorageDirectory")
    private String localStorageDirectory;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    @Element(name = "S3", required = false)
    private AmazonS3Config f72823s3;

    public String getLocalStorageDirectory() {
        return this.localStorageDirectory;
    }

    public AmazonS3Config getS3() {
        return this.f72823s3;
    }

    public void setLocalStorageDirectory(String str) {
        this.localStorageDirectory = str;
    }

    public void setS3(AmazonS3Config amazonS3Config) {
        this.f72823s3 = amazonS3Config;
    }
}
