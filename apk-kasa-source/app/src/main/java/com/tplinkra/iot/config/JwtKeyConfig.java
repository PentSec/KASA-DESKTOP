package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class JwtKeyConfig extends AbstractSecurityConfig {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @Element(name = "Id")
    private String f72821id;

    @Element(name = "PrivateKey", required = false)
    private String privateKey;

    @Element(name = "PublicKey", required = false)
    private String publicKey;

    @Element(name = "Type", required = false)
    private String type;

    public String getId() {
        return this.f72821id;
    }

    public String getPrivateKey() {
        return this.privateKey;
    }

    public String getPublicKey() {
        return this.publicKey;
    }

    public String getType() {
        return this.type;
    }

    public void setId(String str) {
        this.f72821id = str;
    }

    public void setPrivateKey(String str) {
        this.privateKey = str;
    }

    public void setPublicKey(String str) {
        this.publicKey = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
