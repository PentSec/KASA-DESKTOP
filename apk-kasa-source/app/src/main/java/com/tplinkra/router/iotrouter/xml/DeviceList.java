package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "DeviceList")
public class DeviceList {

    @ElementList(entry = "NetworkNode", inline = true, name = "NetworkNode", required = false)
    private List<DeviceInfo> networkNode;

    public List<DeviceInfo> getNetworkNode() {
        return this.networkNode;
    }

    public void setNetworkNode(List<DeviceInfo> list) {
        this.networkNode = list;
    }
}
