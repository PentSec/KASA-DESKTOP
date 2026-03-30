package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "ClientConnectionType")
public enum ClientConnectionType {
    WIRED,
    WIRELESS_2G,
    WIRELESS_5G,
    GUEST_WIRELESS_2G,
    GUEST_WIRELESS_5G
}
