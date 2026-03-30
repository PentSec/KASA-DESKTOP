package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class PrismicConfig {

    @Element(name = "IntegrationClient", required = false)
    private IntegrationClient integrationClient;

    public IntegrationClient getIntegrationClient() {
        return this.integrationClient;
    }

    public void setIntegrationClient(IntegrationClient integrationClient) {
        this.integrationClient = integrationClient;
    }
}
