package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "RuleCondition")
public class RuleCondition {

    @ElementList(entry = "DeviceProperties", inline = true, name = "DeviceProperties", required = false)
    private List<DeviceProperties> deviceProperties;

    public List<DeviceProperties> getDeviceProperties() {
        return this.deviceProperties;
    }

    public void setDeviceProperties(List<DeviceProperties> list) {
        this.deviceProperties = list;
    }
}
