package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "factory_restoreResponse")
public class FactoryRestoreResponse {

    @Element(name = "factory_restoreResult", required = false)
    private String factoryRestoreResult;

    public String getFactoryRestoreResult() {
        return this.factoryRestoreResult;
    }

    public void setFactoryRestoreResult(String str) {
        this.factoryRestoreResult = str;
    }
}
