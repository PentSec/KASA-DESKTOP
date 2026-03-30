package com.tplinkra.iot.config;

import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class ComplianceHandlerService {

    @ElementList(entry = "Handler", inline = true, name = "Handler", required = false)
    private List<ComplianceHandlersServiceConfig> handlers;

    public List<ComplianceHandlersServiceConfig> getHandlers() {
        return this.handlers;
    }

    public void setHandlers(List<ComplianceHandlersServiceConfig> list) {
        this.handlers = list;
    }
}
