package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "OnboardingStatus")
public enum OnboardingStatus {
    WELCOME,
    CONNECTING_MOBILE,
    CONNECTING_CLOUD,
    BUILDING_NETWORK,
    NETWORK_CREATED,
    CONGRATULATION,
    FINISHED
}
