package com.tplinkra.iot.config;

import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class ProactiveStateReportConfig {

    @ElementList(entry = "Consumer", inline = true, name = "Consumer")
    private List<IntegrationClient> consumerConfigs;

    public List<IntegrationClient> getConsumerConfigs() {
        return this.consumerConfigs;
    }

    public void setConsumerConfigs(List<IntegrationClient> list) {
        this.consumerConfigs = list;
    }
}
