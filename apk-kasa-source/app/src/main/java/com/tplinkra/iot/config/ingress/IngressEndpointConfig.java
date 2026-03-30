package com.tplinkra.iot.config.ingress;

import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class IngressEndpointConfig {

    @ElementList(entry = "RegionalEndpoint", inline = true, name = "RegionalEndpoint", required = false)
    private List<RegionalEndpointConfig> endpoints;

    public List<RegionalEndpointConfig> getEndpoints() {
        return this.endpoints;
    }

    public void setEndpoints(List<RegionalEndpointConfig> list) {
        this.endpoints = list;
    }
}
