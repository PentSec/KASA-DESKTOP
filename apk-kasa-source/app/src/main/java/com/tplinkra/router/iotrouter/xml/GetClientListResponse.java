package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_client_listResponse")
public class GetClientListResponse {

    @Element(name = "ClientList", required = false)
    private ClientList clientList;

    @Element(name = "get_client_listResult", required = false)
    private String getClientListResult;

    @Element(name = "num_clients", required = false)
    private Integer numClients;

    public ClientList getClientList() {
        return this.clientList;
    }

    public String getGetClientListResult() {
        return this.getClientListResult;
    }

    public Integer getNumClients() {
        return this.numClients;
    }

    public void setClientList(ClientList clientList) {
        this.clientList = clientList;
    }

    public void setGetClientListResult(String str) {
        this.getClientListResult = str;
    }

    public void setNumClients(Integer num) {
        this.numClients = num;
    }
}
