package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "get_client_listResponse")
public class GetClientListResponse {

    @Element(name = "ClientList", required = false)
    private ClientList clientList;

    @Element(name = "get_client_listResult", required = false)
    private String getClientListResult;

    public ClientList getClientList() {
        return this.clientList;
    }

    public String getGetClientListResult() {
        return this.getClientListResult;
    }

    public void setClientList(ClientList clientList) {
        this.clientList = clientList;
    }

    public void setGetClientListResult(String str) {
        this.getClientListResult = str;
    }
}
