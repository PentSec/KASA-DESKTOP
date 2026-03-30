package com.tplinkra.iot.config;

import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class DiscoveryAgents {

    @ElementList(entry = "DiscoveryAgent", inline = true, name = "DiscoveryAgent", required = false)
    private List<DiscoveryAgentConfig> discoveryAgent;

    public List<DiscoveryAgentConfig> getDiscoveryAgent() {
        return this.discoveryAgent;
    }

    public void setDiscoveryAgent(List<DiscoveryAgentConfig> list) {
        this.discoveryAgent = list;
    }
}
