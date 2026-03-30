package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class ComplianceHandlersServiceConfig {

    @Element(name = "Endpoint")
    private String endpoint;

    @Element(name = "EndpointType")
    private String endpointType;

    @Element(name = "Name")
    private String name;

    public String getEndpoint() {
        return this.endpoint;
    }

    public String getEndpointType() {
        return this.endpointType;
    }

    public String getName() {
        return this.name;
    }

    public void setEndpoint(String str) {
        this.endpoint = str;
    }

    public void setEndpointType(String str) {
        this.endpointType = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
