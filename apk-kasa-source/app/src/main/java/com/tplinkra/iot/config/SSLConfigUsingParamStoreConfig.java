package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class SSLConfigUsingParamStoreConfig {

    @Element(name = "PrivateKey", required = false)
    private String privateKey;

    @Element(name = "PublicKey", required = false)
    private String publicKey;

    public String getPrivateKey() {
        return this.privateKey;
    }

    public String getPublicKey() {
        return this.publicKey;
    }

    public void setPrivateKey(String str) {
        this.privateKey = str;
    }

    public void setPublicKey(String str) {
        this.publicKey = str;
    }
}
