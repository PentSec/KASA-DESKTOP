package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "WANConnectivity")
public enum WANConnectivity {
    CONNECTED,
    NOT_CONNECTED,
    POORLY_CONNECTED,
    CONNECTING,
    UNPLUGGED
}
