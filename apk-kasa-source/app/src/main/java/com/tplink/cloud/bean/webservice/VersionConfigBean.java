package com.tplink.cloud.bean.webservice;

/* JADX INFO: loaded from: classes3.dex */
public class VersionConfigBean {
    private String httpsUrl;
    private String md5;
    private String name;
    private String type;
    private String url;
    private int version;

    public VersionConfigBean() {
    }

    public String getHttpsUrl() {
        return this.httpsUrl;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVersion() {
        return this.version;
    }

    public void setHttpsUrl(String str) {
        this.httpsUrl = str;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVersion(int i11) {
        this.version = i11;
    }

    public VersionConfigBean(String str, String str2, int i11) {
        this.type = str;
        this.name = str2;
        this.version = i11;
    }

    public VersionConfigBean(String str, String str2, int i11, String str3, String str4) {
        this.type = str;
        this.name = str2;
        this.version = i11;
        this.url = str3;
        this.md5 = str4;
    }
}
