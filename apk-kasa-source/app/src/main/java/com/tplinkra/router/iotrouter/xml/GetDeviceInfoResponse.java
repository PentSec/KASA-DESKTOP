package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "get_device_infoResponse")
public class GetDeviceInfoResponse {

    @Element(name = "get_device_infoResult", required = false)
    private String getDeviceInfoResult;

    @Element(name = "RouterDeviceInfo", required = false)
    private RouterDeviceInfo routerDeviceInfo;

    public String getGetDeviceInfoResult() {
        return this.getDeviceInfoResult;
    }

    public RouterDeviceInfo getRouterDeviceInfo() {
        return this.routerDeviceInfo;
    }

    public void setGetDeviceInfoResult(String str) {
        this.getDeviceInfoResult = str;
    }

    public void setRouterDeviceInfo(RouterDeviceInfo routerDeviceInfo) {
        this.routerDeviceInfo = routerDeviceInfo;
    }
}
