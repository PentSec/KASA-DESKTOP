package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "block_client_macResponse")
public class BlockClientMacResponse {

    @Element(name = "block_client_macResult", required = false)
    private String blockClientMacResult;

    public String getBlockClientMacResult() {
        return this.blockClientMacResult;
    }

    public void setBlockClientMacResult(String str) {
        this.blockClientMacResult = str;
    }
}
