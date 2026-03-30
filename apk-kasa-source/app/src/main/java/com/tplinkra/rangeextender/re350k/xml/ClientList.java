package com.tplinkra.rangeextender.re350k.xml;

import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "ClientList")
public class ClientList {

    @ElementList(entry = "Client", inline = true, name = "Client", required = false)
    private List<ClientInfo> clientInfo;

    public List<ClientInfo> getClientInfo() {
        return this.clientInfo;
    }

    public void setClientInfo(List<ClientInfo> list) {
        this.clientInfo = list;
    }
}
