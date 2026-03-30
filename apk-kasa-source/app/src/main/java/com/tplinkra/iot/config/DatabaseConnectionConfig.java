package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class DatabaseConnectionConfig extends AbstractSecurityConfig {

    @Element(name = "ConnectionMaxAge", required = false)
    private Integer ConnectionMaxAge;

    @Element(name = "CryptoProvider", required = false)
    private String cryptoProvider;

    @Element(name = "Driver", required = false)
    private String driver;

    @Element(name = "Location", required = false)
    private String location;

    @Element(name = "UsePooledConnectionSource", required = false)
    private Boolean usePooledConnectionSource;

    @Element(name = "Version", required = false)
    private String version;

    public Integer getConnectionMaxAge() {
        return this.ConnectionMaxAge;
    }

    public String getCryptoProvider() {
        return this.cryptoProvider;
    }

    public String getDriver() {
        return this.driver;
    }

    public String getLocation() {
        return this.location;
    }

    public Boolean getUsePooledConnectionSource() {
        return this.usePooledConnectionSource;
    }

    public String getVersion() {
        return this.version;
    }

    public void setConnectionMaxAge(Integer num) {
        this.ConnectionMaxAge = num;
    }

    public void setCryptoProvider(String str) {
        this.cryptoProvider = str;
    }

    public void setDriver(String str) {
        this.driver = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setUsePooledConnectionSource(Boolean bool) {
        this.usePooledConnectionSource = bool;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
