package com.tplinkra.iot.config;

import com.tplink.libtpmediastatistics.SSLClient;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class AmazonAWSConfig {

    @Element(name = "AccessKeyId", required = false)
    private String accessKeyId;

    @Element(name = "AccountId", required = false)
    private String accountId;

    @Element(name = "CredentialProvider", required = false)
    private String credentialProvider;

    @Element(name = "MaxConnections", required = false)
    private Integer maxConnections;

    @Element(name = "Profile", required = false)
    private String profile;

    @Element(name = "Region")
    private String region;

    @Element(name = "SecretAccessKey", required = false)
    private String secretAccessKey;

    @Element(name = "SocketTimeout", required = false)
    private Integer socketTimeout;

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getCredentialProvider() {
        return this.credentialProvider;
    }

    public Integer getMaxConnections() {
        return this.maxConnections;
    }

    public String getProfile() {
        return this.profile;
    }

    public String getRegion() {
        return this.region;
    }

    public String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    public Integer getSocketTimeout() {
        return this.socketTimeout;
    }

    public void setAccessKeyId(String str) {
        this.accessKeyId = str;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setCredentialProvider(String str) {
        this.credentialProvider = str;
    }

    public void setMaxConnections(Integer num) {
        this.maxConnections = num;
    }

    public void setProfile(String str) {
        this.profile = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setSecretAccessKey(String str) {
        this.secretAccessKey = str;
    }

    public void setSocketTimeout(Integer num) {
        this.socketTimeout = num;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (getRegion() != null) {
            sb2.append("Region : ");
            sb2.append(getRegion());
            sb2.append(SSLClient.COMMA);
        }
        if (getCredentialProvider() != null) {
            sb2.append("CredentialsProvider : ");
            sb2.append(getCredentialProvider());
            sb2.append(SSLClient.COMMA);
        }
        if (getProfile() != null) {
            sb2.append("Profile : ");
            sb2.append(getProfile());
            sb2.append(SSLClient.COMMA);
        }
        if (getSocketTimeout() != null) {
            sb2.append("SocketTimeout : ");
            sb2.append(getSocketTimeout());
            sb2.append(SSLClient.COMMA);
        }
        if (getAccessKeyId() != null) {
            sb2.append("AccessKeyId : ");
            sb2.append(getAccessKeyId());
            sb2.append(SSLClient.COMMA);
        }
        if (getSecretAccessKey() != null) {
            sb2.append("SecretAccesskey : ");
            sb2.append(getSecretAccessKey());
        }
        if (getMaxConnections() != null) {
            sb2.append("MaxConnections : ");
            sb2.append(getMaxConnections());
        }
        sb2.append("}");
        return sb2.toString();
    }
}
