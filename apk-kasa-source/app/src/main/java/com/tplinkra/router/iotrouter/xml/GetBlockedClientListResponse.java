package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_blocked_client_listResponse")
public class GetBlockedClientListResponse {

    @Element(name = "ClientList", required = false)
    private ClientList clientList;

    @Element(name = "get_blocked_client_listResult", required = false)
    private String getBlockedClientListResult;

    @Element(name = "num_clients", required = false)
    private Integer numClients;

    public ClientList getClientList() {
        return this.clientList;
    }

    public String getGetBlockedClientListResult() {
        return this.getBlockedClientListResult;
    }

    public Integer getNumClients() {
        return this.numClients;
    }

    public void setClientList(ClientList clientList) {
        this.clientList = clientList;
    }

    public void setGetBlockedClientListResult(String str) {
        this.getBlockedClientListResult = str;
    }

    public void setNumClients(Integer num) {
        this.numClients = num;
    }
}
